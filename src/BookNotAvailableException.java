
public class BookNotAvailableException extends RuntimeException {

    @Override
    public String getMessage(){
        return "Book Not Available..";
    }

}
