package com.example.demo_michele_01;

import org.springframework.web.bind.annotation.*;




@RestController
@RequestMapping("/v1")
public class HelloWorldControler {
    @RequestMapping(method = RequestMethod.GET, path = "/helloWorld")
    public String helloWorld (){
        return "Hello world! 2";
    }

    @GetMapping(path = "/ciao")
    public  String ciao (@RequestParam (required = true) String nome , @RequestParam String provincia){
        return "ciao  "  + nome +" "+ "com'è il tempo in" + " "+ provincia;
    }

}
