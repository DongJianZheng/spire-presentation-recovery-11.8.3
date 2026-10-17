package com.spire.presentation.packages;

@sprtea
public class sprljaa {
   private int spr_u2020_ = 0;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   @sprtea
   public void spr_u201C__u25A6_/* $VF was: spr“▦ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @sprtea
   public int spr_u25CF__u25A7_/* $VF was: spr●▧ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public boolean spr_u2525__u25A6_/* $VF was: spr┥▦ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public void spr_u2531__u25A6_/* $VF was: spr┱▦ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   @sprtea
   public int spr_u2021__u25A6_/* $VF was: spr‡▦ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public void spr_u2593__u25A7_/* $VF was: spr▓▧ */(int i) {
      this.spr_u2020_ = i;
   }

   @sprtea
   public boolean spr_u322F__u20E0__u25A6_/* $VF was: spr㈯⃠▦ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 4;
      int l1 = 5 << 4 ^ (2 ^ 5) << 1;
      int i2 = (3 ^ 5) << 4 ^ 3;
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

   @sprtea
   public void spr_u25A0__u25A6_/* $VF was: spr■▦ */(int i) {
      this.spr_u203C_ = i;
   }

   @sprtea
   public void spr_u2503__u25A6_/* $VF was: spr┃▦ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   @sprtea
   public boolean spr_u3181__u25A6_/* $VF was: sprㆁ▦ */() {
      return this.spr_u2026_;
   }
}
