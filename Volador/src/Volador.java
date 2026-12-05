public interface Volador {
    int ALTURA_MAXIMA_METROS=12000;

    //Metodo abstracto
    void volar();

    //Metodo default
    default void aterrizar(){
        anunciar("Aterrizado");
    }
    default void despegar(){
        anunciar("Despegando");
    }

    //Metodo privado
    private void anunciar(String mensaje){
        System.out.println("[MENSAJE]"+mensaje);
    }

    //Metodo statico
    static String descripcion(){
        return "Un Volador es cualquier entidad capaz de desplazarse por el aire hasta una altura máxima. ";
    }
}
