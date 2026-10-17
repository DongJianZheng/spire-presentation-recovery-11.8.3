package com.spire.presentation.packages;

public class sprquq {
   private String spr_u2019_;
   private boolean spr_u00B6_;
   private String spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private String spr_u2031_;

   public boolean spr_u251E__u00AE_/* $VF was: spr┞® */() {
      return this.spr_u00B6_;
   }

   public void spr_u222B__u252D_/* $VF was: spr∫┭ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public void spr_u203C__u2511_/* $VF was: spr‼┑ */(String s) {
      this.spr_u2020_ = s;
   }

   public String spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2019_;
   }

   public String spr_u2551__u250C_/* $VF was: spr║┌ */() {
      return this.spr_u2020_;
   }

   public void spr_u253F__u252E_/* $VF was: spr┿┮ */(double d0) {
      this.spr_u201D_ = d0;
   }

   public double spr_u25A7__u2510_/* $VF was: spr▧┐ */() {
      return this.spr_u2026_;
   }

   public double spr_u2504__u2524_/* $VF was: spr┄┤ */() {
      return this.spr_u203C_;
   }

   public String spr_u322F__u20E0__u250E_/* $VF was: spr㈯⃠┎ */() {
      return this.spr_u2031_;
   }

   public String spr_u2557__u252E_/* $VF was: spr╗┮ */() {
      return this.spr_u2018_;
   }

   public String spr_u2543__u250E_/* $VF was: spr╃┎ */() {
      return this.spr_u201C_;
   }

   public void spr_u2515__u252E_/* $VF was: spr┕┮ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public void spr_u06E9__u252E_/* $VF was: spr۩┮ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u244A__u252D_/* $VF was: spr⑊┭ */(double d0) {
      this.spr_u2026_ = d0;
   }

   public double spr_u00A7__u252D_/* $VF was: spr§┭ */() {
      return this.spr_u201D_;
   }

   public void spr_u201C__u250E_/* $VF was: spr“┎ */(String s) {
      this.spr_u201C_ = s;
   }

   public void spr_u254B__u250E_/* $VF was: spr╋┎ */(String s) {
      this.spr_u2019_ = s;
   }

   public void spr_u2580__u252E_/* $VF was: spr▀┮ */(String s) {
      this.spr_u2018_ = s;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 3;
      int l1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int i2 = 3 << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
