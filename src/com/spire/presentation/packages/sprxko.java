package com.spire.presentation.packages;

@sprtea
public class sprxko {
   private long spr_u2026_;
   private long spr_u203C_;
   private int spr_u201D_;
   private sprhio spr_u2031_;

   public sprxko(sprhio sprhio) {
      this.spr_u2031_ = sprhio;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4;
      int k1 = 4 << 4 ^ 2 << 2 ^ 1;
      int l1 = (2 ^ 5) << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public long spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2026_;
   }

   public void spr_u222E__uFE3B_/* $VF was: spr∮︻ */() {
      long i = this.spr_u2031_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u201D_ = this.spr_u2031_.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2026_ = this.spr_u2031_.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
      this.spr_u203C_ = i + this.spr_u2026_;
   }

   public void spr_u3028__u2513_/* $VF was: spr〨┓ */() {
      this.spr_u2031_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u203C_);
   }
}
