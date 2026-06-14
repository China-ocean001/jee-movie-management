package cn.jee.controller;

import cn.jee.entity.Movie;
import cn.jee.entity.User;
import cn.jee.repository.MovieRepository;
import cn.jee.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class MovieController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MovieRepository movieRepository;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/login")
    public String login(@RequestParam String name) {
        User user = userRepository.findByName(name);
        if (user == null) {
            user = new User();
            user.setName(name);
            user = userRepository.save(user);
        }
        return "redirect:/movies?userId=" + user.getId();
    }

    @GetMapping("/movies")
    public String listMovies(@RequestParam Long userId, Model model) {
        model.addAttribute("movies", movieRepository.findAll());
        model.addAttribute("userId", userId);
        return "movies";
    }

    @GetMapping("/movie/add")
    public String showAddMovieForm(@RequestParam Long userId, Model model) {
        model.addAttribute("userId", userId);
        model.addAttribute("movie", new Movie());
        return "movieForm";
    }

    @PostMapping("/movie/save")
    public String saveMovie(@Valid @ModelAttribute Movie movie, BindingResult result,
                           @RequestParam Long userId, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("userId", userId);
            return "movieForm";
        }
        User user = userRepository.findById(userId).orElseThrow();
        movie.setUser(user);
        movieRepository.save(movie);
        return "redirect:/movies?userId=" + userId;
    }

    @GetMapping("/movie/upload")
    public String showUploadForm(@RequestParam Long movieId, @RequestParam Long userId, Model model) {
        model.addAttribute("movieId", movieId);
        model.addAttribute("userId", userId);
        return "uploadForm";
    }

    @PostMapping("/movie/upload")
    public String uploadFile(@RequestParam Long movieId, @RequestParam Long userId,
                            @RequestParam MultipartFile file) throws IOException {
        
        // 故意抛出 IOException 以演示全局异常处理
        if (file.getOriginalFilename().contains("error")) {
            throw new IOException("模拟的磁盘读写错误，用于演示全局异常处理");
        }
        
        Movie movie = movieRepository.findById(movieId).orElseThrow();
        String filename = file.getOriginalFilename();
        if (movie.getImages() == null || movie.getImages().isBlank()) {
            movie.setImages(filename);
        } else {
            movie.setImages(movie.getImages() + "," + filename);
        }
        Path uploadDir = Paths.get("upload");
        Files.createDirectories(uploadDir);
        Path path = Paths.get("upload", filename);
        Files.write(path, file.getBytes());
        movieRepository.save(movie);
        return "redirect:/movies?userId=" + userId;
    }

    @GetMapping("/movie/images")
    @ResponseBody
    public List<String> getMovieImages(@RequestParam Long movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow();
        if (movie.getImages() == null || movie.getImages().isBlank()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(movie.getImages().split(",")));
    }
}
