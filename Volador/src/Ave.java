public class Ave implements Volador {
    @Override
    public void volar() {
    }

    @Override
    public void aterrizar() {
        Volador.super.aterrizar();
    }

    @Override
    public void despegar() {
        Volador.super.despegar();
    }
}
