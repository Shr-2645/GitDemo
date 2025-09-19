package exception;

//custom user defined exception
public class InvalidVoterException extends Exception {

    public InvalidVoterException(String message) {
        super(message);
    }

}
