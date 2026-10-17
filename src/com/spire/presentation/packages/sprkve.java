package com.spire.presentation.packages;

public class sprkve implements sprvj {
   private static final byte[] spr_u2031_;

   @Override
   public int spr_u203C_/* $VF was: spr‼ */() {
      return 2;
   }

   @Override
   public int spr_uFE34_() {
      return 1;
   }

   static {
      byte[] abyte = new byte[16];
      boolean flag = true;
      abyte[0] = 48;
      abyte[1] = 49;
      abyte[2] = 50;
      abyte[3] = 51;
      abyte[4] = 52;
      abyte[5] = 53;
      abyte[6] = 54;
      abyte[7] = 55;
      abyte[8] = 56;
      abyte[9] = 57;
      abyte[10] = 97;
      abyte[11] = 98;
      abyte[12] = 99;
      abyte[13] = 100;
      abyte[14] = 101;
      abyte[15] = 102;
      spr_u2031_ = abyte;
   }

   @Override
   public int spr_u2031_/* $VF was: spr‱ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      int l = j / 2;

      int i1;
      for (int j1 = i1 = 0; j1 < l; j1 = ++i1) {
         byte b0 = abyte[i + i1 * 2];
         byte b1 = abyte[i + i1 * 2 + 1];
         byte b2;
         if (b0 < 97) {
            b2 = b1;
            abyte1[k] = (byte)(b0 - 48 << 4);
         } else {
            abyte1[k] = (byte)(b0 - 97 + 10 << 4);
            b2 = b1;
         }

         if (b2 < 97) {
            abyte1[k] += (byte)(b1 - 48);
         } else {
            abyte1[k] += (byte)(b1 - 97 + 10);
         }

         k++;
      }

      return l;
   }

   @Override
   public int spr_u222B_/* $VF was: spr∫ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      int l = 0;
      byte b0 = 0;

      for (int i1 = l; i1 < j; i1 = ++l) {
         abyte1[k + b0] = spr_u2031_[abyte[i] >> 4 & 15];
         int j1 = k + b0 + 1;
         byte b1 = spr_u2031_[abyte[i] & 15];
         i++;
         b0 += 2;
         abyte1[j1] = b1;
      }

      return j * 2;
   }
}
