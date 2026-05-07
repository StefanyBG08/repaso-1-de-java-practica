import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        //Creando una instancia de scanner
        Scanner cs = new Scanner(System.in);

        System.out.println("Ingresa tu nombre:");
        //Declaramos una nueva variable y con la fuincion de nextLine capturamos los datos de string en Scanner
        String nombre = cs.nextLine();
        //Usamos sout para imprimir mensajes en consola
        System.out.println("Ingresa la carrera:");
        //Declaramos una nueva variable para guardar los datos que ingrese el usuario
        //Usamos la funcion de nextLine para leer cadenas que ingrese el usuario
        String carrera = cs.nextLine();


        System.out.println("Ingresa calificacion 1:");
        int calificacion1 = cs.nextInt(); //Leemos enteros con nextInt

        System.out.println("Ingresa calificacion 2:");
        int calificacion2 = cs.nextInt();

        System.out.println("Ingresa calificacion 3:");
        int calificacion3 = cs.nextInt();

        int promedio = (calificacion1 + calificacion2 + calificacion3) / 3;

        //Imprimir nombre y carrera
        System.out.println("Nombre del estudiante:" + nombre);
        System.out.println("Carrera del estudiante: " + carrera);

        //imprimir si aprobo o no aprobo su promedio
        if (promedio == 10){
            System.out.println("Si maprobo y con Exelencia");
        } else if (promedio >= 7) {
            System.out.println("Si aprobo");

        }else {
            System.out.println("No aprobaste");
        }
    }
}