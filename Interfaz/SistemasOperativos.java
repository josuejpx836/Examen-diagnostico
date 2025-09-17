package Interfaz;

public class SistemasOperativos {
    private String[] lista;
    private int cont, tam;

    public SistemasOperativos(int tam) {
        this.tam = tam;
        this.lista = new String[tam];
        this.cont = 0;
    }

    
    public void agregar(String p) throws Exception {
        if (cont >= tam) throw new Exception("⚠ La lista está llena");
        lista[cont++] = p;
    }

   
    public void eliminar() throws Exception {
        if (cont == 0) throw new Exception("⚠ La lista está vacía");

        for (int i = 0; i < cont - 1; i++) {
            lista[i] = lista[i + 1];
        }
        lista[cont - 1] = null; // limpiar último
        cont--;
    }

   
    public void editar(int pos, String p) throws Exception {
        if (pos < 0 || pos >= cont) throw new Exception("⚠ Posición inválida");
        lista[pos] = p;
    }

  
    public String mostrar() {
        if (cont == 0) return "⚠ Lista vacía";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cont; i++) {
            sb.append(i).append(": ").append(lista[i]).append("\n");
        }
        return sb.toString();
    }
}