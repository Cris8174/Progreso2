package Herencia.Casa.Empleado;

public class Main {
    public static void main(String[] args) {
        Empleado e1 = new Programador("E01", "Ana", 1500, "Java");
        Empleado e2 = new Tester("E02", "Luis", 1200, "Automatizadas");
        Empleado e3 = new Disenador("E03", "Sofía", 1300, "Figma");
        Empleado e4 = new ArquitectoSoftware("E04", "Carlos", 2200, 3);

        EmpresaSoftware empresa = new EmpresaSoftware();
        empresa.agregarEmpleado(e1);
        empresa.agregarEmpleado(e2);
        empresa.agregarEmpleado(e3);
        empresa.agregarEmpleado(e4);

        System.out.println(empresa.mostrarEmpleados());
        System.out.println("Total bonos: " + empresa.calcularTotalBonos());
    }
}
