package com.spire.presentation.packages;

public class sprwwk extends sproal {
   public static final int spr_u2031_ = 24;

   public static boolean spr_u215D__u2446_/* $VF was: spr⅝⑆ */(byte[] abyte, int i) {
      return abyte.length == 16 ? spr_uFE3B__u2446_/* $VF was: spr︻⑆ */(abyte, i) : spr_u2521__u2446_/* $VF was: spr┡⑆ */(abyte, i);
   }

   public static boolean spr_u2545__uFE3C_/* $VF was: spr╅︼ */(byte[] abyte, int i) {
      return spr_u2122__uFE3C_/* $VF was: spr™︼ */(abyte, i, abyte.length - i);
   }

   public sprwwk(byte[] abyte) {
      super(abyte);
      if (spr_u2122__uFE3C_/* $VF was: spr™︼ */(abyte, 0, abyte.length)) {
         throw new IllegalArgumentException(
            sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fI\u0019X\u0000M\u0019\u001d\u0019RM^\u001fX\fI\b\u001d\u001aX\fVMy(n\bY\b\u001d\u0006X\u0014")
         );
      }
   }

   public static boolean spr_uFE3B__u2446_/* $VF was: spr︻⑆ */(byte[] abyte, int i) {
      boolean flag = false;

      int j;
      for (int k = j = i; k != i + 8; k = ++j) {
         if (abyte[j] != abyte[j + 8]) {
            flag = true;
         }
      }

      return flag;
   }

   public static boolean spr_u2122__uFE3C_/* $VF was: spr™︼ */(byte[] abyte, int i, int j) {
      int k;
      for (int l = k = i; l < j; l = k) {
         if (sproal.spr_u2545__uFE3C_/* $VF was: spr╅︼ */(abyte, k)) {
            return true;
         }

         k += 8;
      }

      return false;
   }

   public static boolean spr_u2521__u2446_/* $VF was: spr┡⑆ */(byte[] abyte, int i) {
      boolean flag = false;
      boolean flag1 = false;
      boolean flag2 = false;

      int j;
      for (int k = j = i; k != i + 8; k = j) {
         flag |= abyte[j] != abyte[j + 8];
         flag1 |= abyte[j] != abyte[j + 16];
         boolean flag3 = flag2 | abyte[j + 8] != abyte[j + 16];
         j++;
         flag2 = flag3;
      }

      return flag && flag1 && flag2;
   }
}
