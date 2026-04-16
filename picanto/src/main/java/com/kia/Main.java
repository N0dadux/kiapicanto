package com.kia;

import com.kia.Components.Car;
import com.kia.Components.GTLineAT;
import com.kia.Components.VibrantMT;
import com.kia.Components.ZenithAT;
import com.kia.Components.ZenithMT;
import com.kia.Decorators.ExteriorChange;
import com.kia.Decorators.InteriorChange;
import com.kia.Decorators.Modifications;
import com.kia.Decorators.SecurityChange;
import com.kia.Decorators.WheelChange;

public class Main {
    public static void main(String[] args) {
        // Instanciacion de los carros
        Car vibrant = new VibrantMT();
        Car zenithMT = new ZenithMT();
        Car zenithAT = new ZenithAT();
        Car gtLineAT = new GTLineAT();

        // Instanciocion de los decoradores y asignacion de las modificacion que se le hacen a cada carro
        Modifications inte = new InteriorChange(vibrant);
        Modifications ext = new ExteriorChange(zenithMT);
        Modifications wheels = new WheelChange(zenithAT);
        Modifications sec = new SecurityChange(gtLineAT);

        //Cambios hechos y desplay de lo mismo

        System.out.println(inte.getModifications("Kit boton encendido"));
        System.out.println(vibrant.cost());
        System.out.println(inte.cost());
        
        System.out.println(ext.getModifications("Portabicicletas x2 Puestos"));
        System.out.println(zenithMT.cost());
        System.out.println(ext.cost());

        System.out.println(wheels.getModifications("ruedas 14\'\' negro mecanizado b"));
        System.out.println(zenithAT.cost());
        System.out.println(wheels.cost());

        System.out.println(sec.getModifications("Alarmas matrix general 2"));
        System.out.println(gtLineAT.cost());
        System.out.println(sec.cost());
    }
}