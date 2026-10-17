package com.spire.presentation.packages;

public class sprcuf {
   public static void spr_u2026__u2247_/* $VF was: spr…≇ */(int[] aint, int[] aint1, int i, int j) {
      byte b0 = 8;
      short short1 = 128;
      int k;
      int[] aint9 = new int[k = 1 << j];
      int k2 = 1;
      int[] aint2 = aint9;
      aint9 = new int[k];
      k2 = 1;
      int[] aint3 = aint9;
      aint9 = new int[b0 - 1];
      k2 = 1;
      int[] aint4 = aint9;
      aint9 = new int[short1];
      k2 = 1;
      int[] aint5 = aint9;
      aint9 = new int[short1];
      k2 = 1;
      int[] aint6 = aint9;
      aint9 = new int[b0 - 1];
      k2 = 1;
      int[] aint7 = aint9;
      aint9 = new int[short1];
      k2 = 1;
      int[] aint8 = aint9;
      int k1 = 0;
      spr_u2519__u224C_/* $VF was: spr┙≌ */(aint7, b0);
      spr_u232B__u224C_/* $VF was: spr⌫≌ */(aint8, aint7, b0 - 1);
      spr_u00AC__u2247_/* $VF was: spr¬≇ */(aint2, aint3, aint1, j, j);

      for (int l = 0; k1 < b0 - 1; k1 = l) {
         k2 = aint7[l];
         int j2 = l;
         k2 = spraeg.spr_u253E__u2046_/* $VF was: spr┾⁆ */(k2, aint7[l]) ^ aint7[l];
         l++;
         aint4[j2] = k2;
      }

      spr_u2018__u2247_/* $VF was: spr‘≇ */(aint5, aint2, (i + 1) / 2, b0 - 1, j - 1, aint4, j, b0);
      spr_u2018__u2247_/* $VF was: spr‘≇ */(aint6, aint3, i / 2, b0 - 1, j - 1, aint4, j, b0);
      int j1 = 1;
      j1 = 1 << b0 - 1;
      System.arraycopy(aint6, 0, aint, j1, j1);
      aint[0] = aint5[0];
      aint[j1] ^= aint5[0];

      int i1;
      for (int l1 = i1 = 1; l1 < j1; l1 = i1) {
         aint[i1] = aint5[i1] ^ spraeg.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aint8[i1], aint6[i1]);
         int i2 = j1 + i1;
         k2 = aint[j1 + i1] ^ aint[i1];
         i1++;
         aint[i2] = k2;
      }
   }

   public static void spr_u2018__u2247_/* $VF was: spr‘≇ */(int[] aint, int[] aint1, int i, int j, int k, int[] aint2, int l, int i1) {
      int j1 = 1 << l - 2;
      int k1 = 1 << i1 - 2;
      int[] aint11 = new int[j1];
      int j7 = 1;
      int[] aint3 = aint11;
      aint11 = new int[j1];
      j7 = 1;
      int[] aint4 = aint11;
      aint11 = new int[i1 - 2];
      j7 = 1;
      int[] aint5 = aint11;
      aint11 = new int[i1 - 2];
      j7 = 1;
      int[] aint6 = aint11;
      int l1 = 1;
      aint11 = new int[k1];
      j7 = 1;
      int[] aint7 = aint11;
      aint11 = new int[k1];
      j7 = 1;
      int[] aint8 = aint11;
      aint11 = new int[k1];
      j7 = 1;
      int[] aint9 = aint11;
      aint11 = new int[i1 - l + 1];
      j7 = 1;
      int[] aint10 = aint11;
      byte b0 = 0;
      if (k == 1) {
         int k3;
         for (int i5 = k3 = 0; i5 < j; i5 = k3) {
            int k6 = k3;
            j7 = spraeg.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aint2[k3], aint1[1]);
            k3++;
            aint10[k6] = j7;
         }

         aint[0] = aint1[0];
         b0 = 1;

         for (int j5 = k3 = 0; j5 < j; j5 = k3) {
            int l3;
            for (int k5 = l3 = 0; k5 < b0; k5 = l3) {
               int l6 = b0 + l3;
               j7 = aint[l3] ^ aint10[k3];
               l3++;
               aint[l6] = j7;
            }

            k3++;
            b0 <<= 1;
         }
      } else {
         if (aint2[j - 1] != 1) {
            int i2 = 1;
            int k2 = 1;
            k2 = 1 << k;

            int j2;
            for (int i4 = j2 = 1; i4 < k2; i4 = j2) {
               i2 = spraeg.spr_u253E__u2046_/* $VF was: spr┾⁆ */(i2, aint2[j - 1]);
               int i7 = j2;
               j7 = spraeg.spr_u253E__u2046_/* $VF was: spr┾⁆ */(i2, aint1[j2]);
               j2++;
               aint1[i7] = j7;
            }
         }

         spr_u00AC__u2247_/* $VF was: spr¬≇ */(aint3, aint4, aint1, k, l);

         int l2;
         for (int j4 = l2 = 0; j4 < j - 1; j4 = l2) {
            aint5[l2] = spraeg.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aint2[l2], spraeg.spr_u232C__u2042_/* $VF was: spr⌬⁂ */(aint2[j - 1]));
            j7 = aint5[l2];
            int l5 = l2;
            j7 = spraeg.spr_u253E__u2046_/* $VF was: spr┾⁆ */(j7, aint5[l2]) ^ aint5[l2];
            l2++;
            aint6[l5] = j7;
         }

         spr_u232B__u224C_/* $VF was: spr⌫≌ */(aint7, aint5, j - 1);
         spr_u2018__u2247_/* $VF was: spr‘≇ */(aint8, aint3, (i + 1) / 2, j - 1, k - 1, aint6, l, i1);
         l1 = 1;
         l1 = 1 << (j - 1 & 15);
         if (i <= 3) {
            int k4 = 1;
            aint[0] = aint8[0];
            aint[l1] = aint8[0] ^ aint4[0];

            for (int i3 = 1; k4 < l1; k4 = i3) {
               aint[i3] = aint8[i3] ^ spraeg.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aint7[i3], aint4[0]);
               int i6 = l1 + i3;
               j7 = aint[i3] ^ aint4[0];
               i3++;
               aint[i6] = j7;
            }
         } else {
            spr_u2018__u2247_/* $VF was: spr‘≇ */(aint9, aint4, i / 2, j - 1, k - 1, aint6, l, i1);
            System.arraycopy(aint9, 0, aint, l1, l1);
            int l4 = 1;
            aint[0] = aint8[0];
            aint[l1] ^= aint8[0];

            for (int j3 = 1; l4 < l1; l4 = j3) {
               aint[j3] = aint8[j3] ^ spraeg.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aint7[j3], aint9[j3]);
               int j6 = l1 + j3;
               j7 = aint[l1 + j3] ^ aint[j3];
               j3++;
               aint[j6] = j7;
            }
         }
      }
   }

   public static void spr_u2031__u224C_/* $VF was: spr‱≌ */(int[] aint, int[] aint1, int[] aint2, int i, int j) {
      int k = 1;
      k = 1 << i - 2;
      int l = 1 << j - 2;
      int[] aint9 = new int[2 * l];
      int l1 = 1;
      int[] aint3 = aint9;
      aint9 = new int[2 * l];
      l1 = 1;
      int[] aint4 = aint9;
      aint9 = new int[l];
      l1 = 1;
      int[] aint5 = aint9;
      aint9 = new int[l];
      l1 = 1;
      int[] aint6 = aint9;
      aint9 = new int[l];
      l1 = 1;
      int[] aint7 = aint9;
      aint9 = new int[l];
      l1 = 1;
      int[] aint8 = aint9;
      int j1 = 0;
      spruxf.spr_u252A__u224B_/* $VF was: spr┪≋ */(aint2, 3 * k, aint3, 0, 2 * k);
      spruxf.spr_u252A__u224B_/* $VF was: spr┪≋ */(aint2, 3 * k, aint3, k, 2 * k);
      spruxf.spr_u252A__u224B_/* $VF was: spr┪≋ */(aint2, 0, aint4, 0, 4 * k);

      for (int i1 = 0; j1 < k; j1 = i1) {
         aint3[i1] ^= aint2[2 * k + i1];
         int k1 = k + i1;
         l1 = aint4[k + i1] ^ aint3[i1];
         i1++;
         aint4[k1] = l1;
      }

      spr_u00AC__u2247_/* $VF was: spr¬≇ */(aint5, aint6, aint3, i - 1, j);
      spr_u00AC__u2247_/* $VF was: spr¬≇ */(aint7, aint8, aint4, i - 1, j);
      spruxf.spr_u252A__u224B_/* $VF was: spr┪≋ */(aint7, 0, aint, 0, 2 * k);
      spruxf.spr_u252A__u224B_/* $VF was: spr┪≋ */(aint5, 0, aint, k, 2 * k);
      spruxf.spr_u252A__u224B_/* $VF was: spr┪≋ */(aint8, 0, aint1, 0, 2 * k);
      spruxf.spr_u252A__u224B_/* $VF was: spr┪≋ */(aint6, 0, aint1, k, 2 * k);
   }

   public static void spr_u00AC__u2247_/* $VF was: spr¬≇ */(int[] aint, int[] aint1, int[] aint2, int i, int j) {
      switch (i) {
         case 1:

            aint[0] = aint2[0];
            aint1[0] = aint2[1];
            return;
         case 2:
            aint[0] = aint2[0];
            aint[1] = aint2[2] ^ aint2[3];
            aint1[0] = aint2[1] ^ aint[1];
            aint1[1] = aint2[3];
            return;
         case 3:
            aint[0] = aint2[0];
            aint[2] = aint2[4] ^ aint2[6];
            aint[3] = aint2[6] ^ aint2[7];
            aint1[1] = aint2[3] ^ aint2[5] ^ aint2[7];
            aint1[2] = aint2[5] ^ aint2[6];
            aint1[3] = aint2[7];
            aint[1] = aint2[2] ^ aint[2] ^ aint1[1];
            aint1[0] = aint2[1] ^ aint[1];
            return;
         case 4:
            aint[4] = aint2[8] ^ aint2[12];
            aint[6] = aint2[12] ^ aint2[14];
            aint[7] = aint2[14] ^ aint2[15];
            aint1[5] = aint2[11] ^ aint2[13];
            aint1[6] = aint2[13] ^ aint2[14];
            aint1[7] = aint2[15];
            aint[5] = aint2[10] ^ aint2[12] ^ aint1[5];
            aint1[4] = aint2[9] ^ aint2[13] ^ aint[5];
            aint[0] = aint2[0];
            aint1[3] = aint2[7] ^ aint2[11] ^ aint2[15];
            aint[3] = aint2[6] ^ aint2[10] ^ aint2[14] ^ aint1[3];
            aint[2] = aint2[4] ^ aint[4] ^ aint[3] ^ aint1[3];
            aint1[1] = aint2[3] ^ aint2[5] ^ aint2[9] ^ aint2[13] ^ aint1[3];
            aint1[2] = aint2[3] ^ aint1[1] ^ aint[3];
            aint[1] = aint2[2] ^ aint[2] ^ aint1[1];
            aint1[0] = aint2[1] ^ aint[1];
            return;
         default:
            spr_u2031__u224C_/* $VF was: spr‱≌ */(aint, aint1, aint2, i, j);
      }
   }

   public static void spr_u2519__u224C_/* $VF was: spr┙≌ */(int[] aint, int i) {
      int j;
      for (int k = j = 0; k < i - 1; k = j) {
         int j1 = i - 1;
         int l = j;
         int i1 = 1 << j1 - j;
         j++;
         aint[l] = i1;
      }
   }

   public static void spr_u232B__u224C_/* $VF was: spr⌫≌ */(int[] aint, int[] aint1, int i) {
      int j;
      int k;
      for (int l = j = aint[0] = 0; l < i; l = ++j) {
         for (l = k = 0; l < 1 << j; l = k) {
            l = (1 << j) + k;
            int i1 = aint1[j] ^ aint[k];
            k++;
            aint[l] = i1;
         }
      }
   }

   public static void spr_uFE3B__u2247_/* $VF was: spr︻≇ */(byte[] abyte, int[] aint, int i, int[] aint1) {
      byte b0 = 8;
      short short1 = 255;
      int[] aint4 = new int[b0 - 1];
      byte b1 = 1;
      int[] aint2 = aint4;
      aint4 = new int[i];
      b1 = 1;
      int[] aint3 = aint4;
      int j = i;
      int i1 = 1;
      spr_u2519__u224C_/* $VF was: spr┙≌ */(aint2, b0);
      spr_u232B__u224C_/* $VF was: spr⌫≌ */(aint3, aint2, b0 - 1);
      abyte[0] = (byte)(abyte[0] ^ 1 ^ spruxf.spr_u2155__u2243_/* $VF was: spr⅕≃ */(-aint[0] >> 15));
      abyte[0] = (byte)(abyte[0] ^ 1 ^ spruxf.spr_u2155__u2243_/* $VF was: spr⅕≃ */(-aint[j] >> 15));

      for (int k = 1; i1 < j; i1 = k) {
         int l = short1 - aint1[aint3[k]];
         abyte[l] = (byte)(abyte[l] ^ 1 ^ Math.abs(-aint[k] >> 15));
         int j1 = l = short1 - aint1[aint3[k] ^ 1];
         b1 = (byte)(abyte[j1] ^ 1 ^ Math.abs(-aint[j + k] >> 15));
         k++;
         abyte[j1] = b1;
      }
   }
}
