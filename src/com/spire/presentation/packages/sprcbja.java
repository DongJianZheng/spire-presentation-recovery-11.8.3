package com.spire.presentation.packages;

public class sprcbja extends sprmpca {
   private static final String spr_u201D_ = "GenericInvalidData";
   private static final String spr_u2031_ = "Found invalid data while decoding";

   public sprcbja(String s, Throwable throwable) {
      super(s, throwable);
   }

   public sprcbja() {
      super("Found invalid data while decoding");
   }

   public sprcbja(String s) {
      super(s);
   }
}
