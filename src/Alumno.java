public class Alumno {
    private  String matricula;
    private String nombre;
    private String carrera;
    private double promedio;

    //Costructor
    public Alumno(String matricula, String nombre, String carrera, double promedio){
        this.matricula=matricula;
        this.nombre=nombre;
        this.carrera=carrera;
        this.promedio=promedio;

    }

    public void mostrarFicha(){
        System.out.println("Matricula: "+matricula);
        System.out.println("Nombre: "+nombre);
        System.out.println("Carrera: "+carrera);
        System.out.println("Promeio: "+promedio);
    }
    public void estaAprobado(){
        if (promedio >= 6){
            System.out.println("El alumno esta aprobado");
        }else{
            System.out.println("El alumno esta reprobado");
        }

    }





}
