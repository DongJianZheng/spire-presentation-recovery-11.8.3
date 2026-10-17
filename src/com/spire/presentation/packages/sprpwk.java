package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprpwk extends OutputStream {
   public sprgf spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 3;
      int k1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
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

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return abyte;
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprpwk(sprgf sprgf) {
      this.spr_u2031_ = sprgf;
   }
}
