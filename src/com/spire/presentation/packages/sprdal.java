package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprdal extends FilterInputStream {
   public spraq spr_u2031_;

   public spraq spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2031_;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      if ((k = this.in.read(abyte, i, j)) >= 0) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, k);
      }

      return k;
   }

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.in.read()) >= 0) {
         this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      }

      return i;
   }

   public sprdal(InputStream inputstream, spraq spraq) {
      super(inputstream);
      this.spr_u2031_ = spraq;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int k1 = 5 << 4 ^ 3 << 2 ^ 3;
      int l1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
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
