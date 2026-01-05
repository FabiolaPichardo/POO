package tema_1_2;

public class Vector {

    private String arr[];
    private int cve;

    public Vector() {
        this.arr = null;
    }

    public Vector(int c) {
        this.cve = c;
    }

    /**
     * @return el arreglo
     */
    private String[] getArr() {
        return this.arr;
    }

    /**
     * @param arr
     */
    private void setArr(String[] arr) {
        this.arr = arr;
    }

    /**
     * @return la clave
     */
    private int getCve() {
        return this.cve;
    }

    /**
     * @param clave
     */
    private void setCve(int cve) {
        this.cve = cve;
    }

    /**
     * El metodo insertar, se realiza en dos momentos de forma general: 1.
     * Cuando el arreglo esta vacio, 2. Cuando el arreglo ya contiene algun
     * registro
     *
     * @param c :es la clave
     */
    public void insertar(int c) {
        String cve = Integer.toString(c);
        if (this.getArr() == null) {
            //el arreglo esta vacio
            //crear un arreglo vacio de 4 posiciones
            this.setArr(new String[1]);
            //se llena el arreglo principal
            this.arr[0] = cve;
        } else {
            //ya tiene alguna informacion, se anexa
            String tmp[] = new String[this.getArr().length + 1];
            System.arraycopy(this.getArr(), 0, tmp,
                    0, this.getArr().length);
            //asignar los datos al arreglo
            tmp[this.getArr().length] = cve;
            //se guardan los datos
            this.setArr(tmp);
        }

    }

    /**
     * El metodo ordenamiento()
     */
    public void ordenamiento() {
        boolean ordenado = false;
        int cuentaI = 0;
        int i;
        while (!ordenado) {
            //recorer el arreglo
            for (i = 0; i < this.getArr().length - 1; i++) {
                if (Integer.parseInt(this.getArr()[i])
                        > Integer.parseInt(this.getArr()[i + 1])) {
                    String f = this.getArr()[i];
                    this.getArr()[i] = this.getArr()[i + 1];
                    this.getArr()[i + 1] = f;
                    cuentaI++;
                }
            }
            if (cuentaI == 0) {
                ordenado = true;
            }

            cuentaI = 0;
        }

    }

    /**
     * El metodo buscarClave
     *
     * @param cve : numero a buscar
     * @return -1 si el arreglo esta vacio, -2 no fue encontrado, k el valor de
     * la posicion encontrada
     */
    public int buscarClave(String cve) {
        int k;
        cve = cve.replaceAll(" ", "");
        if (this.getArr() == null) {
            return -1;//arreglo esta vacio
        } else {
            for (k = 0; k < this.getArr().length; k++) {
                if (cve.equals(this.getArr()[k])) {
                    return k;//fue encontrado
                }
            }
        }
        return -2; //no encontrado
    }

    /**
     * La funcion visualizaDatosPos realizar una busqueda de un dato, si fue
     * encontrado regresamos en una variable de texto los elementos.
     *
     * @param d: la posicion a encontrar
     * @return un texto
     */
    public String visualizaDatosPos(String d) {
        String s="";
        int i;
        if (this.getArr() == null) {
            return ""; //el arreglo esta vacio
        } else {
            for (i = 0; i < this.getArr().length; i++) {
                if (d.equals(this.getArr()[i])) {
                    s += "| Vect[" + i + "]: " + this.getArr()[i] + "|\n";
                    return s; //fue encontrado
                }
            }
        }
        if (s.isEmpty()) {
            s = "Clave no encontrada!!";
        }

        return s;
    }

    /**
     * Método eliminarPos, elimina una fila por su clave
     *
     * @param pos: la posicion a eliminar
     */
    public void eliminarPos(int pos) {
        if (this.getArr().length == 0) {
            this.setArr(null); //el arreglo vacio
        } else {
            String tmp[] = new String[this.getArr().length - 1];
            int j = 0, i;
            for (i = 0; i < this.getArr().length; i++) {
                if (i != pos) {
                    tmp[j] = this.getArr()[i];
                    j++;
                }
            }
            //actualizar el arreglo debido a que se elimino la
            //fila deseada
            this.setArr(tmp);
        }
    }

    /**
     * La función visualizaVector(), muestra todo el contenido del arreglo.
     *
     * @return el arreglo
     */
    public String visualizaVector() {
        String s = "";
        int f;
        if (this.getArr() != null) {
            for (f = 0; f < this.getArr().length; f++) {
                s += "| Vect[" + f + "] : " + this.getArr()[f] + "|\n";
            }
        } else {
            s = "No hay datos";
        }
        return s;
    }

}
