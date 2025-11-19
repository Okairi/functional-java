import logica.Mensajero;

public class Main {
    public static void main(String[] args) {


//tambien del lado derecho se puede teneer mas de una sentencia
         Mensajero lambdaMensaje = ( String nombre,int edad) -> {
            System.out.println(nombre);

             System.out.println(edad);
        };


         lambdaMensaje.emitirMensaje("Rias Gremory",500);
    }
}