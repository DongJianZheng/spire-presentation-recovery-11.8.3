package com.spire.presentation.packages;

public class sprnjz extends sprzmz {
   public static sprgnz spr_u2026_;
   public static String spr_u203C_ = "table-column-properties";
   public static String spr_u201D_ = "urn:oasis:names:tc:opendocument:xmlns:table:1.0";
   public static String spr_u2031_ = "urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0";

   public sprnjz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "auto";
      astring[1] = "column";
      astring[2] = "page";
      spr_u2026_ = new sprgnz(astring);
   }

   public byte spr_u2595__u2591_/* $VF was: spr▕░ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2026_, "break-after", spr_u2031_, sprtlz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   public boolean spr_u3180__u2592_/* $VF was: sprㆀ▒ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("use-optimal-column-width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), false);
   }

   public byte spr_u2515__u2592_/* $VF was: spr┕▒ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2026_, "break-before", spr_u2031_, sprtlz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   public double spr_u2528__u00AC_/* $VF was: spr┨¬ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("column-width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0.0);
   }

   public void spr_u201D__u2593_/* $VF was: spr”▓ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2026_, "break-after", spr_u2031_, i);
   }

   public void spr_u258F__u2592_/* $VF was: spr▏▒ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("rel-column-width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), d0);
   }

   public void spr_u252F__u2592_/* $VF was: spr┯▒ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2026_, "break-before", spr_u2031_, i);
   }

   public double spr_u233E__u2592_/* $VF was: spr⌾▒ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("rel-column-width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0.0);
   }

   public void spr_u2512__u2592_/* $VF was: spr┒▒ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("column-width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), d0);
   }

   public void spr_u253E__u2592_/* $VF was: spr┾▒ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("use-optimal-column-width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), (boolean)i);
   }
}
