package com.spire.presentation.packages;

public class sprjpz extends sprzmz {
   public static String spr_u2022_ = "urn:oasis:names:tc:opendocument:xmlns:drawing:1.0";
   public static String spr_u00AE_ = "urn:oasis:names:tc:opendocument:xmlns:text:1.0";
   public static sprgnz spr_u00A9_;
   public spryhz spr_u2019_;
   public static String spr_u00B6_ = "urn:oasis:names:tc:opendocument:xmlns:style:1.0";
   public sprzkz spr_u201C_;
   public sprdlz spr_u2018_;
   public static String spr_u2020_ = "urn:oasis:names:tc:opendocument:xmlns:presentation:1.0";
   public sprzjz spr_u2026_ = new sprzjz();
   public static String spr_u203C_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
   public static String spr_u201D_ = "urn:oasis:names:tc:opendocument:xmlns:table:1.0";
   public static String spr_u2031_ = "frame";

   public sprzkz spr_u25A9__u2595_/* $VF was: spr▩▕ */() {
      return this.spr_u201C_;
   }

   public sprdlz spr_u2514__u2544_/* $VF was: spr└╄ */() {
      return this.spr_u2018_;
   }

   public sprgmz spr_u253A__u2592_/* $VF was: spr┺▒ */() {
      return sprgmz.spr_u2042__u2593_/* $VF was: spr⁂▓ */(this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u00A9_, "class", spr_u2020_, sprgmz.spr_u2021_.spr_u2540_/* $VF was: spr╀ */()));
   }

   public void spr_u2587__u2592_/* $VF was: spr▇▒ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("user-transformed", spr_u2020_, (boolean)i);
   }

   public void spr_u252E__u2593_/* $VF was: spr┮▓ */(sprdlz sprdlz) {
      this.spr_u2018_ = sprdlz;
   }

   public boolean spr_uFEFF__u2014__u253F_/* $VF was: spr﻿—┿ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("placeholder", spr_u2020_, false);
   }

   public boolean spr_u257D__u2592_/* $VF was: spr╽▒ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("user-transformed", spr_u2020_, true);
   }

   public void spr_u258B__u2595_/* $VF was: spr▋▕ */(sprgmz sprgmz) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u00A9_, "class", spr_u2020_, sprgmz.spr_u2540_/* $VF was: spr╀ */());
   }

   static {
      String[] astring = new String[16];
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
      astring[12] = "header";
      astring[13] = "footer";
      astring[14] = "date-time";
      astring[15] = "page-number";
      spr_u00A9_ = new sprgnz(astring);
   }

   public sprzjz spr_u222D__u2593_/* $VF was: spr∭▓ */() {
      return this.spr_u2026_;
   }

   public void spr_u25D1__u2592_/* $VF was: spr◑▒ */(sprzjz sprzjz) {
      this.spr_u2026_ = sprzjz;
   }

   public sprjpz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
      this.spr_u2018_ = new sprdlz();
   }

   public void spr_u2121__u2595_/* $VF was: spr℡▕ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("copy-of", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      this.spr_u2026_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      this.spr_u2018_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }

   public void spr_u2585__u253F_/* $VF was: spr▅┿ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("placeholder", spr_u2020_, (boolean)i);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u2026_ = new sprzjz(this);
      this.spr_u2018_ = new sprdlz(this);
      this.spr_u2019_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2120__u253A_/* $VF was: spr℠┺ */("image", spr_u2022_), spryhz.class);
      this.spr_u201C_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2120__u253A_/* $VF was: spr℠┺ */("text-box", spr_u2022_), sprzkz.class);
   }

   public spryhz spr_u2523__u00A7_/* $VF was: spr┣§ */() {
      return this.spr_u2019_;
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }

   public String spr_u252B__u2595_/* $VF was: spr┫▕ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("copy-of", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }
}
