package com.spire.presentation;

public class DocumentReadException extends Exception {
   public DocumentReadException() {
   }

   public DocumentReadException(String s) {
      super(s);
   }

   public DocumentReadException(String s, Exception exception) {
      super(s, exception);
   }
}
