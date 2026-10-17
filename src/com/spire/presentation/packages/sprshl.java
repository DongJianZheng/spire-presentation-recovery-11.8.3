package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprshl {
   private sprywk spr_u2031_;

   public int spr_u2588_/* $VF was: spr█ */() {
      return (this.spr_u2031_.spr_u21A0__uFEFF__u2014_/* $VF was: spr↠﻿— */().spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() + 7) / 8;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 1;
      int l1 = 1 << 3 ^ 2 ^ 5;
      int i2 = 4 << 4 ^ (2 ^ 5) << 1;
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

   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u2031_ = (sprywk)sprbj;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhgl.spr_u25CF__u246B_/* $VF was: spr●⑫ */(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("5j$"), this.spr_u2031_.spr_u21A0__uFEFF__u2014_/* $VF was: spr↠﻿— */()));
   }

   public byte[] spr_u2531__u2013_/* $VF was: spr┱– */(sprbj sprbj) {
      sprwyk sprwyk = (sprwyk)sprbj;
      spryml sprymlx = new spryml();
      spryml sprymlx__local51_14 = new spryml();
      sprymlx__local51_14.spr_u2547__u2013_/* $VF was: spr╇– */(this.spr_u2031_.spr_u21A0__uFEFF__u2014_/* $VF was: spr↠﻿— */());
      BigInteger biginteger = sprymlx__local51_14.spr_u2531__u2013_/* $VF was: spr┱– */(sprwyk.spr_u2440__uFE3B_/* $VF was: spr⑀︻ */());
      sprymlx__local51_14.spr_u2547__u2013_/* $VF was: spr╇– */(this.spr_u2031_.spr_u251D__uFEFF__u2014_/* $VF was: spr┝﻿— */());
      BigInteger biginteger1 = sprymlx__local51_14.spr_u2531__u2013_/* $VF was: spr┱– */(sprwyk.spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */());
      int i;
      byte[] abyte1 = new byte[(i = this.spr_u2588_/* $VF was: spr█ */()) * 2];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprhdf.spr_u2022__u222D_/* $VF was: spr•∭ */(biginteger1, abyte, 0, i);
      sprhdf.spr_u2022__u222D_/* $VF was: spr•∭ */(biginteger, abyte, i, i);
      return abyte;
   }
}
