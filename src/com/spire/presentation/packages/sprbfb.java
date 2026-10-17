package com.spire.presentation.packages;

import java.security.Provider;

public class sprbfb {
   private sprhn spr_u2031_ = new sprkvd();

   public sprbfb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprrwd(s);
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int k1 = 4 << 4 ^ 3 << 2 ^ 3;
      int l1 = (2 ^ 5) << 3 ^ 5;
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

   public sprwa spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      return new sprcfb(this, achar);
   }

   public sprbfb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new spritd(provider);
      return this;
   }


    public static  sprhn spr_u00A7__u203B_(sprbfb arg0) {
        return arg0.spr_u2031_;
    }
}
