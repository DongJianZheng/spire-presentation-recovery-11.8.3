package com.spire.presentation.packages;

@sprtea
public class sprsno {
   public static final int spr_u2020_ = 6;
   private int spr_u2026_;
   private sprkko spr_u203C_;
   private int spr_u201D_;
   private long spr_u2031_;

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u201D_;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2026_;
   }

   public sprsno(sprkko sprkko) {
      this.spr_u203C_ = sprkko;
   }

   public int spr_u224C__u2518_/* $VF was: spr≌┘ */() {
      return (int)(this.spr_u2031_ - this.spr_u203C_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */());
   }

   public int spr_u2557__u2514_/* $VF was: spr╗└ */() {
      return this.spr_u201D_ - 6;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 2;
      int l1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int i2 = 5 << 3 ^ 2;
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

   public void spr_u3028__u2513_/* $VF was: spr〨┓ */() {
      this.spr_u203C_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u2031_);
   }

   public void spr_u222E__uFE3B_/* $VF was: spr∮︻ */() {
      long i = this.spr_u203C_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u201D_ = this.spr_u203C_.spr_u232C__u2503_/* $VF was: spr⌬┃ */() * 2;
      this.spr_u2026_ = this.spr_u203C_.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
      this.spr_u2031_ = i + this.spr_u201D_;
   }
}
