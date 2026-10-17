package com.spire.presentation.packages;

@sprtea
public class sprawm {
   public static int[] spr_u201D_;
   private static byte[] spr_u2031_;

   public static short spr_u2533__u2504_/* $VF was: spr┳┄ */(int i) {
      return (short)((spr_u2031_[i & 15] & 255) << 12 | (spr_u2031_[i >> 4 & 15] & 255) << 8 | (spr_u2031_[i >> 8 & 15] & 255) << 4 | spr_u2031_[i >> 12] & 0xFF);
   }

   static {
      byte[] aint = new byte[16];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 8;
      aint[2] = 4;
      aint[3] = 12;
      aint[4] = 2;
      aint[5] = 10;
      aint[6] = 6;
      aint[7] = 14;
      aint[8] = 1;
      aint[9] = 9;
      aint[10] = 5;
      aint[11] = 13;
      aint[12] = 3;
      aint[13] = 11;
      aint[14] = 7;
      aint[15] = 15;
      spr_u2031_ = (byte[])aint;
      int[] aint__int_array_735_13 = new int[19];
      flag = true;
      aint__int_array_735_13[0] = 16;
      aint__int_array_735_13[1] = 17;
      aint__int_array_735_13[2] = 18;
      aint__int_array_735_13[3] = 0;
      aint__int_array_735_13[4] = 8;
      aint__int_array_735_13[5] = 7;
      aint__int_array_735_13[6] = 9;
      aint__int_array_735_13[7] = 6;
      aint__int_array_735_13[8] = 10;
      aint__int_array_735_13[9] = 5;
      aint__int_array_735_13[10] = 11;
      aint__int_array_735_13[11] = 4;
      aint__int_array_735_13[12] = 12;
      aint__int_array_735_13[13] = 3;
      aint__int_array_735_13[14] = 13;
      aint__int_array_735_13[15] = 2;
      aint__int_array_735_13[16] = 14;
      aint__int_array_735_13[17] = 1;
      aint__int_array_735_13[18] = 15;
      spr_u201D_ = aint__int_array_735_13;
   }
}
