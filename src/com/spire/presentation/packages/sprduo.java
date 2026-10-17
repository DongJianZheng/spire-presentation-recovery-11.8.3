package com.spire.presentation.packages;

@sprtea
public abstract class sprduo {
   public double spr_u2022_;
   public sprerp spr_u00AE_;
   public int spr_u00A9_;
   public sprwvn spr_u2019_;
   public double spr_u00B6_;
   public double spr_u201C_;
   public sprerp spr_u2018_;
   public double spr_u2020_;
   public double spr_u2026_;
   public double spr_u203C_;
   public double spr_u201D_;
   public double spr_u2031_;

   public int spr_u253D__u2519_/* $VF was: spr┽┙ */() {
      return this.spr_u00A9_;
   }

   public boolean spr_u2511__u2519_/* $VF was: spr┑┙ */() {
      return false;
   }

   public double spr_u21AE__u2519_/* $VF was: spr↮┙ */() {
      return this.spr_u201C_;
   }

   public double spr_u2525__u2519_/* $VF was: spr┥┙ */() {
      return this.spr_u2020_;
   }

   public double spr_u2594__u2519_/* $VF was: spr▔┙ */(int i) {
      return this.spr_u2018_.spr_u2534_/* $VF was: spr┴ */(i);
   }

   public sprwbp spr_u2508__u2018_/* $VF was: spr┈‘ */(int i) {
      return (sprwbp)this.spr_u2019_.get(i);
   }

   public double spr_u25CF__u2519_/* $VF was: spr●┙ */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 5;
      int i2 = 5 << 4 ^ 3 << 1;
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

   public double spr_u2582__u2519_/* $VF was: spr▂┙ */() {
      return this.spr_u00B6_;
   }

   public double spr_u2158__u2519_/* $VF was: spr⅘┙ */() {
      return this.spr_u201D_;
   }

   public double spr_u233B__u2519_/* $VF was: spr⌻┙ */() {
      return this.spr_u2022_;
   }

   public double spr_u215C__u2515_/* $VF was: spr⅜┕ */() {
      return this.spr_u2026_;
   }

   public double spr_u2103__u2519_/* $VF was: spr℃┙ */(int i) {
      return this.spr_u00AE_.spr_u2534_/* $VF was: spr┴ */(i);
   }

   public double spr_u252D__u2519_/* $VF was: spr┭┙ */() {
      return this.spr_u2031_;
   }
}
