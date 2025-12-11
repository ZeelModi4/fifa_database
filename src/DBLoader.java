import java.sql.*;
import java.io.*;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DBLoader {
    
    private Connection connection;

    public DBLoader(){

        connection = DBConnection.getConnection();
        if(connection == null){
            System.out.println("Connection to the database failed! Try Again!");
        }
    }
    
    private ArrayList<String[]> readCSVFiles(String path){

        ArrayList<String[]> tuples = new ArrayList<>();

        try{
            
            BufferedReader buffReader = new BufferedReader(new FileReader(path));

            String line = "";
            buffReader.readLine();

            while ((line = buffReader.readLine()) != null) {
                tuples.add(line.split(",", -1));
            }

            buffReader.close();

        }catch(Exception e){
            System.out.println("Error reading the csv files there must be a format issue in the csv file Pratham, please make sure to fix that");
        }

        return tuples;
    }

    public void createAllTables(){

        if(this.connection != null){

            try{

                String entireFile = new String(Files.readAllBytes(Paths.get("SQL/tables.sql")));

                String[] tables = entireFile.split(";");

                Statement statement = connection.createStatement();

                for(String table : tables){
                    table = table.trim();

                    if(table.length() > 0){
                        statement.execute(table + ";");
                    }
                }

                statement.close();

                System.out.println("All of the tables successfully created!");

            }catch(Exception e){
                System.out.println("Caught error creating all of the tables!");
            }
        }
    }

    public void dropAllTables(){
        
        if(this.connection != null){

            String[] tables = {"PlayerTrait", "PlayerStat", "Contract", "PlaysThis", "Trait", "Stat", "StatCategory", "Position", "Player", "Club", "League", "Nation"};
            try{

                Statement statement = connection.createStatement();

                for(String table : tables){
                    String sql = "IF OBJECT_ID('" + table + "', 'U') IS NOT NULL DROP TABLE " + table;
                    statement.execute(sql);
                }

                statement.close();
                System.out.println("All of the tables successfully dropped!");

            }catch(SQLException sqe){
                System.out.println("Caught error in dropping all of the tables!");
            }
        }
    }

    public void loadAllTables(){

        loadNation();
        loadLeague();
        loadClub();
        loadPosition();
        loadPlayer();
        loadPlaysThis();
        loadContract();
        loadStatCategory();
        loadStat();
        loadTrait();
        loadPlayerStat();
        loadPlayerTrait();

        System.out.println("All of the table data successfully loaded!");
    }

    public void repopulateDatabase(){

        dropAllTables();
        createAllTables();
        loadAllTables();

        System.out.println("Entire database repopulated successfully!");
    }

    public void loadNation(){

        ArrayList<String[]> tuples = readCSVFiles("Data/Nation.csv");

        try{

            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO Nation VALUES (?, ?)");

            for(String[] tuple : tuples){
                preparedStatement.setInt(1, Integer.parseInt(tuple[0]));
                preparedStatement.setString(2, tuple[1]);
                preparedStatement.addBatch();
            }

            preparedStatement.executeBatch();
            preparedStatement.close();
            System.out.println("All of the Nation table entries successfully loaded!");

        }catch(Exception e){
            System.out.println("Error loading all of the Nation table entries!");
        }
    }

    public void loadLeague(){

        ArrayList<String[]> tuples = readCSVFiles("Data/League.csv");

        try{

            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO League VALUES (?, ?, ?)");

            for(String[] tuple : tuples){
                preparedStatement.setInt(1, Integer.parseInt(tuple[0]));
                preparedStatement.setString(2, tuple[1]);
                preparedStatement.setInt(3, Integer.parseInt(tuple[2]));
                preparedStatement.addBatch();
            }

            preparedStatement.executeBatch();
            preparedStatement.close();
            System.out.println("All of the League table entries successfully loaded!");

        }catch(Exception e){
            System.out.println("Error loading all of the League table entries!");
        }
    }

    public void loadClub(){

        ArrayList<String[]> tuples = readCSVFiles("Data/Club.csv");

        try{

            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO Club VALUES (?, ?, ?)");

            for(String[] tuple : tuples){
                preparedStatement.setInt(1, Integer.parseInt(tuple[0]));
                preparedStatement.setString(2, tuple[1]);
                preparedStatement.setInt(3, Integer.parseInt(tuple[2]));
                preparedStatement.addBatch();
            }

            preparedStatement.executeBatch();
            preparedStatement.close();
            System.out.println("All of the Club table entries successfully loaded!");

        }catch(Exception e){
            System.out.println("Error loading all of the Club table entries!");
        }
    }

    public void loadPosition(){

        ArrayList<String[]> tuples = readCSVFiles("Data/Position.csv");

        try{

            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO Position VALUES (?, ?)");

            for(String[] tuple : tuples){
                preparedStatement.setInt(1, Integer.parseInt(tuple[0]));
                preparedStatement.setString(2, tuple[1]);
                preparedStatement.addBatch();
            }

            preparedStatement.executeBatch();
            preparedStatement.close();
            System.out.println("All of the Position table entries successfully loaded!");

        }catch(Exception e){
            System.out.println("Error loading all of the Position table entries!");
        }
    }

    public void loadPlayer() {

        ArrayList<String[]> tuples = readCSVFiles("Data/Player.csv");

        if (connection == null) {
            System.out.println("No connection available for Player.");
            return;
        }

        try {

            String sql =
                "INSERT INTO Player (" +
                "  PlayerID, Name, DOB, Height, Weight, PreferredFoot, " +
                "  InternationalReputation, SkillMoves, WeakFootRating, NationID, ClubID" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            boolean oldAutoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);

            int batchSize = 10000;
            int count = 0;

            System.out.println("The Player data is loading, please wait...");

            for (String[] tuple : tuples) {

                if (tuple.length < 11) {
                    continue;
                }

                try {
                    // PlayerID
                    preparedStatement.setInt(1, Integer.parseInt(tuple[0].trim()));

                    preparedStatement.setString(2, tuple[1]);
                    preparedStatement.setString(3, tuple[2]);

                    preparedStatement.setBigDecimal(4, new java.math.BigDecimal(tuple[3].trim()));
                    preparedStatement.setBigDecimal(5, new java.math.BigDecimal(tuple[4].trim()));

                    preparedStatement.setString(6, tuple[5]);

                    // IntReputation, SkillMoves, WeakFootRating, NationID
                    preparedStatement.setInt(7, Integer.parseInt(tuple[6].trim()));
                    preparedStatement.setInt(8, Integer.parseInt(tuple[7].trim()));
                    preparedStatement.setInt(9, Integer.parseInt(tuple[8].trim()));
                    preparedStatement.setInt(10, Integer.parseInt(tuple[9].trim()));

                    // ClubID can be null / #N/A
                    Integer clubId = checkNull(tuple[10]);
                    if (clubId == null) {
                        preparedStatement.setNull(11, java.sql.Types.INTEGER);
                    } else {
                        preparedStatement.setInt(11, clubId);
                    }

                    preparedStatement.addBatch();
                    count++;

                    if (count % batchSize == 0) {
                        preparedStatement.executeBatch();
                    }

                } catch (SQLException e) {
                    e.printStackTrace(System.out);
                }
            }

            //remaining rows
            preparedStatement.executeBatch();
            connection.commit();
            preparedStatement.close();

            connection.setAutoCommit(oldAutoCommit);

            System.out.println("All of the Player table entries successfully loaded!");

        } catch (Exception e) {
            System.out.println("Error loading all of the Player table entries!");
            e.printStackTrace(System.out);
            try {
                connection.rollback();
            } catch (Exception ignore) {
                System.out.println("Error in the connection in the loadPlayer method!");
            }

            try {
                connection.setAutoCommit(true);
            } catch (Exception ignore) {
                System.out.println("Error in the connection in the loadPlayer method!");
            }
        }
    }

    public void loadPlaysThis() {

        ArrayList<String[]> tuples = readCSVFiles("Data/PlaysThis.csv");

        if (connection == null) {
            System.out.println("No connection available for PlaysThis.");
            return;
        }

        try {

            String sql = "INSERT INTO PlaysThis VALUES (?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            boolean oldAutoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);

            int batchSize = 10000;
            int count = 0;

            System.out.println("The PlaysThis data is loading, please wait...");

            for (String[] tuple : tuples) {

                if (tuple.length < 2) {
                    continue;
                }

                try {
                    preparedStatement.setInt(1, Integer.parseInt(tuple[0].trim())); // PlayerID
                    preparedStatement.setInt(2, Integer.parseInt(tuple[1].trim())); // PositionID
                    preparedStatement.addBatch();
                    count++;

                    if (count % batchSize == 0) {
                        preparedStatement.executeBatch();
                    }

                } catch (NumberFormatException nfe) {
                    System.out.println("Error in PlayThis load method!");
                }
            }

            // flush remaining rows
            preparedStatement.executeBatch();
            connection.commit();
            preparedStatement.close();

            // restore auto-commit
            connection.setAutoCommit(oldAutoCommit);

            System.out.println("All of the PlaysThis table entries successfully loaded!");

        } catch (Exception e) {
            System.out.println("Error loading all of the PlaysThis table entries!");
            e.printStackTrace(System.out);
            try {
                connection.rollback();
            } catch (Exception ex) {
                System.out.println("Exception in loadPlayThis method!");
            }

            try {
                connection.setAutoCommit(true);
            } catch (Exception exce) {
                System.out.println("Exception in loadPlayThis method in autoCommit");
            }
        }
    }


    public void loadContract() {

        ArrayList<String[]> tuples = readCSVFiles("Data/Contract.csv");

        try {
            String sql = "INSERT INTO Contract VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            for (String[] row : tuples) {

                if (row.length != 6) {
                    continue;
                }

                try {

                    // PlayerID
                    preparedStatement.setInt(1, Integer.parseInt(row[0]));

                    // ClubID
                    preparedStatement.setInt(2, Integer.parseInt(row[1]));

                    // JoinDate
                    if (row[2].trim().isEmpty()){
                        preparedStatement.setNull(3, java.sql.Types.DATE);
                    } else {
                        preparedStatement.setDate(3, java.sql.Date.valueOf(row[2]));
                    }

                    // ValidUntil
                    if (row[3].trim().isEmpty()){
                        preparedStatement.setNull(4, java.sql.Types.DATE);
                    } else {
                        preparedStatement.setDate(4, java.sql.Date.valueOf(row[3]));
                    }

                    // ReleaseClause
                    if (row[4].trim().isEmpty()){
                        preparedStatement.setNull(5, java.sql.Types.INTEGER);
                    } 
                    else {
                        preparedStatement.setInt(5, Integer.parseInt(row[4]));

                    }
                    // TeamJerseyNum
                    if (row[5].trim().isEmpty()) {
                        preparedStatement.setNull(6, java.sql.Types.INTEGER);
                    }
                    else {
                        preparedStatement.setInt(6, Integer.parseInt(row[5]));
                    }

                    preparedStatement.addBatch();

                } catch (Exception e) {
                    System.out.println("Skipping malformed row: " + String.join(",", row));
                }
            }

            preparedStatement.executeBatch();
            preparedStatement.close();
            System.out.println("All of the Contract table entries successfully loaded!");

        } catch (Exception e) {
            System.out.println("Error loading Contract table!");
            e.printStackTrace();
        }
    }

    public void loadStatCategory(){

        ArrayList<String[]> tuples = readCSVFiles("Data/StatCategory.csv");

        try{

            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO StatCategory VALUES (?, ?)");

            for(String[] tuple : tuples){
                preparedStatement.setInt(1, Integer.parseInt(tuple[0]));
                preparedStatement.setString(2, tuple[1]);
                preparedStatement.addBatch();
            }

            preparedStatement.executeBatch();
            preparedStatement.close();
            System.out.println("All of the StatCategory table entries successfully loaded!");

        }catch(Exception e){
            System.out.println("Error loading all of the StatCategory table entries!");
        }
    }

    public void loadStat(){

        ArrayList<String[]> tuples = readCSVFiles("Data/Stat.csv");

        try{

            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO Stat VALUES (?, ?, ?)");

            for(String[] tuple : tuples){
                preparedStatement.setInt(1, Integer.parseInt(tuple[0]));
                preparedStatement.setString(2, tuple[1]);
                preparedStatement.setInt(3, Integer.parseInt(tuple[2]));
                preparedStatement.addBatch();
            }

            preparedStatement.executeBatch();
            preparedStatement.close();
            System.out.println("All of the Stat table entries successfully loaded!");

        }catch(Exception e){
            System.out.println("Error loading all of the Stat table entries!");
        }
    }

    public void loadTrait(){

        ArrayList<String[]> tuples = readCSVFiles("Data/Trait.csv");

        try{

            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO Trait VALUES (?, ?)");

            for(String[] tuple : tuples){
                preparedStatement.setInt(1, Integer.parseInt(tuple[0]));
                preparedStatement.setString(2, tuple[1]);
                preparedStatement.addBatch();
            }

            preparedStatement.executeBatch();
            preparedStatement.close();
            System.out.println("All of the Trait table entries successfully loaded!");

        }catch(Exception e){
            System.out.println("Error loading all of the Trait table entries!");
        }
    }

    public void loadPlayerStat() {

    ArrayList<String[]> tuples = readCSVFiles("Data/PlayerStat.csv");

    if (connection == null) {
        System.out.println("No connection available for PlayerStat.");
        return;
    }

    try {

        String sql = "INSERT INTO PlayerStat VALUES (?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        boolean oldAutoCommit = connection.getAutoCommit();
        connection.setAutoCommit(false);

        int batchSize = 5000;  
        int count = 0;

        System.out.println("\nThe PlayerStat data is loading, Please Wait......");
        for (String[] tuple : tuples) {

            
            if (tuple.length < 2) {
                continue;
            }

            try {
                preparedStatement.setInt(1, Integer.parseInt(tuple[0])); // PlayerID
                preparedStatement.setInt(2, Integer.parseInt(tuple[1])); // StatID
                preparedStatement.setInt(3, Integer.parseInt(tuple[2])); // Value
                preparedStatement.addBatch();
                count++;

                // every batchSize rows, send to DB
                if (count % batchSize == 0) {
                    preparedStatement.executeBatch();
                }

            } catch (NumberFormatException nfe) {
                System.out.println("Exception thrown while adding entries in PlayerStat table");
            }
        }

        preparedStatement.executeBatch();
        connection.commit();
        preparedStatement.close();

        connection.setAutoCommit(oldAutoCommit);

        System.out.println("All of the PlayerStat table entries successfully loaded!");

    } catch (Exception e) {
        System.out.println("Error loading all of the PlayerStat table entries!");
        try {
            connection.rollback();
        } catch (Exception ex) {
            System.out.println("Error in loadPlayerStat while rollback");
        }

        try {
            connection.setAutoCommit(true);
        } catch (Exception exc) {
            System.out.println("Exception thrown in loadPlayerStat while setting the autoCommit back to true");
        }
    }
}


    public void loadPlayerTrait(){

        ArrayList<String[]> tuples = readCSVFiles("Data/PlayerTrait.csv");

        try{

            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO PlayerTrait VALUES (?, ?)");

            for(String[] tuple : tuples){
                preparedStatement.setInt(1, Integer.parseInt(tuple[0]));
                preparedStatement.setInt(2, Integer.parseInt(tuple[1]));
                preparedStatement.addBatch();
            }

            preparedStatement.executeBatch();
            preparedStatement.close();
            System.out.println("All of the PlayerTrait table entries successfully loaded!");

        }catch(Exception e){
            System.out.println("Error loading all of the PlayerTrait table entries!");
        }
    }

    private Integer checkNull(String value){
        if(value == null){
            return null;
        }

        String trim = value.trim();

        if(trim.isEmpty() || trim.equalsIgnoreCase("#N/A")){
            return null;
        }

        try{
            return Integer.parseInt(trim);
        }catch(NumberFormatException nfe){
            return null;
        }
    }
}