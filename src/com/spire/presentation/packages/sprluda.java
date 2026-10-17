package com.spire.presentation.packages;

public abstract class sprluda {
   public abstract void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda);

   public abstract void spr_u2500__u215F_/* $VF was: spr─⅟ */(String s);

   public abstract boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1);

   @Override
   public String toString() {
      String s = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this)
         .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
         .substring(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().lastIndexOf(46) + 1);
      return new StringBuilder().insert(0, "System.Security.Cryptography.").append(s).toString();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3;
      int k1 = 5 << 4 ^ 1;
      int l1 = 1 << 3 ^ 3;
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

   public boolean spr_u2536__u215E_/* $VF was: spr┶⅞ */(spryhda spryhda, byte[] abyte) {
      if (spryhda == null) {
         throw new sprkyja("hash");
      }

      this.spr_u2500__u215F_/* $VF was: spr─⅟ */(spryhda.toString());
      return this.spr_u2506_/* $VF was: spr┆ */(spryhda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */(), abyte);
   }
}
