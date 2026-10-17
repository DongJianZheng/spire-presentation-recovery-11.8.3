package com.spire.presentation.packages;

@sprisa
public class sprkfja extends ClassCastException {
   private static final String spr_u2031_ = "Specified cast is not valid.";

   public sprkfja(String s) {
      super(s);
   }

   public sprkfja() {
      super("Specified cast is not valid.");
   }

   public Throwable spr_u2156__u252E_/* $VF was: spr⅖┮ */() {
      return this.getCause();
   }

   public sprkfja(String s, Throwable throwable) {
      super(s);
      super.initCause(throwable);
   }
}
