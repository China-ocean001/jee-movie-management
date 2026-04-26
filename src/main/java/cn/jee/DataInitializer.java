package cn.jee;

import cn.jee.entity.Movie;
import cn.jee.entity.User;
import cn.jee.repository.MovieRepository;
import cn.jee.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public DataInitializer(UserRepository userRepository, MovieRepository movieRepository) {
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            User user1 = new User();
            user1.setName("张三");
            user1 = userRepository.save(user1);

            User user2 = new User();
            user2.setName("李四");
            user2 = userRepository.save(user2);

            Movie movie1 = new Movie();
            movie1.setWatchTime("2026021717");
            movie1.setName("流浪地球");
            movie1.setPrice(45.5);
            movie1.setReview("非常震撼的科幻电影，特效做得很好，剧情也很感人，推荐观看！");
            movie1.setImages("liulangdiqiu-1.jpg,liulangdiqiu-2.jpg");
            movie1.setUser(user1);
            movieRepository.save(movie1);

            Movie movie2 = new Movie();
            movie2.setWatchTime("2026021818");
            movie2.setName("满江红");
            movie2.setPrice(35.0);
            movie2.setReview("张艺谋导演的作品，悬疑反转很多，最后的结局很感人，值得一看！");
            movie2.setImages("manjianghong-1.jpg");
            movie2.setUser(user1);
            movieRepository.save(movie2);

            Movie movie3 = new Movie();
            movie3.setWatchTime("2026021920");
            movie3.setName("熊出没");
            movie3.setPrice(30.0);
            movie3.setReview("适合带孩子看的一部动画电影，笑点很多，孩子看得非常开心！");
            movie3.setImages("xiongchumo-1.jpg");
            movie3.setUser(user2);
            movieRepository.save(movie3);
        }
    }
}
