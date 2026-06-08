public class Main {
    public static void main(String[] args) {

        Programador p = new Programador("Juan", 100000, 10);
        p.setHorasExtra(20);
        System.out.println("nombre inicil: " + p.getNombre());
        p.setNombre("Pedro");
        System.out.println("nombre 2: " + p.getNombre());


        //Diseñador d = new Diseñador("Ana", 90000, 15000);

        System.out.println("Sueldo Programador: " + p.calcularSueldo());
        //System.out.println("Sueldo Diseñador: " + d.calcularSueldo());
    }
}