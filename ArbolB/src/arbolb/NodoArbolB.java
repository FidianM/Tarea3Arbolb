package arbolb;

/**
 * Nodo de un Árbol B
 */
public class NodoArbolB {

    int[] claves;           // Claves almacenadas en el nodo
    int gradoMinimo;        // Grado mínimo t
    NodoArbolB[] hijos;     // Hijos del nodo
    int numClaves;          // Número actual de claves
    boolean esHoja;         // ¿Es nodo hoja?

    public NodoArbolB(int gradoMinimo, boolean esHoja) {
        this.gradoMinimo = gradoMinimo;
        this.esHoja = esHoja;
        this.claves = new int[2 * gradoMinimo - 1];
        this.hijos = new NodoArbolB[2 * gradoMinimo];
        this.numClaves = 0;
    }

   
    public NodoArbolB buscar(int clave) {
        int i = 0;
        while (i < numClaves && clave > claves[i])
            i++;

        if (i < numClaves && claves[i] == clave)
            return this;

        if (esHoja)
            return null;

        return hijos[i].buscar(clave);
    }

   
    public void insertarEnNodoNoLleno(int clave) {
        int i = numClaves - 1;

        if (esHoja) {
            while (i >= 0 && claves[i] > clave) {
                claves[i + 1] = claves[i];
                i--;
            }
            claves[i + 1] = clave;
            numClaves++;
        } else {
            while (i >= 0 && claves[i] > clave)
                i--;

            if (hijos[i + 1].numClaves == 2 * gradoMinimo - 1) {
                dividirHijo(i + 1, hijos[i + 1]);
                if (claves[i + 1] < clave)
                    i++;
            }
            hijos[i + 1].insertarEnNodoNoLleno(clave);
        }
    }

    /**
     * Divide el hijo en la posición indicada cuando está lleno.
     */
    public void dividirHijo(int posicion, NodoArbolB hijo) {
        NodoArbolB nuevoNodo = new NodoArbolB(hijo.gradoMinimo, hijo.esHoja);
        nuevoNodo.numClaves = gradoMinimo - 1;

        for (int j = 0; j < gradoMinimo - 1; j++)
            nuevoNodo.claves[j] = hijo.claves[j + gradoMinimo];

        if (!hijo.esHoja) {
            for (int j = 0; j < gradoMinimo; j++)
                nuevoNodo.hijos[j] = hijo.hijos[j + gradoMinimo];
        }

        hijo.numClaves = gradoMinimo - 1;

        for (int j = numClaves; j >= posicion + 1; j--)
            hijos[j + 1] = hijos[j];

        hijos[posicion + 1] = nuevoNodo;

        for (int j = numClaves - 1; j >= posicion; j--)
            claves[j + 1] = claves[j];

        claves[posicion] = hijo.claves[gradoMinimo - 1];
        numClaves++;
    }

    
    public void eliminar(int clave) {
        int indice = encontrarIndice(clave);

        if (indice < numClaves && claves[indice] == clave) {
            if (esHoja)
                eliminarDeHoja(indice);
            else
                eliminarDeNodoInterno(indice);
        } else {
            if (esHoja) return; // La clave no existe

            boolean esUltimoHijo = (indice == numClaves);
            if (hijos[indice].numClaves < gradoMinimo)
                rellenar(indice);

            if (esUltimoHijo && indice > numClaves)
                hijos[indice - 1].eliminar(clave);
            else
                hijos[indice].eliminar(clave);
        }
    }

    private int encontrarIndice(int clave) {
        int indice = 0;
        while (indice < numClaves && claves[indice] < clave)
            indice++;
        return indice;
    }

    private void eliminarDeHoja(int indice) {
        for (int i = indice + 1; i < numClaves; i++)
            claves[i - 1] = claves[i];
        numClaves--;
    }

    private void eliminarDeNodoInterno(int indice) {
        int clave = claves[indice];

        if (hijos[indice].numClaves >= gradoMinimo) {
            int predecesor = obtenerPredecesor(indice);
            claves[indice] = predecesor;
            hijos[indice].eliminar(predecesor);
        } else if (hijos[indice + 1].numClaves >= gradoMinimo) {
            int sucesor = obtenerSucesor(indice);
            claves[indice] = sucesor;
            hijos[indice + 1].eliminar(sucesor);
        } else {
            fusionar(indice);
            hijos[indice].eliminar(clave);
        }
    }

    private int obtenerPredecesor(int indice) {
        NodoArbolB actual = hijos[indice];
        while (!actual.esHoja)
            actual = actual.hijos[actual.numClaves];
        return actual.claves[actual.numClaves - 1];
    }

    private int obtenerSucesor(int indice) {
        NodoArbolB actual = hijos[indice + 1];
        while (!actual.esHoja)
            actual = actual.hijos[0];
        return actual.claves[0];
    }

    private void rellenar(int indice) {
        if (indice != 0 && hijos[indice - 1].numClaves >= gradoMinimo)
            pedirPrestadoDeAnterior(indice);
        else if (indice != numClaves && hijos[indice + 1].numClaves >= gradoMinimo)
            pedirPrestadoDeSiguiente(indice);
        else {
            if (indice != numClaves)
                fusionar(indice);
            else
                fusionar(indice - 1);
        }
    }

    private void pedirPrestadoDeAnterior(int indice) {
        NodoArbolB hijo = hijos[indice];
        NodoArbolB hermano = hijos[indice - 1];

        for (int i = hijo.numClaves - 1; i >= 0; i--)
            hijo.claves[i + 1] = hijo.claves[i];

        if (!hijo.esHoja) {
            for (int i = hijo.numClaves; i >= 0; i--)
                hijo.hijos[i + 1] = hijo.hijos[i];
        }

        hijo.claves[0] = claves[indice - 1];
        if (!hijo.esHoja)
            hijo.hijos[0] = hermano.hijos[hermano.numClaves];

        claves[indice - 1] = hermano.claves[hermano.numClaves - 1];
        hijo.numClaves++;
        hermano.numClaves--;
    }

    private void pedirPrestadoDeSiguiente(int indice) {
        NodoArbolB hijo = hijos[indice];
        NodoArbolB hermano = hijos[indice + 1];

        hijo.claves[hijo.numClaves] = claves[indice];
        if (!hijo.esHoja)
            hijo.hijos[hijo.numClaves + 1] = hermano.hijos[0];

        claves[indice] = hermano.claves[0];

        for (int i = 1; i < hermano.numClaves; i++)
            hermano.claves[i - 1] = hermano.claves[i];

        if (!hermano.esHoja) {
            for (int i = 1; i <= hermano.numClaves; i++)
                hermano.hijos[i - 1] = hermano.hijos[i];
        }

        hijo.numClaves++;
        hermano.numClaves--;
    }

    private void fusionar(int indice) {
        NodoArbolB hijo = hijos[indice];
        NodoArbolB hermano = hijos[indice + 1];

        hijo.claves[gradoMinimo - 1] = claves[indice];

        for (int i = 0; i < hermano.numClaves; i++)
            hijo.claves[i + gradoMinimo] = hermano.claves[i];

        if (!hijo.esHoja) {
            for (int i = 0; i <= hermano.numClaves; i++)
                hijo.hijos[i + gradoMinimo] = hermano.hijos[i];
        }

        for (int i = indice + 1; i < numClaves; i++)
            claves[i - 1] = claves[i];

        for (int i = indice + 2; i <= numClaves; i++)
            hijos[i - 1] = hijos[i];

        hijo.numClaves += hermano.numClaves + 1;
        numClaves--;
    }
}
