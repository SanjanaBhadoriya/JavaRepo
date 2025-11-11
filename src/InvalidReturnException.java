
public class InvalidReturnException extends RuntimeException{
    @Override
    public String getMessage(){
        return "Invalid User trying to return the Book";
    }
}
