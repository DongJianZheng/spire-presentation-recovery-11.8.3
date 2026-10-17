package com.spire.presentation.packages;

import java.io.InputStream;
import java.util.Collection;

public abstract class sprjth {
   public abstract void spr_u2514__u2030_/* $VF was: spr└‰ */(InputStream inputstream);

   public abstract Object spr_u2243__u2031_/* $VF was: spr≃‱ */() throws sprese;

   public abstract Collection spr_u201D__u2030_/* $VF was: spr”‰ */() throws sprese;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 5;
      int l1 = 4 << 3 ^ 5;
      int i2 = 1 << 3 ^ 3;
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
