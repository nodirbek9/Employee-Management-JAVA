package com.website.blog.repo;

import com.website.blog.models.Post;
import org.springframework.data.repository.CrudRepository;
//CrudRepository это интерфей позволяет добавить, обновить, удалить, взять данные из базы данных
public interface PostRepository extends CrudRepository<Post, Long> {
}
