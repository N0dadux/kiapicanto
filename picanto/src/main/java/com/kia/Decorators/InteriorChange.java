package com.kia.Decorators;

import com.kia.Components.Car;

public class InteriorChange extends Modifications{
          private Car car;
          String description;
          private static final String[] mods = {"Kit boton encendido", "Maya de carga", "Kit tapetes "};

          public InteriorChange(Car car){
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
                    if (description.equals(mods[2])){
                              return car.getModifications() + " " + mods[2];
                    }
                    else{ return car.getModifications();}
          }

          @Override
          public double cost() {
                    if (description.equals(mods[0])) {
                              return car.cost()+ 1500000;
                    }
                    if (description.equals(mods[1])){
                              return car.cost() + 110000;
                    }
                    if (description.equals(mods[2])){
                              return car.cost() + 92000;
                    }
                    else{ return car.cost();}
          }

}
