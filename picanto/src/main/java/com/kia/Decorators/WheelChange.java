package com.kia.Decorators;

import com.kia.Components.Car;

public class WheelChange extends Modifications{
          private Car car;
          String description;
          private final static String[] wheels = {"ruedas 13\'\'", 
          "ruedas 14\'\' negro mecanizado a", 
          "ruedas 14\'\' negro mecanizado b", 
          "ruedas 14\'\' gris mecanizado"};

          public WheelChange(Car car){
                    this.car = car;
          }

          @Override
          public String getModifications(String description) {
                    this.description = description;
                    if (description.equals(wheels[0])) {
                              return car.getModifications()+ " " + wheels[0];
                    }
                    if (description.equals(wheels[1])){
                              return car.getModifications() + " " + wheels[1];
                    }
                    if (description.equals(wheels[2])){
                              return car.getModifications() + " " + wheels[2];
                    }
                    if (description.equals(wheels[3])){
                              return car.getModifications() + " " + wheels[3];
                    }
                    else{ return car.getModifications();}
          }
           


          @Override
          public double cost() {
                    if (description.equals(wheels[0])) {
                              return car.cost()+ 350000;
                    }
                    if (description.equals(wheels[1])){
                              return car.cost() + 500000;
                    }
                    if (description.equals(wheels[2])){
                              return car.cost() + 500000;
                    }
                    if (description.equals(wheels[3])){
                              return car.cost() + 500000;
                    }
                    else{ return car.cost();}
          }

}
