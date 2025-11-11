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
                System.out.println("Book is Available");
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
                System.out.println("Book Returned by user " + userId);
            } else {
                throw new InvalidReturnException();
            }
        }
        catch (InvalidReturnException e){
            System.out.println(e.getMessage());
        }
    }

}
