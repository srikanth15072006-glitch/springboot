package springweb1.springweb1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/add")
    public String add(@RequestParam int a, @RequestParam int b) {
        int result = a + b;
        return "Addition Result: " + result;
    }
    @GetMapping("/sub")
    public String sub(@RequestParam int a, @RequestParam int b) {
        int result = a - b;
        return "Subtraction Result: " + result;
    }
     greeting m ;
     @GetMapping("/hello")
     public String sayhello(greeting g) {
    	 m=g;
    	 String m=g.display();
    	 return m;
     }
}