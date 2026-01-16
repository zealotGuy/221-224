import java.util.Scanner;
public class Player
{
  private String name;
  private int points;
  public Player(){
    Scanner sc = new Scanner(System.in);
    String inputName = "";
    while (true)
    {
      System.out.println("Enter Your Name (letters and spaces only):");
      inputName = sc.nextLine().trim();
      if (inputName.length() > 0 && inputName.matches("[A-Za-z ]+"))
      {
        break;
      }
      System.out.println("Invalid name. Please use letters and spaces only.");
    }
    name = inputName;
    points = 0;
    System.out.println("Welcome " + name);
  }
  public Player(String inputName){
    name = inputName;
    points = 0;
    System.out.println("Welcome " + name);
  }
  public String getName() {
    return name;
  }
  public int getPoints() {
    return points;
  }
  public void setPoints(int points) {
    this.points = points;
  }
}
