package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public abstract class sprose extends OutputStream {
   @Override
   public void write(int i) throws IOException {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = (byte)i;
      byte[] abyte = abyte1;
      this.write(abyte, 0, 1);
   }

   @Override
   public void close() {
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3;
      int k1 = 4 << 4 ^ 3 << 2 ^ 1;
      int l1 = 1 << 3 ^ 1;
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
   public void flush() {
   }
}
