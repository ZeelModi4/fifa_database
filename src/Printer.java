import java.sql.*;
import java.util.Scanner;

public class Printer {

    private static final int PAGE_SIZE = 25;
    private static final int COL_WIDTH = 23;

    public void print(ResultSet resultSet, String[] attributes, Scanner scanner){

        if(resultSet == null || attributes == null || attributes.length == 0){
            System.out.println("Error No data to display");
            return;
        }

        int numColumns = attributes.length;
        String colFormat = giveMeColFormat(numColumns);

        try{

            System.out.println("===============================================================");
            System.out.format(colFormat, (Object [])attributes);
            System.out.println();

            if(!resultSet.next()){
                System.out.println("No results found for this query !\n");
                return;
            }

            int numRows = 0;

            for(int i = 0; i < numColumns * (COL_WIDTH + 1); i++){
                System.out.print("-");
            }

            System.out.println();

            //Pagination
            String input = "";
            do{

                if(numRows > 0 && numRows % PAGE_SIZE == 0){
                    System.out.println("\n----Showing " + PAGE_SIZE + " rows. Press Enter for more or Press q to quit.----");
                    input = scanner.nextLine();
                    if(input.equalsIgnoreCase("q")){
                        return;
                    }

                    System.out.println("===============================================================");
                    System.out.format(colFormat, (Object[])attributes);

                    System.out.println();

                    for(int i = 0; i < numColumns * (COL_WIDTH + 1); i++){
                        System.out.print("-");
                    }

                    System.out.println();
                }

                String[] array = new String[numColumns];
                for(int i = 0; i < numColumns; i++){
                    String word = resultSet.getString(i + 1);

                    if(word == null){
                        word = "";
                    }

                    if(word.length() > COL_WIDTH){
                        word = word.substring(0, COL_WIDTH - 3);
                    }

                    array[i] = word;
                }

                System.out.format(colFormat, (Object[])array);
                System.out.println();
                numRows++;

            }while(resultSet.next());

            System.out.println("---------------------------------------------------------------");
            System.out.println("End Of Records\n");
            
        }catch(SQLException e){
            e.printStackTrace(System.out);
        }
    }

    private String giveMeColFormat(int numColumns){

        String postions = "";

        for(int i = 0; i < numColumns; i++){
            postions += "%-" + COL_WIDTH + "s";
            if(i < numColumns - 1){
                postions += " ";
            }
        }
        return postions;
    }
}
