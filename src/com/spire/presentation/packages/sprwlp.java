package com.spire.presentation.packages;

@sprtea
public abstract class sprwlp {
   public sprhhp spr_u251F__u251F_/* $VF was: spr┟┟ */(String s, float f, int i, String s1, int j) {
      return new sprhhp(f, i, this.spr_u2018__u251F_/* $VF was: spr‘┟ */(s, j, s1));
   }

   public sprhhp spr_u2327__u2527_/* $VF was: spr⌧┧ */(String s, float f, int i, String s1) {
      return this.spr_u251F__u251F_/* $VF was: spr┟┟ */(s, f, i, s1, i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 2 ^ 5;
      int l1 = 3 << 3;
      int i2 = (2 ^ 5) << 4 ^ 2 << 1;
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

   public abstract sprfzo spr_u2018__u251F_/* $VF was: spr‘┟ */(String s, int i, String s1);

   public sprhhp spr_u2544__u00A9_/* $VF was: spr╄© */(String s, float f, int i) {
      return this.spr_u2327__u2527_/* $VF was: spr⌧┧ */(s, f, i, null);
   }
}
