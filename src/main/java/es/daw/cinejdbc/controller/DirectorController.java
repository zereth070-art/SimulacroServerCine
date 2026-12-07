package es.daw.cinejdbc.controller;

import es.daw.cinejdbc.dto.DirectorDto;
import es.daw.cinejdbc.exception.DirectorConPeliculasException;
import es.daw.cinejdbc.service.DirectorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/directores")
@RequiredArgsConstructor
public class DirectorController {

    private final DirectorService directorService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("directores", directorService.listar());
        return "directores/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("director", new DirectorDto());
        return "directores/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        model.addAttribute("director", directorService.buscarPorId(id));
        return "directores/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("director") DirectorDto directorDto,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "directores/formulario";
        }

        if (directorDto.getId() == null) {
            directorService.crear(directorDto);
            redirectAttributes.addFlashAttribute("mensaje", "Director creado correctamente");
        } else {
            directorService.actualizar(directorDto);
            redirectAttributes.addFlashAttribute("mensaje", "Director actualizado correctamente");
        }
        return "redirect:/directores";
    }

    @PostMapping("/borrar/{id}")
    public String borrar(@PathVariable int id, RedirectAttributes redirectAttributes) {
        try {
            directorService.borrar(id);
            redirectAttributes.addFlashAttribute("mensaje", "Director borrado correctamente");
        } catch (DirectorConPeliculasException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
        }
        return "redirect:/directores";
    }

    @GetMapping("/estadisticas")
    public String listarEstadisticas(@PathVariable  String nombre, Model model) {
        directorService.listarEstadisticas(nombre);
        return "directores/listaEstadisticas";

    }
}
