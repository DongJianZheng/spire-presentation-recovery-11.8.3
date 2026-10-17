package com.spire.presentation.packages;

public class sprmsba {
   private spragp spr_u2031_;

   public sprmqja spr_u2508__u2018_/* $VF was: spr┈‘ */(int i) {
      int a;
      int k = (a = (Integer)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i % this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */())) & 0xFF;
      int l = (a & 0xFF00) >> 8;
      int i1 = (a & 0xFF0000) >> 16;
      return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(k, l, i1);
   }

   public sprmsba(spragp spragp, int i, int j) {
      if (spragp != null && spragp.size() != 0) {
         this.spr_u2031_ = spragp;
      } else if (j == 1) {
         this.spr_u2031_ = sprtuba.spr_u322D__u20DF__u2102_/* $VF was: spr㈭⃟ℂ */(i);
      } else {
         this.spr_u2031_ = sprtuba.spr_u06E9__u2102_/* $VF was: spr۩ℂ */(i);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 3 ^ 5;
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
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
}
