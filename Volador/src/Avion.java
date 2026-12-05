public class Avion implements Volador{
    @Override
    public void volar() {
    }

    @Override
    public void aterrizar() {
        Volador.super.aterrizar();
    }
}
