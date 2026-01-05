package Base_datos;
import java.sql.*;

public class BD_Alumno {

    Connection conn = null;

    private Connection setConn() {
        String cad;
        try {
            cad = "jdbc:ucanaccess://test.accdb";
            this.conn = DriverManager.getConnection(cad);
            return this.conn;
        } catch (SQLException e) {
            return null;
        }
    }

    private void closeConn() {
        try {
            this.conn.close();
            this.conn = null;
        } catch (SQLException e) {

        }
    }

    public int setAltaMedico(String idalu, String ap, String am,
            String nom, String fechanac, String idjefe) {
        //PASO 1: CONECTARNOS A LA BASE
        this.conn = this.setConn(); // conn de la base o null
        //boolean existe;
        if (this.conn != null) {
            //correcta
            //existe = this.existDat(ced);
            if (this.existDat(idalu) == false) {
                //se inserta
                if (this.setInserta(idalu, ap, am, nom, fechanac, idjefe) == true) {
                    return 1; // se guardo correctamente,al médico
                }
            } else {
                return 3; //error: ya existe la info en la base
            }
            this.closeConn();//cerrar conexion
        } else {
            return 2; //error: no pudo conectarse a la base
        }
        return 0;
    }

    private boolean existDat(String idalu) {       
        String sql;
        sql = "SELECT COUNT(*) FROM medico WHERE  id alumno = ?;";
        try {
            PreparedStatement ps;
            ResultSet rs;
            ps = this.conn.prepareStatement(sql);
            ps.setString(1, idalu);
            rs = ps.executeQuery();
            if (rs.next()) {
                if (rs.getInt(1) != 0) {
                    rs.close();
                    return true; //si existe
                }
            }

        } catch (SQLException er) {
            return false; //no existe
        }

        return false;//no existe
    }

    private boolean setInserta(String idalu, String ap, String am,
            String nom, String fechanac, String idjefe) {
        PreparedStatement ps;
        String sql = "INSERT INTO medico VALUES(?, ?, ?, ?, ?, ?);";
        try {
            ps = this.conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, ps.getMaxRows());
            ps.setString(2, idalu);
            ps.setString(3, ap);
            ps.setString(4, am);
            ps.setString(5, nom);
            ps.setString(7, fechanac);
            ps.setString(8, idjefe);

            // Integer.parseInt(String) --> convierte de String a entero (int)  

            if (ps.executeUpdate() > 0) {
                return true; //si se inserto
            }
        } catch (SQLException e) {
            return false;
        }
        return false;
    }

    public String[][] getInfo() {
        /*{ "ID Alumno", "Nombre", "Ap. Paterno", "Ap. Materno", "Fecha Nac.", 
       ID Jefe de gurpo"};*/
        String sql;
        ResultSet rs;
        Statement s;
        String[][] dat = null;
        int f = 0, k = 0;
        try {
            sql = "SELECT id alumno, nombre, appat, apmat, fechanac, id jefe ";
            sql += "FROM medico ORDER BY nombre ASC;";

            this.conn = this.setConn();
            if (this.conn != null) {
                s = this.conn.createStatement();
                rs = s.executeQuery(sql);
                while (rs.next()) {
                    f++;
                }
                rs.close();
                if (f > 0) {
                    //creo la matriz
                    dat = new String[f][6];
                    rs = s.executeQuery(sql);
                    while (rs.next()) {
                        //llenar la matriz con los datos
                        dat[k][0] = rs.getString("id alumno");
                        dat[k][1] = rs.getString("nombre");
                        dat[k][2] = rs.getString("appat");
                        dat[k][3] = rs.getString("apmat");
                        dat[k][4] = rs.getString("fechanac");
                        dat[k][5] = rs.getString("id jefe");
                        k++;
                    }
                    rs.close();
                    this.closeConn();
                }

            }

        } catch (SQLException e) {
            return null;

        }
        return dat;
    }

}
