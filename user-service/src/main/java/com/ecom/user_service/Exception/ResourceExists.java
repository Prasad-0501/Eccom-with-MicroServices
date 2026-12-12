package com.ecom.user_service.Exception;

import javax.swing.text.html.HTMLDocument;

public class ResourceExists extends RuntimeException {

    public ResourceExists(String msg){
        super(msg);
    }
}
