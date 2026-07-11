public class learning {
    String name;
    int roll_number;

   public void printdata(){
       System.out.println(name);
       System.out.println(roll_number);
   }
    public static void main(String[]args){
        learning sub = new learning();
        sub.name = "english";
        sub.roll_number = 155;
        System.out.println(sub.name);
        sub.printdata();


    }
}
