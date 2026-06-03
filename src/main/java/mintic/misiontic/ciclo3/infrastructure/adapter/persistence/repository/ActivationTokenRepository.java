package mintic.misiontic.ciclo3.infrastructure.adapter.persistence.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.security.SecureRandom;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Optional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class ActivationTokenRepository {

    private static final int TOKEN_EXPIRY_HOURS = 24;
    private final DataSource dataSource;

    public String createToken(final String userId) {
        final String token = generateSecureToken();
        final LocalDateTime expiresAt = LocalDateTime.now().plusHours(TOKEN_EXPIRY_HOURS);
        final String sql = "INSERT INTO activation_tokens (token, user_id, expires_at) VALUES (?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, token);
            ps.setString(2, userId);
            ps.setTimestamp(3, Timestamp.valueOf(expiresAt));
            ps.executeUpdate();
            return token;
        } catch (SQLException e) {
            throw new RuntimeException("Error creando token de activación", e);
        }
    }

    public Optional<String> findValidUserId(final String token) {
        final String sql = "SELECT user_id FROM activation_tokens "
                + "WHERE token = ? AND used = 0 AND expires_at > NOW() LIMIT 1";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, token);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(rs.getString("user_id")) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error validando token", e);
        }
    }

    public void markAsUsed(final String token) {
        final String sql = "UPDATE activation_tokens SET used = 1 WHERE token = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, token);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error marcando token como usado", e);
        }
    }

    private static String generateSecureToken() {
        final byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}