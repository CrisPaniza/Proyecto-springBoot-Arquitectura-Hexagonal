package mintic.misiontic.ciclo3.infrastructure.entrypoint.web.controller;

import mintic.misiontic.ciclo3.application.service.AccountActivationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class ActivationController {

    private final AccountActivationService accountActivationService;

    @GetMapping("/activar")
    public String activarCuenta(@RequestParam("token") final String token, final Model model) {
        final boolean activado = accountActivationService.activateAccount(token);
        model.addAttribute("activado", activado);
        return "activacion";
    }
}