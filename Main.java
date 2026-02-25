public class Main{
    public static void main(String[] args){
        Empleado e = new Empleado("Carlos", 3000);
        System.out.println("--- Empleado ---");
        e.calcularSalario();

        System.out.println("--------------------------------------------");

        EmpleadoConBono eb = new EmpleadoConBono("Maria", 3000, 500);
        System.out.println("--- Empleado Con Bono ---");
        eb.calcularSalario();
    }
}