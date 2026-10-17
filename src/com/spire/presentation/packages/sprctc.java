package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;

public class sprctc {
   public sprmgd spr_u2031_;

   public static sprctc spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      BigInteger biginteger = sprgwc.spr_u2020__u2023_/* $VF was: spr†‣ */(inputstream);
      BigInteger biginteger1 = sprgwc.spr_u2020__u2023_/* $VF was: spr†‣ */(inputstream);
      BigInteger biginteger2 = sprgwc.spr_u2020__u2023_/* $VF was: spr†‣ */(inputstream);
      return new sprctc(new sprmgd(biginteger2, new sprzmd(biginteger, biginteger1)));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3;
      int k1 = 5 << 4 ^ 2 << 1;
      int l1 = 5 << 4 ^ (2 ^ 5) << 1;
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

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprzmd sprzmd = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */();
      BigInteger biginteger = this.spr_u2031_.spr_u3181_();
      sprgwc.spr_u25D1__u2023_/* $VF was: spr◑‣ */(sprzmd.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), outputstream);
      sprgwc.spr_u25D1__u2023_/* $VF was: spr◑‣ */(sprzmd.spr_u2584__u2020_/* $VF was: spr▄† */(), outputstream);
      sprgwc.spr_u25D1__u2023_/* $VF was: spr◑‣ */(biginteger, outputstream);
   }

   public sprctc(sprmgd sprmgd) {
      if (sprmgd == null) {
         throw new IllegalArgumentException(sprcbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")r{`bkmIk{)\"mc`lav.`k\"`wbn"));
      }

      this.spr_u2031_ = sprmgd;
   }

   public sprmgd spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2031_;
   }
}
