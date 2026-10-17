package com.spire.presentation.packages;

@sprtea
public abstract class spruao {
   private static final String spr_u201D_ = "/DecodeParms";
   private static final String spr_u2031_ = "/Filter";

   @sprtea
   public void spr_u2476__u250C_/* $VF was: spr⑶┌ */(spryjn spryjn) {
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */("/Filter", this.spr_u2551__u250C_/* $VF was: spr║┌ */());
      String s;
      if (sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s = this.spr_u2529__u2510_/* $VF was: spr┩┐ */())) {
         spryjn.spr_u251D__u250B_/* $VF was: spr┝┋ */("/DecodeParms");
         spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(s);
      }
   }

   @sprtea
   public abstract String spr_u2529__u2510_/* $VF was: spr┩┐ */();

   @sprtea
   public abstract String spr_u2551__u250C_/* $VF was: spr║┌ */();

   @sprtea
   public abstract spreen spr_uFEFF__u2014__u2510_/* $VF was: spr﻿—┐ */(spreen spreen);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 3 ^ 5;
      int l1 = 2 << 3 ^ 3 ^ 5;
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
}
