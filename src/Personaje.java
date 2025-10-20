public class Personaje {
    private String nombrePersonaje;

    // Set
    public void setNombrePersonaje(String n){
        this.nombrePersonaje = n;
    }

    // Metodo para obtener los datos sin get
    public void obtenerNombrePersonaje(){
        System.out.print("Nombre del personaje: "+nombrePersonaje);
    }

}
