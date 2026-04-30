/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Test;
import Util.ConexionSingleton;
import java.sql.*;
/**
 *
 * @author Jose
 */
public class TestDB {

    
    public static void main(String[] args) {
        TestDB t = new TestDB();
        t.testConexion();
    }
    
   public void testConexion(){
        ConexionSingleton c = new ConexionSingleton();
        try {
            Connection conn = c.getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("Conexion satisfactoria");
            }else {
                System.out.println("Conexion fallida");
            }
        } catch (Exception e) {
            System.out.println("Error de conexion" + e.getMessage());
            e.printStackTrace();
        }
    }
}
