import java.util.Arrays;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        int rows=3,coulumns=3;
        char[][] grid=creatrGrid(rows,coulumns);
        Arrays.fill(grid[0],' ');
        Arrays.fill(grid[1],' ');
        Arrays.fill(grid[2],' ');
        System.out.println("\n********** WELCOME **********");
        
         statrGame(grid);
    }
         
    public static void statrGame(char[][] grid) {
         boolean winner=false;
         char currentPlayer='X';
         while (!winner) {
             boolean move= player(grid, currentPlayer);
             checkWinner(grid);
             if (!move) {
                continue;
             }  
             
             currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
         }
    }  
    public static void checkWinner(char[][] grid){
       int counX=0;
       int counO=0;
        
        //horizontal
        for(int i=0;i<3;i++)
        {
           for(int j=0;j<3;j++)
           {
             if (grid[i][j]=='X') {
                 counX++;
             }
             else if (grid[i][j]=='O') {
                counO++;
             }
              
           }
            if (counX == 3) {
                displayGrid(grid);
                System.out.println("\nX is winner");
                System.exit(0);
            } else if ( counO == 3) {
                displayGrid(grid);
                System.out.println("\nO is winner");
                System.exit(0);
            }

            counX = 0;
            counO = 0;
        }
        //vertical
         // vertical winner check
        counX = 0;
        counO = 0;

        for (int j = 0; j <= 2; j++) {
            for (int i = 0; i <= 2; i++) {
                if (grid[i][j] == 'X') {
                    counX++;
                } else if (grid[i][j] == 'O') {
                    counO++;
                }
            }

            if ( counX == 3) {
                displayGrid(grid);
                System.out.println("\nX is winner");
                System.exit(0);
            } else if (counO == 3) {
                displayGrid(grid);
                System.out.println("\nO is winner");
                System.exit(0);
            }

            counX = 0;
            counO = 0;
        }

        // diagonal conditions
        if ((grid[0][0] == 'X' && grid[1][1] == 'X' && grid[2][2] == 'X')
                || (grid[0][2] == 'X' && grid[1][1] == 'X' && grid[2][0] == 'X')) {
            displayGrid(grid);
            System.out.println("\nX is winner");
            System.exit(0);
        }

        if ((grid[0][0] == 'O' && grid[1][1] == 'O' && grid[2][2] == 'O')
                || (grid[0][2] == 'O' && grid[1][1] == 'O' && grid[2][0] == 'O')) {
            displayGrid(grid);
            System.out.println("\nO is winner");
            System.exit(0);
        }

        // Draw check
        boolean grids = true;
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                if (grid[i][j] == ' ') {
                    grids = false;
                }
            }
        }

        if (grids == true) {
            System.out.println("\nITS A DRAW\n");
            System.exit(0);
        }
    }
    
    public static boolean checkResponse(char[][] grid,String response,char player)
    {
           int i=response.charAt(0)-65;
           int j=response.charAt(1)-49;
           if ((i>=0 && i<=2) &&(j>=0 && j<=2)) {
               if (grid[i][j]==' ') {
                   grid[i][j]=player;
                   return true;
               }
               else{
                System.out.println("\nresponse already submited\n");
                return false;
               }
           }else
           {
            System.out.println("Invald Response");
            return false;
           }
             
    }
    public static boolean player(char[][] grid,char player)
    {   
        displayGrid(grid);
        System.out.println();
        System.out.println("enter your move "+player+" : ");
        String response=new Scanner(System.in).next().toUpperCase();
        boolean check=checkResponse(grid,response,player);
        if (!check) {
            System.out.println("player "+player+" should get a chance");
            return false;
        }

       return true;

    }
    public static void displayGrid(char[][] grid)
    {
         for(int i=0;i<grid.length;i++)

            {
                for(int j=0;j<grid[i].length;j++)
                {
                    System.out.print(" "+grid[i][j]+" ");
                    if(j<2)
                    System.out.print("|");

                }
                System.out.println();
                if (i<2) {
                    System.out.println("-------------");
                }
            }
    }
    
    public static char[][] creatrGrid(int rows,int coulumns)
    {
            char grid[][]=new char[rows][coulumns];
            return grid;
    }
}
