package Exceptions;

public class InvalidAgeException extends Exception{
    public InvalidAgeException(){
        super("Invalid Age for the election , must be greater than atleast 18 ");
    }
}
