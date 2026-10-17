package com.spire.presentation.packages;

public class sproyca implements sprnaa {
   private static final byte[] spr_u2031_;

   @Override
   public int spr_uFE34_() {
      return 1;
   }

   @Override
   public int spr_u222B_/* $VF was: spr∫ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      int l = 0;
      byte b0 = 0;

      for (int i1 = l; i1 < j; i1 = ++l) {
         abyte1[k + b0] = spr_u2031_[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6) >> 4 & 15];
         int j1 = k + b0 + 1;
         byte b1 = spr_u2031_[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6) & 15];
         i++;
         b0 += 2;
         abyte1[j1] = b1;
      }

      return j * 2;
   }

   @Override
   public int spr_u203C_/* $VF was: spr‼ */() {
      return 2;
   }

   static {
      byte[] abyte = new byte[16];
      boolean flag = true;
      abyte[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('0', 4);
      abyte[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('1', 4);
      abyte[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('2', 4);
      abyte[3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('3', 4);
      abyte[4] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('4', 4);
      abyte[5] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('5', 4);
      abyte[6] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('6', 4);
      abyte[7] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('7', 4);
      abyte[8] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('8', 4);
      abyte[9] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('9', 4);
      abyte[10] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('a', 4);
      abyte[11] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('b', 4);
      abyte[12] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('c', 4);
      abyte[13] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('d', 4);
      abyte[14] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('e', 4);
      abyte[15] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('f', 4);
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
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) < spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('a', 4), 6)) {
            b2 = b1;
            abyte1[k] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) - 48 << 4, 9);
         } else {
            abyte1[k] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) - 97 + 10 << 4, 9);
            b2 = b1;
         }

         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b2, 6) < spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('a', 4), 6)) {
            abyte1[k] = (byte)(
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte1[k], 6)
                  + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) - 48, 9), 6)
            );
         } else {
            abyte1[k] = (byte)(
               spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte1[k], 6)
                  + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) - 97 + 10, 9), 6)
            );
         }

         k++;
      }

      return l;
   }
}
