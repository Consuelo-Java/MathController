package com.exercise.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {


    private final MathService additionService;
    private final MathService multiplicationService;

    public MathController(@Qualifier("additionService") MathService additionService, @Qualifier("multiplicationService") MathService multiplicationService) {
        this.additionService = additionService;
        this.multiplicationService = multiplicationService;
    }


    @GetMapping("/sum")
    String sum(@RequestParam int num1, @RequestParam int num2){
        return "La somma di " +  num1 + " e " + num2 + " e' " + additionService.calculate(num1, num2);
    }

    @GetMapping("/product")
    String product(@RequestParam int num1, @RequestParam int num2){
        return "Il prodotto di " +  num1 + " e " + num2 + " e' " + multiplicationService.calculate(num1, num2);
    }
}
