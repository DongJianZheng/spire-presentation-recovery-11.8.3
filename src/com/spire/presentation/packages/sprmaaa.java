package com.spire.presentation.packages;

@sprtea
public class sprmaaa {
   private int spr_u203C_ = 0;
   private float spr_u201D_;
   private float spr_u2031_ = 0.0F;

   @sprtea
   public int spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public float spr_u2553__u25D1_/* $VF was: spr╓◑ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public void spr_u252A__u2508_/* $VF was: spr┪┈ */(int i) {
      this.spr_u203C_ = i;
   }

   public sprmaaa() {
      this.spr_u201D_ = 0.0F;
   }

   @sprtea
   public void spr_u2339__u00AC_/* $VF was: spr⌹¬ */(float f) {
      this.spr_u2031_ = f;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (3 ^ 5) << 4 ^ 2 << 1;
      int k1 = (2 ^ 5) << 4 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 5;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   @sprtea
   public void spr_u201D__u25D0_/* $VF was: spr”◐ */(float f) {
      this.spr_u201D_ = f;
   }
}
