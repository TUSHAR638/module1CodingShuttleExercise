package com.example.Cakebaker.Cakebaker;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Qualifier("chocolateFrosting")
public class ChocolateFrosting  implements Frosting{
    @Override
    public void getFrostingType() {
        System.out.println("Chocolate Frosting");
    }
}
