public class LibroInfo {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Crimen y Castigo", "Fiodor Dostoyevsky", 1866);

        libro1.mostrarInfo();

        System.out.println("\n--- Modificando datos del libro ---");

        libro1.setTitulo("La metamorfosis");
        libro1.setAutor("Franz Kafka");
        libro1.setAnio(1915);

        libro1.mostrarInfo();
    }
}