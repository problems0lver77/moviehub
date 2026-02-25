package ru.zaikin.movie_backend.controller;

import org.springframework.web.bind.annotation.*;
import ru.zaikin.movie_backend.entity.Title;
import ru.zaikin.movie_backend.service.TitleService;

import java.util.List;

@RestController
@RequestMapping("/v1/title/")
@CrossOrigin(origins = "http://localhost:3000")
public class TitleController {

    private final TitleService titleService;

    public TitleController(TitleService titleService) {
        this.titleService = titleService;
    }

    @GetMapping
    public List<Title> getAll() {
        return titleService.getAllTitles();
    }

    @GetMapping("/type/{type}")
    public List<Title> getAllByType(@PathVariable String type) {
        return titleService.getAllByType(type);
    }

    @GetMapping("/{name}")
    public List<Title> getAllByName(@PathVariable String name) {
        return titleService.getAllByName(name);
    }

}
