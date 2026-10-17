package com.spire.presentation;

public class DocumentUnkownFormatException extends DocumentReadException {
   public DocumentUnkownFormatException(String s, Exception exception) {
      super(s, exception);
   }

   public DocumentUnkownFormatException(String s) {
      super(s);
   }

   public DocumentUnkownFormatException() {
   }
}
