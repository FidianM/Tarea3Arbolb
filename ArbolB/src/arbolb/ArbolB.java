package arbolb;

/**
 * Árbol B — Clase principal con inserción, eliminación y búsqueda.
 */
public class ArbolB {

    private NodoArbolB raiz;
    private int gradoMinimo; // Grado mínimo t

    public ArbolB(int gradoMinimo) {
        this.gradoMinimo = gradoMinimo;
        this.raiz = null;
    }

    public int getGradoMinimo() { return gradoMinimo; }
    public NodoArbolB getRaiz()  { return raiz; }

   
    public boolean buscar(int clave) {
        if (raiz == null) return false;
        return raiz.buscar(clave) != null;
    }

    public void insertar(int clave) {
        if (raiz == null) {
            raiz = new NodoArbolB(gradoMinimo, true);
            raiz.claves[0] = clave;
            raiz.numClaves = 1;
        } else {
            if (raiz.numClaves == 2 * gradoMinimo - 1) {
                // Raíz llena → crear nueva raíz y dividir
                NodoArbolB nuevaRaiz = new NodoArbolB(gradoMinimo, false);
                nuevaRaiz.hijos[0] = raiz;
                nuevaRaiz.dividirHijo(0, raiz);

                int i = 0;
                if (nuevaRaiz.claves[0] < clave) i++;
                nuevaRaiz.hijos[i].insertarEnNodoNoLleno(clave);

                raiz = nuevaRaiz;
            } else {
                raiz.insertarEnNodoNoLleno(clave);
            }
        }
    }

   
    public boolean eliminar(int clave) {
        if (raiz == null) return false;
        if (!buscar(clave)) return false;

        raiz.eliminar(clave);

        // Si la raíz quedó vacía, el primer hijo pasa a ser la nueva raíz
        if (raiz.numClaves == 0) {
            if (raiz.esHoja)
                raiz = null;
            else
                raiz = raiz.hijos[0];
        }
        return true;
    }

   
    public String recorrer() {
        StringBuilder sb = new StringBuilder();
        if (raiz != null)
            recorrerNodo(raiz, sb, 0);
        else
            sb.append("(árbol vacío)");
        return sb.toString();
    }

    private void recorrerNodo(NodoArbolB nodo, StringBuilder sb, int nivel) {
        sb.append("  ".repeat(nivel)).append("[ ");
        for (int i = 0; i < nodo.numClaves; i++) {
            sb.append(nodo.claves[i]);
            if (i < nodo.numClaves - 1) sb.append(" | ");
        }
        sb.append(" ]\n");

        if (!nodo.esHoja) {
            for (int i = 0; i <= nodo.numClaves; i++)
                recorrerNodo(nodo.hijos[i], sb, nivel + 1);
        }
    }
}
