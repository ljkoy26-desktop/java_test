package java_test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OracleConnectTest {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@//192.168.219.102:1521/orcl";
        String user = "scott";
        String password = "tiger";

        String sql = "SELECT empno, ename, job FROM emp100";

        // try() 괄호 안에 생성한 객체들은 소괄호가 끝날 때 역순(rs -> pstmt -> conn)으로 자동 close() 호출
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("--- SCOTT.EMP 테이블 조회 ---");
            while (rs.next()) {
                int empno = rs.getInt("empno");
                String ename = rs.getString("ename");
                String job = rs.getString("job");

                System.out.printf("사번: %d | 이름: %s | 직급: %s\n", empno, ename, job);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } 
        // 따로 conn.close()를 쓰지 않아도 완벽하게 자원이 해제됩니다.
    }
}