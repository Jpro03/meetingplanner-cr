package com.meetingplanner.controller;

import com.meetingplanner.model.Reunion;
import com.meetingplanner.service.ReunionService;
import com.meetingplanner.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reuniones")
public class ReunionController {

    private final ReunionService reunionService;
    private final SalaService salaService;

    public ReunionController(ReunionService reunionService, SalaService salaService) {
        this.reunionService = reunionService;
        this.salaService = salaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reuniones", reunionService.listar());
        model.addAttribute("reunionService", reunionService); // para mostrar nombre de sala en la vista
        return "reuniones";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("reunion", new Reunion());
        model.addAttribute("salas", salaService.listar());
        model.addAttribute("modo", "nuevo");
        return "reunion-form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        Reunion reunion = reunionService.buscarPorId(id);
        if (reunion == null) {
            redirect.addFlashAttribute("error", "La reunion no existe");
            return "redirect:/reuniones";
        }
        model.addAttribute("reunion", reunion);
        model.addAttribute("salas", salaService.listar());
        model.addAttribute("modo", "editar");
        return "reunion-form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("reunion") Reunion reunion,
                          BindingResult result,
                          RedirectAttributes redirect,
                          Model model) {

        if (result.hasErrors()) {
            model.addAttribute("salas", salaService.listar());
            model.addAttribute("modo", (reunion.getId() == null ? "nuevo" : "editar"));
            return "reunion-form";
        }

        if (!reunionService.salaExiste(reunion.getSalaId())) {
            model.addAttribute("salas", salaService.listar());
            model.addAttribute("modo", (reunion.getId() == null ? "nuevo" : "editar"));
            model.addAttribute("errorSala", "La sala seleccionada no existe");
            return "reunion-form";
        }

        reunionService.guardar(reunion);
        redirect.addFlashAttribute("success", "Reunion guardada correctamente");
        return "redirect:/reuniones";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirect) {
        if (reunionService.buscarPorId(id) == null) {
            redirect.addFlashAttribute("error", "La reunion no existe");
            return "redirect:/reuniones";
        }
        reunionService.eliminar(id);
        redirect.addFlashAttribute("Completado", "Reunión eliminada");
        return "redirect:/reuniones";
    }
}
