import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws SQLException {
    String url = "jdbc:mysql://localhost:3306/sobi_dispecing";
    String username = "root";
    String password = "";

    SobiDispecing s = new SobiDispecing();
    s.dropTableSobi();
    s.createTableSobi();
    s.dropTableTreninky();
    s.createTableTreninky();
    s.addColumnPostroj();
    s.dropTableStaryRozpis();
    s.vlozeniHodnotSobi();
    s.vlozTreninky();
    s.pridejEnergii();
    s.odstranStareSimulace();
    //s.vypisLetovyDenik();
    System.out.println("pocet upravenych: "+s.zmenPostroj(DriverManager.getConnection(url, username, password), 3, "Zlatý"));
    //kdyz se zakomentuje metoda zmen postroj sob s id 3 bude mit postroj null podle zadani :)
    try{
        System.out.print(s.vyberSoba(s.getListSobu(), 45).toString());
        System.out.print(s.vyberSoba(s.getListSobu(), 81).toString());
        System.out.print("\n");
    }catch (Exception e){
        System.out.println("\nSob se nenasel");
    }

    }
