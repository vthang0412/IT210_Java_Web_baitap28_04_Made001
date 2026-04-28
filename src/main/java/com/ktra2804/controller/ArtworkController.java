package com.ktra2804.controller;

import com.ktra2804.entity.Artwork;
import com.ktra2804.service.ArtworkService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ArtworkController {
    @Autowired
    private ArtworkService service;

    @GetMapping("/")
    public String list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            Model model) {
        Page<Artwork> artworks;
        if (keyword != null && !keyword.isEmpty()) {
            artworks = service.search(keyword, page);
            model.addAttribute("keyword", keyword);
        } else {
            artworks = service.getAll(page);
        }
        model.addAttribute("artworks", artworks);
        model.addAttribute("currentPage", page);
        return "list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("artwork", new Artwork());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Artwork artwork, BindingResult result  ) {
        if(result.hasErrors()) {
            return "form";
        }
        service.save(artwork);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id,Model model) {
        model.addAttribute("artwork", service.findById(id));
        return "form";
    }
    @GetMapping("/delete/{id}")
    public String deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/";
    }
}
