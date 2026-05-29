package com.example.Cakebaker.Cakebaker;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("strawBerryFrosting")
public class StrawBerryFrosting implements Frosting {

    @Override
    public void getFrostingType() {
        System.out.println("Strawberry Frosting");
    }
}
