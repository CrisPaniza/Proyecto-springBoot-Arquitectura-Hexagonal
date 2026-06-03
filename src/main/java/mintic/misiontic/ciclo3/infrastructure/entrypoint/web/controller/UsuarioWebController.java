package mintic.misiontic.ciclo3.infrastructure.entrypoint.web.controller;

import mintic.misiontic.ciclo3.application.port.in.*;
import mintic.misiontic.ciclo3.application.service.dto.command.CreateUserCommand;
import mintic.misiontic.ciclo3.application.service.dto.command.DeleteUserCommand;
import mintic.misiontic.ciclo3.application.service.dto.command.UpdateUserCommand;
import mintic.misiontic.ciclo3.application.service.dto.query.GetUserByIdQuery;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.web.dto.UsuarioForm;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
public class UsuarioWebController {

  private final CreateUserUseCase createUserUseCase;
  private final UpdateUserUseCase updateUserUseCase;
  private final DeleteUserUseCase deleteUserUseCase;
  private final GetUserByIdUseCase getUserByIdUseCase;
  private final GetAllUsersUseCase getAllUsersUseCase;

  /** Lista de usuarios → index.html */
  @GetMapping("/")
  public String listar(final Model model) {
    final List<UserModel> usuarios = getAllUsersUseCase.execute();
    // Convertir a UsuarioForm para la vista
    final List<UsuarioForm> forms = usuarios.stream().map(this::toForm).toList();
    model.addAttribute("usuarios", forms);
    return "index";
  }

  /** Formulario nuevo usuario → modificar.html */
  @GetMapping("/agregar")
  public String formularioAgregar(final Model model) {
    model.addAttribute("usuario", new UsuarioForm());
    model.addAttribute("modoEdicion", false);
    return "modificar";
  }

  /** Formulario editar usuario → modificar.html */
  @GetMapping("/editar/{cedula}")
  public String formularioEditar(@PathVariable final String cedula, final Model model) {
    try {
      final UserModel user = getUserByIdUseCase.execute(new GetUserByIdQuery(cedula));
      model.addAttribute("usuario", toForm(user));
      model.addAttribute("modoEdicion", true);
    } catch (Exception e) {
      model.addAttribute("usuario", new UsuarioForm());
      model.addAttribute("modoEdicion", false);
    }
    return "modificar";
  }

  /** Guardar (crear o actualizar) */
  @PostMapping("/guardar")
  public String guardar(
      @ModelAttribute("usuario") final UsuarioForm form,
      final RedirectAttributes redirect) {
    try {
      if (form.getCedula() == null || form.getCedula().isBlank()) {
        redirect.addFlashAttribute("error", "La cédula es requerida.");
        return "redirect:/agregar";
      }

      final boolean existe = usuarioExiste(form.getCedula());

      if (!existe) {
        // Crear
        if (form.getClave() == null || form.getClave().isBlank()) {
          redirect.addFlashAttribute("error", "La contraseña es requerida para crear un usuario.");
          return "redirect:/agregar";
        }
        createUserUseCase.execute(new CreateUserCommand(
            form.getCedula(),
            form.getNombre(),
            form.getEmail(),
            form.getClave(),
            form.getRol() != null && !form.getRol().isBlank() ? form.getRol() : "MEMBER"));
      } else {
        // Actualizar
        updateUserUseCase.execute(new UpdateUserCommand(
            form.getCedula(),
            form.getNombre(),
            form.getEmail(),
            (form.getClave() != null && !form.getClave().isBlank()) ? form.getClave() : null,
            form.getRol() != null && !form.getRol().isBlank() ? form.getRol() : "MEMBER",
            form.getEstado() != null && !form.getEstado().isBlank() ? form.getEstado() : "ACTIVE"));
      }
      redirect.addFlashAttribute("exito", "Usuario guardado correctamente.");
    } catch (Exception e) {
      log.warn("Error guardando usuario: {}", e.getMessage());
      redirect.addFlashAttribute("error", e.getMessage());
    }
    return "redirect:/";
  }

  /** Eliminar usuario */
  @GetMapping("/eliminar/{cedula}")
  public String eliminar(
      @PathVariable final String cedula,
      final RedirectAttributes redirect) {
    try {
      deleteUserUseCase.execute(new DeleteUserCommand(cedula));
      redirect.addFlashAttribute("exito", "Usuario eliminado.");
    } catch (Exception e) {
      redirect.addFlashAttribute("error", e.getMessage());
    }
    return "redirect:/";
  }

  // ── helpers ─────────────────────────────────────────────────────────────────

  private boolean usuarioExiste(final String id) {
    try {
      getUserByIdUseCase.execute(new GetUserByIdQuery(id));
      return true;
    } catch (Exception e) {
      return false;
    }
  }

  private UsuarioForm toForm(final UserModel user) {
    final UsuarioForm form = new UsuarioForm();
    form.setCedula(user.getId().value());
    form.setNombre(user.getName().value());
    form.setEmail(user.getEmail().value());
    form.setRol(user.getRole().name());
    form.setEstado(user.getStatus().name());
    return form;
  }
}
