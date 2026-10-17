package com.spire.presentation.packages;

public class sprjqz extends sprzmz {
   public static String spr_u2026_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
   public sprzjz spr_u203C_;
   public sprdlz spr_u201D_;
   public static String spr_u2031_ = "regular-polygon";

   public int spr_u2547__u2592_/* $VF was: spr╇▒ */() {
      return this.spr_u2109__u2591_/* $VF was: spr℉░ */("sharpness", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0);
   }

   public int spr_u233A__u253E_/* $VF was: spr⌺┾ */() {
      return this.spr_u251F__u253B_/* $VF was: spr┟┻ */("corners", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0);
   }

   public void spr_u25D1__u2592_/* $VF was: spr◑▒ */(sprzjz sprzjz) {
      this.spr_u203C_ = sprzjz;
   }

   public void spr_u2535__u2592_/* $VF was: spr┵▒ */(int i) {
      this.spr_u3027__u253B_/* $VF was: spr〧┻ */("corners", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }

   public sprjqz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public void spr_u2510__u2593_/* $VF was: spr┐▓ */(int i) {
      this.spr_u25CD__u2590_/* $VF was: spr◍▐ */("sharpness", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      this.spr_u203C_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      this.spr_u201D_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u203C_ = new sprzjz(this);
      this.spr_u201D_ = new sprdlz(this);
   }

   public void spr_u252E__u2593_/* $VF was: spr┮▓ */(sprdlz sprdlz) {
      this.spr_u201D_ = sprdlz;
   }

   public boolean spr_u2528__u2593_/* $VF was: spr┨▓ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("concave", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), false);
   }

   public sprdlz spr_u2514__u2544_/* $VF was: spr└╄ */() {
      return this.spr_u201D_;
   }

   public sprzjz spr_u222D__u2593_/* $VF was: spr∭▓ */() {
      return this.spr_u203C_;
   }

   public void spr_u2122__u2592_/* $VF was: spr™▒ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("concave", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), (boolean)i);
   }
}
