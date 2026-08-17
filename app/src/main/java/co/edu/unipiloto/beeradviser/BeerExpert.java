package co.edu.unipiloto.beeradviser;

import java.util.ArrayList;
import java.util.List;
public class BeerExpert {

    public List<String> getBrands(String color) {

        List<String> brands = new ArrayList<>();

        if (color.equals("Amber")){
            brands.add("Jack Amber");
            brands.add("Red Moose");
        } else if (color.equals("Brown")) {
            brands.add("Brown bear beer");
            brands.add("Bock Brown");
        } else if (color.equals("Dark")) {
            brands.add("Stout");
            brands.add("Dark ale");
        } else {
            brands.add("Pale ale");
            brands.add("lager lite");
        }

    return brands;
    }
}
