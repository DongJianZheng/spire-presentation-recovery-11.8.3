package com.spire.presentation.packages;

public class sprzwq {
   public static boolean spr_u2580__u252D_/* $VF was: spr▀┭ */(byte[] abyte, byte[] abyte1) {
      if (abyte.length != abyte1.length) {
         return false;
      }

      int a;
      for (int j = a = 0; j < abyte.length; j = ++a) {
         if (spr_u2030__u252C_/* $VF was: spr‰┬ */(abyte, a, abyte1)) {
            return true;
         }
      }

      return false;
   }

   public static String spr_u25D0__u252C_/* $VF was: spr◐┬ */(byte[] abyte) {
      char[] achar1 = new char[abyte.length];
      char c0 = '\u0001';
      char[] achar = achar1;

      int a;
      for (int j = a = 0; j < abyte.length; j = a) {
         int k = a;
         c0 = (char)(abyte[a] & 0xFF);
         a++;
         achar[k] = c0;
      }

      return new String(achar);
   }

   public static boolean spr_u2030__u252C_/* $VF was: spr‰┬ */(byte[] abyte, int i, byte[] abyte1) {
      if (i + abyte1.length > abyte.length) {
         return false;
      }

      int a;
      for (int k = a = i; k < i + abyte1.length; k = ++a) {
         if (abyte[a] != abyte1[a - i]) {
            return false;
         }
      }

      return true;
   }

   public static String spr_u2539__u252D_/* $VF was: spr┹┭ */(byte[] abyte) {
      return sprruha.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(
         sprruha.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(
            sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */()
               .spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte)
               .replace(sprrhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("#"), sprctr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019b")),
            sprrhn.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u001c=\u001eZ}]Q\\\nZ\u007fo~"),
            "\r\n"
         ),
         sprctr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0019 \u0018zzo\u001e\f\u0019<\u0018{"),
         "\r\n"
      );
   }

   public static byte[] spr_u2553__u252C_/* $VF was: spr╓┬ */(String s) {
      byte[] abyte1 = new byte[s.length()];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int a;
      for (int j = a = 0; j < s.length(); j = a) {
         int k = a;
         b0 = (byte)s.charAt(a);
         a++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 4 << 4;
      int k1 = 5 << 4 ^ 3 << 2 ^ 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 3;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static boolean spr_u2547__u2523_/* $VF was: spr╇┣ */(byte[] abyte, byte[] abyte1) {
      int a;
      for (int j = a = 0; j < abyte.length; j = ++a) {
         if (spr_u2030__u252C_/* $VF was: spr‰┬ */(abyte, a, abyte1)) {
            return true;
         }
      }

      return false;
   }
}
