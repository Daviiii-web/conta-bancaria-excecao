package exceptions;

import entities.Account;

public class BusinessException extends RuntimeException {

    public BusinessException(String msg){
        super(msg);
    }
}
