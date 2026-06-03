package mintic.misiontic.ciclo3.infrastructure.entrypoint.web.controller;

import mintic.misiontic.ciclo3.application.port.in.*;
import mintic.misiontic.ciclo3.domain.enums.PedidoEstado;
import mintic.misiontic.ciclo3.domain.model.PedidoModel;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.web.dto.PedidoForm;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoWebController {

  private final GetAllPedidosUseCase  getAllPedidosUseCase;
  private final GetPedidoByIdUseCase  getPedidoByIdUseCase;
  private final SavePedidoUseCase     savePedidoUseCase;
  private final DeletePedidoUseCase   deletePedidoUseCase;

  @GetMapping
  public String listar(final Model model) {
    final List<PedidoForm> pedidos = getAllPedidosUseCase.execute()
        .stream().map(this::toForm).toList();
    model.addAttribute("pedidos", pedidos);
    return "pedidos/index";
  }

  @GetMapping("/agregar")
  public String formularioAgregar(final Model model) {
    model.addAttribute("pedido", new PedidoForm());
    return "pedidos/formulario";
  }

  @GetMapping("/editar/{id}")
  public String formularioEditar(@PathVariable final Long id, final Model model,
                                 final RedirectAttributes redirect) {
    try {
      model.addAttribute("pedido", toForm(getPedidoByIdUseCase.executeGetById(id)));
    } catch (Exception e) {
      redirect.addFlashAttribute("error", "Pedido no encontrado.");
      return "redirect:/pedidos";
    }
    return "pedidos/formulario";
  }

  @PostMapping("/guardar")
  public String guardar(@ModelAttribute("pedido") final PedidoForm form,
                        final RedirectAttributes redirect) {
    try {
      savePedidoUseCase.executeSave(toModel(form));
      redirect.addFlashAttribute("exito", "Pedido guardado correctamente.");
    } catch (Exception e) {
      log.warn("Error guardando pedido: {}", e.getMessage());
      redirect.addFlashAttribute("error", e.getMessage());
    }
    return "redirect:/pedidos";
  }

  @GetMapping("/eliminar/{id}")
  public String eliminar(@PathVariable final Long id, final RedirectAttributes redirect) {
    try {
      deletePedidoUseCase.executeDelete(id);
      redirect.addFlashAttribute("exito", "Pedido eliminado.");
    } catch (Exception e) {
      redirect.addFlashAttribute("error", e.getMessage());
    }
    return "redirect:/pedidos";
  }

  private PedidoForm toForm(final PedidoModel p) {
    final PedidoForm f = new PedidoForm();
    f.setId(p.getId());
    f.setFecha(p.getFecha());
    f.setFechaEnvio(p.getFechaEnvio());
    f.setFechaEntrega(p.getFechaEntrega());
    f.setCliente(p.getCliente());
    f.setProveedor(p.getProveedor());
    f.setValor(p.getValor());
    f.setEstado(p.getEstado().name());
    f.setPais(p.getPais());
    f.setDepartamento(p.getDepartamento());
    f.setCiudad(p.getCiudad());
    f.setNomenclaturaVivienda(p.getNomenclaturaVivienda());
    f.setPropina(p.getPropina());
    return f;
  }

  private PedidoModel toModel(final PedidoForm f) {
    return new PedidoModel(
        f.getId(),
        f.getFecha(),
        f.getFechaEnvio(),
        f.getFechaEntrega(),
        f.getCliente(),
        f.getProveedor(),
        f.getValor() != null ? f.getValor() : 0.0,
        f.getEstado() != null ? PedidoEstado.fromString(f.getEstado()) : PedidoEstado.Pendiente,
        f.getPais(),
        f.getDepartamento(),
        f.getCiudad(),
        f.getNomenclaturaVivienda(),
        f.getPropina());
  }
}
