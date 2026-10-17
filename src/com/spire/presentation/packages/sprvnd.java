package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprvnd {
   private int spr_u203C_;
   private SecureRandom spr_u201D_;
   private int spr_u2031_;

   public void spr_u2532__uFE3C_/* $VF was: spr┲︼ */(int i, int j, SecureRandom securerandom) {
      this.spr_u203C_ = i;
      this.spr_u2031_ = j;
      this.spr_u201D_ = securerandom;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ 5 << 1;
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

   public sprpgd spr_u2580__uFE3B_/* $VF was: spr▀︻ */() {
      BigInteger[] abiginteger = spryfd.spr_u250E__uFE3C_/* $VF was: spr┎︼ */(this.spr_u203C_, this.spr_u2031_, this.spr_u201D_);
      BigInteger biginteger = abiginteger[0];
      BigInteger biginteger1 = abiginteger[1];
      BigInteger biginteger2 = spryfd.spr_u2023__uFE3C_/* $VF was: spr‣︼ */(biginteger, biginteger1, this.spr_u201D_);
      return new sprpgd(biginteger, biginteger2);
   }
}
