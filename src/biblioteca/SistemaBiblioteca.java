package biblioteca;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class SistemaBiblioteca {

    // ── COLECCIÓN 1: HashMap ──────────────────────
    // clave = codigo del material, valor = el objeto Material
    private Map<String, Material> catalogo = new HashMap<>();

    // Registrar un material en el catálogo
    public void registrarMaterial(Material m) {
        catalogo.put(m.getCodigo(), m);
        System.out.println("Material registrado: " + m.getTitulo());
    }

    // Buscar material por código
    public Material buscarMaterial(String codigo) {
        return catalogo.get(codigo); // retorna null si no existe
    }

    // Mostrar todo el catálogo
    public void mostrarCatalogo() {
        System.out.println("\n=== CATÁLOGO ===");
        for (Material m : catalogo.values()) {
            m.mostrarInfo(); // ← polimorfismo: cada material sabe cómo mostrarse
        }
    }

    // ── COLECCIÓN 2: ArrayList ────────────────────
    private Map<String, List<String>> listaEspera = new HashMap<>();

    // Agregar usuario a la lista de espera de un material
    public void agregarEspera(String codigoMaterial, String usuario) {
        listaEspera.putIfAbsent(codigoMaterial, new ArrayList<>());
        listaEspera.get(codigoMaterial).add(usuario);
        System.out.println(usuario + " agregado a lista de espera de " + codigoMaterial);
    }

    // Retorna y elimina al primero en la fila
    public String siguienteEnEspera(String codigoMaterial) {
        List<String> lista = listaEspera.get(codigoMaterial);
        if (lista == null || lista.isEmpty()) {
            System.out.println("No hay nadie en espera para " + codigoMaterial);
            return null;
        }
        return lista.remove(0); // el primero en llegar es el primero en salir
    }

    // ── COLECCIÓN 3: HashSet ──────────────────────
// almacena usuarios con membresía activa (sin duplicados)
    private Set<String> miembros = new HashSet<>();

    // Registrar un miembro — retorna true si era nuevo, false si ya existía
    public boolean registrarMiembro(String usuario) {
        boolean esNuevo = miembros.add(usuario);
        if (esNuevo) {
            System.out.println("Membresía activada para: " + usuario);
        } else {
            System.out.println(usuario + " ya tiene membresía activa.");
        }
        return esNuevo;
    }

    // Verificar si un usuario tiene membresía
    public boolean tienemembresia(String usuario) {
        return miembros.contains(usuario);
    }
}