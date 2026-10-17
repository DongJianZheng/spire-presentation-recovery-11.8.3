package com.spire.presentation.packages;

import java.security.Provider;

public class sprsjg {
   private sprrr spr_u2031_ = new sprrul();

   public sprsjg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprxil(s);
      return this;
   }

   public sprij spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new spryig(this);
   }

   public sprsjg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprkhi(provider);
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 2;
      int l1 = (2 ^ 5) << 3 ^ 2;
      int i2 = (3 ^ 5) << 4 ^ 3;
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

   public static com.spire.presentation.packages.sprrr spr_u2518__u2327_(com.spire.presentation.packages.sprsjg arg0) {
      com.spire.presentation.packages.sprrr recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }
}
