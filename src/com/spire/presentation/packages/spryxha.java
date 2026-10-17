package com.spire.presentation.packages;

public abstract class spryxha {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 1;
      int k1 = (2 ^ 5) << 3 ^ 4;
      int l1 = 4 << 4 ^ 5 << 1;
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

   public abstract String spr_u25D1_/* $VF was: spr◑ */();

   public abstract byte[] spr_u2502__u222C__uFEFF__u2014_/* $VF was: spr│∬﻿— */(byte[] abyte);

   @Override
   public String toString() {
      String s = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this)
         .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
         .substring(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().lastIndexOf(46) + 1);
      return new StringBuilder().insert(0, "System.Security.Cryptography.").append(s).toString();
   }

   public abstract void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda);

   public abstract byte[] spr_u2589__u222C__uFEFF__u2014_/* $VF was: spr▉∬﻿— */(byte[] abyte, sprvfia sprvfia);
}
