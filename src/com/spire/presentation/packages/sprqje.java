package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprqje {
   public sprvva spr_u00AE__u21AE_/* $VF was: spr®↮ */(String s, int i) throws IOException {
      String s1;
      byte[] abyte1 = new byte[((s1 = sprywa.spr_u2578__u201D_/* $VF was: spr╸” */(s)).length() - i) / 2];
      boolean flag = true;
      byte[] abyte = abyte1;

      int j;
      for (int k = j = 0; k != abyte.length; k = ++j) {
         char c0 = s1.charAt(j * 2 + i);
         char c1 = s1.charAt(j * 2 + i + 1);
         char c2;
         if (c0 < 'a') {
            c2 = c1;
            abyte[j] = (byte)(c0 - '0' << 4);
         } else {
            abyte[j] = (byte)(c0 - 'a' + 10 << 4);
            c2 = c1;
         }

         if (c2 < 'a') {
            abyte[j] |= (byte)(c1 - '0');
         } else {
            abyte[j] |= (byte)(c1 - 'a' + 10);
         }
      }

      return new sprgle(abyte).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   public abstract sprvva spr_u322B__u20E1__u21AE_/* $VF was: spr㈫⃡↮ */(sprtzd sprtzd, String s);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 5;
      int l1 = 5 << 3 ^ 4;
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

   public boolean spr_u2505__u21AE_/* $VF was: spr┅↮ */(String s) {
      return spraoe.spr_u2518__u222B_/* $VF was: spr┘∫ */(s);
   }
}
