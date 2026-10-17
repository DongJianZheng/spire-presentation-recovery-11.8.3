package com.spire.presentation.packages;

public class spryqz extends sprzmz {
   public static String spr_u2020_ = "urn:oasis:names:tc:opendocument:xmlns:presentation:1.0";
   public static sprgnz spr_u2026_;
   public sprzjz spr_u203C_;
   public static String spr_u201D_ = "page-thumbnail";
   public sprdlz spr_u2031_;

   public void spr_u25A9__u2592_/* $VF was: spr▩▒ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2026_, "class", spr_u2020_, i);
   }

   public byte spr_u253A__u2592_/* $VF was: spr┺▒ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2026_, "class", spr_u2020_, sprgmz.spr_u2018_.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u2587__u2592_/* $VF was: spr▇▒ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("user-transformed", spr_u2020_, (boolean)i);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u203C_ = new sprzjz(this);
      this.spr_u2031_ = new sprdlz(this);
   }

   public void spr_u2585__u253F_/* $VF was: spr▅┿ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("placeholder", spr_u2020_, (boolean)i);
   }

   public sprzjz spr_u222D__u2593_/* $VF was: spr∭▓ */() {
      return this.spr_u203C_;
   }

   public sprdlz spr_u2514__u2544_/* $VF was: spr└╄ */() {
      return this.spr_u2031_;
   }

   public spryqz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public void spr_u252E__u2593_/* $VF was: spr┮▓ */(sprdlz sprdlz) {
      this.spr_u2031_ = sprdlz;
   }

   public boolean spr_u257D__u2592_/* $VF was: spr╽▒ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("user-transformed", spr_u2020_, false);
   }

   public boolean spr_uFEFF__u2014__u253F_/* $VF was: spr﻿—┿ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("placeholder", spr_u2020_, false);
   }

   static {
      String[] astring = new String[15];
      boolean flag = true;
      astring[0] = "title";
      astring[1] = "outline";
      astring[2] = "subtitle";
      astring[3] = "text";
      astring[4] = "graphic";
      astring[5] = "object";
      astring[6] = "chart";
      astring[7] = "orgchart";
      astring[8] = "page";
      astring[9] = "notes";
      astring[10] = "handout";
      astring[11] = "header";
      astring[12] = "footer";
      astring[13] = "date-time";
      astring[14] = "page-number";
      spr_u2026_ = new sprgnz(astring);
   }

   public void spr_u25D1__u2592_/* $VF was: spr◑▒ */(sprzjz sprzjz) {
      this.spr_u203C_ = sprzjz;
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      this.spr_u203C_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      this.spr_u2031_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }
}
