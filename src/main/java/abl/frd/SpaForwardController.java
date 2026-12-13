package abl.frd;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SpaForwardController {
    @GetMapping("/{path:^(?!api$|error$)[^\\.]*}")
    public String forwardLevel1() {
        return "forward:/index.html";
    }

    @GetMapping("/{path1:^(?!api$|error$)[^\\.]*}/{path2:[^\\.]*}")
    public String forwardLevel2() {
        return "forward:/index.html";
    }

    @GetMapping("/{path1:^(?!api$|error$)[^\\.]*}/{path2:[^\\.]*}/{path3:[^\\.]*}")
    public String forwardLevel3() {
        return "forward:/index.html";
    }
}