package app_juegos;
import juegos.Juego;
public class MainJuego {
    public static void main(String[] args) {
        Juego j1 = new Juego();
        j1.setNombre("God Of War");
        System.out.print(j1.getNombre());
    }
}
