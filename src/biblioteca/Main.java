package biblioteca;

public class Main {
    public static void main(String[] args) {

        SistemaBiblioteca sistema = new SistemaBiblioteca();

        // ── PRUEBA 1: HashMap — catálogo ──────────────────────
        sistema.registrarMaterial(new Libro("LIB-001", "Clean Code", 2008, "Robert Martin", "978-01"));
        sistema.registrarMaterial(new Libro("LIB-002", "El Quijote", 1605, "Cervantes", "978-02"));
        sistema.registrarMaterial(new Revista("REV-001", "National Geographic", 2024, 42, "Ciencias"));
        sistema.registrarMaterial(new Revista("REV-002", "Forbes", 2023, 10, "Negocios"));

        sistema.mostrarCatalogo();

        // Buscar uno que existe
        Material encontrado = sistema.buscarMaterial("LIB-001");
        if (encontrado != null) {
            System.out.println("\nEncontrado: ");
            encontrado.mostrarInfo();
        }

        // Buscar uno que NO existe
        Material noExiste = sistema.buscarMaterial("XYZ-999");
        if (noExiste == null) {
            System.out.println("Material no encontrado.");
        }

        // ── PRUEBA 2: ArrayList — lista de espera ─────────────
        System.out.println("\n=== LISTA DE ESPERA ===");
        sistema.agregarEspera("LIB-001", "Ana");
        sistema.agregarEspera("LIB-001", "Carlos");
        sistema.agregarEspera("LIB-001", "María");

        System.out.println("Siguiente: " + sistema.siguienteEnEspera("LIB-001")); // Ana
        System.out.println("Siguiente: " + sistema.siguienteEnEspera("LIB-001")); // Carlos

        // ── PRUEBA 3: HashSet — membresías ────────────────────
        System.out.println("\n=== MEMBRESÍAS ===");
        sistema.registrarMiembro("Ana");
        sistema.registrarMiembro("Carlos");
        sistema.registrarMiembro("María");
        sistema.registrarMiembro("Ana"); // duplicado → debe retornar false

        System.out.println("¿Ana tiene membresía? " + sistema.tienemembresia("Ana"));
        System.out.println("¿Pedro tiene membresía? " + sistema.tienemembresia("Pedro"));
    }
}