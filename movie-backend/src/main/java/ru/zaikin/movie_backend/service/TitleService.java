package ru.zaikin.movie_backend.service;

import org.springframework.stereotype.Service;
import ru.zaikin.movie_backend.entity.Title;
import ru.zaikin.movie_backend.repository.TitleRepository;
import ru.zaikin.movie_backend.utility.Type;

import java.util.List;

@Service
public class TitleService {
    private final TitleRepository titleRepository;

    public TitleService(TitleRepository titleRepository) {
        this.titleRepository = titleRepository;
    }

    public List<Title> getAllTitles() {
        return titleRepository.findAll();
    }

    public List<Title> getAllByType(String type) {
        return titleRepository.findByType(Type.valueOf(type));
    }

    public List<Title> getAllByName(String name) {
        return titleRepository.findByTitleContainingIgnoreCase(name);
    }
}
