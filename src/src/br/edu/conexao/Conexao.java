package br.edu.conexao;

import java.sql.Connection;		
import java.sql.DriverManager;	
import java.sql.SQLException;	

public class Conexao {
	
	private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String USUARIO = "root";
    private static final String SENHA = "";
    
    public Connection getConexao() throws SQLException {
    	return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
    
    public Connection getConexaoAgenda() throws SQLException {
    	String urlAgenda = URL + "dbAgenda";
    	
    	return DriverManager.getConnection(urlAgenda, USUARIO, SENHA);
    }
    
    public boolean testarConexao() {
        try (Connection conexao = getConexao()) {
            System.out.println("Conexão com MySQL estabelecida!");
            return true;

        } catch (SQLException e) {
            System.out.println("Falha na Conexão com MySQL!");
            System.out.println("Motivo: " + e.getMessage());
            return false;
        }
    }
    
    public void verificarVersao() {

        try (Connection conexao = getConexao()) {
            String versao = conexao.getMetaData().getDatabaseProductVersion();
            System.out.println("Versão do MySQL: " + versao);

        } catch (SQLException e) {
            System.out.println("Não foi possível verificar a versão do MySQL.");
        }
    }
}