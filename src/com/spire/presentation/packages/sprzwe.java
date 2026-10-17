package com.spire.presentation.packages;

public class sprzwe extends sprxhf {
   private final String spr_u2031_;

   public sprzwe(int i, int j, int k, String s) {
      super(i, j, k);
      this.spr_u2031_ = s;
   }

   public sprzwe(int i) {
      this(i, "SHA-256");
   }

   public sprzwe(String s) {
      this(11, 50, s);
   }

   public sprzwe(int i, int j, int k) {
      this(i, j, k, "SHA-256");
   }

   public sprzwe() {
      this(11, 50, "SHA-256");
   }

   public sprzwe(int i, String s) {
      super(i);
      this.spr_u2031_ = s;
   }

   public sprzwe(int i, int j) {
      this(i, j, "SHA-256");
   }

   public sprzwe(int i, int j, String s) {
      super(i, j);
      this.spr_u2031_ = s;
   }

   public String spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_;
   }
}
