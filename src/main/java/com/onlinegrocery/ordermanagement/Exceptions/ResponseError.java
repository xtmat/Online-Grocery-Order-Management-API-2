package com.onlinegrocery.ordermanagement.Exceptions;

import java.time.LocalDateTime;

public record ResponseError (String message, int status, LocalDateTime timeStamp, String pathUri ) {
    
}
