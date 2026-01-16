import java.util.Scanner;
  
public class PhraseSolver {
  private Player player1;
  private Player player2;
  private Board gameBoard;
  private boolean solved;

  public PhraseSolver() {
    player1 = new Player();
    player2 = new Player();
    gameBoard = new Board();
    solved = false;
  }

  public void play() {
    Scanner sc = new Scanner(System.in);
    System.out.println("match start");
    Player playerNow = player1;

    while (!solved) {
      gameBoard.setLetterValue();
      System.out.println("Phrase: " + gameBoard.getSolvedPhrase());
      System.out.println("current letter val: " + gameBoard.getCurrentLetterValue());
      System.out.println("Player 1(" + player1.getName() + "): " + player1.getPoints() + " points");
      System.out.println("Player 2(" + player2.getName() + "): " + player2.getPoints() + " points");
      System.out.println(playerNow.getName() + ", it is your turn.");


      String guess = "";
      boolean valid = false;
      while (!valid) {
        System.out.print("Guess a letter(capital or lowercase): ");
        String actual = sc.nextLine();
        if (actual.length() == 1 && Character.isLetter(actual.charAt(0))) {
          guess = actual.toLowerCase();
          valid = true;
        } 
        else {
          System.out.println("Invalid input. Please enter exactly one letter.");
        }
      }
      if (gameBoard.guessLetter(guess)) {
        System.out.println("gj, the letter '" + guess + "' is in the phrase.");
        int current = playerNow.getPoints();
        playerNow.setPoints(current + gameBoard.getCurrentLetterValue());
        if (!gameBoard.getSolvedPhrase().contains("_")) {
          solved = true;
        }
      } 
      else {
        System.out.println("Sorry, the letter '" + guess + "' is not in the phrase.");
      }
      if (playerNow == player1) {
        playerNow = player2;
      } 
      else {
        playerNow = player1;
      }
    }
    System.out.println("Phrase solved!");
    System.out.println("final phrase: " + gameBoard.getSolvedPhrase());
    System.out.println(player1.getName() + ": " + player1.getPoints() + " points");
    System.out.println(player2.getName() + ": " + player2.getPoints() + " points");

    if (player1.getPoints() > player2.getPoints()) {
      System.out.println("The winner is: " + player1.getName() + "!");
    } 
    else if (player2.getPoints() > player1.getPoints()) {
      System.out.println("The winner is: " + player2.getName() + "!");
    } 
    else {
    System.out.println("both players got the same amount of points so its a tie!");
    }
  }
}
