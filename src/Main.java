import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url="jdbc:oracle:thin:@localhost:1521:xe";
        String user="RIBERA";
        String password="ribera";

            try (Connection conn = DriverManager.getConnection(url, user, password);
                 Statement st = conn.createStatement()) {

                ResultSet rs = st.executeQuery("SELECT * FROM empleado2");

                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("ID") +
                            " Nombre: " + rs.getString("NOMBRE") +
                            " Salario: " + rs.getDouble("SALARIO"));
                }

        }catch (SQLException e){
            System.out.println("ERROR: "+e.getMessage());
        }
    }
}
