package com.spire.presentation.packages;

public class sprfeg {
   public static void spr_u2540__u2243_/* $VF was: spr╀≃ */(sprptf sprptf, byte[] abyte, int i, int j, byte[] abyte1, sprkyf sprkyf, byte[] abyte2, int k) {
      sprkyf sprkyfx = new sprkyf(sprkyf);
      byte[] aint1 = new byte[(j + 1) * 32];
      int l2 = 1;
      byte[] abyte3 = (byte[])aint1;
      int[] aint1__int_array_735_6 = new int[j + 1];
      l2 = 1;
      int[] aint = aint1__int_array_735_6;
      int j1 = 0;
      sprkyf sprkyfxx = sprkyfx;

      for (int l = (int)(sprkyfx.spr_u2031_ + (1 << j)); sprkyfxx.spr_u2031_ < l; sprkyfx.spr_u2031_++) {
         int k2 = j1;
         spr_u2585__u2242_/* $VF was: spr▅≂ */(sprptf, abyte3, j1 * 32, abyte2, k, abyte1, sprkyfx);
         j1++;
         aint[k2] = 0;

         for (int l1 = j1; l1 > 1 && aint[j1 - 1] == aint[j1 - 2]; l1 = j1) {
            int k1 = 2 * (aint[j1 - 1] + 7) * 32;
            sprptf.spr_u2503__u2242_/* $VF was: spr┃≂ */(abyte3, (j1 - 2) * 32, abyte3, (j1 - 2) * 32, abyte2, k + k1);
            l2 = j1 - 2;
            int i3 = aint[j1 - 2] + 1;
            j1--;
            aint[l2] = i3;
         }

         sprkyfxx = sprkyfx;
      }

      int i1;
      for (int i2 = i1 = 0; i2 < 32; i2 = i1) {
         int j2 = i + i1;
         byte b0 = abyte3[i1];
         i1++;
         abyte[j2] = b0;
      }
   }

   public static void spr_u232C__u2243_/* $VF was: spr⌬≃ */(sprptf sprptf, byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k) {
      int l = 67;
      int j1 = 0;

      int i1;
      for (int l1 = i1 = 0; l1 < 7; l1 = ++i1) {
         for (int k1 = j1 = 0; k1 < l >>> 1; k1 = j1) {
            int i2 = j + j1 * 32;
            int j2 = j + j1 * 2 * 32;
            int k2 = i1 * 2;
            j1++;
            sprptf.spr_u2503__u2242_/* $VF was: spr┃≂ */(abyte1, i2, abyte1, j2, abyte2, k + k2 * 32);
         }

         if ((l & 1) != 0) {
            System.arraycopy(abyte1, j + (l - 1) * 32, abyte1, j + (l >>> 1) * 32, 32);
            l = (l >>> 1) + 1;
         } else {
            l >>>= 1;
         }
      }

      System.arraycopy(abyte1, j, abyte, i, 32);
   }

   public static void spr_u2585__u2242_/* $VF was: spr▅≂ */(sprptf sprptf, byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, sprkyf sprkyf) {
      byte[] abyte5 = new byte[32];
      boolean flag = true;
      byte[] abyte3 = abyte5;
      abyte5 = new byte[2144];
      flag = true;
      byte[] abyte4 = abyte5;
      sprfdg sprfdg = new sprfdg();
      sprvtf.spr_uFE3C__u2243_/* $VF was: spr︼≃ */(sprptf, abyte3, 0, abyte2, sprkyf);
      sprfdg.spr_u2580__u2242_/* $VF was: spr▀≂ */(sprptf, abyte4, 0, abyte3, 0, abyte1, j);
      spr_u232C__u2243_/* $VF was: spr⌬≃ */(sprptf, abyte, i, abyte4, 0, abyte1, j);
   }
}
