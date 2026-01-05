package Base_datos;
import java.io.*;

/**
 * @author glosa
 */
public class File_Alumno {

    private RandomAccessFile raf; //archivo
    private int tamReg = 140;  //tamaño del registro en bytes
    private int nReg;

    public int getAltaMedico(String idalu, String ap, String am,
            String nom, String fechanac, String idjefe) throws IOException {

        File alu = new File("lstAlumno.dat");
        if (alu.exists() && !alu.isFile()) {
            return 2;//ERROR: NO EXISTE EL ARCHIVO
        }

        //abrir el archivo con un tipo de acceso (r o rw)
        this.raf = new RandomAccessFile(alu, "rw");
        //cuantos elementos tengo en mi archivo
        this.nReg = (int) Math.ceil((double) this.raf.length() / (double) this.tamReg);
        this.raf.seek(this.nReg * this.tamReg);
        //Guardamos los datos
        this.raf.writeUTF(idalu);
        this.raf.writeUTF(nom);
        this.raf.writeUTF(ap);
        this.raf.writeUTF(am);
        this.raf.writeUTF(fechanac);
        this.raf.writeUTF(idjefe);
        //cerrarlo
        this.raf.close();
        return 1; //NO HUBO ERRORES
    }

    public String[][] getInfo() throws IOException {
        String[][] dat;
        File med = new File("lstAlumno.dat");
        if (med.exists() && !med.isFile()) {
            return null;
        }

        //abrir el archivo con un tipo de acceso (r o rw)
        this.raf = new RandomAccessFile(med, "r");
        //cuantos elementos tengo en mi archivo
        this.nReg = (int) Math.ceil((double) this.raf.length() / (double) this.tamReg);
        dat = new String[this.nReg][8];
        try {
            for (int x = 0; x < this.nReg; x++) {
                this.raf.seek(x * this.tamReg);
                dat[x][0] = this.raf.readUTF();
                dat[x][1] = this.raf.readUTF();
                dat[x][2] = this.raf.readUTF();
                dat[x][3] = this.raf.readUTF();
                dat[x][4] = this.raf.readUTF();
                dat[x][5] = this.raf.readUTF();

            }
        } catch (EOFException e) {
            return null; 
        } finally {
            if (this.raf != null) {
                this.raf.close();//cerrar archivo
            }
        }
        return dat;
    }

}
