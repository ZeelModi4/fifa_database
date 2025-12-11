import java.sql.*;
import java.util.Scanner;

public class FifaInterface {

    private Connection connection;
    private Queries queries;
    private Printer printer;
    private Scanner scanner;

    public FifaInterface(){
        this.printer = new Printer();
        this.scanner = new Scanner(System.in);
        this.connection = DBConnection.getConnection();

        if(connection == null){
            System.out.println("Not able to connect to the database try again!");
            return;
        }
        this.queries = new Queries(connection, printer, scanner);
    }

    public void run(){
        String input = "";

        while (!input.equals("7")) {

            printMenu();

            System.out.print("Enter your Choice: ");
            input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    printQuery();
                    break;
                
                case "2":
                    runQuery();
                    break;
                
                case "3":
                    printEntityDescriptions();
                    break;

                case "4":
                    printHelp();
                    break;

                case "5":
                    deleteAllData();
                    break;

                case "6":
                    populateDatabase();
                    break;

                case "7":
                    System.out.println("Quitting the Program....");
                    break;

                default:
                    System.out.println("Invalid Input, Please Try Again!");
                    break;
            }
        }
    }

    private void printMenu() {
        System.out.println("====================# MAIN MENU #====================");
        System.out.println("1. View all queries");
        System.out.println("2. Run a query");
        System.out.println("3. View entity descriptions");
        System.out.println("4. Help");
        System.out.println("5. Delete All Data");
        System.out.println("6. Repopulate Database");
        System.out.println("7. Quit Program");
        System.out.println("------------------------------------------------------");
    }

    private void printHelp() {
        
	String helpStr =
            "================ HELP / INSTRUCTIONS ================\n" +
            "\n" +
            "WHAT THIS INTERFACE DOES\n" +
            "  - Run all predefined database queries (q1, q2, ..., notraits, noclubs, etc.).\n" +
            "  - View Players, Clubs, Nations, Leagues, Positions, Stats, Traits.\n" +
            "  - Display results in formatted ASCII tables with pagination.\n" +
            "\n" +
            "IF YOU ARE STUCK ON A QUERY\n" +
            "  - If you do not remember the query ID (e.g., q1, q2, notraits, noclubs):\n" +
            "      1) Return to the main menu.\n" +
            "      2) Choose option 1: \"View Query List\".\n" +
            "      3) Read the list to see:\n" +
            "           • The query ID (e.g., q1, q2, notraits, noclubs).\n" +
            "           • Any required input format (e.g., topn <n>).\n" +
            "      4) Note the exact ID and, if needed, the input pattern.\n" +
            "      5) Choose option 2: \"Run a Query\" and enter the input exactly as shown.\n" +
            "\n" +
            "  - For queries that show a pattern like: topn <n>\n" +
            "      • Replace <n> with a number, e.g.  topn 10  to see the top 10.\n" +
            "      • Do NOT type the angle brackets. \"topn 10\" is valid, \"topn <10>\" is not.\n" +
            "      • Just typing \"topn\" without a number will be rejected as invalid input.\n" +
            "\n" +
            "HOW TO NAVIGATE\n" +
            "  - At any menu, type the number beside an option and press Enter.\n" +
            "  - Follow on-screen prompts when a query requires extra input.\n" +
            "  - Invalid input will show an error message and reprint the menu.\n" +
            "\n" +
            "READING RESULTS\n" +
            "  - Large result sets are shown page-by-page (pagination).\n" +
            "  - Long text values may be shortened with \"...\".\n" +
            "======================================================";

	System.out.println("\n" + helpStr + " \n\n");

    }

    private void runQuery() {
        System.out.print("Enter the query command that you want to run: ");
        String input = scanner.nextLine().trim();
        String[] parts;

        if(input.isEmpty()){
            System.out.println("Invalid Input Need Help Then Press '4'");
        } 
        else{
            parts = input.split("\\s+");

            if(parts.length == 1){

                switch (input) {
                    case "q1":
                        queries.runq1();
                        break;

                    case "q2":
                        queries.runq2();
                        break;

                    case "q3":
                        queries.runq3();
                        break;

                    case "q4":
                        queries.runq4();
                        break;

                    case "q5":
                        queries.runq5();
                        break;

                    case "q6":
                        queries.runq6();
                        break;

                    case "q7":
                        queries.runq7();
                        break;

                    case "q8":
                        queries.runq8();
                        break;

                    case "q9":
                        queries.runq9();
                        break;

                    case "q10":
                        queries.runq10();
                        break;

                    case "q11":
                        queries.runq11();
                        break;

                    case "notrait":
                        queries.runNoTrait();
                        break;

                    case "clubs":
                        queries.runClubs();
                        break;

                    case "players":
                        queries.runPlayers();
                        break;

                    case "nations":
                        queries.runNations();
                        break;

                    case "positions":
                        queries.runPositions();
                        break;

                    case "traits":
                        queries.runTraits();
                        break;

                    case "stats":
                        queries.runStats();
                        break;

                    case "contracts":
                        queries.runContracts();
                        break;

                    case "posskill":
                        queries.runPossKill();
                        break;

                    default:
                        System.out.println("Invalid Input Need Help Then Press 4");
                        break;

                }
            } else if (parts.length == 2) {

                String argument = parts[1];
                switch (parts[0]) {
                    case "topn":
                        queries.runTopN(argument);
                        break;
                    case "country":
                        queries.runCountry(argument);
                        break;
                    case "league":
                        queries.runLeague(argument);
                        break;
                    case "clubmin":
                        queries.runClubMin(argument);
                        break;

                    default:
                        System.out.println("Invalid Input Need Help Then Press 4");
                        break;
                }
            } else if (parts.length == 3 && parts[0].equals("statabove")){
                queries.runStatAbove(parts[1], parts[2]);
            }else {
                System.out.println("Invalid Input Need Help Then Press 4");
            }
        }
    }

    private void printQuery() {
        System.out.println("================================# FIFA Player Database #================================");
        System.out.println("Complex Queries");
        // Complex Queries
        System.out.println("q1  - Country's player with the highest skill moves");
        System.out.println("q2  - Club with most diverse player nationalities");
        System.out.println("q3  - Nations whose players all play in one league");
        System.out.println("q4  - Players whose traits exceed club average");
        System.out.println("q5  - League with highest average international reputation");
        System.out.println("q6  - Players whose skill moves exceed league average");
        System.out.println("q7  - Top 5 players by international reputation");
        System.out.println("q8  - Compare nations by average height and weight");
        System.out.println("q9  - Players with contracts expiring before 2025");
        System.out.println("q10 - Leagues ranked by average release clause");
        System.out.println("q11 - Foot preference count per league (left vs right)");
        System.out.println("\nBasic Queries:");
        // Basic Queries
        System.out.println("notrait   - Players who do not have any traits");
        System.out.println("clubs     - List all clubs with their leagues");
        System.out.println("players   - Display basic player details");
        System.out.println("nations   - Display all nations");
        System.out.println("positions - List all positions");
        System.out.println("traits    - List all player traits");
        System.out.println("stats     - List all stats and their categories");
        System.out.println("contracts - Display all player contracts w/ clubs");
        System.out.println("posskill  - Highest skill players for each position");
        System.out.println("\nInteractive Queries");
        // Interactive Queries (your 5 input-based)
        System.out.println("topn <N>          - Top N players by reputation");
        System.out.println("country <name>    - Players from a given country");
        System.out.println("league <name>     - Players in a given league");
        System.out.println("clubmin <number>  - Clubs with at least X players");
        System.out.println("statabove <statname> <countryname>  - Players with given stat above average from a given country");
        System.out.println("===========================================================================================\n");
    }

