//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Alumno alumno1=new Alumno("R123","Juan","Redes Digitales",5.9);
        Alumno alumno2=new Alumno("S123","Monserrat","Programacion",9.8);

        System.out.println("----------------------");
        
        alumno1.mostrarFicha();
        alumno1.estaAprobado();

        System.out.println("----------------------");

        alumno2.mostrarFicha();
        alumno2.estaAprobado();

    }
}