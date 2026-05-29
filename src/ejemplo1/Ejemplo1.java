package ejemplo1;

public class Ejemplo1 {

    public static void main(String[] args) {
        
        //Se crea un objeto llamado conectar de la clase Conexion
        //Este objeto permitira utilizar los metodos de la clase Conexion
        Conexion conectar = new Conexion();
        
        //Se llama el metodo getConnection()
        //Este metodo intenta establecer la conexion con la base de datos
        conectar.getConnection();
    }
    
}
