package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
    public static Connection getConexao(){
        try{
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/gerenciamento_software", "root", "asg2020asg");
        }catch (Exception e){
            throw new RuntimeException("Erro ao conectar",e);
        }
    }
}
