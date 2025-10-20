import com.sun.source.util.SourcePositions;

import java.sql.SQLOutput;

public class Videojuegos {
    private String titulo = "God Of War";
    private String plataforma = "PS";
    private double puntuacion = 2000;

    // Setter
    public void setTitulo(String nuevoTitulo){
        this.titulo = nuevoTitulo;
    }

    public void setPlataforma(String p){
        this.plataforma = p;
    }

    public void setPuntuacion(double newP){
        this.puntuacion = newP;
    }


    // Getter
    public String getTitulo(){
        return titulo;
    }

    public String getPlataforma(){
        return plataforma;
    }

    public double getPuntuacion(){
        return puntuacion;
    }

    // Metodo para obtener datos
    public void obtenerDatos(){
        System.out.print("\nNombre del juego:" + titulo
                +"\nPlataforma del juego: "+plataforma + "\nPuntuacion: "+ puntuacion);
    }

}
