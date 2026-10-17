package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;

public class sprkfb {
   public static sprhgb spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprtfb) {
         sprtfb sprtfb = (sprtfb)privatekey;
         return new sprygb(
            sprtfb.spr_u322D__u20DF__u2046_/* $VF was: spr㈭⃟⁆ */(),
            sprtfb.spr_u2328__u2042_/* $VF was: spr⌨⁂ */(),
            sprtfb.spr_u00AC__u2046_/* $VF was: spr¬⁆ */(),
            sprtfb.spr_u2155__u2020_/* $VF was: spr⅕† */(),
            sprtfb.spr_u2019__u2042_/* $VF was: spr’⁂ */(),
            sprtfb.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */()
         );
      } else {
         throw new InvalidKeyException(sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("vP{\u0016a\u0011|Up_aXsH5ctX{SzF5AgXcPaT5ZpH;"));
      }
   }

   public static sprhgb spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprndb) {
         sprndb sprndb = (sprndb)publickey;
         return new sprhfb(
            sprndb.spr_u258D__u2046_/* $VF was: spr▍⁆ */(), sprndb.spr_u257E__u2046_/* $VF was: spr╾⁆ */(), sprndb.spr_u258E__u2046_/* $VF was: spr▎⁆ */(), sprndb.spr_u233E__u2042_/* $VF was: spr⌾⁂ */()
         );
      } else {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("KhF.\\)AmMg\\`Np\b[I`FkG~\by]kD`K)ClQ3\b"))
               .append(publickey.getClass().getName())
               .toString()
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 4;
      int l1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int i2 = 2 << 3 ^ 1;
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
