package com.kia.Components;

public abstract class Car {
          
          public String model;
          public String modifications;

          public String getModifications() {
                    return modifications;
          }
          public String getModel() {
                    return model;
          }
          public abstract double cost();          
}
