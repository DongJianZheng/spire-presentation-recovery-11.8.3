package com.spire.presentation.packages;

import java.awt.color.ICC_Profile;
import java.io.ByteArrayInputStream;
import java.io.IOException;

public class sprpmfa {
   private static final String spr_u201D_ = "sRGB_v4_ICC_preference_displayclass.icc";
   private static final String spr_u2031_ = "rswop.icm";

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 1;
      int k1 = 5 << 4 ^ 2 << 2 ^ 1;
      int l1 = 1 << 3;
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

   public static sprbfea spr_u2522__u201C__uFEFF__u2014_/* $VF was: spr┢“﻿— */() {
      return new sprbfea(spr_u2440__u201C__uFEFF__u2014_/* $VF was: spr⑀“﻿— */("rswop.icm"));
   }

   public static sprbfea spr_u2013__u201C__uFEFF__u2014_/* $VF was: spr–“﻿— */() {
      ICC_Profile icc_profile = ICC_Profile.getInstance(1000);
      ByteArrayInputStream bytearrayinputstream;
      spreen spreen = com.spire.presentation.packages.spreen.spr_u2591__u2501_/* $VF was: spr░━ */(bytearrayinputstream = new ByteArrayInputStream(icc_profile.getData()));

      try {
         bytearrayinputstream.close();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }

      return new sprbfea(spreen);
   }

   private static com.spire.presentation.packages.spreen spr_u2440__u201C__uFEFF__u2014_(java.lang.String arg0) {
      java.lang.String recoveredValue0 = "%0\u0005=\u0013$X\r\u0004(\u0001 \u0018.";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprclg.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.spreen recoveredValue2 = com.spire.presentation.packages.sprjqca.spr_u246B__u2159_((java.lang.String)(recoveredValue1), (java.lang.String)(arg0));
      return (com.spire.presentation.packages.spreen)(recoveredValue2);
   }
}
