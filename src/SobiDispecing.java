import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SobiDispecing {
    private String url = "jdbc:mysql://localhost:3306/sobi_dispecing";
    private String username = "root";
    private String password = "";

    private List<Sob> listSobu =  new ArrayList<>();

    public void dropTableSobi() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            String c = "DROP TABLE IF EXISTS Sobi";
            Statement stmt = conn.createStatement();
            stmt.execute(c);
        }
    }
    public void createTableSobi() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            String c = "CREATE TABLE IF NOT EXISTS Sobi(id_soba INT PRIMARY KEY, jmeno VARCHAR(50), energie INT, aktivni BOOLEAN)";
            Statement stmt = conn.createStatement();
            stmt.execute(c);
        }
    }
    public void dropTableTreninky() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            String c = "DROP TABLE IF EXISTS Treninky";
            Statement stmt = conn.createStatement();
            stmt.execute(c);
        }
    }
    public void createTableTreninky() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            String c = "CREATE TABLE IF NOT EXISTS Treninky(id_treninku INT AUTO_INCREMENT PRIMARY KEY, id_soba INT NOT NULL, datum DATE NOT NULL, typ VARCHAR(15) NOT NULL, minuty INT NOT NULL DEFAULT 0)";
            Statement stmt = conn.createStatement();
            stmt.execute(c);
        }
    }
    public void addColumnPostroj() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            String c = "ALTER TABLE sobi ADD COLUMN postroj VARCHAR(20)";
            Statement stmt = conn.createStatement();
            stmt.execute(c);
        }
    }
    public void dropTableStaryRozpis() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            String c = "DROP TABLE IF EXISTS StaryRozpis";
            Statement stmt = conn.createStatement();
            stmt.execute(c);
        }
    }
    public void vlozeniHodnotSobi() throws SQLException {
        String c = "INSERT INTO Sobi (id_soba, jmeno, energie, aktivni, postroj) VALUES (?, ?, ?, ?, ?)";

        listSobu.add(new Sob(8,"Vločka", 55, true, "Červený"));
        listSobu.add(new Sob(4,"Mrkvožrout", 55, true, "Modrý"));
        listSobu.add(new Sob(1,"Chrupka", 54, true, "Zelený"));
        listSobu.add(new Sob(2,"Šlofík", 55, false, "Červený"));
        listSobu.add(new Sob(3,"Rolnička", 55, true, null));
        listSobu.add(new Sob(6,"Turbo", 90, true, "Zlatý"));
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            PreparedStatement stmt = conn.prepareStatement(c);
            for(Sob sob: listSobu){
                stmt.setInt(1, sob.getIdSoba());
                stmt.setString(2, sob.getJmeno());
                stmt.setInt(3, sob.getEnergie());
                stmt.setBoolean(4, sob.isAktivni());
                stmt.setString(5, sob.getPostroj());
                stmt.addBatch();
            }
            stmt.executeBatch();
        }
    }
    public void vlozTreninky() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            String c = "INSERT INTO Treninky (id_soba, datum, typ, minuty) VALUES (4, '2026-12-23', 'ROZVOZ', 35), (8, '2026-12-23', 'SIMULACE', 20)";
            PreparedStatement stmt = conn.prepareStatement(c);
            stmt.execute();
        }
    }
    public void pridejEnergii() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            String c = "UPDATE Sobi SET energie = energie + 10 WHERE aktivni = TRUE AND energie <= 90";
            PreparedStatement stmt = conn.prepareStatement(c);
            stmt.execute();
        }
    }
    public void odstranStareSimulace() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){
            String c = "DELETE FROM Treninky WHERE typ = 'SYMULACE' AND datum < '2026-12-24'";
            PreparedStatement stmt = conn.prepareStatement(c);
            stmt.execute();
        }
    }
    public void vypisLetovyDenik() throws SQLException {
        try(Connection conn = DriverManager.getConnection(url, username, password)){}
    }
    public int zmenPostroj(Connection conn, int idSoba, String postroj) throws SQLException {
        String c = "UPDATE Sobi SET postroj = ? WHERE id_soba = ?";
        try(PreparedStatement stmt = conn.prepareStatement(c)){
            stmt.setString(1, postroj);
            stmt.setInt(2, idSoba);
            return stmt.executeUpdate();
        }
    }
    public Sob vyberSoba(List<Sob> sobi, int spotreba){
        Sob nejlepsi = null;
        int minEn = Integer.MAX_VALUE;
        for(Sob sob: sobi){
            int zbyvajici = sob.getEnergie() -  spotreba;
            if(zbyvajici >= 20 && sob.isAktivni() && sob.getPostroj() != null && !sob.getPostroj().isEmpty()){
                if (nejlepsi == null || zbyvajici < minEn || (zbyvajici == minEn && sob.getIdSoba() > nejlepsi.getIdSoba())) {
                    nejlepsi = sob;
                    minEn = zbyvajici;
                }
            }
        }
        return nejlepsi;
    }

    public List<Sob> getListSobu() {
        return listSobu;
    }
}