private void printEntityDescriptions() {
    System.out.println("=========== DATABASE ENTITY GUIDE ===========");
    System.out.println();
    
    System.out.println("CORE ENTITIES");
    System.out.println("-------------");
    printEntity(
        "Nation",
        "Stores countries.",
        "Used as the nationality for players."
    );

    printEntity(
        "League",
        "Stores leagues / competitions.",
        "Attributes: name, LeagueRank (tier/quality indicator)."
    );

    printEntity(
        "Club",
        "Stores club information.",
        "Each club belongs to exactly one league via LeagueID."
    );

    printEntity(
        "Player",
        "Stores player profiles.",
        "Personal: name, date of birth (DOB).",
        "Physical: height, weight, preferred foot.",
        "Ratings: InternationalReputation, SkillMoves, WeakFootRating.",
        "Links: belongs to one Nation and one Club."
    );

    System.out.println();
    System.out.println("LOOKUP / ATTRIBUTE TABLES");
    System.out.println("-------------------------");
    printEntity(
        "Position",
        "Stores playing positions (e.g., GK, CB, CM, ST).",
        "Each position has a unique ID and a name (PosName)."
    );

    printEntity(
        "StatCategory",
        "Groups stats into logical categories.",
        "Examples: Physical, Shooting, Passing, etc."
    );

    printEntity(
        "Stat",
        "Defines individual statistics (e.g., Pace, Strength, Vision).",
        "Each stat belongs to one StatCategory via StatCateID."
    );

    printEntity(
        "Trait",
        "Stores qualitative player traits.",
        "Examples: Leadership, Flair, Injury Prone."
    );

    System.out.println();
    System.out.println("RELATIONSHIP (MANY-TO-MANY / LINK) TABLES");
    System.out.println("-----------------------------------------");
    printEntity(
        "PlaysThis",
        "Link: Player ↔ Position.",
        "Each row = a player can play a specific position.",
        "Implements many-to-many between Player and Position."
    );

    printEntity(
        "Contract",
        "Link: Player ↔ Club with contract details.",
        "Attributes: JoinDate, ValidUntil, ReleaseClause, LoanedFrom, TeamJerseyNum.",
        "Composite key: (PlayerID, ClubID)."
    );

    printEntity(
        "PlayerStat",
        "Link: Player ↔ Stat.",
        "Each row stores the numeric value of a stat for a player.",
        "Example: Player X has Pace = 89."
    );

    printEntity(
        "PlayerTrait",
        "Link: Player ↔ Trait.",
        "Each row assigns a trait to a player.",
        "Implements many-to-many between Player and Trait."
    );

    System.out.println();
    System.out.println("===========================================\n");
}

/**
 * Prints an entity name and a list of short description lines
 * in a clean, aligned, user-friendly format.
 */
private void printEntity(String name, String... lines) {
    System.out.printf("  %-12s%n", name);  // entity name on its own line
    for (String line : lines) {
        System.out.printf("      • %s%n", line);
    }
    System.out.println();
}

    private void populateDatabase(){
        System.out.println("Repopulating the Database....");
        DBLoader loader = new DBLoader();
        loader.repopulateDatabase();
    }

    private void deleteAllData(){
        System.out.println("Deleting all of the Data....");
        DBLoader loader = new DBLoader();
        loader.dropAllTables();
    }
}
