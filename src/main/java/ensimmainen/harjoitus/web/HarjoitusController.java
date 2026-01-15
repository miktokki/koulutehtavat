package ensimmainen.harjoitus.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody

public class HarjoitusController {

    @RequestMapping("/index")
    public String returnMessage() {
        return "This is the main page";

    }

    @RequestMapping("/contact")
    public String returnMessage2() {
        return "This is the contact page.";
    }

    @RequestMapping("/hello")
    public String returnMessage3(
            @RequestParam String location,
            @RequestParam String name) {
        return "Welcome to the " + location + " " + name + "!";
    }

}
