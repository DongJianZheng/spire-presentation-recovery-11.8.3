package com.spire.presentation.packages;

import java.io.Serializable;

public final class sprknf implements Serializable {
   private static final long spr_u203C_ = 1L;
   private final byte[] spr_u201D_;
   private final int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 1 << 1;
      int i2 = (3 ^ 5) << 3 ^ 4;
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

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u2540_/* $VF was: spr╀ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u201D_);
   }

   public sprknf(int i, byte[] abyte) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = abyte;
   }
}
