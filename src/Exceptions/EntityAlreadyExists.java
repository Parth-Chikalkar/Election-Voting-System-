package Exceptions;

public class EntityAlreadyExists extends Exception{
    public EntityAlreadyExists () {
        super("Entity already exists that you are trying to add");
    }
}
