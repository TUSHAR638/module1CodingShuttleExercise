package com.example.Cakebaker.Cakebaker;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Qualifier("strawberrySyrup")
public class StrawBerrySyrup implements Syrup {
    @Override
    public void getSyrupType() {
        System.out.println("Strawberry Frosting");
    }
}
