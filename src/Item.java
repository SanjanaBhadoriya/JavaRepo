public class Item extends LibraryItem implements Borrowable{

    private String author;

    public Item(String id, String title, boolean isAvailable, String author) {
        super(id, title, isAvailable);
        this.author=author;
    }

    @Override
    public void borrowItem(String userId) {
        try {
            if (isAvailable()) {
                System.out.println("Book is Borrowed by a user");
                setAvailable(false);
            } else {
                throw new BookNotAvailableException();
            }
        }
        catch (BookNotAvailableException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void returnItem(String userId) {
        try {
            if (userId == "1") {
                System.out.println("Book is Returned by user " + userId);
                setAvailable(true);
            } else {
                throw new InvalidReturnException();
            }
        }
        catch (InvalidReturnException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Id: "+getId()+" title: "+getTitle()+" author: "+author;
    }
}
