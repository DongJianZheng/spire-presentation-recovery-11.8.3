package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprgwc {
   public static final BigInteger spr_u201D_ = BigInteger.valueOf(2L);
   public static final BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   public static byte[] spr_u2508__u2023_/* $VF was: spr┈‣ */(sprmgd sprmgd, sprrkd sprrkd) {
      sprojd sprojd = new sprojd();
      sprojd.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprrkd);
      return sprvpa.spr_u2508__u201D_/* $VF was: spr┈” */(sprojd.spr_u253C__uFEFF__u2014_/* $VF was: spr┼﻿— */(sprmgd));
   }

   public static BigInteger spr_u2020__u2023_/* $VF was: spr†‣ */(InputStream inputstream) throws IOException {
      return new BigInteger(1, sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(inputstream));
   }

   public static sprwnd spr_u215E__u2022_/* $VF was: spr⅞• */(SecureRandom securerandom, sprzmd sprzmd) {
      sprnnd sprnnd = new sprnnd();
      sprnnd.spr_u250D_/* $VF was: spr┍ */(new sprjid(securerandom, sprzmd));
      return sprnnd.spr_u2503_/* $VF was: spr┃ */();
   }

   public static sprmgd spr_u2158__u2023_/* $VF was: spr⅘‣ */(sprmgd sprmgd) throws IOException {
      BigInteger biginteger = sprmgd.spr_u3181_();
      sprzmd sprzmd = sprmgd.spr_u25D1_/* $VF was: spr◑ */();
      BigInteger biginteger1 = sprzmd.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      BigInteger biginteger2 = sprzmd.spr_u2584__u2020_/* $VF was: spr▄† */();
      if (!biginteger1.isProbablePrime(2)) {
         throw new spryad((short)47);
      } else if (biginteger2.compareTo(spr_u201D_) < 0 || biginteger2.compareTo(biginteger1.subtract(spr_u201D_)) > 0) {
         throw new spryad((short)47);
      } else if (biginteger.compareTo(spr_u201D_) >= 0 && biginteger.compareTo(biginteger1.subtract(spr_u2031_)) <= 0) {
         return sprmgd;
      } else {
         throw new spryad((short)47);
      }
   }

   public static sprrkd spr_u2022__u2023_/* $VF was: spr•‣ */(SecureRandom securerandom, sprzmd sprzmd, OutputStream outputstream) throws IOException {
      sprwnd sprwnd;
      sprmgd sprmgd = (sprmgd)(sprwnd = spr_u215E__u2022_/* $VF was: spr⅞• */(securerandom, sprzmd)).spr_u2155_/* $VF was: spr⅕ */();
      new sprctc(sprmgd).spr_u251C__u2023_/* $VF was: spr├‣ */(outputstream);
      return (sprrkd)sprwnd.spr_u252B_/* $VF was: spr┫ */();
   }

   public static void spr_u25D1__u2023_/* $VF was: spr◑‣ */(BigInteger biginteger, OutputStream outputstream) throws IOException {
      sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(sprvpa.spr_u2508__u201D_/* $VF was: spr┈” */(biginteger), outputstream);
   }

   public static sprrkd spr_u21A0__u2023_/* $VF was: spr↠‣ */(SecureRandom securerandom, sprzmd sprzmd, OutputStream outputstream) throws IOException {
      sprwnd sprwnd;
      spr_u25D1__u2023_/* $VF was: spr◑‣ */(((sprmgd)(sprwnd = spr_u215E__u2022_/* $VF was: spr⅞• */(securerandom, sprzmd)).spr_u2155_/* $VF was: spr⅕ */()).spr_u3181_(), outputstream);
      return (sprrkd)sprwnd.spr_u252B_/* $VF was: spr┫ */();
   }

      public static boolean spr_u00A9__uFE34_(com.spire.presentation.packages.sprzmd arg0, com.spire.presentation.packages.sprzmd arg1) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprzmd)(arg0)).spr_u2523__u2046_();
      java.math.BigInteger recoveredValue1 = ((com.spire.presentation.packages.sprzmd)(arg1)).spr_u2523__u2046_();
      boolean recoveredValue2 = ((java.math.BigInteger)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprzmd)(arg0)).spr_u2584__u2020_();
         java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprzmd)(arg1)).spr_u2584__u2020_();
         boolean recoveredValue5 = ((java.math.BigInteger)(recoveredValue3)).equals((java.lang.Object)(recoveredValue4));
         if (!((recoveredValue5 ? 1 : 0) == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }

}
