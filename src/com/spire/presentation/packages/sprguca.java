package com.spire.presentation.packages;

public class sprguca {
   public static int spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(int i, int j) {
      return (int)((i & 4294967295L) >> j);
   }

   public static char[] spr_u2589__u2046_/* $VF was: spr▉⁆ */(byte[] abyte) {
      return sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2449__u215C_/* $VF was: spr⑉⅜ */(abyte);
   }

   public static byte[] spr_u215D__u201D_/* $VF was: spr⅝” */(String s) {
      return sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
   }

   public static int spr_u2546__u2505_/* $VF was: spr╆┅ */(spriez spriez, byte[] abyte, int i, int j) {
      if (abyte.length == 0) {
         return 0;
      }

      char[] achar1 = new char[abyte.length];
      byte b0 = 1;
      char[] achar = achar1;
      int k;
      if ((k = spriez.spr_u2532__u2514_/* $VF was: spr┲└ */(achar, i, j)) == 0) {
         return -1;
      }

      int l;
      for (int i1 = l = i; i1 < i + k; i1 = l) {
         int j1 = l;
         b0 = (byte)achar[l];
         l++;
         abyte[j1] = b0;
      }

      return k;
   }
}
