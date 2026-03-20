package vod.ui;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vod.service.LibraryService;

@Controller
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/libraries")
    public String getLibraries(Model model) {
        model.addAttribute("title", "Lista dostępnych placówek");
        model.addAttribute("tip", "Kliknij ikonę lupy, aby zobaczyć książki w danej bibliotece.");

        model.addAttribute("libraries", libraryService.getAllLibraries());

        return "librariesView";
    }
}