package com.spire.presentation.packages;

public class sprtdd extends sprnld {
   public static final int spr_u203C_ = 8;
   private static byte[] spr_u201D_ = new byte[]{
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      1,
      31,
      31,
      31,
      31,
      14,
      14,
      14,
      14,
      -32,
      -32,
      -32,
      -32,
      -15,
      -15,
      -15,
      -15,
      -2,
      -2,
      -2,
      -2,
      -2,
      -2,
      -2,
      -2,
      1,
      -2,
      1,
      -2,
      1,
      -2,
      1,
      -2,
      31,
      -32,
      31,
      -32,
      14,
      -15,
      14,
      -15,
      1,
      -32,
      1,
      -32,
      1,
      -15,
      1,
      -15,
      31,
      -2,
      31,
      -2,
      14,
      -2,
      14,
      -2,
      1,
      31,
      1,
      31,
      1,
      14,
      1,
      14,
      -32,
      -2,
      -32,
      -2,
      -15,
      -2,
      -15,
      -2,
      -2,
      1,
      -2,
      1,
      -2,
      1,
      -2,
      1,
      -32,
      31,
      -32,
      31,
      -15,
      14,
      -15,
      14,
      -32,
      1,
      -32,
      1,
      -15,
      1,
      -15,
      1,
      -2,
      31,
      -2,
      31,
      -2,
      14,
      -2,
      14,
      31,
      1,
      31,
      1,
      14,
      1,
      14,
      1,
      -2,
      -32,
      -2,
      -32,
      -2,
      -15,
      -2,
      -15
   };
   private static final int spr_u2031_ = 16;

   public static boolean spr_u2545__uFE3C_/* $VF was: spr╅︼ */(byte[] abyte, int i) {
      if (abyte.length - i < 8) {
         throw new IllegalArgumentException(sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\rOH[\tB\rD\u0001W\u0004\u0016\u001cY\u0007\u0016\u001b^\u0007D\u001c\u0018"));
      }

      int j;
      label30:
      for (int i1 = j = 0; i1 < 16; i1 = ++j) {
         int k;
         for (int l = k = 0; l < 8; l = ++k) {
            if (abyte[k + i] != spr_u201D_[j * 8 + k]) {
               continue label30;
            }
         }

         return true;
      }

      return false;
   }

   public static void spr_u2509__u2030_/* $VF was: spr┉‰ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         byte b0 = abyte[i];
         int k = i;
         byte b1 = (byte)(b0 & 254 | (b0 >> 1 ^ b0 >> 2 ^ b0 >> 3 ^ b0 >> 4 ^ b0 >> 5 ^ b0 >> 6 ^ b0 >> 7 ^ 1) & 1);
         i++;
         abyte[k] = b1;
      }
   }

   public sprtdd(byte[] abyte) {
      super(abyte);
      if (spr_u2545__uFE3C_/* $VF was: spr╅︼ */(abyte, 0)) {
         throw new IllegalArgumentException(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("E$P5I PpP?\u00043V5E$ApS5E;\u0004\u0014a\u0003\u0004;A)"));
      }
   }
}
