# TicTacToe-Game
import java.util.Scanner;
public class game{
   static String board[];
   static String turn;
    
     static void print(){
        System.out.println("|----|----|----|");
        System.out.println("|  "+board[0]+" |  "+board[1]+" | "+board[2]+"  |");
        System.out.println("|----|----|----|");
        System.out.println("|  "+board[3]+" |  "+board[4]+" | "+board[5]+"  |");
        System.out.println("|----|----|----|");
        System.out.println("|  "+board[6]+" |  "+board[7]+" |  "+board[8]+" |");
        System.out.println("|----|----|----|");
        
     }  
     static String win()
     {
        String line=null;
       
        for(int i=0;i<9;i++){
            switch(i){
              case 0:
              line=board[0]+board[4]+board[8];
              break;
              case 1:
              line=board[2]+board[4]+board[6];
              break;
              case 2:
              line=board[0]+board[1]+board[2];
              break;
              case 3:
              line=board[3]+board[4]+board[1];
              break;
              case 4:
              line=board[6]+board[7]+board[8];
              break;
              case 5:
              line=board[1]+board[3]+board[6];
              break;
              case 6:
              line=board[1]+board[4]+board[7];
              break;
              case 7:
              line=board[2]+board[5]+board[8];
              break;
            }
            if(line.equals("XXX"))
            return "X";
             if(line.equals("OOO"))
            return "O";

        }
        for(int i=0;i<9;i++){
            if(board[i].equals(String.valueOf(i+1)))
            break;
            else{
            if(i==8) return "withdraw";
            }

        }
        System.out.println("Now "+turn+" 's turn.\nEnter the position");
        return null;
     }

     public static void main(String args[])
     {
        Scanner s=new Scanner(System.in);
        turn="X";
        board=new String[9];
        for(int i=0;i<9;i++){
            board[i]=String.valueOf(i+1);
        }
        System.out.println("Welcome to Tic-Tac-Toe Game");
        print();
        System.out.println("X will play first. \nEnter the position to insert X:");
        String winner=null;
        while(winner==null)
        {
          int pos=s.nextInt();
          if(!(pos>0&&pos<=9))
          {
            System.out.println("Invalid position.\nRe-enter the position.");
            break;
          }
          if(board[pos-1].equals(String.valueOf(pos)))
          {
            board[pos-1]=turn;

            //toggle turn
            turn=turn.equals("X")?"O":"X";
            
            print();
            winner=win();

          }
          else{
            System.out.println("Position is already filled.Re-enter the position.");

          }

        }
        System.out.println("Congratulation Winner is "+winner);
    }
    
}
