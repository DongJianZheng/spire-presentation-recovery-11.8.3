package com.spire.presentation.packages;

public class sprouaa {
   public sprmqja spr_u2031_;

   public sprouaa(sprmqja sprmqja) {
      this.spr_u2031_ = sprmqja;
   }

   public sprmqja spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3;
      int l1 = (2 ^ 5) << 4 ^ 4 << 1;
      int i2 = 5 << 3 ^ 4;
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
