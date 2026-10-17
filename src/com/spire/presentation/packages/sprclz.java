package com.spire.presentation.packages;

public class sprclz extends sprzmz {
   public static String spr_u2026_ = "urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0";
   public static String spr_u203C_ = "urn:oasis:names:tc:opendocument:xmlns:style:1.0";
   public static sprgnz spr_u201D_;
   public static String spr_u2031_ = "page-number";

   public byte spr_u25A8__u2592_/* $VF was: spr▨▒ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u201D_, "select-page", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprdmz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u2522__u2592_/* $VF was: spr┢▒ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("num-letter-sync", spr_u203C_, (boolean)i);
   }

   public boolean spr_u2585__u2592_/* $VF was: spr▅▒ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("num-letter-sync", spr_u203C_, true);
   }

   public String spr_u2242__u2593_/* $VF was: spr≂▓ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("num-format", spr_u203C_, "");
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "current";
      astring[1] = "next";
      astring[2] = "previous";
      spr_u201D_ = new sprgnz(astring);
   }

   public void spr_u2592__u2592_/* $VF was: spr▒▒ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u201D_, "select-page", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }

   public int spr_u2529__u2593_/* $VF was: spr┩▓ */() {
      return this.spr_u251F__u253B_/* $VF was: spr┟┻ */("page-adjust", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0);
   }

   public void spr_u2506__u2593_/* $VF was: spr┆▓ */(int i) {
      this.spr_u3027__u253B_/* $VF was: spr〧┻ */("page-adjust", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }

   public boolean spr_u2588__u2592_/* $VF was: spr█▒ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("fixed", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), true);
   }

   public void spr_u2157__u2592_/* $VF was: spr⅗▒ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("fixed", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), (boolean)i);
   }

   public void spr_u2444__u2593_/* $VF was: spr⑄▓ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("num-format", spr_u203C_, s);
   }

   public sprclz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }
}
