//Autowired and requestbody

@Service
public class PostServ{
    public String savePost(String title, String body) {
        return "Saved: "+title+ "-"+body;
    }
}
@RestController
public class PostController{
    @Autowired                       //autowired
    private PostServ postService; 
    @PostMapping("/posts")
    public String createPost(@RequestBody Post post){
        return postService.savePost(post.getTitle(), post.getBody());
    }
}

public class Post{
    private String title;
    private String body;
    public String getTitle(){ 
        return title;
        }
    public void setTitle(String title){ 
        this.title=title;
        }
    public String getBody(){ 
        return body; 
        }
    public void setBody(String body){ 
        this.body=body;
        }
}
