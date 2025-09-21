package org.example.controller;

import org.example.model.Post;
import org.example.service.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 * REST контроллер для управления постами.
 * Предоставляет CRUD операции через HTTP API.
 * Все endpoints доступны по базовому пути /api/posts
 */
@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }
    /**
     * Получает список всех постов.
     * GET /api/posts
     *
     * @return список всех постов в системе
     * @HTTP 200 OK в случае успешного выполнения
     */
    @GetMapping
    public List<Post> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Post getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    public Post save(@RequestBody Post post) {
        return service.save(post);
    }

    @DeleteMapping("/{id}")
    public void removeById(long id) {
        service.removeById(id);
    }
}
