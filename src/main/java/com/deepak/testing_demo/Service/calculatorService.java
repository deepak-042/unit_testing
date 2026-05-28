package com.deepak.testing_demo.Service;
import org.springframework.stereotype.Service;

@Service
public class calculatorService {
    public int add(int a , int b){
        return a+b;
    }
    public int substract(int a , int b){
        return a-b;
    }
    public int multiply(int a , int b){
        return a*b;
    }
    public boolean isEven(int a){
        return a%2 ==0;
    }
}
