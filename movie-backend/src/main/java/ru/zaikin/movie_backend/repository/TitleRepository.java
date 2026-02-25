package ru.zaikin.movie_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.zaikin.movie_backend.entity.Title;
import ru.zaikin.movie_backend.utility.Type;

import java.util.List;

@Repository
public interface TitleRepository extends JpaRepository<Title, Long> {
    List<Title> findByType(Type type);
    List<Title> findByTitleContainingIgnoreCase(String title);
}
