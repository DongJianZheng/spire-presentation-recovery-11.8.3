package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprabl {
   private SecureRandom spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 3;
      int l1 = 5 << 3 ^ 2;
      int i2 = 5 << 4 ^ (3 ^ 5) << 1;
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

   public void spr_u2532__uFE3C_/* $VF was: spr┲︼ */(int i, int j, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = j;
      this.spr_u203C_ = securerandom;
   }

   public sprcuk spr_u2580__uFE3B_/* $VF was: spr▀︻ */() {
      BigInteger[] abiginteger = sprtvk.spr_u250E__uFE3C_/* $VF was: spr┎︼ */(this.spr_u201D_, this.spr_u2031_, this.spr_u203C_);
      BigInteger biginteger = abiginteger[0];
      BigInteger biginteger1 = abiginteger[1];
      BigInteger biginteger2 = sprtvk.spr_u2023__uFE3C_/* $VF was: spr‣︼ */(biginteger, biginteger1, this.spr_u203C_);
      return new sprcuk(biginteger, biginteger2);
   }
}
