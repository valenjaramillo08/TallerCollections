package co.edu.uniquindio.poo.PairList;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        PairList<String, Integer> lista = new PairList<>();
        lista.agregar("llave", 123);
        lista.agregar("clave", 562);
        lista.agregar("mate", 555);

        System.out.println(lista);

        lista.eliminar("llave");

        System.out.println(lista);

        System.out.println(lista.obtenerValor("clave"));
       
    }
}
