package es.daw.cinejdbc.controller;

import es.daw.cinejdbc.dto.FiltroPeliculasDto;
import es.daw.cinejdbc.dto.PeliculaDto;
import es.daw.cinejdbc.model.Pelicula;
import es.daw.cinejdbc.service.DirectorService;
import es.daw.cinejdbc.service.PeliculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/peliculas")
@RequiredArgsConstructor
public class PeliculaController {

    private final PeliculaService peliculaService;
    private final DirectorService directorService;

    @GetMapping
    public String listar(@Valid @ModelAttribute("filtro") FiltroPeliculasDto filtro,
                         BindingResult bindingResult,
                         Model model) {
        if (filtro.getAnioDesde() != null && filtro.getAnioHasta() != null
                && filtro.getAnioHasta() < filtro.getAnioDesde()) {
            bindingResult.rejectValue("anioHasta", "filtro.anio.cruzado");
        }
        model.addAttribute("directores", directorService.listar());
        if (!bindingResult.hasErrors()) {
            model.addAttribute("peliculas", peliculaService.buscar(filtro));
        }
        return "peliculas/lista";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        PeliculaDto dto = new PeliculaDto();
        dto.setEdicion(false);
        model.addAttribute("pelicula", dto);
        model.addAttribute("directores", directorService.listar());
        return "peliculas/formulario";
    }

    @GetMapping("/editar/{codigo}")
    public String editar(@PathVariable String codigo, Model model) {
        model.addAttribute("pelicula", peliculaService.buscarPorCodigo(codigo));
        model.addAttribute("directores", directorService.listar());
        return "peliculas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("pelicula") PeliculaDto peliculaDto,
                          BindingResult bindingResult,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("directores", directorService.listar());
            return "peliculas/formulario";
        }

        if (peliculaDto.isEdicion()) {
            peliculaService.actualizar(peliculaDto);
            redirectAttributes.addFlashAttribute("mensaje", "Película actualizada correctamente");
        } else {
            peliculaService.crear(peliculaDto);
            redirectAttributes.addFlashAttribute("mensaje", "Película creada correctamente");
        }
        return "redirect:/peliculas";
    }

    @PostMapping("/borrar/{codigo}")
    public String borrar(@PathVariable String codigo, RedirectAttributes redirectAttributes) {
        peliculaService.borrar(codigo);
        redirectAttributes.addFlashAttribute("mensaje", "Película borrada correctamente");
        return "redirect:/peliculas";
    }

    @PostMapping("/vender/{codigo}")
    public String vender(@PathVariable String codigo,
                         @RequestParam Integer cantidad,
                         RedirectAttributes ra) {
        if (cantidad <=0 || cantidad > 10) {
            ra.addFlashAttribute("error", "No puede ser menor a 1 o mayor a 10");
        }else {
            peliculaService.vender(codigo, cantidad);
            ra.addFlashAttribute("mensaje", "Venta registrada correctamente");
        }
        return "redirect:/peliculas";
    }

}
