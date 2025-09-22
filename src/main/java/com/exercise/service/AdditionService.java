package com.exercise.service;

import org.springframework.stereotype.Service;

@Service("additionService")
public class AdditionService implements MathService {

    @Override
    public int calculate(int a, int b){
        return a + b;
    }
}
