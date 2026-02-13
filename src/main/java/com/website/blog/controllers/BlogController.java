package com.website.blog.controllers;

import com.website.blog.models.Post;
import com.website.blog.repo.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Optional;

@Controller
public class BlogController {

    @Autowired            //    Это переменная ссылает на PostRepository
    private PostRepository postRepository;


    @GetMapping("/blog") //    для отслеживание url адресс исползуес эту аннататцию
    public String blogMain(Model model){                 //Iterable это хранилиши как массив которые полученные данные от БД
        Iterable<Post> posts = postRepository.findAll(); //Метод findAll вытящить все записи из таблички Post
        model.addAttribute("posts", posts);
        return "blog-main";

    }

    @GetMapping("/blog/add")
    public String blogAdd(Model model){
        return "blog-add";
    }

    @PostMapping("/blog/add") //@PostMapping Получаем данные из поста
    public String blogPostAdd(@RequestParam String title, @RequestParam String anons,
                              @RequestParam String full_text,Model model){ //@RequestParam Это анотатция которое помож получать параметры или данные из сказанного поля
        Post post = new Post(title, anons, full_text); //Создаем Обект на основе параметров
        postRepository.save(post);
        return "redirect:/blog"; //redirect переадрисовывает на указзанный адрес
    }

    @GetMapping("/blog/{id}") //PathVariable используется чтобы брать {id} адресс
    public String blogDetails(@PathVariable(value = "id") long id,  Model model){
        if (!postRepository.existsById(id)){ //existsById это функция возврашает нам true если обект найдено
            return "redirect:/blog";
        }
        Optional<Post> post =  postRepository.findById(id);
        ArrayList<Post> res = new ArrayList<>();
        post.ifPresent(res::add);
        model.addAttribute("post", res);
        return "blog-details";
    }
    @GetMapping("/blog/{id}/edit") //PathVariable используется чтобы брать {id} адресс
    public String blogEdit(@PathVariable(value = "id") long id,  Model model){
        if (!postRepository.existsById(id)){ //existsById это функция возврашает нам true если обект найдено
            return "redirect:/blog";
        }
        Optional<Post> post =  postRepository.findById(id);
        ArrayList<Post> res = new ArrayList<>();
        post.ifPresent(res::add);
        model.addAttribute("post", res);
        return "blog-edit";
    }

    @PostMapping("/blog/{id}/edit") //@PostMapping Получаем данные из поста
    public String blogPostUpdate(@PathVariable(value = "id") long id, @RequestParam String title,
                                @RequestParam String anons, @RequestParam String full_text, Model model){
        Post post = postRepository.findById(id).orElseThrow();// orElseThrow это метод который выбрасывает на следуюший id если оно не найдено
        post.setTitle(title);
        post.setAnons(anons);
        post.setFull_text(full_text);
        postRepository.save(post);
        return "redirect:/blog"; //redirect переадрисовывает на указзанный адрес
    }
    @PostMapping("/blog/{id}/remove") //@PostMapping Получаем данные из поста
    public String blogPostDelete(@PathVariable(value = "id") long id, Model model){
        Post post = postRepository.findById(id).orElseThrow();// orElseThrow это метод который выбрасывает на следуюший id если оно не найдено
       postRepository.delete(post);
        return "redirect:/blog"; //redirect переадрисовывает на указзанный адрес
    }
}
