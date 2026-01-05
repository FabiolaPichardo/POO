package Control;
import Datos.Datos_Pais;
import javax.swing.DefaultListModel;
/**
 *
 * @author glosa
 */
public class ControlPais {
    private DefaultListModel<String> modelo;  
    private Datos_Pais datos;

    public ControlPais(DefaultListModel<String> modelo) {        
        this.modelo = modelo;
        datos = new Datos_Pais();
    }

    public void registrarPais(String pais) {
        //datos.guardarPais(pais);
       // modelo.addElement(pais);
        
        if (!datos.existePais(pais)) {
            datos.guardarPais(pais);
            modelo.addElement(pais);
        }
    }
}
