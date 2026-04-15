package com.kia.Decorators;

import com.kia.Components.Car;

public class WheelChange extends Modifications{
          private Car car;

          public WheelChange(Car car){
                    this.car = car;
          }

          @Override
          public String getModifications() {
                    return car.getModifications()+"Not OEM wheels";
          }

          @Override
          public double cost() {
                    // TODO Auto-generated method stub
                    throw new UnsupportedOperationException("Unimplemented method 'cost'");
          }

}
