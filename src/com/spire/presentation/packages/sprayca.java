package com.spire.presentation.packages;

public final class sprayca {
   public static byte[] spr_u2521__u201D_/* $VF was: spr┡” */(char[] achar) {
      byte[] abyte1 = new byte[achar.length];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         b0 = sprpkja.spr_u2582__u2444__uFEFF__u2014_/* $VF was: spr▂⑄﻿— */(achar[i]);
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static boolean spr_u2595__u2159_/* $VF was: spr▕⅙ */(String s, String... astring) {
      String[] astring1 = astring;
      int i = astring.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         String s1 = astring1[j];
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, s1)) {
            return true;
         }
      }

      return false;
   }

   public static byte[] spr_u2557__u2158_/* $VF was: spr╗⅘ */(String s) {
      return sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
   }

   public static byte[] spr_u2528__u2159_/* $VF was: spr┨⅙ */(String s) {
      return sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
   }

   public static byte[] spr_u215D__u201D_/* $VF was: spr⅝” */(String s) {
      byte[] abyte1 = new byte[s.length()];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         b0 = sprpkja.spr_u2582__u2444__uFEFF__u2014_/* $VF was: spr▂⑄﻿— */(s.charAt(i));
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static byte[] spr_u2440__u2159_/* $VF was: spr⑀⅙ */(char[] achar) {
      return sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2544__u215C_/* $VF was: spr╄⅜ */(achar);
   }

   public static String spr_u253B__u2158_/* $VF was: spr┻⅘ */(byte[] abyte) {
      return sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 0, abyte.length);
   }

   public static byte[] spr_u3027__u2158_/* $VF was: spr〧⅘ */(char[] achar) {
      return sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2544__u215C_/* $VF was: spr╄⅜ */(achar);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3 ^ 5;
      int k1 = 5 << 4 ^ 3 << 1;
      int l1 = 1 << 3 ^ 4;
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

   public static String spr_u25D1__u2019_/* $VF was: spr◑’ */(byte[] abyte) {
      char[] achar1 = new char[abyte.length];
      char c0 = '\u0001';
      char[] achar = achar1;

      int i;
      for (int j = i = 0; j < achar.length; j = i) {
         int k = i;
         c0 = sprpkja.spr_u251F__u2440__uFEFF__u2014_/* $VF was: spr┟⑀﻿— */(abyte[i]);
         i++;
         achar[k] = c0;
      }

      return sprraia.spr_u2159__u21C6__uFEFF__u2014_/* $VF was: spr⅙⇆﻿— */(achar);
   }

   public static String spr_u2514__u2159_/* $VF was: spr└⅙ */(byte[] abyte) {
      return sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 0, abyte.length);
   }
}
