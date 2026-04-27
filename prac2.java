//backend for post request
import org.springframework.web.bind.annotation.PostMapping;
@RestController
public class PostController{
    @PostMapping("/posts")
    public String createPost(@RequestBody Post post){
        return "Received: "+post.getTitle()+"-"+post.getBody();
    }
}