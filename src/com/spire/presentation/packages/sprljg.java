package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprljg extends OutputStream {
   private sprvm spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public sprljg(sprvm sprvm) {
      this.spr_u2031_ = sprvm;
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() throws sprmml {
      return this.spr_u2031_.spr_u2511_/* $VF was: spr┑ */();
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 1;
      int k1 = 3 << 3;
      int l1 = (2 ^ 5) << 3 ^ 4;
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
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
   }

   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      return this.spr_u2031_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }
}
