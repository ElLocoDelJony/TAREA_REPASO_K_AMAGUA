import java.util.Scanner;

public class JuegoOnline {
    Scanner sc = new Scanner(System.in);
    private int nivel =1;

    public void setNivel(int n){
        if(n > 1){
            nivel = n;
            System.out.print("El nuevo nivel del personaje es de: " +nivel);
        }else {
            System.out.print("Numero de nivel no permitido");
        }

    }

    public void CambiarNivel(){
        System.out.print("\nDigite el nuevo nivel: ");
        nivel = sc.nextInt();
        if(nivel > 1){
            System.out.print("El nuevo nivel del personaje es de: " +nivel);
        }else {
            System.out.print("Numero de nivel no permitido");
        }
    }

}
