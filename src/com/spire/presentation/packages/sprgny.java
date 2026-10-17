package com.spire.presentation.packages;

public class sprgny {
   private sprpraa spr_u2031_ = new sprpraa();

   public sprgny(byte[] abyte) {
      this.spr_u2031_.spr_u25A5__u25A5_/* $VF was: spr▥▥ */(abyte);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int l1 = 3 << 3 ^ 5;
      int i2 = 1 << 3 ^ 4;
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

   public byte[] spr_u2520_/* $VF was: spr┠ */(byte[] abyte) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(abyte != null);
      byte[] abyte2 = new byte[abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u2512__u25A5_/* $VF was: spr┒▥ */(abyte, abyte1);
      return abyte1;
   }

   public byte[] spr_u2589__u2506_/* $VF was: spr▉┆ */(byte[] abyte) {
      return this.spr_u2520_/* $VF was: spr┠ */(abyte);
   }
}
