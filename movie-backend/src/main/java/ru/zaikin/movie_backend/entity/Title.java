package ru.zaikin.movie_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import ru.zaikin.movie_backend.utility.Type;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Title {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Type type;
    @Column(nullable = false)
    private String poster;

    public Title(String title, Type type, String poster) {
        this.title = title;
        this.type = type;
        this.poster = poster;
    }
}
