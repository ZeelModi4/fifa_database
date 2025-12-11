import java.sql.*;
import java.util.Scanner;

public class Queries {
    
    private Connection connection;
    private Printer printer;
    private Scanner scanner;

    public Queries(Connection connection, Printer printer, Scanner scanner){
        this.connection = connection;
        this.printer = printer;
        this.scanner = scanner;
    }

    public void runQuery(String sql, String[] attributes){
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            this.printer.print(resultSet, attributes, scanner);
        }catch(SQLException e){
            e.printStackTrace(System.out);
        }
    }

    public void runq1(){
        String sql = """
            WITH MaxSkill AS (
            SELECT NationID, MAX(SkillMoves) AS MaxSkill
            FROM Player
            GROUP BY NationID
            )
            SELECT n.CountryName, p.Name AS MostSkillPlayer, p.SkillMoves
            FROM Player p
            JOIN Nation n ON p.NationID = n.NationID
            JOIN MaxSkill ms ON ms.NationID = p.NationID AND ms.MaxSkill = p.SkillMoves
            ORDER BY n.CountryName, MostSkillPlayer;
            """;

        String[] attributes = {"CountryName", "MostSkillPlayer", "SkillMoves"};
        runQuery(sql, attributes);
    }

    public void runq2(){
        String sql = """
            SELECT TOP 1 c.ClubName, COUNT(DISTINCT n.NationID) AS NumNations
            FROM Club c
            JOIN Player p ON c.ClubID = p.ClubID
            JOIN Nation n ON p.NationID = n.NationID
            GROUP BY c.ClubName
            ORDER BY NumNations DESC, c.ClubName;
            """;
        
        String[] attributes = {"ClubName", "NumNations"};
        runQuery(sql, attributes);
    }

    public void runq3(){
        String sql = """
            SELECT n.CountryName
            FROM Nation n
            JOIN Player p ON n.NationID = p.NationID
            JOIN Club c ON p.ClubID = c.ClubID
            JOIN League l ON c.LeagueID = l.LeagueID
            GROUP BY n.CountryName
            HAVING COUNT(DISTINCT l.LeagueID) = 1
            ORDER BY n.CountryName;
            """;

        String[] attributes = {"CountryName"};
        runQuery(sql, attributes);
    }

    public void runq4(){
        String sql = """
            WITH TraitCounts AS (
                SELECT p.PlayerID, p.Name, p.ClubID, c.ClubName,
                    COUNT(pt.TraitID) AS TotalTraits
                FROM Player p
                JOIN Club c ON p.ClubID = c.ClubID
                LEFT JOIN PlayerTrait pt ON p.PlayerID = pt.PlayerID
                GROUP BY p.PlayerID, p.Name, p.ClubID, c.ClubName
            ),
            TraitAverages AS (
                SELECT ClubID, AVG(TotalTraits * 1.0) AS AvgTraits
                FROM TraitCounts
                GROUP BY ClubID
            )
            SELECT tc.Name, tc.ClubName, tc.TotalTraits
            FROM TraitCounts tc
            JOIN TraitAverages ta ON tc.ClubID = ta.ClubID
            WHERE tc.TotalTraits > ta.AvgTraits
            ORDER BY tc.TotalTraits DESC, tc.Name;
            """;

        String[] attributes = {"PlayerName", "ClubName", "TotalTraits"};
        runQuery(sql, attributes);
    }

    public void runq5(){
        String sql = """
            SELECT TOP 1 l.LeagueName, AVG(p.InternationalReputation * 1.0) AS AvgReputation
            FROM Player p
            JOIN Club c ON p.ClubID = c.ClubID
            JOIN League l ON c.LeagueID = l.LeagueID
            GROUP BY l.LeagueName
            ORDER BY AvgReputation DESC, l.LeagueName;
            """;

        String[] attributes = {"LeagueName", "AvgReputation"};
        runQuery(sql, attributes);
    }

    public void runq6(){
        String sql = """
            SELECT p.Name, c.ClubName, l.LeagueName, p.SkillMoves
            FROM Player p
            JOIN Club c ON p.ClubID = c.ClubID
            JOIN League l ON c.LeagueID = l.LeagueID
            WHERE p.SkillMoves > (
                SELECT AVG(p2.SkillMoves * 1.0)
                FROM Player p2
                JOIN Club c2 ON p2.ClubID = c2.ClubID
                WHERE c2.LeagueID = l.LeagueID
            )
            ORDER BY p.SkillMoves DESC, p.Name;
            """;

        String[] attributes = {"PlayerName", "ClubName", "LeagueName", "SkillMoves"};
        runQuery(sql, attributes);
    }

    public void runq7(){
        String sql = """
                SELECT TOP 5
                    p.Name,
                    p.InternationalReputation,
                    n.CountryName,
                    c.ClubName
                FROM Player p
                JOIN Nation n ON p.NationID = n.NationID
                JOIN Club c ON p.ClubID = c.ClubID
                ORDER BY p.InternationalReputation DESC, p.Name;
                """;

        String[] attributes = {"PlayerName", "IntRep", "Country", "Club"};
        runQuery(sql, attributes);
    }

    public void runq8(){
        String sql = """
            SELECT n.CountryName,
                AVG(p.Height) AS AvgHeight,
                AVG(p.Weight) AS AvgWeight
            FROM Player p
            JOIN Nation n ON p.NationID = n.NationID
            GROUP BY n.CountryName
            ORDER BY AvgHeight DESC, n.CountryName;
            """;

        String[] attributes = {"CountryName", "AvgHeight", "AvgWeight"};
        runQuery(sql, attributes);
    }

    public void runq9(){
        String sql = """
                SELECT p.Name, c.ClubName, ct.ValidUntil, ct.ReleaseClause
                FROM Contract ct
                JOIN Player p ON ct.PlayerID = p.PlayerID
                JOIN Club c ON ct.ClubID = c.ClubID
                WHERE ct.ValidUntil < '2025-12-31'
                ORDER BY ct.ReleaseClause DESC, p.Name;
                """;

        String[] attributes = {"PlayerName", "ClubName", "ValidUntil", "ReleaseClause"};
        runQuery(sql, attributes);
    }

    public void runq10(){
        String sql = """
                SELECT l.LeagueName, AVG(ct.ReleaseClause) AS AvgClause
                FROM Contract ct
                JOIN Club c ON ct.ClubID = c.ClubID
                JOIN League l ON c.LeagueID = l.LeagueID
                GROUP BY l.LeagueName
                ORDER BY AvgClause DESC, l.LeagueName;
                """;

        String[] attributes = {"LeagueName", "AvgClause"};
        runQuery(sql, attributes);
    }

    public void runq11(){
        String sql = """
                SELECT l.LeagueName, p.PreferredFoot, COUNT(*) AS Total
                FROM Player p
                JOIN Club c ON p.ClubID = c.ClubID
                JOIN League l ON c.LeagueID = l.LeagueID
                GROUP BY l.LeagueName, p.PreferredFoot
                ORDER BY l.LeagueName, p.PreferredFoot;
                """;

        String[] attributes = {"LeagueName", "PreferredFoot", "Total"};
        runQuery(sql, attributes);
    }

    public void runNoTrait(){
        String sql = """
                SELECT p.Name, c.ClubName, COUNT(pt.TraitID) AS TotalTraits
                FROM Player p
                JOIN Club c ON p.ClubID = c.ClubID
                LEFT JOIN PlayerTrait pt ON p.PlayerID = pt.PlayerID
                GROUP BY p.PlayerID, p.Name, c.ClubName
                HAVING COUNT(pt.TraitID) = 0
                ORDER BY c.ClubName, p.Name
                """;

        String[] attributes = {"PlayerName", "ClubName", "TotalTraits"};
        runQuery(sql, attributes);

    }

    public void runClubs(){
        String sql = """
            SELECT c.ClubName, l.LeagueName
            FROM Club c
            JOIN League l ON c.LeagueID = l.LeagueID
            ORDER BY l.LeagueName, c.ClubName
            """;

        String[] attributes = {"ClubName", "LeagueName"};
        runQuery(sql, attributes);
    }

    public void runPlayers(){
        String sql =
            "SELECT p.PlayerID, p.Name, p.DOB, p.Height, p.Weight, p.PreferredFoot " +
            "FROM Player p " +
            "ORDER BY p.Name;";

        String[] attributes = {"PlayerID", "Name", "DOB", "Height", "Weight", "Foot"};
        runQuery(sql, attributes);

    }

    public void runNations(){
        String sql =
            "SELECT n.NationID, n.CountryName " +
            "FROM Nation n " +
            "ORDER BY n.CountryName;";

        String[] attributes = {"NationID", "CountryName"};
        runQuery(sql, attributes);
    }

    public void runPositions(){
        String sql =
            "SELECT pos.PositionID, pos.PosName " +
            "FROM Position pos " +
            "ORDER BY pos.PositionID;";

        String[] attributes = {"PositionID", "PosName"};
        runQuery(sql, attributes);
    }

    public void runTraits(){
        String sql =
            "SELECT t.TraitID, t.TraitName " +
            "FROM Trait t " +
            "ORDER BY t.TraitName;";

        String[] attributes = {"TraitID", "TraitName"};
        runQuery(sql, attributes);
    }

    public void runStats(){
        String sql =
            "SELECT s.StatID, s.StatName, sc.CategoryName " +
            "FROM Stat s " +
            "JOIN StatCategory sc ON s.StatCateID = sc.StatCateID " +
            "ORDER BY sc.CategoryName, s.StatName;";

        String[] attributes = {"StatID", "StatName", "CategoryName"};
        runQuery(sql, attributes);
    }

    public void runContracts(){
        String sql =
            "SELECT p.Name, c.ClubName, ct.JoinDate, ct.ValidUntil, ct.TeamJerseyNum " +
            "FROM Contract ct " +
            "JOIN Player p ON ct.PlayerID = p.PlayerID " +
            "JOIN Club c ON ct.ClubID = c.ClubID " +
            "ORDER BY c.ClubName, p.Name;";

        String[] attributes = {"PlayerName", "ClubName", "JoinDate", "ValidUntil", "JerseyNum"};
        runQuery(sql, attributes);

    }

    public void runPossKill(){
        String sql =
            "SELECT pos.PosName, p.Name, p.SkillMoves " +
            "FROM Player p " +
            "JOIN PlaysThis pt ON p.PlayerID = pt.PlayerID " +
            "JOIN Position pos ON pt.PositionID = pos.PositionID " +
            "ORDER BY pos.PosName, p.SkillMoves DESC, p.Name;";

        String[] attributes = {"Position", "PlayerName", "SkillMoves"};
        runQuery(sql, attributes);
    }

    public void runTopN(String argument){
        int num;
        try{
            num = Integer.parseInt(argument.trim());
        }catch(NumberFormatException nfe){
            System.out.println("Invalid number written try again and give valid number N");
            return;
        }

        if(num <= 0){
            System.out.println("N must be a positive Integer");
            return;
        }

        if(num > 1000){
            System.out.println("N must be between 1-1000");
            return;
        }

        String sql =
            "SELECT TOP " + num + " p.Name, p.InternationalReputation, n.CountryName, c.ClubName " +
            "FROM Player p " +
            "JOIN Nation n ON p.NationID = n.NationID " +
            "JOIN Club c ON p.ClubID = c.ClubID " +
            "ORDER BY p.InternationalReputation DESC, p.Name";

            String[] attributes = {"PlayerName", "IntRep", "Country", "Club"};
            runQuery(sql, attributes);
    }

    public void runCountry(String argument){
        String sql = """
                SELECT p.Name, c.ClubName, n.CountryName, p.InternationalReputation
                FROM Player p
                LEFT JOIN Nation n ON p.NationID = n.NationID
                LEFT JOIN Club c ON p.ClubID = c.ClubID
                WHERE n.CountryName = ?
                ORDER BY p.InternationalReputation DESC, p.Name
                """;

            String[] attributes = {"PlayerName", "ClubName", "Country", "IntRep"};

            try{
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, argument);

                ResultSet resultSet = preparedStatement.executeQuery();
                printer.print(resultSet, attributes, scanner);

            }catch(SQLException e){
                e.printStackTrace(System.out);
            }
    }

    public void runLeague(String argument){
        String sql = """
                SELECT p.Name, c.ClubName, l.LeagueName, p.InternationalReputation
                FROM Player p
                JOIN Club c ON p.ClubID = c.ClubID
                JOIN League l ON c.LeagueID = l.LeagueID
                WHERE l.LeagueName = ?
                ORDER BY p.InternationalReputation DESC, p.Name
                """;

        String[] attributes = {"PlayerName", "ClubName", "LeagueName", "IntRep"};

        try{
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, argument);

                ResultSet resultSet = preparedStatement.executeQuery();
                printer.print(resultSet, attributes, scanner);

            }catch(SQLException e){
                e.printStackTrace(System.out);
            }
    }

    public void runClubMin(String argument){
        int num;

        try{
            num = Integer.parseInt(argument.trim());
        }catch(NumberFormatException nfe){
            System.out.println("Invalid number given, Please give a valid number");
            return;
        }

        if(num <= 0){
            System.out.println("Minimum players must be positive");
            return;
        }

        String sql = """
                SELECT c.ClubName, l.LeagueName, COUNT(*) AS NumPlayers
                FROM Player p
                JOIN Club c ON p.ClubID = c.ClubID
                JOIN League l ON c.LeagueID = l.LeagueID
                GROUP BY c.ClubName, l.LeagueName
                HAVING COUNT(*) >= ?
                ORDER BY NumPlayers DESC, c.ClubName
                """;

        String[] attributes = {"ClubName", "LeagueName", "NumPlayers"};

        try{
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, argument);

                ResultSet resultSet = preparedStatement.executeQuery();
                printer.print(resultSet, attributes, scanner);

            }catch(SQLException e){
                e.printStackTrace(System.out);
            }
    }

    public void runStatAbove(String argument1, String argument2){
        String sql = """
                SELECT p.Name, c.ClubName, n.CountryName, s.StatName, ps.Value
                FROM PlayerStat ps
                JOIN Player p ON ps.PlayerID = p.PlayerID
                JOIN Club c ON p.ClubID = c.ClubID
                JOIN Nation n ON p.NationID = n.NationID
                JOIN Stat s ON ps.StatID = s.StatID
                WHERE s.StatName = ? AND n.CountryName = ?
                AND ps.Value > (
                    SELECT AVG(ps2.Value * 1.0)
                    FROM PlayerStat ps2
                    JOIN Player p2 ON ps2.PlayerID = p2.PlayerID
                    JOIN Nation n2 ON p2.NationID = n2.NationID
                    JOIN Stat s2 ON ps2.StatID = s2.StatID
                    WHERE s2.StatName = ? AND n2.CountryName = ?
                )
                ORDER BY ps.Value DESC, p.Name
                """;

        String[] attributes = {"PlayerName", "ClubName", "Country", "StatName", "Value"};

        try{
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, argument1);
            preparedStatement.setString(2, argument2);
            preparedStatement.setString(3, argument1);
            preparedStatement.setString(4, argument2);

            ResultSet resultSet = preparedStatement.executeQuery();
            printer.print(resultSet, attributes, scanner);
        }catch(SQLException e){
            e.printStackTrace(System.out);
        }
    }

    public boolean hasConnection(){
        return this.connection != null;
    }
}
