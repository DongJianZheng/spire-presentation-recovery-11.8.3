package com.spire.presentation.packages;

public class sprulz extends sprzmz {
   public static sprgnz spr_u203C_;
   public sprdlz spr_u201D_;
   public static String spr_u2031_ = "placeholder";

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      this.spr_u201D_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }

   static {
      String[] astring = new String[12];
      boolean flag = true;
      astring[0] = "title";
      astring[1] = "outline";
      astring[2] = "subtitle";
      astring[3] = "text";
      astring[4] = "graphic";
      astring[5] = "object";
      astring[6] = "chart";
      astring[7] = "table";
      astring[8] = "orgchart";
      astring[9] = "page";
      astring[10] = "notes";
      astring[11] = "handout";
      spr_u203C_ = new sprgnz(astring);
   }

   public byte spr_u2514__u2022_/* $VF was: spr└• */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u203C_, "object", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprqfz.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */());
   }

   public sprulz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u201D_ = new sprdlz(this);
   }

   public sprdlz spr_u222F__u2593_/* $VF was: spr∯▓ */() {
      return this.spr_u201D_;
   }

   public void spr_u2509__u2592_/* $VF was: spr┉▒ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u203C_, "object", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }
}
