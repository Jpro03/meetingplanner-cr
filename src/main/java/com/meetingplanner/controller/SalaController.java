package com.meetingplanner.controller;

import com.meetingplanner.model.Sala;
import com.meetingplanner.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/salas")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("salas", salaService.listar());
        return "salas";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("sala", new Sala());
        model.addAttribute("modo", "nuevo");
        return "sala-form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        Sala sala = salaService.buscarPorId(id);
        if (sala == null) {
            redirect.addFlashAttribute("error", "La sala no existe");
            return "redirect:/salas";
        }
        model.addAttribute("sala", sala);
        model.addAttribute("modo", "editar");
        return "sala-form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("sala") Sala sala,
                          BindingResult result,
                          RedirectAttributes redirect,
                          Model model) {

        if (result.hasErrors()) {
            model.addAttribute("modo", (sala.getId() == null ? "nuevo" : "editar"));
            return "sala-form";
        }

        salaService.guardar(sala);
        redirect.addFlashAttribute("completado", "Sala guardada correctamente");
        return "redirect:/salas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirect) {
        if (!salaService.existe(id)) {
            redirect.addFlashAttribute("error", "La sala no existe");
            return "redirect:/salas";
        }
        salaService.eliminar(id);
        redirect.addFlashAttribute("completado", "Sala eliminada");
        return "redirect:/salas";
    }
}
