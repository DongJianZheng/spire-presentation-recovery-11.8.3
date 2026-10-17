package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprdyg {
   private List spr_u2031_ = new ArrayList();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 3;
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

   public com.spire.presentation.packages.sprnvg spr_u2023_() {
      com.spire.presentation.packages.sprnvg recoveredValue8 = new com.spire.presentation.packages.sprnvg((com.spire.presentation.packages.sprqbm[])(((com.spire.presentation.packages.sprqbm[])(((com.spire.presentation.packages.sprqbm[])((((java.util.List)((this.spr_u2031_))).toArray((java.lang.Object[])((new com.spire.presentation.packages.sprqbm[(((java.util.List)((this.spr_u2031_))).size())]))))))))));
      return (com.spire.presentation.packages.sprnvg)(recoveredValue8);
   }

   public void spr_u2503__u232C_/* $VF was: spr┃⌬ */(int i, byte[] abyte) {
      if (abyte == null) {
         throw new IllegalArgumentException(sprign.spr_u2156__u201C_/* $VF was: spr⅖“ */("(P=A$T=\u0004=KiW,PiJ<H%\u0004 I(C,"));
      }

      this.spr_u2031_.add(new sprqcm(i, abyte));
   }
}
