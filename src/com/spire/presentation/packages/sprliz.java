package com.spire.presentation.packages;

public class sprliz extends sprzmz {
   public static String spr_u203C_ = "control";
   public sprdlz spr_u201D_;
   public sprzjz spr_u2031_;

   public String spr_u215C__u2594_/* $VF was: spr⅜▔ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("control", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
   }

   public void spr_u25D1__u2592_/* $VF was: spr◑▒ */(sprzjz sprzjz) {
      this.spr_u2031_ = sprzjz;
   }

   public sprdlz spr_u2514__u2544_/* $VF was: spr└╄ */() {
      return this.spr_u201D_;
   }

   public sprliz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public sprzjz spr_u222D__u2593_/* $VF was: spr∭▓ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u2031_ = new sprzjz(this);
      this.spr_u201D_ = new sprdlz(this);
   }

   public void spr_u252E__u2593_/* $VF was: spr┮▓ */(sprdlz sprdlz) {
      this.spr_u201D_ = sprdlz;
   }

   public void spr_u252C__u2595_/* $VF was: spr┬▕ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("control", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      this.spr_u2031_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      this.spr_u201D_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }
}
