package ejemplo1;
//Importa DriverManager
//Permite establecer la conexion con la base de datos
import java.sql.DriverManager;

//Importa 
//Representa la conexion activa entre Java y MySQL
import java.sql.Connection;

//Import SQLException
//Permite manejar errores relaiconados con la base de datos
import java.sql.SQLException;

//Declaracion de la clase Conexion
//Esta clase se encargar de conectar Java con MySQL
public class Conexion {
    //Variable que almacena el ususario de MySQL
    //Nuestro gestor tiene el usuario de root
    private static String User = "root";
    //Variable que almacena la contraseña del usuario de MySQL
    private static String Password = "123456789";
    /*
    Variable que almacena la URL de la conexion a la base de datos
    jdbd:mysql:// indica que se ussara MySQL
    localhost indica que el MySQL esta en la misma computadora
    3306 es el puerto de MySQL
    */
    private static String Url = "jdbc:mysql://localhost:3306/ejemplo1";
    
    /*
    Metodo public lamado getConnection
    Devuelve un objeto de tipo Connection
    Este metodo intenta conectarse a la base de datos
    */
    public Connection getConnection(){
        //Se declara la variable llamada conx de tipo Connection
        //Se inicia con null porque todavia no existe una conexion
        Connection conx = null;
        
        //bloque try
        //Aqui se coloca el codigo que puede generar un error
        try{
            /*
            DrverManager intenta establecer la conexion con MySQL
            //Se envia tre datos:
            Url: direccion de la base de datos
            User: usuario de MySQL
            password: contraseña configurada con workbench
            */
            conx = (Connection)DriverManager.getConnection(Url, User, Password);
            //Si la conexion fue exitosa
            System.out.println("Conexion establecida");
            //Bloque catch
            //Se ejcuta si ocurre un error al intentar conectarse a MySQL
        }catch(SQLException e){
            //Muestra un mensaje indicando que hubo error en la conexion.
            System.out.println("Error en la conexion");
        }
        //Devuleve la conexion
        //Si la conexion fue exitosa, devuleve el objeto conx.
        //Si hubo algun error, devuelve null.
        return conx;
    }
}
