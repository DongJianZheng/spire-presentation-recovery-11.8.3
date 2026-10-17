package com.spire.presentation.packages;

public class sprhmo extends sprzbo {
   private static final String spr_u2031_ = "Parse error.";

   @sprtea
   public sprhmo(String s) {
      super(s);
   }

   @sprtea
   public sprhmo() {
      this("Parse error.");
   }

   @sprtea
   public sprhmo(Exception exception) {
      this("Parse error.", exception);
   }

   @sprtea
   public sprhmo(String s, Exception exception) {
      super(s, exception);
   }
}
