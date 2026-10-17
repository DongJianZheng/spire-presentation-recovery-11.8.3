package com.spire.presentation.packages;

public class sprwzq {
   private sprovq spr_u203C_;
   private int spr_u201D_;
   private sprqxq spr_u2031_;

   public sprovq spr_u2517__u252E_/* $VF was: spr┗┮ */() {
      return this.spr_u203C_;
   }

   public sprqxq spr_u25A9__u2530_/* $VF was: spr▩┰ */() {
      return this.spr_u2031_;
   }

   public sprwzq(sprqxq sprqxq, sprovq sprovq, int i) {
      this.spr_u2031_ = sprqxq;
      this.spr_u203C_ = sprovq;
      this.spr_u201D_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = 3 << 3 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 5;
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

   public int spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u201D_;
   }
}
