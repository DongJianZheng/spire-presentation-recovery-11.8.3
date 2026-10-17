package com.spire.presentation.packages;

public class spraff {
   private sprzfm spr_u2031_;

   @Override
   public String toString() {
      return this.spr_u252C__u201D_/* $VF was: spr┬” */()
         + "."
         + this.spr_u224C__u2021_/* $VF was: spr≌‡ */(this.spr_u253F__u201D_/* $VF was: spr┿” */())
         + this.spr_u224C__u2021_/* $VF was: spr≌‡ */(this.spr_u2514__u201D_/* $VF was: spr└” */());
   }

   public int spr_u252C__u201D_/* $VF was: spr┬” */() {
      return this.spr_u253E__u222D_/* $VF was: spr┾∭ */(this.spr_u2031_.spr_u252C__u201D_/* $VF was: spr┬” */());
   }

   public spraff(sprzfm sprzfm) {
      this.spr_u2031_ = sprzfm;
   }

   public int spr_u2514__u201D_/* $VF was: spr└” */() {
      return this.spr_u253E__u222D_/* $VF was: spr┾∭ */(this.spr_u2031_.spr_u2514__u201D_/* $VF was: spr└” */());
   }

   public int spr_u253F__u201D_/* $VF was: spr┿” */() {
      return this.spr_u253E__u222D_/* $VF was: spr┾∭ */(this.spr_u2031_.spr_u253F__u201D_/* $VF was: spr┿” */());
   }

   private int spr_u253E__u222D_(sprktm arg0) {
      return arg0 != null ? arg0.spr_u2122__u232E_() : 0;
   }

   private String spr_u224C__u2021_(int arg0) {
      if (arg0 < 10) {
         return (new StringBuilder()).insert(0, sprjgz.spr_u2156__u201C_("cT")).append(arg0).toString();
      } else {
         return arg0 < 100 ? (new StringBuilder()).insert(0, "0").append(arg0).toString() : Integer.toString(arg0);
      }
   }
}
