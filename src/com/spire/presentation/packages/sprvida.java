package com.spire.presentation.packages;

public class sprvida extends sprmqda {
   private spraqda spr_u201D_;
   private short spr_u2031_;

   public void spr_u2019__u215D_/* $VF was: spr’⅝ */(short i) {
      this.spr_u2031_ = (short)i;
   }

   public sprvida(spraqda spraqda, int i, String s, sprnqha sprnqha) {
      super(i);
      this.spr_u201D_ = spraqda;
      this.spr_u2545__u215D_/* $VF was: spr╅⅝ */().spr_u250E__u215C_/* $VF was: spr┎⅜ */(sprnqha);
      this.spr_u2545__u215D_/* $VF was: spr╅⅝ */().spr_u2503__u215C_/* $VF was: spr┃⅜ */(s);
   }

   public spraqda spr_u2157__u215C_/* $VF was: spr⅗⅜ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_ = 0;
      super.spr_u222D_/* $VF was: spr∭ */();
   }

   public short spr_u00AE__u215D_/* $VF was: spr®⅝ */() {
      return this.spr_u2031_;
   }
}
