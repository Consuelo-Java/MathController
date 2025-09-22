package com.exercise.service;

import org.springframework.stereotype.Service;

@Service("multiplicationService")
public class MultiplicationService implements MathService{

    @Override
    public int calculate(int a, int b){
        return a * b;
    }
}
