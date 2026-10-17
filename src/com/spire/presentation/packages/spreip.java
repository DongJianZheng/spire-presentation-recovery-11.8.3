package com.spire.presentation.packages;

@sprtea
public class spreip {
   private sprukp spr_u203C_;
   private boolean spr_u201D_;
   private float spr_u2031_;

   public boolean spr_u25A4__u2528_/* $VF was: spr▤┨ */() {
      return this.spr_u201D_;
   }

   public spreip(sprukp sprukp, float f, boolean i) {
      this.spr_u203C_ = sprukp;
      this.spr_u2031_ = f;
      this.spr_u201D_ = (boolean)i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 1;
      int l1 = 1 << 3 ^ 5;
      int i2 = 2 << 3 ^ 4;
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

   public sprukp spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u203C_;
   }

   public float spr_u258D__u2520_/* $VF was: spr▍┠ */() {
      return this.spr_u2031_;
   }
}
