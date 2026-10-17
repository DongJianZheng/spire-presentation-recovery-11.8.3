package com.spire.presentation.packages;

import java.security.Provider;

public class sprxjg {
   private sprrr spr_u2031_ = new sprrul();

   public sprxjg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprkhi(provider);
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2;
      int k1 = (2 ^ 5) << 4 ^ 2 << 1;
      int l1 = 4 << 4 ^ 5;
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

   public sprxjg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprxil(s);
      return this;
   }

   public sprxg spr_u2542__u2013_/* $VF was: spr╂– */(byte[] abyte) {
      byte[] abyte1 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return new sprzjg(this, abyte1);
   }

   public static com.spire.presentation.packages.sprrr spr_u2020__u2327_(com.spire.presentation.packages.sprxjg arg0) {
      com.spire.presentation.packages.sprrr recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }
}
