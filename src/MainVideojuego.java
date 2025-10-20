public class MainVideojuego {
    public static void main(String[] args){
        Videojuegos j1 = new Videojuegos();

        // Obtener datos de otra clase con atributos privados con get
        System.out.println(j1.getTitulo());
        System.out.println(j1.getPlataforma());
        System.out.print(j1.getPuntuacion());

        // Obtener datos con un metodo Propio
        j1.obtenerDatos();
    }

}
