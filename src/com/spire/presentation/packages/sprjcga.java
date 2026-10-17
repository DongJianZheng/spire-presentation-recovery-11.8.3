package com.spire.presentation.packages;

public final class sprjcga {
   public static byte spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      long j;
      if ((j = spracda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta)) > 255L) {
         throw new sprskia(sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010=*)#|23)|*=4;#r"));
      } else {
         return (byte)(j & 4294967295L);
      }
   }

   public static boolean spr_u232E__u215F_/* $VF was: spr⌮⅟ */(String s, int i, sprcta sprcta, byte[] abyte) {
      long j = 0L;
      abyte[0] = 0;
      long[] along1 = new long[1];
      boolean flag1 = true;
      along1[0] = j;
      long[] along = along1;
      boolean flag = !spracda.spr_u222F__u215A_/* $VF was: spr∯⅚ */(s, i, sprcta, along);
      j = along[0];
      if (flag) {
         return false;
      }

      if ((j & 4294967295L) > 255L) {
         return false;
      }

      abyte[0] = (byte)(j & 4294967295L);
      return true;
   }

   public static byte spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static boolean spr_u2582__u215E_/* $VF was: spr▂⅞ */(String s, byte[] abyte) {
      return spr_u232E__u215F_/* $VF was: spr⌮⅟ */(s, 7, null, abyte);
   }

   public static byte spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, null);
   }

   public static byte spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, null);
   }
}
