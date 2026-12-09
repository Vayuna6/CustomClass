public class WubbleDaycare{
   //instance variables 
   private String name;
   private int numbOfWubbles;
   private String WubbleCloseTime;
   private boolean beenFed;
   private int amountOfFood;
   private double budget;
   private int numbToys;
   private Wubble Jana;
   public static int numDayCare = 0;

   
   //constructor
   public WubbleDaycare (String name, int numbOfWubbles, String WubbleCloseTime, boolean beenFed) {
      this.name = name;
      this.numbOfWubbles = numbOfWubbles;
      this.WubbleCloseTime = WubbleCloseTime;
      this.beenFed = beenFed;
      this.amountOfFood = amountOfFood;
      this.budget = budget;
      this.numbToys = numbToys;
      numDayCare++;
   } 
   public WubbleDaycare() {
      name = "Wibbly Wobbly";
      numbOfWubbles = 50;
      WubbleCloseTime = "4:30 pm";
      beenFed = true; 
      numDayCare++;
      }
      
      public WubbleDaycare (String name, int numbOfWubbles){
      this.name = name;
      this.numbOfWubbles = numbOfWubbles;
      numDayCare++;
      }
   
   //method
   public int WubbleDropOff(int amountDropOff) {
      numbOfWubbles++;
      System.out.println(name + "has recieved anouther Wubble! The daycare now has" + numbOfWubbles + "wubbles!");
     //PROTECT THE WUBBLES FROM EXTCINTION PLEASE!!!!
      return numbOfWubbles;
      }
      public void FeedWubbles() {
         if (beenFed == false){
          amountOfFood-= numbOfWubbles*2;
          System.out.println("Wubbles have all been fed");
          System.out.println("You have" + amountOfFood + " grams left");
      }
      }
      
      public void buyFood (double gramsOfFood) {
      amountOfFood += gramsOfFood;
      budget -= gramsOfFood;
      System.out.println("You have spent $ " + gramsOfFood* 0.5 + " you now have " + budget);
      
      }
      public void wubblePickedUp (int amountPickedUp){
      numbOfWubbles -= amountPickedUp;
      System.out.println("There are now " + numbOfWubbles + " in your daycare");
      
      }
      
      public void buyToysForWubble () {
      budget-= numbToys*5;
      System.out.println("You bought " + numbToys + " toys for the wubbles to play with");
      System.out.println("You now have $" + budget + " left in the budget");
      }
      
      public static void printDaycares() {
      System.out.println("You have 10 daycares");
      }
      
      public String toString() {
      return name + " " + numbOfWubbles + " " + WubbleCloseTime + " " + beenFed + " " + amountOfFood + " " + budget + " " + numbToys;
            
      }
      
      public static void daycareReglations (){
      System.out.println("1. Employee to wubbble ratio should be 1:15");
      System.out.println("2. All Wubbles are supervised at all times");
      System.out.println("3. Facilites must be cleaned every night");

      }

      
      //getter
      public int getNumWubbles() {
      return numbOfWubbles;
      }
      
      // setter
      public void setCloseTime(String closeTime){
      this.WubbleCloseTime = closeTime;
      }
      
      
      
      
}
    
