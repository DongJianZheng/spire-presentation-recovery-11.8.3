package com.spire.presentation.packages;

public class sprayea extends sprkoea {
   @Override
   public int[] spr_u252A__u222F_/* $VF was: spr┪∯ */(byte[] abyte) {
      int[] aint1 = new int[abyte.length];
      int l = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         l = 0xFF000000 | (abyte[i] & 255) << 16 | (abyte[i] & 255) << 8 | abyte[i] & 255;
         i++;
         aint[k] = l;
      }

      return aint;
   }

   public sprayea(sprhba sprhba, spruyea spruyea) {
      super(sprhba, spruyea);
   }
}
