package com.spire.presentation.packages;

public class sprbfg {
   public static void spr_u2120__u2247_/* $VF was: spr℠≇ */(byte[] abyte, int i, long j) {
      abyte[i + 0] = (byte)(j >> 0 & 255L);
      abyte[i + 1] = (byte)(j >> 8 & 255L);
      abyte[i + 2] = (byte)(j >> 16 & 255L);
      abyte[i + 3] = (byte)(j >> 24 & 255L);
      abyte[i + 4] = (byte)(j >> 32 & 255L);
      abyte[i + 5] = (byte)(j >> 40 & 255L);
      abyte[i + 6] = (byte)(j >> 48 & 255L);
      abyte[i + 7] = (byte)(j >> 56 & 255L);
   }

   public static short spr_u2535__u2247_/* $VF was: spr┵≇ */(byte[] abyte, int i, int j) {
      return (short)(sprpxe.spr_u253B__u222C_/* $VF was: spr┻∬ */(abyte, i) & j);
   }

   public static int spr_u251F__u2247_/* $VF was: spr┟≇ */(byte[] abyte, int i) {
      return sprpxe.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i);
   }

   public static void spr_u2594__u2247_/* $VF was: spr▔≇ */(byte[] abyte, int i, short j) {
      abyte[i + 0] = (byte)(j & 0xFF);
      abyte[i + 1] = (byte)(j >> 8);
   }

   public static short spr_u224C__u2328_/* $VF was: spr≌⌨ */(short i, int j) {
      short short1;
      short short2;
      short short3;
      i = (short)(
         (
                  (
                        short3 = (short)(
                           ((short2 = (short)(((short1 = (short)((i & 0xFF) << 8 | (i & 0xFF00) >> 8)) & 3855) << 4 | (short1 & '\uf0f0') >> 4)) & 13107) << 2
                              | (short2 & '쳌') >> 2
                        )
                     )
                     & 21845
               )
               << 1
            | (short3 & 'ꪪ') >> 1
      );
      return j == 12 ? (short)(i >> 4) : (short)(i >> 3);
   }

   public static long spr_u2545__u2328_/* $VF was: spr╅⌨ */(byte[] abyte, int i) {
      return sprpxe.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, i);
   }
}
