public class MainVolador {
    static void main() {
        Volador[] voladores={
                new Ave(),
                new Avion()
        };
        for (Volador v:voladores){
            System.out.println("-----"+v.getClass().getPackageName()+"-----");
            v.despegar();
            v.volar();
            v.aterrizar();
            System.out.println();
        }
        System.out.println(Volador.descripcion());
        System.out.println("Altura maxima: "+Volador.ALTURA_MAXIMA_METROS+" metros");
    }
}
