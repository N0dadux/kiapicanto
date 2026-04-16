package com.kia.Decorators;

import com.kia.Components.Car;

public class SecurityChange extends Modifications {

          private Car car;
          String description;
          public static final String[] mods = {"Pernos Starlock", "Alarmas matrix general 2"};

          public SecurityChange(Car car){
                    this.car = car;
          }

          @Override
          public String getModifications(String description) {
                   this.description = description;
                    if (description.equals(mods[0])) {
                              return car.getModifications()+ " " + mods[0];
                    }
                    if (description.equals(mods[1])){
                              return car.getModifications() + " " + mods[1];
                    }
                    else{ return car.getModifications();}
          }

          @Override
          public double cost() {
                    if (description.equals(mods[0])) {
                              return car.cost()+ 156100;
                    }
                    if (description.equals(mods[1])){
                              return car.cost() + 205000;
                    }
                    else{ return car.cost();}
          }

}
