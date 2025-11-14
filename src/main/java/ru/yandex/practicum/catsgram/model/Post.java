package ru.yandex.practicum.catsgram.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@Getter
@Setter
public class Post {

    Long id;
    long authorId;
    String description;
    Instant postDate;

    public Post() {

    }
}
