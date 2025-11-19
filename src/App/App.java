package App;

import Models.Universidad;
import Services.UniversidadServices;

public class App {

    public static void main(String[] args) {

        
        Universidad universidad = new Universidad("UNVIME", "García Lorca 901");
        UniversidadServices services = new UniversidadServices(universidad);

        services.mostrarMenuPrincipal();

       

    }


}
