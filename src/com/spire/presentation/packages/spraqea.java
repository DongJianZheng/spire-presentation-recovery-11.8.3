package com.spire.presentation.packages;

public class spraqea extends sprkoea {
   public spraqea(sprhba sprhba, spruyea spruyea) {
      super(sprhba, spruyea);
   }

   @Override
   public int[] spr_u252A__u222F_/* $VF was: spr┪∯ */(byte[] abyte) {
      int[] aint1 = new int[abyte.length / 3];
      int k = 1;
      int[] aint = aint1;
      int i = 0;

      byte b0;
      for (byte b1 = b0 = 0; b1 < abyte.length; b1 = b0) {
         int j = i;
         k = 0xFF000000 | (abyte[b0] & 255) << 16 | (abyte[b0 + 1] & 255) << 8 | abyte[b0 + 2] & 255;
         i++;
         aint[j] = k;
         b0 += 3;
      }

      return aint;
   }
}
