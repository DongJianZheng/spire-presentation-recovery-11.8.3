package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprbdd extends FilterInputStream {
   public spruc spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 1;
      int l1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = 4 << 4 ^ 2 << 1;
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

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.in.read()) >= 0) {
         this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      }

      return i;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      if ((k = this.in.read(abyte, i, j)) >= 0) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, k);
      }

      return k;
   }

   public spruc spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2031_;
   }

   public sprbdd(InputStream inputstream, spruc spruc) {
      super(inputstream);
      this.spr_u2031_ = spruc;
   }
}
