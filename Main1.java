import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner cs = new Scanner(System.in);

        System.out.println("Nombre del empleado: ");
        String nombre = cs.nextLine();
        System.out.println("Horas tabajadas del empleado: ");
        double horas = cs.nextDouble();
        System.out.println("Pago por hora: ");
        double pago = cs.nextDouble();

        double salarioBruto = (horas * pago);
        double isr = salarioBruto * .10;
        double salarioFinal = salarioBruto  - isr;

        if (salarioFinal > 1200){
            System.out.println("Empleado con ingresos altos");
        }

        System.out.println("Nombre del empleado: " + nombre);
        System.out.println("Horas trabajadas: " + horas);
        System.out.println("sueldo antes de impuestos: " + salarioBruto);
        System.out.println("Pogo por hora: " + pago);
        System.out.println("impuestos: " + isr);
        System.out.println("El salario final es : " + salarioFinal);
    }
}