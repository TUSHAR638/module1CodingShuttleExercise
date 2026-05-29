package com.example.Cakebaker.Cakebaker;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

     Frosting frosting;
     Syrup syrup;

  public CakeBaker(@Qualifier("chocolateFrosting") Frosting frosting, @Qualifier("strawberrySyrup") Syrup syrup) {
      this.frosting = frosting;
      this.syrup = syrup;
  }
    public void bakeCake() {
        System.out.print("Cake is made with ");
        frosting.getFrostingType();
        System.out.print("and ");
        syrup.getSyrupType();
    }

}
