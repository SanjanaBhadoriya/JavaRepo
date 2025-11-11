import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    Scanner sc = new Scanner(System.in);
    ArrayList<Item> items = new ArrayList<>();

    public void addItem(){
        System.out.println("Enter item id: ");
        String id = sc.nextLine();
        sc.next();

        System.out.println("Enter title: ");
        String title = sc.nextLine();
        sc.next();

        System.out.println("Enter author: ");
        String author = sc.nextLine();
        sc.next();

        items.add(new Item("12","Power of mind", true, "Ruhi Verma"));

    }

    public void findItemById(String userId){

       for(Item item: items){
           if(item.getId().equals(userId)){
               System.out.println(item);
           }else{
               System.out.println("Item not found");
           }
       }

    }

    public void displayItems(){

        for(Item item: items){
            System.out.println(item);
        }
    }

}
