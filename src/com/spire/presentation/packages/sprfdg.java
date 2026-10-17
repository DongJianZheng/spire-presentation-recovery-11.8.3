package com.spire.presentation.packages;

public class sprfdg {
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 67;
   public static final int spr_u2026_ = 16;
   public static final int spr_u203C_ = 7;
   public static final int spr_u201D_ = 2144;
   public static final int spr_u2031_ = 64;

   public static void spr_u2505__u2242_/* $VF was: spr┅≂ */(byte[] abyte, int i, byte[] abyte1, int j) {
      spr_u252E__u2242_/* $VF was: spr┮≂ */(abyte, i, 2144);
      sprvtf.spr_u257F__u2242_/* $VF was: spr╿≂ */(abyte, i, 2144L, abyte1, j);
   }

   public static void spr_u250F__u2243_/* $VF was: spr┏≃ */(sprptf sprptf, byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k, int l) {
      int j1;
      for (int l1 = j1 = 0; l1 < 32; l1 = j1) {
         int i2 = j1 + i;
         byte b0 = abyte1[j1 + j];
         j1++;
         abyte[i2] = b0;
      }

      int i1;
      for (int k1 = i1 = 0; k1 < l && i1 < 16; k1 = i1) {
         sprptf.spr_u250B__u2243_/* $VF was: spr┋≃ */(abyte, i, abyte, i, abyte2, k + i1++ * 32);
      }
   }

   public void spr_u2580__u2242_/* $VF was: spr▀≂ */(sprptf sprptf, byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k) {
      int i1 = 0;
      spr_u2505__u2242_/* $VF was: spr┅≂ */(abyte, i, abyte1, j);

      for (int l = 0; i1 < 67; i1 = l) {
         int j1 = i + l * 32;
         int k1 = i + l * 32;
         l++;
         spr_u250F__u2243_/* $VF was: spr┏≃ */(sprptf, abyte, j1, abyte, k1, abyte2, k, 15);
      }
   }

   public void spr_u251A__u2242_/* $VF was: spr┚≂ */(sprptf sprptf, byte[] abyte, byte[] abyte1, int i, byte[] abyte2, byte[] abyte3) {
      int[] aint1 = new int[67];
      int i2 = 1;
      int[] aint = aint1;
      int k = 0;

      int j;
      for (int i1 = j = 0; i1 < 64; i1 = j) {
         aint[j] = abyte2[j / 2] & 15;
         aint[j + 1] = (abyte2[j / 2] & 255) >>> 4;
         int l;
         int j1 = l = k + (15 - aint[j]);
         i2 = aint[j + 1];
         j += 2;
         k = j1 + (15 - i2);
      }

      for (int k1 = j; k1 < 67; k1 = j) {
         aint[j] = k & 15;
         j++;
         k >>>= 4;
      }

      for (int l1 = j = 0; l1 < 67; l1 = j) {
         spr_u250F__u2243_/* $VF was: spr┏≃ */(sprptf, abyte, j * 32, abyte1, i + j * 32, abyte3, aint[j] * 32, 15 - aint[j++]);
      }
   }

   public void spr_u253D__u2242_/* $VF was: spr┽≂ */(sprptf sprptf, byte[] abyte, int i, byte[] abyte1, byte[] abyte2, byte[] abyte3) {
      int[] aint1 = new int[67];
      int i2 = 1;
      int[] aint = aint1;
      int k = 0;

      int j;
      for (int i1 = j = 0; i1 < 64; i1 = j) {
         aint[j] = abyte1[j / 2] & 15;
         aint[j + 1] = (abyte1[j / 2] & 255) >>> 4;
         int l;
         int j1 = l = k + (15 - aint[j]);
         i2 = aint[j + 1];
         j += 2;
         k = j1 + (15 - i2);
      }

      for (int k1 = j; k1 < 67; k1 = j) {
         aint[j] = k & 15;
         j++;
         k >>>= 4;
      }

      spr_u2505__u2242_/* $VF was: spr┅≂ */(abyte, i, abyte2, 0);

      for (int l1 = j = 0; l1 < 67; l1 = j) {
         spr_u250F__u2243_/* $VF was: spr┏≃ */(sprptf, abyte, i + j * 32, abyte, i + j * 32, abyte3, 0, aint[j++]);
      }
   }


    private static  void spr_u252E__u2242_(byte[] arg0, int arg1, int arg2) {
        int n;
        int n2 = n = 0;
        while (n2 != arg2) {
            int n3 = n + arg1;
            arg0[n3] = 0;
            n2 = ++n;
        }
    }
}
