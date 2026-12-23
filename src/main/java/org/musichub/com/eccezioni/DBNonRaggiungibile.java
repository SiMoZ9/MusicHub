package org.musichub.com.eccezioni;

import java.io.Serial;

public class DBNonRaggiungibile extends Exception {

  @Serial
  private static final long serialVersionUID = 2L;

  public DBNonRaggiungibile(String message){
    super(message);
  }

  public DBNonRaggiungibile(String message, Throwable cause){
    super(message, cause);
  }

}
