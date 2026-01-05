package TenenciaRefrendo;
import java.util.Scanner;
public class Propietario {

    //atributos
    public String nombre;
    private String calle;
    private int numero;
    private String asentamiento;
    private int cp;
    private long telefono;
    private Vehiculo vehiculo;

    //constructor de la clase
    public Propietario() {}

    //un Scanner global
    Scanner leer = new Scanner (System.in);

    /*Metodo con arreglos: un arreglo contiene los codigos postales de toluca.
    los demás son un arreglo por cada CP, que contienen sus acentamientos*/

    public void registrarVehiculo() {

        /*Arreglo que contiene los cps de Toluca*/
        int[] cpsTol = {50000, 50010, 50016, 50017, 50020, 50026, 50040, 50050, 50060, 50070, 50071, 50075, 50080, 50090,
                50100, 50110, 50115, 50120, 50122, 50130, 50140, 50150, 50160, 50168, 50170, 50180, 50190, 50200, 50205,
                50206, 50209, 50210, 50214, 50220, 50223, 50225, 50226, 50227, 50228, 50230, 50233, 50235, 50236, 50240,
                50245, 50246, 50250, 50253, 50254, 50255, 50256, 50257, 50258, 50260, 50263, 50264, 50265, 50266, 50270,
                50274, 50280, 50283, 50284, 50285, 50286, 50290, 50293, 50294, 50295};                          //69 cps

        /*Arreglo que contiene los cps de Metepec*/
        int[] cpsMet = {52140, 52143, 52144, 52145, 52146, 52147, 52148, 52149, 52150, 52154, 52155, 52156, 52157, 52158,
                52159, 52160, 52161, 52164, 52165, 52166, 52167, 52168, 52169, 52170, 52172, 52175, 52176, 52177, 52178,
                52179};                                                                                         //30 cps


        /*CPs Toluca*/
        String[] cp50000 = {" Toluca de Lerdo Centro"};                                                              //1

        String[] cp50010 = {"Celanese", "Club Jardín", "Guadalupe", "La Cruz Comalco", "Magdalena",
                "Los Girasoles", "Los Girasoles II", "Los Girasoles III", "Los Girasoles IV",
                "San Lorenzo Tepaltitlán Centro", "Tlacopa", "Universidad", "Las Flores", "San Angelín",
                "Galaxias de San Lorenzo", "El Tejocote", "El Balcón", "Los Girasoles I", "San Juan de la Cruz",
                "Hacienda San Agustín", "La Loma", "Del Panteón", "Villas Tepaltitlán", "Gran Morada"};              //2

        String[] cp50016 = {"Jardines de la Crespa", "Parque industrial San Antonio", "De la Crespa"};                //3

        String[] cp50017 = {"Brisas", "Rincón de San Lorenzo"};                                                       //4

        String[] cp50020 = {"Bosques de la Mora", "Los Ángeles", "Los Frailes", "Rancho la Mora",
                "Rinconada de la Mora", "Santiago Miltepec", "3 Caminos", "Valle de Santiago Residencial"};          //5

        String[] cp50026 = {"Carlos Hank Gonzalez"};                                                                 //6

        String[] cp50040 = {"La Retama", "La Teresona", "Unión", "San Luis Obispo", "San Miguel Apinahuizco",
                "Sector Popular", "Sor Juana Inés de la Cruz", "Electricistas LocalesCarlos Hank Gonzalez"};          //7

        String[] cp50050 = {"El Cóporo", "Santa Bárbara", "Zopilocalco Sur", "Zopilocalco Norte"};                      //8

        String[] cp50060 = {"Doctores", "Lomas Altas", "Niños Héroes (Pensiones)", "San Juan Buenavista", "Huitzila"};   //9

        String[] cp50070 = {"Independencia", "Meteoro", "Villas Fontana I", "Villas Fontana II",
                "Fidel Velázquez", "Reforma y Ferrocarriles Nacionales"};                                               //10

        String[] cp50071 = {"Toluca"};                                                                              //11

        String[] cp50075 = {"Las Torres", "Científicos"};                                                           //12

        String[] cp50080 = {"La Merced (Alameda)", "San Bernardino"};                                                //13

        String[] cp50090 = {"5 de Mayo Santa Clara"};                                                               //14

        String[] cp50100 = {"Bosques de San Mateo", "14 de Diciembre", "El Trigo", "La Joya", "La Ribera I", "La Ribera II",
                "La Ribera III", "Miguel Hidalgo (Corralitos)", "Niños Héroes", "Nueva Oxtotitlán", "Parque de San Mateo",
                "Parques Nacionales", "Protinbos", "Rincón del Parque", "San Mateo Oxtotitlán", "Ex-Hacienda San Jorge",
                "Tlayaca", "Tlanepantla", "Atotonilco", "Lomas de San Mateo"};                                      //15

        String[] cp50110 = {"Cultural", "Del Deporte", "Guadalupe San Buenaventura", "Plazas de San Buenaventura",
                "San Buenaventura", "Vicente Guerrero", "Villas de San Buenaventura", "Real del Bosque"};           //16

        String[] cp50115 = {"Loma Bonita"};                                                                         //17

        String[] cp50120 = {"Ciprés", "Federal (Adolfo López Mateos)", "Granjas", "Morelos 1a Sección",
                "Morelos 2a Secc", "Residencial Colón", "Tollocan INFONAVIT"};                                      //18

        String[] cp50122 = {"Zona Militar"};                                                                        //19

        String[] cp50130 = {"Altamirano", "Américas", "Cuauhtémoc", "Francisco Murguía El Ranchito", "Universidad"};    //20

        String[] cp50140 = {"Nueva Santa María de las Rosas", "Nueva Santa María", "Santa María de las Rosas",
                "Valle Don Camilo", "Valle Verde", "Villas Florencia", "Terminal"};                                 //21

        String[] cp50150 = {"San Sebastián", "Izcalli IPIEM", "Izcalli Toluca", "Juan Beltrán", "Progreso",
                "Salvador Sánchez Colín", "Vértice", "Comisión Federal de Electricidad"};                           //22

        String[] cp50160 = {"Santa Ana Tlapaltitlán", "Villas de Santa Ana I", "Villas de Santa Ana II",
                "Villas de Santa Ana III", "Villas de Santa Ana IV", "Villas de Santa Ana V", "Villas de Santa Ana VI",
                "Villas de Santa Ana VII", "Villas de Santa Ana"};                                                  //23

        String[] cp50168 = {"La Machincuepa", "Santa María Zozoquilpan"};                                           //24

        String[] cp50170 = {"Héroes del 5 de Mayo", "Isidro Fabela 1a Sección", "Las Haciendas", "Ocho Cedros",
                "El Seminario 1a Sección", "El Seminario 2a Sección", "El Seminario 3a Sección", "El Seminario 4a Sección",
                "El Seminario 5a Sección", "Villa Hogar", "Isidro Fabela 2a Sección", "Ocho Cedros 2a Sección"};       //25

        String[] cp50180 = {"Azteca", "Bosques de Colón", "Del Parque", "Hermanos de la Vega", "Lázaro Cárdenas",
                "Ampliación Lázaro Cárdenas", "Moderna de la Cruz"};                                                //26

        String[] cp50190 = {"La Magdalena", "Benito Juárez", "Emiliano Zapata", "Eva Sámano de López Mateos",
                "Unidad Victoria"};                                                                                 //27

        String[] cp50200 = {"San Cristóbal Huichochitlán", "San Andrés Cuexcontitlán", "La Trinidad",
                "Barrio San Gabriel", "Armando Neyra Chavez", "Natividad", "La Concepción", "Santa Rosa",
                "San José Guadalupe", "San Salvador", "Paseos del Pilar"};                                          //28

        String[] cp50205 = {"Jicaltepec Cuexcontitlán", "San Diego de los Padres Cuexcontitlán",
                "San Diego de los Padres Otzacatipan"};                                                             //29

        String[] cp50206 = {"San Diego Linares", "La Loma Cuexcontitlán"};                                          //30

        String[] cp50209 = {"Toluca (Lic. Adolfo López Mateos)"};                                                   //31

        String[] cp50210 = {"Fuentes de San José", "Paseo Arboleda", "Áurea", "Los Sauces I", "Los Sauces II",
                "Los Sauces III", "Ex Hacienda San José", "Santa Cruz Otzacatipan", "Los Sauces IV",
                "Los Sauces V", "Valle de la Hacienda", "Hacienda del Valle II", "Bosques de Cantabria",
                "La Magdalena Otzacatipan", "Villa Mane", "Hacienda del Valle I", "Valle de San José"};             //32

        String[] cp50214 = {"Villas Santín", "Balcones Santín", "Paseos Santín"};                                   //33

        String[] cp50220 = {"San Mateo Otzacatipan", "Villa Tulipanes", "Villas de San Mateo", "De Canaleja"};         //34

        String[] cp50223 = {"Parque industrial Exportec II", "Parque industrial Exportec I"};                        //35

        String[] cp50225 = {"San Miguel Totoltepec", "Geovillas Centenario", "Nueva San Francisco",
                "Bordo de las Canastas"};                                                                           //36

        String[] cp50226 = {"Francisco I. Madero", "San Pedro Totoltepec", "Hacienda La Galia",
                "Sor Juana Inés de la Cruz", "San Antonio Abad", "La Alameda"};                                     //37

        String[] cp50227 = {"La Floresta", "Misiones de Santa Esperanza", "Geovillas de San Mateo",
                "Rinconadas del Pilar", "Paseos de Toluca", "Villas de Santa Mónica"};                              //38

        String[] cp50228 = {"La Perla", "Crespa Town", "Geovillas de la Independencia", "Arboleda IV", "Arboleda",
                "Geovillas los Cedros", "Las Fuentes", "Villa de San Andrés", "Los Sabinos",
                "Geovillas de la Independencia II", "La Crespa", "Arboleda V", "Fuentes de la Independencia",
                "Las Fuentes del Ordal"};                                                                           //39

        String[] cp50230 = {"Las Misiones", "Villa Toscana", "Francisco Villa", "San José Guadalupe Otzacatipan",
                "San Nicolás Tolentino", "San Blas Totoltepec", "San Blas Otzacatipan"};                            //40

        String[] cp50233 = {"Parque industrial Toluca 2000", "Parque industrial Vesta"};                            //41

        String[] cp50235 = {"San Francisco Totoltepec", "El Cerrillo Vista Hermosa", "Guadalupe Totoltepec",
                "San Francisco"};                                                                                   //42

        String[] cp50236 = {"La Constitución Totoltepec", "Arroyo Vista Hermosa"};                                  //43

        String[] cp50240 = {"El Carmen Totoltepec", "El Olimpo", "Prados de Tollocan", "Los Ahuehuetes"};           //44

        String[] cp50245 = {"Santa María Totoltepec", "Villas Santa María (Galaxia)", "Jesús García Lovera El Pilar",
                "La Arboleda II", "Campo Real", "Los Héroes I", "La Arboleda III", "María Bonita", "Campo Real I",
                "Campo Real II", "Campo Real III", "Las Bugambilias", "Residencial la Joya"};                       //45

        String[] cp50246 = {"El Coecillo", "Los Héroes III", "Los Héroes II"};                                      //46

        String[] cp50250 = {"Las Palomas", "San Felipe Tlalmimilolpan", "Santa Juanita", "La Curva", "La Cañada",
                "Las Margaritas", "Rancho de Maya", "La Loma Residencial"};                                         //47

        String[] cp50253 = {"Jardines de San Pedro", "Dos Ríos", "Los Álamos", "El Calvario"};                      //48

        String[] cp50254 = {"Del Panteón", "Loma Bonita", "Tlala", "La Venta", "El Mogote", "El Frontón", "El Mirador",
                "Balcones de San Felipe"};                                                                          //49

        String[] cp50255 = {"El Refugio", "Santiago Tlacotepec", "San Juan Tilapa Centro", "El Durazno",
                "Vista Hermosa", "Cristo Rey", "Linda Vista", "Paraje Tlalmimilolpan", "Loma Bonita", "Los Pajaritos",
                "Santiago Tlacotepec Centro", "El Mirador", "Santa María", "Guadalupe"};                            //50

        String[] cp50256 = {"Las Palmas", "Agua Bendita", "Las Barranquitas", "El Canal", "El Calvario"};           //51

        String[] cp50257 = {"La Joya", "La Joya", "El Cruzado", "Benito Juárez", "Tollocan",
                "La Joya de Ignacio Esquivel", "Apilulco", "Loma Bonita"};                                          //52

        String[] cp50258 = {"Acuxtitla", "El Chamizal", "Tilapa", "El Mostrante", "La Cruz", "Puxinco",
                "El Rosario", "Guadalupe", "Rancho Buenavista", "Paraje el Ocote"};                                 //53

        String[] cp50260 = {"Atenea", "Miramonte", "La Rivera", "Victoria Residencial", "Paseos del Valle",
                "El Pacífico", "Capultitlán Centro", "Villas Fontana", "Villas Santa Esther"};                      //54

        String[] cp50263 = {"Los Pinos", "San Juan Apóstol", "De Cristo Rey", "De la Cruz", "La Virgen de Guadalupe",
                "San Isidro Labrador", "Del Espíritu Santo", "La Santísima Trinidad"};                              //55

        String[] cp50264 = {"La Soledad", "San José", "San Felipe de Jesús", "San Judas Tadeo", "Las Palmas",
                "San Pablo"};                                                                                       //56

        String[] cp50265 = {"San Miguel Zacango", "Villas Santa Isabel", "Del Panteón", "Guadalupe", "Sixto Noguez",
                "La Loma", "Cacalomacán Centro", "La Palma", "La Capilla", "Sagrado Corazón de Jesús",
                "Tierra Coloradas", "San Pedro", "El Chorrito", "Del Campo", "Las Palomas",
                "Sor Juana Inés de la Cruz"};                                                                       //57

        String[] cp50266 = {"San Antonio Buenavista"};                                                              //58

        String[] cp50270 = {"Tecaxic", "Tepetongo", "San Pablo", "Buenavista", "Tlalnepantla", "El Pedregal"};      //59

        String[] cp50274 = {"Pueblo Nuevo (Serratón)"};                                                             //60

        String[] cp50280 = {"San Marcos Yachihuacaltepec", "Santiago Tlaxomulco Centro", "Calixtlahuaca",
                "Junta Local de Caminos", "La Peña"};                                                               //61

        String[] cp50283 = {"El Pozo Blanco", "La Pena", "Los Cipreses"};                                             //62

        String[] cp50284 = {"Los Pocitos", "El Calvario", "Tenojo"};                                                  //63

        String[] cp50285 = {"Las Bugambilias", "La Palma Toltepec", "Palmillas", "Ojo de Agua", "Zimbrones",
                "2 de Marzo", "San Marcos Yachihuacaltepec", "Lázaro Cárdenas", "San Isidro", "Paseos San Martín",
                "Almoloya de Juárez"};                                                                              //64

        String[] cp50286 = {"El Calvario"};                                                                        //65

        String[] cp50290 = {"Ejido Santa Cruz Atzcapotzaltongo", "La Vega", "San Pablo Autopan",
                "Jicaltepec Autopan", "Bordo Nuevo", "El Cerro del Perico", "De Jesús 1da. Sección",
                "De Jesús 2da. Sección", "Del Pozo", "El Cerrito", "Tejocote", "Alcaltunco", "Tanamato",
                "Chupas", "Chichipicas", "Santa Cruz Atzcapotzaltongo", "La Granja"};                      //66

        String[] cp50293 = {"Parque Industrial Toluca"};                                                           //67

        String[] cp50294 = {"De Jesús 3a. Sección", "De Santa Cruz", "De Pueblo Nuevo", "De Santa María",
                "Tlachaloya", "Villas los Ángeles"};                                                                 //68

        String[] cp50295 = {"Parque Industrial San Cayetano", "San Cayetano Morelos", "Tlachaloya",
                "San Carlos", "San Carlos Autopan", "San José la Costa", "Sebastián Lerdo de Tejada",
                "Tlachaloya 2a Sección Centro", "Aviación Autopan", "Balbuena", "San Diego",
                "Real de San Pablo", "Galaxia Toluca", "Cerrillo Piedras Blancas", "Las Jaras San Nicolás",
                "La Trinidad", "Julián Escalante Del Tejocote", "San Mateo", "San José Buenavista", "Xicaltepec"};  //69


        /*CPs Metepec*/

        String[] cp52140 = {"Residencial Campestre Metepec", "Casa del Pedregal", "Quinta del Sol",
                "Residencial Los Cerezos", "Arcos del Prado", "El Campanario", "Guerrero", "La Herradura III",
                "Los Morillos", "Los Santos", "Los Sauces II", "Mayorazgo", "Metepec Centro", "Puerta de Hierro",
                "San Agustín", "San Lorenzo Coacalco (San Lorenzo)", "San Mateo", "San Miguel", "Santa Cruz",
                "Santa Teresa", "Villas Amozoc", "Los Robles", "La Herradura I", "Residencial Alborada",
                "Espíritu Santo", "Santiaguito", "Coaxustenco", "Villas del Sol", "Quintas las Manzanas", "Villa Romana",
                "Maple", "Rincón Viejo"};                                                                           //01

        String[] cp52143 = {"De la Asunciónn", "San Miguel Totocuitlapilco"};                                        //02

        String[] cp52144 = {"Condado del Valle", "Agrícola Álvaro Obregón", "Residencial Foresta"};                 //03

        String[] cp52145 = {"San Lucas Tunco"};                                                                     //04

        String[] cp52146 = {"San Sebastián"};                                                                       //05

        String[] cp52147 = {"San Gaspar Tlahuelilpan"};                                                             //06

        String[] cp52148 = {"Hacienda San Antonio", "Finca Real", "Los Sauces", "Agrícola Lázaro Cárdenas",
                "Llano Grande (El Salitre)"};                                                                       //07

        String[] cp52149 = {"Residencial La Loma", "Los Álamos", "Andrés Molina Enríquez", "La Virgen", "Las Mitras",
                "Lomas de San Isidro", "Hacienda del Bosque", "Rincón de San Isidro", "San Isidro Residencial",
                "San José La Pilita", "Valle del Cristal", "Villas San Agustín", "Los Vitrales", "Villas Magdalena",
                "Villas Dante", "Las Magnolias"};                                                                    //08

        String[] cp52150 = {"El Manantial", "Residencial Balmoral", "Solar", "La Joya", "San Ángel", "Villa Dorada",
                "Villas Chapultepec", "Villas Esperanza", "Villas II Residencial", "Villas III", "Villas Kent Secc Sauces",
                "Casa Magna", "El Castaño", "La Antigua", "Loma Real"};                                              //09

        String[] cp52154 = {"Los Cedros", "Villas Estefanía", "Real de Arcos"};                                     //10

        String[] cp52155 = {"Virreyes"};                                                                            //11

        String[] cp52156 = {"Chopos", "Olmos", "Los Girasoles", "El Portón I, II, III", "Hípico", "Villas Metepec",
                "El Hipico"};                                                                                       //12

        String[] cp52157 = {"El Rodeo", "Las Haciendas"};                                                            //13

        String[] cp52158 = {"Los Fresnos", "Plazuelas de San Francisco", "Rincón de San Gabriel", "Rinconada San Carlos",
                "San Francisco Coaxusco", "San Marino"};                                                             //14

        String[] cp52159 = {"Residencial Country Club", "Fortanet", "San Carlos", "San Gabriel"};                    //15

        String[] cp52160 = {"El Arenal", "San Bartolomé Tlaltelulco", "Santiaguito", "Urbano Bonanza"};               //16

        String[] cp52161 = {"Santa María Magdalena Ocotitlán"};                                                     //17

        String[] cp52164 = {"San Jorge Pueblo Nuevo", "Unión", "Casa del Valle", "Residencial Las Palmas"};          //18

        String[] cp52165 = {"Girona Residencial", "Las Margaritas", "Agripín García Estrada", "Santa Cruz Ocotitlán"}; //19

        String[] cp52166 = {"Dr. Jorge Jiménez Cantú", "La Michoacana", "Luisa Isabel Campos de Jiménez Cantú"};      //20

        String[] cp52167 = {"Alteza Residencial Metepec", "Bosques San Juan", "Isidro Fabela", "Jesús Jiménez Gallardo",
                "Residencial Las Américas", "El Ciprés", "Villas San Gregorio", "Municipal", "Las Jaras", "Estoril",
                "Juan Fernández Albarrán"};                                                                         //21

        String[] cp52168 = {"Residencial Veranda", "Prados de Ceboruco", "Solidaridad de los Electricistas",
                "Villas Alteza", "Valle de San Javier"};                                                             //22

        String[] cp52169 = {"Juan Fernández Albarrán", "Las Glorias", "Los Nogales", "Purísima", "Real de San Javier",
                "Xinantécatl"};                                                                                     //23

        String[] cp52170 = {"El Nogal", "Puerta del Sol", "El Carmen", "Real de San Jerónimo", "San José",
                "San Jerónimo", "San Jerónimo Chicahualco", "Rinconada San Jerónimo", "Quintas de San Jerónimo",
                "Los Arboles I", "Los Arboles II"};                                                                  //24

        String[] cp52172 = {"Amarena Residencial", "Residencial Aria", "El Baldaquin Residencial", "Quinta Las Azaleas",
                "San Miguel Regla", "Bellavista", "Ibiza Residencial", "Los Almendros", "Portofino Royal Country Club",
                "Rancho El Silencio", "Lomas de la Asunción", "Residencial Bosques de Ciruelos", "Bosques de la Asunción",
                "Casa Real", "Residencial La Joya Diamante", "Alsacia", "Aquitania", "Residencial San Salvador",
                "Explanada del Parque", "Villas Kent Sección Guadalupe", "ISSEMYM la Providencia", "Real de Azaleas II",
                "Real de Azaleas I,", "Lorena", "Los Sauces", "Paseo Normandía", "La Asunción", "El Pueblito",
                "Rancho San Lucas", "Rinconada San Luis", "San Salvador Tizatlalli", "Sur de La Hacienda",
                "Esperanza López Mateos", "Villas Kent Sección el Nevado", "Villas Santa Teresa", "Villas Tizatlalli",
                "Agrícola Francisco I. Madero", "Bellavista", "Santa Cecilia", "Estrella", "Galápagos", "Real de Azaleas III",
                "San Antonio Regla", "Santa María Regla", "Hábitat Metepec", "Árbol de la Vida", "Paseo Santa Elena",
                "Santa Rita", "Villas Los Arrayanes", "San Miguel", "El Pirul", "La Capilla", "Los Cisnes", "Real de Azaleas",
                "Misión Viejo", "Palma Real", "La Concordia", "Altavista", "Haciendas de Guadalupe"};                   //25

        String[] cp52175 = {"La Noria", "Renacimiento", "Villas Casa Blanca"};                                       //26

        String[] cp52176 = {"Arboledas I", "Izcalli Cuauhtémoc I", "Izcalli Cuauhtémoc II", "Izcalli Cuauhtémoc III",
                "Izcalli Cuauhtémoc IV", "Izcalli Cuauhtémoc V", "Izcalli Cuauhtémoc VI", "Las Marinas", "La Campesina",
                "Rancho San Francisco"};                                                                            //27

        String[] cp52177 = {"Residencial La Providencia", "Las Barcenas Residencial", "Campestre del Valle",
                "Residencial Citlalli", "La Hortaliza", "La Providencia", "Lázaro Cárdenas", "Rancho la Providencia",
                "Residencial La Gavia", "El Alcázar", "Villas Country", "Rinconada Mexicana"};                         //28

        String[] cp52178 = {"Campestre del Virrey", "Las Viandas", "Villas Campestre de Metepec"};                    //29

        String[] cp52179 = {"Arboledas II", "Los Pilares", "Pilares", "Tollocan II", "Arcos I y II", "Diamante",
                "El Ensueño"};                                                                                      //30


        System.out.println();
        System.out.println("===== TENENCIA / Introdusca sus datos =====");
        System.out.print("Codigo postal: ");
        this.cp = leer.nextInt();
        int op;

        // FOR para los CPs de TOLUCA
        /*Este for recorre el arreglo de todos los CPs*/
        for (int i : cpsTol) {
            if (this.cp == i) {
                /* Si el CP ingresado existe en el arreglo entra el switch, tendremos un caso para cada CP*
                 * por cada CP se muestran las comunidades o asentamientos pertenecientes a ese CP */

                switch (i) {
                    case 50000: //01
                        for (int j = 0; j < cp50000.length; j++) {
                            System.out.println(j + 1 + ") " + cp50000[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50000[op - 1];
                        break;

                    case 50010:  //02
                        for (int j = 0; j < cp50010.length; j++) {
                            System.out.println(j + 1 + ") " + cp50010[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50010[op - 1];
                        break;

                    case 50016:  //03
                        for (int j = 0; j < cp50016.length; j++) {
                            System.out.println(j + 1 + ") " + cp50016[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50016[op - 1];
                        break;

                    case 50017:  //04
                        for (int j = 0; j < cp50017.length; j++) {
                            System.out.println(j + 1 + ") " + cp50017[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50017[op - 1];
                        break;

                    case 50020:  //05
                        for (int j = 0; j < cp50020.length; j++) {
                            System.out.println(j + 1 + ") " + cp50020[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50020[op - 1];
                        break;

                    case 50026:  //06
                        for (int j = 0; j < cp50026.length; j++) {
                            System.out.println(j + 1 + ") " + cp50026[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50026[op - 1];
                        break;

                    case 50040:  //07
                        for (int j = 0; j < cp50040.length; j++) {
                            System.out.println(j + 1 + ") " + cp50040[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50040[op - 1];
                        break;

                    case 50050:  //08
                        for (int j = 0; j < cp50050.length; j++) {
                            System.out.println(j + 1 + ") " + cp50050[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50050[op - 1];
                        break;

                    case 50060:  //09
                        for (int j = 0; j < cp50060.length; j++) {
                            System.out.println(j + 1 + ") " + cp50060[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50060[op - 1];
                        break;

                    case 50070:  //10
                        for (int j = 0; j < cp50070.length; j++) {
                            System.out.println(j + 1 + ") " + cp50070[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50070[op - 1];
                        break;

                    case 50071:  //11
                        for (int j = 0; j < cp50071.length; j++) {
                            System.out.println(j + 1 + ") " + cp50071[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50071[op - 1];
                        break;

                    case 50075:  //12
                        for (int j = 0; j < cp50075.length; j++) {
                            System.out.println(j + 1 + ") " + cp50075[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50075[op - 1];
                        break;

                    case 50080:  //13
                        for (int j = 0; j < cp50080.length; j++) {
                            System.out.println(j + 1 + ") " + cp50080[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50080[op - 1];
                        break;

                    case 50090:  //14
                        for (int j = 0; j < cp50090.length; j++) {
                            System.out.println(j + 1 + ") " + cp50090[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50090[op - 1];
                        break;

                    case 50100:  //15
                        for (int j = 0; j < cp50100.length; j++) {
                            System.out.println(j + 1 + ") " + cp50100[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50100[op - 1];
                        break;

                    case 50110:  //16
                        for (int j = 0; j < cp50110.length; j++) {
                            System.out.println(j + 1 + ") " + cp50110[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50110[op - 1];
                        break;

                    case 50115:  //17
                        for (int j = 0; j < cp50115.length; j++) {
                            System.out.println(j + 1 + ") " + cp50115[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50115[op - 1];
                        break;

                    case 50120:  //18
                        for (int j = 0; j < cp50120.length; j++) {
                            System.out.println(j + 1 + ") " + cp50120[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50120[op - 1];
                        break;

                    case 50122:  //19
                        for (int j = 0; j < cp50122.length; j++) {
                            System.out.println(j + 1 + ") " + cp50122[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50122[op - 1];
                        break;

                    case 50130:  //20
                        for (int j = 0; j < cp50130.length; j++) {
                            System.out.println(j + 1 + ") " + cp50130[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50130[op - 1];
                        break;

                    case 50140:  //21
                        for (int j = 0; j < cp50140.length; j++) {
                            System.out.println(j + 1 + ") " + cp50140[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50140[op - 1];
                        break;

                    case 50150:  //22
                        for (int j = 0; j < cp50150.length; j++) {
                            System.out.println(j + 1 + ") " + cp50150[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50150[op - 1];
                        break;

                    case 50160:  //23
                        for (int j = 0; j < cp50160.length; j++) {
                            System.out.println(j + 1 + ") " + cp50160[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50160[op - 1];
                        break;

                    case 50168:  //24
                        for (int j = 0; j < cp50168.length; j++) {
                            System.out.println(j + 1 + ") " + cp50168[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50168[op - 1];
                        break;

                    case 50170:  //25
                        for (int j = 0; j < cp50170.length; j++) {
                            System.out.println(j + 1 + ") " + cp50170[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50170[op - 1];
                        break;

                    case 50180:  //26
                        for (int j = 0; j < cp50180.length; j++) {
                            System.out.println(j + 1 + ") " + cp50180[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50180[op - 1];
                        break;

                    case 50190:  //27
                        for (int j = 0; j < cp50190.length; j++) {
                            System.out.println(j + 1 + ") " + cp50190[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50190[op - 1];
                        break;

                    case 50200:  //28
                        for (int j = 0; j < cp50200.length; j++) {
                            System.out.println(j + 1 + ") " + cp50200[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50200[op - 1];
                        break;

                    case 50205:  //29
                        for (int j = 0; j < cp50205.length; j++) {
                            System.out.println(j + 1 + ") " + cp50205[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50205[op - 1];
                        break;

                    case 50206:  //30
                        for (int j = 0; j < cp50206.length; j++) {
                            System.out.println(j + 1 + ") " + cp50206[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50206[op - 1];
                        break;

                    case 50209:  //31
                        for (int j = 0; j < cp50209.length; j++) {
                            System.out.println(j + 1 + ") " + cp50209[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50209[op - 1];
                        break;

                    case 50210: //32
                        for (int j = 0; j < cp50210.length; j++) {
                            System.out.println(j + 1 + ") " + cp50210[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50210[op - 1];
                        break;

                    case 50214:  //33
                        for (int j = 0; j < cp50214.length; j++) {
                            System.out.println(j + 1 + ") " + cp50214[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50214[op - 1];
                        break;

                    case 50220:  //34
                        for (int j = 0; j < cp50220.length; j++) {
                            System.out.println(j + 1 + ") " + cp50220[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50220[op - 1];
                        break;

                    case 50223:  //35
                        for (int j = 0; j < cp50223.length; j++) {
                            System.out.println(j + 1 + ") " + cp50223[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50223[op - 1];
                        break;

                    case 50225:  //36
                        for (int j = 0; j < cp50225.length; j++) {
                            System.out.println(j + 1 + ") " + cp50225[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50225[op - 1];
                        break;

                    case 50226:  //37
                        for (int j = 0; j < cp50226.length; j++) {
                            System.out.println(j + 1 + ") " + cp50226[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50226[op - 1];
                        break;

                    case 50227:  //38
                        for (int j = 0; j < cp50227.length; j++) {
                            System.out.println(j + 1 + ") " + cp50227[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50227[op - 1];
                        break;

                    case 50228:  //39
                        for (int j = 0; j < cp50228.length; j++) {
                            System.out.println(j + 1 + ") " + cp50228[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50228[op - 1];
                        break;

                    case 50230:  //40
                        for (int j = 0; j < cp50230.length; j++) {
                            System.out.println(j + 1 + ") " + cp50230[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50230[op - 1];
                        break;

                    case 50233:  //41
                        for (int j = 0; j < cp50233.length; j++) {
                            System.out.println(j + 1 + ") " + cp50233[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50233[op - 1];
                        break;

                    case 50235:  //42
                        for (int j = 0; j < cp50235.length; j++) {
                            System.out.println(j + 1 + ") " + cp50235[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50235[op - 1];
                        break;

                    case 50236:  //43
                        for (int j = 0; j < cp50236.length; j++) {
                            System.out.println(j + 1 + ") " + cp50236[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50236[op - 1];
                        break;

                    case 50240:  //44
                        for (int j = 0; j < cp50240.length; j++) {
                            System.out.println(j + 1 + ") " + cp50240[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50240[op - 1];
                        break;

                    case 50245:  //45
                        for (int j = 0; j < cp50245.length; j++) {
                            System.out.println(j + 1 + ") " + cp50245[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50245[op - 1];
                        break;

                    case 50246:  //46
                        for (int j = 0; j < cp50246.length; j++) {
                            System.out.println(j + 1 + ") " + cp50246[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50246[op - 1];
                        break;

                    case 50250:  //47
                        for (int j = 0; j < cp50250.length; j++) {
                            System.out.println(j + 1 + ") " + cp50250[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50250[op - 1];
                        break;

                    case 50253:  //48
                        for (int j = 0; j < cp50253.length; j++) {
                            System.out.println(j + 1 + ") " + cp50253[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50253[op - 1];
                        break;

                    case 50254:  //49
                        for (int j = 0; j < cp50254.length; j++) {
                            System.out.println(j + 1 + ") " + cp50254[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50254[op - 1];
                        break;

                    case 50255:  //50
                        for (int j = 0; j < cp50255.length; j++) {
                            System.out.println(j + 1 + ") " + cp50255[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50255[op - 1];
                        break;

                    case 50256:  //51
                        for (int j = 0; j < cp50256.length; j++) {
                            System.out.println(j + 1 + ") " + cp50256[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50256[op - 1];
                        break;

                    case 50257:  //52
                        for (int j = 0; j < cp50257.length; j++) {
                            System.out.println(j + 1 + ") " + cp50257[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50257[op - 1];
                        break;

                    case 50258:  //53
                        for (int j = 0; j < cp50258.length; j++) {
                            System.out.println(j + 1 + ") " + cp50258[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50258[op - 1];
                        break;

                    case 50260:  //54
                        for (int j = 0; j < cp50260.length; j++) {
                            System.out.println(j + 1 + ") " + cp50260[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50260[op - 1];
                        break;

                    case 50263:  //55
                        for (int j = 0; j < cp50263.length; j++) {
                            System.out.println(j + 1 + ") " + cp50263[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50263[op - 1];
                        break;

                    case 50264:  //56
                        for (int j = 0; j < cp50264.length; j++) {
                            System.out.println(j + 1 + ") " + cp50264[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50264[op - 1];
                        break;

                    case 50265:  //57
                        for (int j = 0; j < cp50265.length; j++) {
                            System.out.println(j + 1 + ") " + cp50265[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50265[op - 1];
                        break;

                    case 50266:  //58
                        for (int j = 0; j < cp50266.length; j++) {
                            System.out.println(j + 1 + ") " + cp50266[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50266[op - 1];
                        break;

                    case 50270:  //59
                        for (int j = 0; j < cp50270.length; j++) {
                            System.out.println(j + 1 + ") " + cp50270[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50270[op - 1];
                        break;

                    case 50274:  //60
                        for (int j = 0; j < cp50274.length; j++) {
                            System.out.println(j + 1 + ") " + cp50274[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50274[op - 1];
                        break;

                    case 50280:  //61
                        for (int j = 0; j < cp50280.length; j++) {
                            System.out.println(j + 1 + ") " + cp50280[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50280[op - 1];
                        break;

                    case 50283:  //62
                        for (int j = 0; j < cp50283.length; j++) {
                            System.out.println(j + 1 + ") " + cp50283[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50283[op - 1];
                        break;

                    case 50284:  //63
                        for (int j = 0; j < cp50284.length; j++) {
                            System.out.println(j + 1 + ") " + cp50284[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        System.out.println();
                        this.asentamiento = cp50284[op - 1];
                        break;

                    case 50285:  //64
                        for (int j = 0; j < cp50285.length; j++) {
                            System.out.println(j + 1 + ") " + cp50285[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50285[op - 1];
                        break;

                    case 50286:  //65
                        for (int j = 0; j < cp50286.length; j++) {
                            System.out.println(j + 1 + ") " + cp50286[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50286[op - 1];
                        break;

                    case 50290:  //66
                        for (int j = 0; j < cp50290.length; j++) {
                            System.out.println(j + 1 + ") " + cp50290[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50290[op - 1];
                        break;

                    case 50293:  //67
                        for (int j = 0; j < cp50293.length; j++) {
                            System.out.println(j + 1 + ") " + cp50293[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50293[op - 1];
                        break;

                    case 50294:  //68
                        for (int j = 0; j < cp50294.length; j++) {
                            System.out.println(j + 1 + ") " + cp50294[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50294[op - 1];
                        break;

                    case 50295:  //69
                        for (int j = 0; j < cp50295.length; j++) {
                            System.out.println(j + 1 + ") " + cp50295[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp50295[op - 1];
                        break;

                    default:
                        System.out.println("El CP no está registrado");
                }
                break;  //rompemos el switch xq una vez q encuentra el cp entra el metodo que solicita los datos

            }/*else{
                System.out.println("El CP no coincide"); }*/
        }


        // FOR para los CPs de METEPEC
        for (int k : cpsMet) {
            if (this.cp == k) {
                switch (k) {
                    case 52140: //01
                        for (int j = 0; j < cp52140.length; j++) {
                            System.out.println(j + 1 + ") " + cp52140[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52140[op - 1];
                        break;

                    case 52143:  //02
                        for (int j = 0; j < cp52143.length; j++) {
                            System.out.println(j + 1 + ") " + cp52143[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52143[op - 1];
                        break;

                    case 52144:  //03
                        for (int j = 0; j < cp52144.length; j++) {
                            System.out.println(j + 1 + ") " + cp52144[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52144[op - 1];
                        break;

                    case 52145:  //04
                        for (int j = 0; j < cp52145.length; j++) {
                            System.out.println(j + 1 + ") " + cp52145[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52145[op - 1];
                        break;

                    case 52146:  //05
                        for (int j = 0; j < cp52146.length; j++) {
                            System.out.println(j + 1 + ") " + cp52146[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52146[op - 1];
                        break;

                    case 52147:  //06
                        for (int j = 0; j < cp52147.length; j++) {
                            System.out.println(j + 1 + ") " + cp52147[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52147[op - 1];
                        break;

                    case 52148:  //07
                        for (int j = 0; j < cp52148.length; j++) {
                            System.out.println(j + 1 + ") " + cp52148[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52148[op - 1];
                        break;

                    case 52149:  //08
                        for (int j = 0; j < cp52149.length; j++) {
                            System.out.println(j + 1 + ") " + cp52149[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52149[op - 1];
                        break;

                    case 52150:  //09
                        for (int j = 0; j < cp52150.length; j++) {
                            System.out.println(j + 1 + ") " + cp52150[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52150[op - 1];
                        break;

                    case 52154:  //10
                        for (int j = 0; j < cp52154.length; j++) {
                            System.out.println(j + 1 + ") " + cp52154[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52154[op - 1];
                        break;

                    case 52155:  //11
                        for (int j = 0; j < cp52155.length; j++) {
                            System.out.println(j + 1 + ") " + cp52155[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52155[op - 1];
                        break;

                    case 52156:  //12
                        for (int j = 0; j < cp52156.length; j++) {
                            System.out.println(j + 1 + ") " + cp52156[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52156[op - 1];
                        break;

                    case 52157:  //13
                        for (int j = 0; j < cp52157.length; j++) {
                            System.out.println(j + 1 + ") " + cp52157[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52157[op - 1];
                        break;

                    case 52158:  //14
                        for (int j = 0; j < cp52158.length; j++) {
                            System.out.println(j + 1 + ") " + cp52158[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52158[op - 1];
                        break;

                    case 52159:  //15
                        for (int j = 0; j < cp52159.length; j++) {
                            System.out.println(j + 1 + ") " + cp52159[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52159[op - 1];
                        break;

                    case 52160:  //16
                        for (int j = 0; j < cp52160.length; j++) {
                            System.out.println(j + 1 + ") " + cp52160[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52160[op - 1];
                        break;

                    case 52161:  //17
                        for (int j = 0; j < cp52161.length; j++) {
                            System.out.println(j + 1 + ") " + cp52161[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52161[op - 1];
                        break;

                    case 52164:  //18
                        for (int j = 0; j < cp52164.length; j++) {
                            System.out.println(j + 1 + ") " + cp52164[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52164[op - 1];
                        break;

                    case 52165:  //19
                        for (int j = 0; j < cp52165.length; j++) {
                            System.out.println(j + 1 + ") " + cp52165[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52165[op - 1];
                        break;

                    case 52166:  //20
                        for (int j = 0; j < cp52166.length; j++) {
                            System.out.println(j + 1 + ") " + cp52166[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52166[op - 1];
                        break;

                    case 52167:  //21
                        for (int j = 0; j < cp52167.length; j++) {
                            System.out.println(j + 1 + ") " + cp52167[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52167[op - 1];
                        break;

                    case 52168:  //22
                        for (int j = 0; j < cp52168.length; j++) {
                            System.out.println(j + 1 + ") " + cp52168[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52168[op - 1];
                        break;

                    case 52169:  //23
                        for (int j = 0; j < cp52169.length; j++) {
                            System.out.println(j + 1 + ") " + cp52169[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52169[op - 1];
                        break;

                    case 52170:  //24
                        for (int j = 0; j < cp52170.length; j++) {
                            System.out.println(j + 1 + ") " + cp52170[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52170[op - 1];
                        break;

                    case 52172:  //25
                        for (int j = 0; j < cp52172.length; j++) {
                            System.out.println(j + 1 + ") " + cp52172[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52172[op - 1];
                        break;

                    case 52175:  //26
                        for (int j = 0; j < cp52175.length; j++) {
                            System.out.println(j + 1 + ") " + cp52175[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52175[op - 1];
                        break;

                    case 52176:  //27
                        for (int j = 0; j < cp52176.length; j++) {
                            System.out.println(j + 1 + ") " + cp52176[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52176[op - 1];
                        break;

                    case 52177:  //28
                        for (int j = 0; j < cp52177.length; j++) {
                            System.out.println(j + 1 + ") " + cp52177[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52177[op - 1];
                        break;

                    case 52178:  //29
                        for (int j = 0; j < cp52178.length; j++) {
                            System.out.println(j + 1 + ") " + cp52178[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52178[op - 1];
                        break;

                    case 52179:  //30
                        for (int j = 0; j < cp52179.length; j++) {
                            System.out.println(j + 1 + ") " + cp52179[j]);
                        }
                        System.out.print(">>> Elija el número de su colonia: ");
                        op = leer.nextInt();
                        this.asentamiento = cp52179[op - 1];
                        break;
                }
                break;  //rompemos el switch xq una vez que encuentra el cp entra el metodo que solicita los datos
            }
        }

        this.datos();  //entra el metodo que solicita los datos del propietario
    }

    /*Metodo para pedir los siguientes datos del propietario*/
    public void datos() {
        leer.nextLine();
        System.out.print("Calle: ");
        this.calle = leer.nextLine();
        System.out.print("Num. exterior: ");
        this.numero = leer.nextInt();
        leer.nextLine();
        System.out.print("Nombre completo del propietario: ");
        this.nombre = leer.nextLine();
        System.out.print("Número de teléfono: ");
        this.telefono = leer.nextLong();
    }
}