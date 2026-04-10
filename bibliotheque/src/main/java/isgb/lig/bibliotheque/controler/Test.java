package isgb.lig.bibliotheque.controler;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("/") //*
@RestController //*
public class Test {
    public Test(){}
    @GetMapping("/hello")
    public String Greeting ()
    {
        return "<p> Hello 2Lig2 </p>";
    }
}
