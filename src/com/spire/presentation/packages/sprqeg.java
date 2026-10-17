package com.spire.presentation.packages;


import com.spire.presentation.packages.sprael;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprocl;
import com.spire.presentation.packages.sprswk;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprxyy;
import java.security.SecureRandom;

public class sprqeg {
   public static void spr_u2526__u224B_/* $VF was: spr┦≋ */(byte[] abyte, byte[] abyte1, int i, int j) {
      int k = 0;

      int l;
      for (int j2 = l = 0; j2 != abyte1.length; j2 = l) {
         byte b1 = abyte1[l];
         l++;
         k += b1 & 1;
      }

      l = spr_u25A4__u224B_/* $VF was: spr▤≋ */(k - j);

      int i1;
      for (int j1 = i1 = 0; j1 < j; j1 = i1) {
         int l1 = i1;
         byte b2 = (byte)((abyte1[i1] ^ 1) & ~l ^ 1);
         i1++;
         abyte[l1] = b2;
      }

      for (int k1 = i1 = j; k1 < i; k1 = i1) {
         int i2 = i1;
         byte b0 = (byte)(abyte1[i1] & ~l);
         i1++;
         abyte[i2] = b0;
      }
   }

   public static void spr_u215C__u2243_/* $VF was: spr⅜≃ */(SecureRandom securerandom, byte[] abyte, int i, int j) {
      int[] aint1 = new int[i];
      int j1 = 1;
      int[] aint = aint1;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = k;
         j1 = spr_u254B__u224B_/* $VF was: spr╋≋ */(securerandom);
         k++;
         aint[i1] = j1;
      }

      spr_u250A__u224B_/* $VF was: spr┊≋ */(abyte, aint, i, j);
   }

   public static void spr_u2580__u224B_/* $VF was: spr▀≋ */(short[] ashort, byte[] abyte, int i, int j) {
      short[] ashort5 = new short[i + 1];
      short short3 = 1;
      short[] ashort1 = ashort5;
      ashort5 = new short[i + 1];
      short3 = 1;
      short[] ashort2 = ashort5;
      ashort5 = new short[i + 1];
      short3 = 1;
      short[] ashort3 = ashort5;
      ashort5 = new short[i + 1];
      short3 = 1;
      short[] ashort4 = ashort5;
      int k2 = 0;
      ashort3[0] = (short)spr_u2594__u224B_/* $VF was: spr▔≋ */(3, j);
      ashort1[0] = 1;
      ashort1[i - 1] = -1;
      ashort1[i] = -1;

      for (int k1 = 0; k2 < i; k2 = k1) {
         int k5 = i - 1 - k1;
         short3 = abyte[k1];
         k1++;
         ashort2[k5] = short3;
      }

      ashort2[i] = 0;
      int l1 = 1;

      int k;
      for (int l2 = k = 0; l2 < 2 * i - 1; l2 = k) {
         System.arraycopy(ashort4, 0, ashort4, 1, i);
         ashort4[0] = 0;
         int i1;
         l1 ^= (i1 = spr_u2587__u224B_/* $VF was: spr▇≋ */(-l1) & spr_u25A4__u224B_/* $VF was: spr▤≋ */(ashort2[0])) & (l1 ^ -l1);
         int i2;
         int i3 = i2 = 0;
         l1++;

         while (i3 < i + 1) {
            int j1 = i1 & (ashort1[i2] ^ ashort2[i2]);
            ashort1[i2] = (short)(ashort1[i2] ^ j1);
            ashort2[i2] = (short)(ashort2[i2] ^ j1);
            j1 = i1 & (ashort4[i2] ^ ashort3[i2]);
            ashort4[i2] = (short)(ashort4[i2] ^ j1);
            int j4 = i2;
            short3 = (short)(ashort3[i2] ^ j1);
            i2++;
            ashort3[j4] = short3;
            i3 = i2;
         }

         short short1 = ashort1[0];
         short short2 = ashort2[0];

         for (int j3 = i2 = 0; j3 < i + 1; j3 = i2) {
            int k4 = i2;
            short3 = (short)spr_u2593__u2243_/* $VF was: spr▓≃ */(short1 * ashort2[i2] - short2 * ashort1[i2], j);
            i2++;
            ashort2[k4] = short3;
         }

         for (int k3 = i2 = 0; k3 < i + 1; k3 = i2) {
            int l4 = i2;
            short3 = (short)spr_u2593__u2243_/* $VF was: spr▓≃ */(short1 * ashort3[i2] - short2 * ashort4[i2], j);
            i2++;
            ashort3[l4] = short3;
         }

         for (int l3 = i2 = 0; l3 < i; l3 = i2) {
            int i5 = i2;
            short3 = ashort2[i2 + 1];
            i2++;
            ashort2[i5] = short3;
         }

         k++;
         ashort2[i] = 0;
      }

      int l = spr_u2594__u224B_/* $VF was: spr▔≋ */(ashort1[0], j);

      int j2;
      for (int i4 = j2 = 0; i4 < i; i4 = j2) {
         int j5 = j2;
         short3 = (short)spr_u2593__u2243_/* $VF was: spr▓≃ */(l * ashort4[i - 1 - j2], j);
         j2++;
         ashort[j5] = short3;
      }
   }

   public static void spr_u232C__u224B_/* $VF was: spr⌬≋ */(byte[] abyte, byte[] abyte1) {
      int i;
      for (int j = i = 0; j < abyte1.length; j = i) {
         abyte[2 * i] = (byte)(abyte1[i] & 15);
         int k = 2 * i + 1;
         byte b0 = (byte)(abyte1[i] >>> 4);
         i++;
         abyte[k] = b0;
      }
   }

   public static void spr_u2531__u224B_/* $VF was: spr┱≋ */(int[] aint, byte[] abyte) {
      byte[] abyte4 = new byte[aint.length * 4];
      int l = 1;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[aint.length * 4];
      l = 1;
      byte[] abyte2 = abyte4;
      abyte4 = new byte[16];
      l = 1;
      byte[] abyte3 = abyte4;
      int j = 0;
      spr_u3180__u224B_/* $VF was: sprㆀ≋ */(abyte1, abyte2, abyte3, abyte);

      for (int i = 0; j < aint.length; j = i) {
         l = spr_u2505__u224B_/* $VF was: spr┅≋ */(abyte2[i * 4]);
         int k = i;
         l = l
            + (spr_u2505__u224B_/* $VF was: spr┅≋ */(abyte2[i * 4 + 1]) << 8)
            + (spr_u2505__u224B_/* $VF was: spr┅≋ */(abyte2[i * 4 + 2]) << 16)
            + (spr_u2505__u224B_/* $VF was: spr┅≋ */(abyte2[i * 4 + 3]) << 24);
         i++;
         aint[k] = l;
      }
   }

   public static void spr_u222E__u224B_/* $VF was: spr∮≋ */(short[] ashort, short[] ashort1, byte[] abyte, int i, int j) {
      short[] ashort3 = new short[i + i - 1];
      short short3 = 1;
      short[] ashort2 = ashort3;

      int k;
      for (int j1 = k = 0; j1 < i; j1 = k) {
         short short1 = 0;

         int l;
         for (int k1 = l = 0; k1 <= k; k1 = l) {
            int l1 = short1 + ashort1[l] * abyte[k - l];
            l++;
            short1 = (short)spr_u2593__u2243_/* $VF was: spr▓≃ */(l1, j);
         }

         ashort2[k++] = short1;
      }

      for (int i2 = k = i; i2 < i + i - 1; i2 = k) {
         short short2 = 0;

         int i1;
         for (int j2 = i1 = k - i + 1; j2 < i; j2 = i1) {
            int k2 = short2 + ashort1[i1] * abyte[k - i1];
            i1++;
            short2 = (short)spr_u2593__u2243_/* $VF was: spr▓≃ */(k2, j);
         }

         ashort2[k++] = short2;
      }

      for (int l2 = k = i + i - 2; l2 >= i; l2 = k) {
         ashort2[k - i] = (short)spr_u2593__u2243_/* $VF was: spr▓≃ */(ashort2[k - i] + ashort2[k], j);
         int i3 = k - i + 1;
         short3 = (short)spr_u2593__u2243_/* $VF was: spr▓≃ */(ashort2[k - i + 1] + ashort2[k], j);
         k--;
         ashort2[i3] = short3;
      }

      for (int j3 = k = 0; j3 < i; j3 = k) {
         int k3 = k;
         short3 = ashort2[k];
         k++;
         ashort[k3] = short3;
      }
   }

   public static int spr_u2594__u224B_/* $VF was: spr▔≋ */(int i, int j) {
      int k = i;

      int l;
      for (int i1 = l = 1; i1 < j - 2; i1 = l) {
         i1 = i * k;
         l++;
         k = spr_u2593__u2243_/* $VF was: spr▓≃ */(i1, j);
      }

      return k;
   }

   public static boolean spr_u215B__u2243_/* $VF was: spr⅛≃ */(byte[] abyte, byte[] abyte1, int i) {
      byte[] abyte6 = new byte[i + 1];
      byte b1 = 1;
      byte[] abyte2 = abyte6;
      abyte6 = new byte[i + 1];
      byte[] abyte3 = abyte6;
      abyte6 = new byte[i + 1];
      byte[] abyte4 = abyte6;
      abyte6 = new byte[i + 1];
      byte[] abyte5 = abyte6;
      int j2 = 0;
      abyte4[0] = 1;
      abyte2[0] = 1;
      abyte2[i - 1] = -1;
      abyte2[i] = -1;

      for (int j1 = 0; j2 < i; j2 = j1) {
         int j5 = i - 1 - j1;
         b1 = abyte[j1];
         j1++;
         abyte3[j5] = b1;
      }

      abyte3[i] = 0;
      int k1 = 1;

      int j;
      for (int k2 = j = 0; k2 < 2 * i - 1; k2 = j) {
         System.arraycopy(abyte5, 0, abyte5, 1, i);
         abyte5[0] = 0;
         int k = -abyte3[0] * abyte2[0];
         int l;
         k1 ^= (l = spr_u2587__u224B_/* $VF was: spr▇≋ */(-k1) & spr_u25A4__u224B_/* $VF was: spr▤≋ */(abyte3[0])) & (k1 ^ -k1);
         int l1;
         int l2 = l1 = 0;
         k1++;

         while (l2 < i + 1) {
            int i1 = l & (abyte2[l1] ^ abyte3[l1]);
            abyte2[l1] = (byte)(abyte2[l1] ^ i1);
            abyte3[l1] = (byte)(abyte3[l1] ^ i1);
            i1 = l & (abyte5[l1] ^ abyte4[l1]);
            abyte5[l1] = (byte)(abyte5[l1] ^ i1);
            int i4 = l1;
            b1 = (byte)(abyte4[l1] ^ i1);
            l1++;
            abyte4[i4] = b1;
            l2 = l1;
         }

         for (int i3 = l1 = 0; i3 < i + 1; i3 = l1) {
            int j4 = l1;
            b1 = (byte)spr_u2593__u2243_/* $VF was: spr▓≃ */(abyte3[l1] + k * abyte2[l1], 3);
            l1++;
            abyte3[j4] = b1;
         }

         for (int j3 = l1 = 0; j3 < i + 1; j3 = l1) {
            int k4 = l1;
            b1 = (byte)spr_u2593__u2243_/* $VF was: spr▓≃ */(abyte4[l1] + k * abyte5[l1], 3);
            l1++;
            abyte4[k4] = b1;
         }

         for (int k3 = l1 = 0; k3 < i; k3 = l1) {
            int l4 = l1;
            b1 = abyte3[l1 + 1];
            l1++;
            abyte3[l4] = b1;
         }

         j++;
         abyte3[i] = 0;
      }

      byte b0 = abyte2[0];

      int i2;
      for (int l3 = i2 = 0; l3 < i; l3 = i2) {
         int i5 = i2;
         b1 = (byte)(b0 * abyte5[i - 1 - i2]);
         i2++;
         abyte1[i5] = b1;
      }

      return k1 == 0;
   }

   public static long spr_u25CD__u2243_/* $VF was: spr◍≃ */(int i) {
      return i & 4294967295L;
   }

   public static void spr_u322E__u20DE__u2243_/* $VF was: spr㈮⃞≃ */(short[] ashort, byte[] abyte, int i, int j) {
      short[] ashort3 = new short[i];
      short short1 = 1;
      short[] ashort1 = ashort3;
      ashort3 = new short[i];
      short1 = 1;
      short[] ashort2 = ashort3;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int k1 = k;
         short1 = (short)((j + 2) / 3);
         k++;
         ashort2[k1] = short1;
      }

      spr_u2512__u224B_/* $VF was: spr┒≋ */(ashort1, abyte, ashort2, i, 0, 0);

      for (int i1 = k = 0; i1 < i; i1 = k) {
         int j1 = k;
         short1 = (short)(ashort1[k] * 3 - (j - 1) / 2);
         k++;
         ashort[j1] = short1;
      }
   }

   public static void spr_u25A7__u2243_/* $VF was: spr▧≃ */(byte[] abyte, byte[] abyte1, int i) {
      int j = 0;
      int k = 0;

      int l;
      for (int i1 = l = 0; i1 < i / 4; i1 = l) {
         byte b0 = abyte1[k];
         k++;
         int i2 = j;
         int j2 = spr_u2505__u224B_/* $VF was: spr┅≋ */(b0);
         j++;
         abyte[i2] = (byte)((j2 & 3) - 1);
         b0 = (byte)(b0 >>> 2);
         int l1 = j;
         i2 = spr_u2505__u224B_/* $VF was: spr┅≋ */(b0);
         j++;
         abyte[l1] = (byte)((i2 & 3) - 1);
         b0 = (byte)(b0 >>> 2);
         int k1 = j;
         l1 = spr_u2505__u224B_/* $VF was: spr┅≋ */(b0);
         j++;
         abyte[k1] = (byte)((l1 & 3) - 1);
         b0 = (byte)(b0 >>> 2);
         int j1 = j;
         k1 = spr_u2505__u224B_/* $VF was: spr┅≋ */(b0);
         j++;
         byte b2 = (byte)((k1 & 3) - 1);
         l++;
         abyte[j1] = b2;
      }

      byte b1 = abyte1[k];
      abyte[j] = (byte)((spr_u2505__u224B_/* $VF was: spr┅≋ */(b1) & 3) - 1);
   }

   public static void spr_u250A__u224B_/* $VF was: spr┊≋ */(byte[] abyte, int[] aint, int i, int j) {
      int k;
      for (int i2 = k = 0; i2 < j; i2 = k) {
         int j2 = k;
         int k2 = aint[k] & -2;
         k++;
         aint[j2] = k2;
      }

      for (int l = k = j; l < i; l = k) {
         int j1 = k;
         int l1 = aint[k] & -3 | 1;
         k++;
         aint[j1] = l1;
      }

      spr_u322C__u20DD__u224B_/* $VF was: spr㈬⃝≋ */(aint, i);

      for (int i1 = k = 0; i1 < i; i1 = k) {
         int k1 = k;
         byte b0 = (byte)((aint[k] & 3) - 1);
         k++;
         abyte[k1] = b0;
      }
   }

   public static void spr_u2547__u2243_/* $VF was: spr╇≃ */(byte[] abyte, byte[] abyte1, int i) {
      int j = 0;
      int k = 0;

      int l;
      for (int j1 = l = 0; j1 < i / 4; j1 = l) {
         int k1 = abyte1[j] + 1;
         j++;
         int i1 = (byte)k1;
         int l1 = abyte1[j] + 1;
         j++;
         i1 = (byte)(i1 + ((byte)l1 << 2));
         l1 = abyte1[j] + 1;
         j++;
         i1 = (byte)(i1 + ((byte)l1 << 4));
         l1 = abyte1[j] + 1;
         j++;
         byte b0 = (byte)(i1 + ((byte)l1 << 6));
         i1 = k++;
         l++;
         abyte[i1] = b0;
      }

      abyte[k] = (byte)(abyte1[j] + 1);
   }

   public static void spr_u2525__u224B_/* $VF was: spr┥≋ */(short[] ashort, byte[] abyte, int i, int j) {
      int[] aint1 = new int[i];
      short short1 = 1;
      int[] aint = aint1;
      int l = 0;
      spr_u2531__u224B_/* $VF was: spr┱≋ */(aint, abyte);

      for (int k = 0; l < i; l = k) {
         int i1 = k;
         short1 = (short)(spr_u2556__u2243_/* $VF was: spr╖≃ */(aint[k], j) - (j - 1) / 2);
         k++;
         ashort[i1] = short1;
      }
   }

   public static void spr_u21C6__u224B_/* $VF was: spr⇆≋ */(byte[] abyte, byte[] abyte1, byte[] abyte2, int i) {
      byte[] abyte4 = new byte[i + i - 1];
      byte b2 = 1;
      byte[] abyte3 = abyte4;

      int j;
      for (int i1 = j = 0; i1 < i; i1 = j) {
         byte b0 = 0;

         int k;
         for (int j1 = k = 0; j1 <= j; j1 = k) {
            int k1 = b0 + abyte1[k] * abyte2[j - k];
            k++;
            b0 = (byte)spr_u2593__u2243_/* $VF was: spr▓≃ */(k1, 3);
         }

         abyte3[j++] = b0;
      }

      for (int l1 = j = i; l1 < i + i - 1; l1 = j) {
         byte b1 = 0;

         int l;
         for (int i2 = l = j - i + 1; i2 < i; i2 = l) {
            int j2 = b1 + abyte1[l] * abyte2[j - l];
            l++;
            b1 = (byte)spr_u2593__u2243_/* $VF was: spr▓≃ */(j2, 3);
         }

         abyte3[j++] = b1;
      }

      for (int k2 = j = i + i - 2; k2 >= i; k2 = j) {
         abyte3[j - i] = (byte)spr_u2593__u2243_/* $VF was: spr▓≃ */(abyte3[j - i] + abyte3[j], 3);
         int l2 = j - i + 1;
         b2 = (byte)spr_u2593__u2243_/* $VF was: spr▓≃ */(abyte3[j - i + 1] + abyte3[j], 3);
         j--;
         abyte3[l2] = b2;
      }

      for (int i3 = j = 0; i3 < i; i3 = j) {
         int j3 = j;
         b2 = abyte3[j];
         j++;
         abyte[j3] = b2;
      }
   }

   public static void spr_uFE34__u224B_/* $VF was: spr︴≋ */(byte[] abyte, byte[] abyte1, int i) {
      int j;
      for (int k = j = 0; k < abyte.length; k = j) {
         int l = j;
         byte b0 = (byte)(abyte[j] ^ i & (abyte[j] ^ abyte1[j]));
         j++;
         abyte[l] = b0;
      }
   }

   public static int spr_u2593__u2243_/* $VF was: spr▓≃ */(int i, int j) {
      return spr_u2588__u224B_/* $VF was: spr█≋ */(i + (j - 1) / 2, j)[1] - (j - 1) / 2;
   }

   public static void spr_u322C__u20DD__u224B_/* $VF was: spr㈬⃝≋ */(int[] aint, int i) {
      if (i >= 2) {
         byte b0;
         byte b5 = b0 = 1;

         while (b5 < i - b0) {
            b5 = b0 += b0;
         }

         byte b1;
         for (byte b3 = b1 = b0; b3 > 0; b3 = b1 >>>= 1) {
            int j;
            for (int k = j = 0; k < i - b1; k = ++j) {
               if ((j & b1) == 0) {
                  spr_u25D0__u224B_/* $VF was: spr◐≋ */(aint, j, j + b1);
               }
            }

            byte b2;
            for (byte b4 = b2 = b0; b4 > b1; b4 = b2 >>>= 1) {
               for (int l = j = 0; l < i - b2; l = ++j) {
                  if ((j & b1) == 0) {
                     spr_u25D0__u224B_/* $VF was: spr◐≋ */(aint, j + b1, j + b2);
                  }
               }
            }
         }
      }
   }

   public static void spr_u215A__u224B_/* $VF was: spr⅚≋ */(short[] ashort, byte[] abyte, int i, int j) {
      short[] ashort3 = new short[i];
      short short1 = 1;
      short[] ashort1 = ashort3;
      ashort3 = new short[i];
      short1 = 1;
      short[] ashort2 = ashort3;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int k1 = k;
         short1 = (short)j;
         k++;
         ashort2[k1] = short1;
      }

      spr_u2512__u224B_/* $VF was: spr┒≋ */(ashort1, abyte, ashort2, i, 0, 0);

      for (int i1 = k = 0; i1 < i; i1 = k) {
         int j1 = k;
         short1 = (short)(ashort1[k] - (j - 1) / 2);
         k++;
         ashort[j1] = short1;
      }
   }

   public static void spr_u25A8__u2243_/* $VF was: spr▨≃ */(SecureRandom securerandom, byte[] abyte) {
      byte[] abyte2 = new byte[abyte.length / 8];
      byte b0 = 1;
      byte[] abyte1 = abyte2;
      int j = 0;
      securerandom.nextBytes(abyte1);

      for (int i = 0; j < abyte.length; j = i) {
         int k = i;
         b0 = (byte)(1 & abyte1[i >>> 3] >>> (i & 7));
         i++;
         abyte[k] = b0;
      }
   }

   public static void spr_u2518__u224B_/* $VF was: spr┘≋ */(byte[] abyte, byte[] abyte1) {
      int i;
      for (int j = i = 0; j < abyte1.length; j = i) {
         int k = i >>> 3;
         byte b0 = (byte)(abyte[i >>> 3] | abyte1[i] << (i & 7));
         i++;
         abyte[k] = b0;
      }
   }

   public static void spr_u2020__u224B_/* $VF was: spr†≋ */(byte[] abyte, short[] ashort, byte[] abyte1, int i, int j, int k, int l) {
      int i1;
      for (int j1 = i1 = 0; j1 < abyte.length; j1 = i1) {
         int k1 = i1;
         byte b0 = (byte)(-spr_u2587__u224B_/* $VF was: spr▇≋ */(spr_u2593__u2243_/* $VF was: spr▓≃ */(spr_u2593__u2243_/* $VF was: spr▓≃ */(l * abyte1[i1] - k, i) - ashort[i1] + 4 * j + 1, i)));
         i1++;
         abyte[k1] = b0;
      }
   }

   public static int spr_u3181__u224B_/* $VF was: sprㆁ≋ */(short i) {
      return i & 65535;
   }

   public static int spr_u254B__u224B_/* $VF was: spr╋≋ */(SecureRandom securerandom) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      securerandom.nextBytes(abyte);
      return spr_u2505__u224B_/* $VF was: spr┅≋ */(abyte[0])
         + (spr_u2505__u224B_/* $VF was: spr┅≋ */(abyte[1]) << 8)
         + (spr_u2505__u224B_/* $VF was: spr┅≋ */(abyte[2]) << 16)
         + (spr_u2505__u224B_/* $VF was: spr┅≋ */(abyte[3]) << 24);
   }

   public static void spr_u25D0__u224B_/* $VF was: spr◐≋ */(int[] aint, int i, int j) {
      int k = aint[i];
      int l = aint[j];
      int i1 = k ^ l;
      int j1 = l - k;
      int k1;
      j1 = -((k1 = j1 ^ i1 & (j1 ^ l ^ Integer.MIN_VALUE)) >>> 31) & i1;
      aint[i] = k ^ j1;
      aint[j] = l ^ j1;
   }

   public static int spr_u2554__u2243_/* $VF was: spr╔≃ */(long i) {
      int j;
      if ((j = (int)i) != i) {
         throw new IllegalStateException(sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("UQOEF\u0010LEW\u0010LV\u0003YMDFWFB\u0003BB^DU"));
      } else {
         return j;
      }
   }

   public static int spr_u2505__u224B_/* $VF was: spr┅≋ */(byte i) {
      return i & 0xFF;
   }

   public static void spr_u2339__u224B_/* $VF was: spr⌹≋ */(SecureRandom securerandom, byte[] abyte) {
      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         byte b0 = (byte)(((spr_u254B__u224B_/* $VF was: spr╋≋ */(securerandom) & 1073741823) * 3 >>> 30) - 1);
         i++;
         abyte[k] = b0;
      }
   }

   public static byte[] spr_u25A8__u224B_/* $VF was: spr▨≋ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte4 = new byte[64];
      boolean flag = true;
      byte[] abyte2 = abyte4;
      abyte4 = new byte[abyte.length + abyte1.length];
      flag = true;
      byte[] abyte3 = abyte4;
      System.arraycopy(abyte, 0, abyte3, 0, abyte.length);
      System.arraycopy(abyte1, 0, abyte3, abyte.length, abyte1.length);
      sprocl sprocl;
      (sprocl = new sprocl()).spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      sprocl.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return abyte2;
   }

   public static void spr_u25A5__u224B_/* $VF was: spr▥≋ */(byte[] abyte, short[] ashort, byte[] abyte1, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < abyte.length; i1 = l) {
         int j1 = l;
         byte b0 = (byte)(k * (spr_u2593__u2243_/* $VF was: spr▓≃ */(ashort[l] + abyte1[l] * ((i - 1) / 2), i) + j) + 16384 >>> 15);
         l++;
         abyte[j1] = b0;
      }
   }

   public static void spr_u232E__u224B_/* $VF was: spr⌮≋ */(byte[] abyte, short[] ashort) {
      int i;
      for (int j = i = 0; j < ashort.length; j = i) {
         int k = i;
         byte b0 = (byte)spr_u2593__u2243_/* $VF was: spr▓≃ */(ashort[i], 3);
         i++;
         abyte[k] = b0;
      }
   }

   public static void spr_u2522__u224B_/* $VF was: spr┢≋ */(byte[] abyte, short[] ashort, int i, int j) {
      short[] ashort3 = new short[i];
      short short1 = 1;
      short[] ashort1 = ashort3;
      ashort3 = new short[i];
      short1 = 1;
      short[] ashort2 = ashort3;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = k;
         ashort1[k] = (short)((ashort[k] + (j - 1) / 2) * 10923 >>> 15);
         short1 = (short)((j + 2) / 3);
         k++;
         ashort2[i1] = short1;
      }

      spr_u222D__u224B_/* $VF was: spr∭≋ */(abyte, ashort1, ashort2, i, 0);
   }

   public static void spr_u258E__u224B_/* $VF was: spr▎≋ */(byte[] abyte, byte[] abyte1) {
      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         byte b0 = (byte)(abyte1[2 * i] + (abyte1[2 * i + 1] << 4));
         i++;
         abyte[k] = b0;
      }
   }

   public static void spr_u257F__u2243_/* $VF was: spr╿≃ */(byte[] abyte, short[] ashort, int i, int j) {
      short[] ashort3 = new short[i];
      short short1 = 1;
      short[] ashort1 = ashort3;
      ashort3 = new short[i];
      short1 = 1;
      short[] ashort2 = ashort3;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int k1 = k;
         short1 = (short)(ashort[k] + (j - 1) / 2);
         k++;
         ashort1[k1] = short1;
      }

      for (int i1 = k = 0; i1 < i; i1 = k) {
         int j1 = k;
         short1 = (short)j;
         k++;
         ashort2[j1] = short1;
      }

      spr_u222D__u224B_/* $VF was: spr∭≋ */(abyte, ashort1, ashort2, i, 0);
   }

   public static void spr_u233B__u224B_/* $VF was: spr⌻≋ */(short[] ashort, short[] ashort1, int i, int j) {
      int k;
      for (int l = k = 0; l < ashort1.length; l = k) {
         int i1 = k;
         short short1 = (short)spr_u2593__u2243_/* $VF was: spr▓≃ */(i * ashort1[k], j);
         k++;
         ashort[i1] = short1;
      }
   }

   public static void spr_u258F__u2243_/* $VF was: spr▏≃ */(short[] ashort, short[] ashort1) {
      int i;
      for (int j = i = 0; j < ashort.length; j = i) {
         short short1 = ashort1[i];
         int k = i;
         short1 = (short)(short1 - spr_u2593__u2243_/* $VF was: spr▓≃ */(ashort1[i], 3));
         i++;
         ashort[k] = short1;
      }
   }

   private static int spr_u25A4__u224B_(int arg0) {
      return -((int)(-spr_u25CD__u2243_(arg0) >>> 63));
   }

   private static int spr_u2587__u224B_(int arg0) {
      return -(arg0 >>> 31);
   }


   private static int spr_u2556__u2243_(int arg0, int arg1) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(arg0), (int)(arg1));
      int recoveredValue1 = recoveredValue0[1];
      return (int)(recoveredValue1);
   }

   private static int[] spr_u2588__u224B_(int arg0, int arg1) {
      long recoveredValue0 = com.spire.presentation.packages.sprqeg.spr_u25CD__u2243_((int)(arg0));
      long recoveredValue1 = (-2147483648L + recoveredValue0);
      int recoveredValue2 = com.spire.presentation.packages.sprqeg.spr_u2554__u2243_((long)(recoveredValue1));
      int[] recoveredValue3 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(recoveredValue2), (int)(arg1));
      int[] recoveredValue4 = recoveredValue3;
      int[] recoveredValue5 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(-2147483648), (int)(arg1));
      int[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = recoveredValue4[0];
      long recoveredValue8 = com.spire.presentation.packages.sprqeg.spr_u25CD__u2243_((int)(recoveredValue7));
      int recoveredValue9 = recoveredValue6[0];
      long recoveredValue10 = com.spire.presentation.packages.sprqeg.spr_u25CD__u2243_((int)(recoveredValue9));
      long recoveredValue11 = (recoveredValue8 - recoveredValue10);
      int recoveredValue12 = com.spire.presentation.packages.sprqeg.spr_u2554__u2243_((long)(recoveredValue11));
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = recoveredValue4[1];
      long recoveredValue15 = com.spire.presentation.packages.sprqeg.spr_u25CD__u2243_((int)(recoveredValue14));
      int recoveredValue16 = recoveredValue6[1];
      long recoveredValue17 = com.spire.presentation.packages.sprqeg.spr_u25CD__u2243_((int)(recoveredValue16));
      long recoveredValue18 = (recoveredValue15 - recoveredValue17);
      int recoveredValue19 = com.spire.presentation.packages.sprqeg.spr_u2554__u2243_((long)(recoveredValue18));
      int recoveredValue20 = recoveredValue19;
      int recoveredValue21 = (recoveredValue19 >>> 31);
      int recoveredValue22 = -(recoveredValue21);
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = (recoveredValue23 & arg1);
      int recoveredValue25 = (recoveredValue20 + recoveredValue24);
      int recoveredValue26 = recoveredValue25;
      int recoveredValue27 = (recoveredValue13 + recoveredValue23);
      int recoveredValue28 = recoveredValue27;
      int[] recoveredValue29 = new int[2];
      recoveredValue29[0] = recoveredValue28;
      recoveredValue29[1] = recoveredValue26;
      return (int[])(recoveredValue29);
   }

   private static int[] spr_u3004__u2243_(int arg0, int arg1) {
      long recoveredValue0 = com.spire.presentation.packages.sprqeg.spr_u25CD__u2243_((int)(arg0));
      long recoveredValue1 = recoveredValue0;
      long recoveredValue2 = com.spire.presentation.packages.sprqeg.spr_u25CD__u2243_((int)(-2147483648));
      long recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (long)(arg1);
      long recoveredValue5 = (recoveredValue2 / recoveredValue4);
      long recoveredValue6 = recoveredValue5;
      long recoveredValue7 = 0L;
      long recoveredValue8 = (recoveredValue1 * recoveredValue6);
      long recoveredValue9 = (recoveredValue8 >>> 31);
      long recoveredValue10 = recoveredValue9;
      long recoveredValue11 = (long)(arg1);
      long recoveredValue12 = (recoveredValue10 * recoveredValue11);
      long recoveredValue13 = (recoveredValue1 - recoveredValue12);
      long recoveredValue14 = recoveredValue13;
      long recoveredValue15 = (recoveredValue7 + recoveredValue10);
      long recoveredValue16 = recoveredValue15;
      long recoveredValue17 = (recoveredValue14 * recoveredValue6);
      long recoveredValue18 = (recoveredValue17 >>> 31);
      long recoveredValue19 = recoveredValue18;
      long recoveredValue20 = (long)(arg1);
      long recoveredValue21 = (recoveredValue19 * recoveredValue20);
      long recoveredValue22 = (recoveredValue14 - recoveredValue21);
      long recoveredValue23 = recoveredValue22;
      long recoveredValue24 = (recoveredValue16 + recoveredValue19);
      long recoveredValue25 = recoveredValue24;
      long recoveredValue26 = (long)(arg1);
      long recoveredValue27 = (recoveredValue23 - recoveredValue26);
      long recoveredValue28 = recoveredValue27;
      long recoveredValue29 = (recoveredValue25 + 1L);
      long recoveredValue30 = recoveredValue29;
      long recoveredValue31 = (recoveredValue28 >>> 63);
      long recoveredValue32 = -(recoveredValue31);
      long recoveredValue33 = recoveredValue32;
      long recoveredValue34 = (long)(arg1);
      long recoveredValue35 = (recoveredValue33 & recoveredValue34);
      long recoveredValue36 = (recoveredValue28 + recoveredValue35);
      long recoveredValue37 = recoveredValue36;
      long recoveredValue38 = (recoveredValue30 + recoveredValue33);
      long recoveredValue39 = recoveredValue38;
      int[] recoveredValue40 = new int[2];
      int recoveredValue41 = com.spire.presentation.packages.sprqeg.spr_u2554__u2243_((long)(recoveredValue39));
      recoveredValue40[0] = recoveredValue41;
      int recoveredValue42 = com.spire.presentation.packages.sprqeg.spr_u2554__u2243_((long)(recoveredValue37));
      recoveredValue40[1] = recoveredValue42;
      return (int[])(recoveredValue40);
   }

   private static void spr_u3180__u224B_(byte[] arg0, byte[] arg1, byte[] arg2, byte[] arg3) {
      com.spire.presentation.packages.sprswk recoveredValue3 = new com.spire.presentation.packages.sprswk((com.spire.presentation.packages.sprmr)((new com.spire.presentation.packages.sprael())));
      com.spire.presentation.packages.sprswk recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprkpk recoveredValue8 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)((new com.spire.presentation.packages.sprtpk((byte[])(arg3)))), (byte[])(arg2));
      ((com.spire.presentation.packages.sprvv)(recoveredValue4)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue8));
      int recoveredValue9 = arg1.length;
      int recoveredValue10 = ((com.spire.presentation.packages.sprvv)(recoveredValue4)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(0), (int)(recoveredValue9), (byte[])(arg1), (int)(0));
      return;
   }

   private static void spr_u222D__u224B_(byte[] arg0, short[] arg1, short[] arg2, int arg3, int arg4) {
      if (arg3 != 1) {
         if (arg3 <= 1) {
            return;
         } else {
            int recoveredValue0 = (arg3 + 1);
            int recoveredValue1 = (recoveredValue0 / 2);
            short[] recoveredValue2 = new short[recoveredValue1];
            short[] recoveredValue3 = recoveredValue2;
            int recoveredValue4 = (arg3 + 1);
            int recoveredValue5 = (recoveredValue4 / 2);
            short[] recoveredValue6 = new short[recoveredValue5];
            short[] recoveredValue7 = recoveredValue6;
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(arg4);
            int recoveredValue10 = (int)(recoveredValue8);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               int recoveredValue13 = (arg3 - 1);
               if (recoveredValue11 >= recoveredValue13) {
                  if (recoveredValue10 >= arg3) {
                     int recoveredValue14 = (arg3 + 1);
                     int recoveredValue15 = (recoveredValue14 / 2);
                     com.spire.presentation.packages.sprqeg.spr_u222D__u224B_((byte[])(arg0), (short[])(recoveredValue3), (short[])(recoveredValue7), (int)(recoveredValue15), (int)(recoveredValue9));
                     return;
                  } else {
                     int recoveredValue16 = (recoveredValue10 / 2);
                     short recoveredValue17 = arg1[recoveredValue10];
                     recoveredValue3[recoveredValue16] = recoveredValue17;
                     int recoveredValue18 = (recoveredValue10 / 2);
                     short recoveredValue19 = arg2[recoveredValue10];
                     recoveredValue7[recoveredValue18] = recoveredValue19;
                     int recoveredValue20 = (arg3 + 1);
                     int recoveredValue21 = (recoveredValue20 / 2);
                     com.spire.presentation.packages.sprqeg.spr_u222D__u224B_((byte[])(arg0), (short[])(recoveredValue3), (short[])(recoveredValue7), (int)(recoveredValue21), (int)(recoveredValue9));
                     return;
                  }
               } else {
                  short recoveredValue22 = arg2[recoveredValue10];
                  short recoveredValue23 = recoveredValue22;
                  short recoveredValue24 = arg1[recoveredValue10];
                  int recoveredValue25 = (recoveredValue10 + 1);
                  short recoveredValue26 = arg1[recoveredValue25];
                  int recoveredValue27 = (recoveredValue26 * recoveredValue23);
                  int recoveredValue28 = (recoveredValue24 + recoveredValue27);
                  int recoveredValue29 = recoveredValue28;
                  int recoveredValue30 = (recoveredValue10 + 1);
                  short recoveredValue31 = arg2[recoveredValue30];
                  int recoveredValue32 = (recoveredValue31 * recoveredValue23);
                  int recoveredValue33 = recoveredValue32;
                  int recoveredValue34 = (int)(recoveredValue9);
                  int recoveredValue35 = (int)(recoveredValue29);
                  int recoveredValue36 = (int)(recoveredValue33);
                  int recoveredValue37 = (int)(recoveredValue32);
                  looprecoveredValue38: while (true) {
                     if (recoveredValue37 < 16384) {
                        int recoveredValue39 = (recoveredValue10 / 2);
                        short recoveredValue40 = (short)(recoveredValue35);
                        recoveredValue3[recoveredValue39] = recoveredValue40;
                        int recoveredValue41 = (recoveredValue10 / 2);
                        short recoveredValue42 = (short)(recoveredValue36);
                        int recoveredValue43 = recoveredValue10 + (2);
                        recoveredValue7[recoveredValue41] = recoveredValue42;
                        int recoveredValue44 = (int)(recoveredValue34);
                        int recoveredValue45 = (int)(recoveredValue43);
                        int recoveredValue46 = (int)(recoveredValue43);
                        recoveredValue9 = recoveredValue44;
                        recoveredValue10 = recoveredValue45;
                        recoveredValue11 = recoveredValue46;
                        continue looprecoveredValue12;
                     } else {
                        byte recoveredValue47 = (byte)(recoveredValue35);
                        int recoveredValue48 = recoveredValue34 + (1);
                        arg0[recoveredValue34] = recoveredValue47;
                        int recoveredValue49 = (recoveredValue35 >>> 8);
                        int recoveredValue50 = recoveredValue49;
                        int recoveredValue51 = (recoveredValue36 + 255);
                        int recoveredValue52 = (recoveredValue51 >>> 8);
                        int recoveredValue53 = recoveredValue52;
                        int recoveredValue54 = (int)(recoveredValue48);
                        int recoveredValue55 = (int)(recoveredValue50);
                        int recoveredValue56 = (int)(recoveredValue53);
                        int recoveredValue57 = (int)(recoveredValue52);
                        recoveredValue34 = recoveredValue54;
                        recoveredValue35 = recoveredValue55;
                        recoveredValue36 = recoveredValue56;
                        recoveredValue37 = recoveredValue57;
                        continue looprecoveredValue38;
                     }
                  }
               }
            }
         }
      } else {
         short recoveredValue58 = arg1[0];
         short recoveredValue59 = recoveredValue58;
         short recoveredValue60 = arg2[0];
         short recoveredValue61 = recoveredValue60;
         int recoveredValue62 = (int)(arg4);
         int recoveredValue63 = (int)(recoveredValue59);
         int recoveredValue64 = (int)(recoveredValue61);
         int recoveredValue65 = (int)(recoveredValue60);
         looprecoveredValue66: while (true) {
            if (recoveredValue65 <= 1) {
               if (arg3 <= 1) {
                  return;
               } else {
                  int recoveredValue67 = (arg3 + 1);
                  int recoveredValue68 = (recoveredValue67 / 2);
                  short[] recoveredValue69 = new short[recoveredValue68];
                  short[] recoveredValue70 = recoveredValue69;
                  int recoveredValue71 = (arg3 + 1);
                  int recoveredValue72 = (recoveredValue71 / 2);
                  short[] recoveredValue73 = new short[recoveredValue72];
                  short[] recoveredValue74 = recoveredValue73;
                  int recoveredValue75 = 0;
                  int recoveredValue76 = (int)(recoveredValue62);
                  int recoveredValue77 = (int)(recoveredValue75);
                  int recoveredValue78 = (int)(0);
                  looprecoveredValue79: while (true) {
                     int recoveredValue80 = (arg3 - 1);
                     if (recoveredValue78 >= recoveredValue80) {
                        if (recoveredValue77 >= arg3) {
                           int recoveredValue81 = (arg3 + 1);
                           int recoveredValue82 = (recoveredValue81 / 2);
                           com.spire.presentation.packages.sprqeg.spr_u222D__u224B_((byte[])(arg0), (short[])(recoveredValue70), (short[])(recoveredValue74), (int)(recoveredValue82), (int)(recoveredValue76));
                           return;
                        } else {
                           int recoveredValue83 = (recoveredValue77 / 2);
                           short recoveredValue84 = arg1[recoveredValue77];
                           recoveredValue70[recoveredValue83] = recoveredValue84;
                           int recoveredValue85 = (recoveredValue77 / 2);
                           short recoveredValue86 = arg2[recoveredValue77];
                           recoveredValue74[recoveredValue85] = recoveredValue86;
                           int recoveredValue87 = (arg3 + 1);
                           int recoveredValue88 = (recoveredValue87 / 2);
                           com.spire.presentation.packages.sprqeg.spr_u222D__u224B_((byte[])(arg0), (short[])(recoveredValue70), (short[])(recoveredValue74), (int)(recoveredValue88), (int)(recoveredValue76));
                           return;
                        }
                     } else {
                        short recoveredValue89 = arg2[recoveredValue77];
                        short recoveredValue90 = recoveredValue89;
                        short recoveredValue91 = arg1[recoveredValue77];
                        int recoveredValue92 = (recoveredValue77 + 1);
                        short recoveredValue93 = arg1[recoveredValue92];
                        int recoveredValue94 = (recoveredValue93 * recoveredValue90);
                        int recoveredValue95 = (recoveredValue91 + recoveredValue94);
                        int recoveredValue96 = recoveredValue95;
                        int recoveredValue97 = (recoveredValue77 + 1);
                        short recoveredValue98 = arg2[recoveredValue97];
                        int recoveredValue99 = (recoveredValue98 * recoveredValue90);
                        int recoveredValue100 = recoveredValue99;
                        int recoveredValue101 = (int)(recoveredValue76);
                        int recoveredValue102 = (int)(recoveredValue96);
                        int recoveredValue103 = (int)(recoveredValue100);
                        int recoveredValue104 = (int)(recoveredValue99);
                        looprecoveredValue105: while (true) {
                           if (recoveredValue104 < 16384) {
                              int recoveredValue106 = (recoveredValue77 / 2);
                              short recoveredValue107 = (short)(recoveredValue102);
                              recoveredValue70[recoveredValue106] = recoveredValue107;
                              int recoveredValue108 = (recoveredValue77 / 2);
                              short recoveredValue109 = (short)(recoveredValue103);
                              int recoveredValue110 = recoveredValue77 + (2);
                              recoveredValue74[recoveredValue108] = recoveredValue109;
                              int recoveredValue111 = (int)(recoveredValue101);
                              int recoveredValue112 = (int)(recoveredValue110);
                              int recoveredValue113 = (int)(recoveredValue110);
                              recoveredValue76 = recoveredValue111;
                              recoveredValue77 = recoveredValue112;
                              recoveredValue78 = recoveredValue113;
                              continue looprecoveredValue79;
                           } else {
                              byte recoveredValue114 = (byte)(recoveredValue102);
                              int recoveredValue115 = recoveredValue101 + (1);
                              arg0[recoveredValue101] = recoveredValue114;
                              int recoveredValue116 = (recoveredValue102 >>> 8);
                              int recoveredValue117 = recoveredValue116;
                              int recoveredValue118 = (recoveredValue103 + 255);
                              int recoveredValue119 = (recoveredValue118 >>> 8);
                              int recoveredValue120 = recoveredValue119;
                              int recoveredValue121 = (int)(recoveredValue115);
                              int recoveredValue122 = (int)(recoveredValue117);
                              int recoveredValue123 = (int)(recoveredValue120);
                              int recoveredValue124 = (int)(recoveredValue119);
                              recoveredValue101 = recoveredValue121;
                              recoveredValue102 = recoveredValue122;
                              recoveredValue103 = recoveredValue123;
                              recoveredValue104 = recoveredValue124;
                              continue looprecoveredValue105;
                           }
                        }
                     }
                  }
               }
            } else {
               byte recoveredValue125 = (byte)(recoveredValue63);
               int recoveredValue126 = recoveredValue62 + (1);
               arg0[recoveredValue62] = recoveredValue125;
               int recoveredValue127 = (recoveredValue63 >>> 8);
               short recoveredValue128 = (short)(recoveredValue127);
               short recoveredValue129 = recoveredValue128;
               int recoveredValue130 = (recoveredValue64 + 255);
               int recoveredValue131 = (recoveredValue130 >>> 8);
               short recoveredValue132 = (short)(recoveredValue131);
               short recoveredValue133 = recoveredValue132;
               int recoveredValue134 = (int)(recoveredValue126);
               int recoveredValue135 = (int)(recoveredValue129);
               int recoveredValue136 = (int)(recoveredValue133);
               int recoveredValue137 = (int)(recoveredValue132);
               recoveredValue62 = recoveredValue134;
               recoveredValue63 = recoveredValue135;
               recoveredValue64 = recoveredValue136;
               recoveredValue65 = recoveredValue137;
               continue looprecoveredValue66;
            }
         }
      }
   }

   private static void spr_u2512__u224B_(short[] arg0, byte[] arg1, short[] arg2, int arg3, int arg4, int arg5) {
      if (arg3 != 1) {
         if (arg3 <= 1) {
            return;
         } else {
            int recoveredValue0 = (arg3 + 1);
            int recoveredValue1 = (recoveredValue0 / 2);
            short[] recoveredValue2 = new short[recoveredValue1];
            short[] recoveredValue3 = recoveredValue2;
            int recoveredValue4 = (arg3 + 1);
            int recoveredValue5 = (recoveredValue4 / 2);
            short[] recoveredValue6 = new short[recoveredValue5];
            short[] recoveredValue7 = recoveredValue6;
            int recoveredValue8 = (arg3 / 2);
            short[] recoveredValue9 = new short[recoveredValue8];
            short[] recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (arg3 / 2);
            int[] recoveredValue12 = new int[recoveredValue11];
            int[] recoveredValue13 = recoveredValue12;
            int recoveredValue14 = 0;
            int recoveredValue15 = (int)(arg5);
            int recoveredValue16 = (int)(recoveredValue14);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               int recoveredValue19 = (arg3 - 1);
               if (recoveredValue17 >= recoveredValue19) {
                  if (recoveredValue16 >= arg3) {
                     int recoveredValue20 = (arg3 + 1);
                     int recoveredValue21 = (recoveredValue20 / 2);
                     com.spire.presentation.packages.sprqeg.spr_u2512__u224B_((short[])(recoveredValue3), (byte[])(arg1), (short[])(recoveredValue7), (int)(recoveredValue21), (int)(arg4), (int)(recoveredValue15));
                     int recoveredValue22 = 0;
                     int recoveredValue23 = (int)(arg4);
                     int recoveredValue24 = (int)(recoveredValue22);
                     int recoveredValue25 = (int)(0);
                     looprecoveredValue26: while (true) {
                        int recoveredValue27 = (arg3 - 1);
                        if (recoveredValue25 >= recoveredValue27) {
                           if (recoveredValue24 >= arg3) {
                              return;
                           } else {
                              int recoveredValue28 = (recoveredValue24 / 2);
                              short recoveredValue29 = recoveredValue3[recoveredValue28];
                              arg0[recoveredValue23] = recoveredValue29;
                              return;
                           }
                        } else {
                           int recoveredValue30 = (recoveredValue24 / 2);
                           short recoveredValue31 = recoveredValue10[recoveredValue30];
                           int recoveredValue32 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue31));
                           int recoveredValue33 = recoveredValue32;
                           int recoveredValue34 = (recoveredValue24 / 2);
                           int recoveredValue35 = recoveredValue13[recoveredValue34];
                           int recoveredValue36 = (recoveredValue24 / 2);
                           short recoveredValue37 = recoveredValue3[recoveredValue36];
                           int recoveredValue38 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue37));
                           int recoveredValue39 = (recoveredValue35 * recoveredValue38);
                           int recoveredValue40 = (recoveredValue32 + recoveredValue39);
                           int recoveredValue41 = recoveredValue40;
                           short recoveredValue42 = arg2[recoveredValue24];
                           int[] recoveredValue43 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(recoveredValue40), (int)(recoveredValue42));
                           int[] recoveredValue44 = recoveredValue43;
                           int recoveredValue45 = recoveredValue23 + (1);
                           int recoveredValue46 = recoveredValue44[1];
                           short recoveredValue47 = (short)(recoveredValue46);
                           arg0[recoveredValue23] = recoveredValue47;
                           int recoveredValue48 = recoveredValue45 + (1);
                           int recoveredValue49 = recoveredValue44[0];
                           int recoveredValue50 = (recoveredValue24 + 1);
                           short recoveredValue51 = arg2[recoveredValue50];
                           int recoveredValue52 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue49), (int)(recoveredValue51));
                           short recoveredValue53 = (short)(recoveredValue52);
                           int recoveredValue54 = recoveredValue24 + (2);
                           arg0[recoveredValue45] = recoveredValue53;
                           int recoveredValue55 = (int)(recoveredValue48);
                           int recoveredValue56 = (int)(recoveredValue54);
                           int recoveredValue57 = (int)(recoveredValue54);
                           recoveredValue23 = recoveredValue55;
                           recoveredValue24 = recoveredValue56;
                           recoveredValue25 = recoveredValue57;
                           continue looprecoveredValue26;
                        }
                     }
                  } else {
                     int recoveredValue58 = (recoveredValue16 / 2);
                     short recoveredValue59 = arg2[recoveredValue16];
                     recoveredValue7[recoveredValue58] = recoveredValue59;
                     int recoveredValue60 = (arg3 + 1);
                     int recoveredValue61 = (recoveredValue60 / 2);
                     com.spire.presentation.packages.sprqeg.spr_u2512__u224B_((short[])(recoveredValue3), (byte[])(arg1), (short[])(recoveredValue7), (int)(recoveredValue61), (int)(arg4), (int)(recoveredValue15));
                     int recoveredValue62 = 0;
                     int recoveredValue63 = (int)(arg4);
                     int recoveredValue64 = (int)(recoveredValue62);
                     int recoveredValue65 = (int)(0);
                     looprecoveredValue66: while (true) {
                        int recoveredValue67 = (arg3 - 1);
                        if (recoveredValue65 >= recoveredValue67) {
                           if (recoveredValue64 >= arg3) {
                              return;
                           } else {
                              int recoveredValue68 = (recoveredValue64 / 2);
                              short recoveredValue69 = recoveredValue3[recoveredValue68];
                              arg0[recoveredValue63] = recoveredValue69;
                              return;
                           }
                        } else {
                           int recoveredValue70 = (recoveredValue64 / 2);
                           short recoveredValue71 = recoveredValue10[recoveredValue70];
                           int recoveredValue72 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue71));
                           int recoveredValue73 = recoveredValue72;
                           int recoveredValue74 = (recoveredValue64 / 2);
                           int recoveredValue75 = recoveredValue13[recoveredValue74];
                           int recoveredValue76 = (recoveredValue64 / 2);
                           short recoveredValue77 = recoveredValue3[recoveredValue76];
                           int recoveredValue78 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue77));
                           int recoveredValue79 = (recoveredValue75 * recoveredValue78);
                           int recoveredValue80 = (recoveredValue72 + recoveredValue79);
                           int recoveredValue81 = recoveredValue80;
                           short recoveredValue82 = arg2[recoveredValue64];
                           int[] recoveredValue83 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(recoveredValue80), (int)(recoveredValue82));
                           int[] recoveredValue84 = recoveredValue83;
                           int recoveredValue85 = recoveredValue63 + (1);
                           int recoveredValue86 = recoveredValue84[1];
                           short recoveredValue87 = (short)(recoveredValue86);
                           arg0[recoveredValue63] = recoveredValue87;
                           int recoveredValue88 = recoveredValue85 + (1);
                           int recoveredValue89 = recoveredValue84[0];
                           int recoveredValue90 = (recoveredValue64 + 1);
                           short recoveredValue91 = arg2[recoveredValue90];
                           int recoveredValue92 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue89), (int)(recoveredValue91));
                           short recoveredValue93 = (short)(recoveredValue92);
                           int recoveredValue94 = recoveredValue64 + (2);
                           arg0[recoveredValue85] = recoveredValue93;
                           int recoveredValue95 = (int)(recoveredValue88);
                           int recoveredValue96 = (int)(recoveredValue94);
                           int recoveredValue97 = (int)(recoveredValue94);
                           recoveredValue63 = recoveredValue95;
                           recoveredValue64 = recoveredValue96;
                           recoveredValue65 = recoveredValue97;
                           continue looprecoveredValue66;
                        }
                     }
                  }
               } else {
                  short recoveredValue98 = arg2[recoveredValue16];
                  int recoveredValue99 = (recoveredValue16 + 1);
                  short recoveredValue100 = arg2[recoveredValue99];
                  int recoveredValue101 = (recoveredValue98 * recoveredValue100);
                  int recoveredValue102 = recoveredValue101;
                  if (recoveredValue101 <= 4194048) {
                     if (recoveredValue102 < 16384) {
                        int recoveredValue103 = (recoveredValue16 / 2);
                        recoveredValue13[recoveredValue103] = 1;
                        int recoveredValue104 = (recoveredValue16 / 2);
                        recoveredValue10[recoveredValue104] = (short)(0);
                        int recoveredValue105 = (recoveredValue16 / 2);
                        short recoveredValue106 = (short)(recoveredValue102);
                        recoveredValue7[recoveredValue105] = recoveredValue106;
                        int recoveredValue107 = recoveredValue16 + (2);
                        int recoveredValue108 = (int)(recoveredValue15);
                        int recoveredValue109 = (int)(recoveredValue107);
                        int recoveredValue110 = (int)(recoveredValue107);
                        recoveredValue15 = recoveredValue108;
                        recoveredValue16 = recoveredValue109;
                        recoveredValue17 = recoveredValue110;
                        continue looprecoveredValue18;
                     } else {
                        int recoveredValue111 = (recoveredValue16 / 2);
                        recoveredValue13[recoveredValue111] = 256;
                        int recoveredValue112 = (recoveredValue16 / 2);
                        byte recoveredValue113 = arg1[recoveredValue15];
                        int recoveredValue114 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue113));
                        short recoveredValue115 = (short)(recoveredValue114);
                        int recoveredValue116 = recoveredValue15 + (1);
                        recoveredValue10[recoveredValue112] = recoveredValue115;
                        int recoveredValue117 = (recoveredValue16 / 2);
                        int recoveredValue118 = (recoveredValue102 + 255);
                        int recoveredValue119 = (recoveredValue118 >>> 8);
                        short recoveredValue120 = (short)(recoveredValue119);
                        recoveredValue7[recoveredValue117] = recoveredValue120;
                        int recoveredValue121 = recoveredValue16 + (2);
                        int recoveredValue122 = (int)(recoveredValue116);
                        int recoveredValue123 = (int)(recoveredValue121);
                        int recoveredValue124 = (int)(recoveredValue121);
                        recoveredValue15 = recoveredValue122;
                        recoveredValue16 = recoveredValue123;
                        recoveredValue17 = recoveredValue124;
                        continue looprecoveredValue18;
                     }
                  } else {
                     int recoveredValue125 = (recoveredValue16 / 2);
                     recoveredValue13[recoveredValue125] = 65536;
                     int recoveredValue126 = (recoveredValue16 / 2);
                     byte recoveredValue127 = arg1[recoveredValue15];
                     int recoveredValue128 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue127));
                     int recoveredValue129 = (recoveredValue15 + 1);
                     byte recoveredValue130 = arg1[recoveredValue129];
                     int recoveredValue131 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue130));
                     int recoveredValue132 = (256 * recoveredValue131);
                     int recoveredValue133 = (recoveredValue128 + recoveredValue132);
                     short recoveredValue134 = (short)(recoveredValue133);
                     int recoveredValue135 = recoveredValue15 + (2);
                     recoveredValue10[recoveredValue126] = recoveredValue134;
                     int recoveredValue136 = (recoveredValue16 / 2);
                     int recoveredValue137 = (recoveredValue102 + 255);
                     int recoveredValue138 = (recoveredValue137 >>> 8);
                     int recoveredValue139 = (recoveredValue138 + 255);
                     int recoveredValue140 = (recoveredValue139 >>> 8);
                     short recoveredValue141 = (short)(recoveredValue140);
                     recoveredValue7[recoveredValue136] = recoveredValue141;
                     int recoveredValue142 = recoveredValue16 + (2);
                     int recoveredValue143 = (int)(recoveredValue135);
                     int recoveredValue144 = (int)(recoveredValue142);
                     int recoveredValue145 = (int)(recoveredValue142);
                     recoveredValue15 = recoveredValue143;
                     recoveredValue16 = recoveredValue144;
                     recoveredValue17 = recoveredValue145;
                     continue looprecoveredValue18;
                  }
               }
            }
         }
      } else {
         short recoveredValue146 = arg2[0];
         if (recoveredValue146 != 1) {
            short recoveredValue147 = arg2[0];
            if (recoveredValue147 > 256) {
               byte recoveredValue148 = arg1[arg5];
               int recoveredValue149 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue148));
               int recoveredValue150 = (arg5 + 1);
               byte recoveredValue151 = arg1[recoveredValue150];
               int recoveredValue152 = (recoveredValue151 << 8);
               int recoveredValue153 = (recoveredValue149 + recoveredValue152);
               short recoveredValue154 = arg2[0];
               int recoveredValue155 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue153), (int)(recoveredValue154));
               short recoveredValue156 = (short)(recoveredValue155);
               arg0[arg4] = recoveredValue156;
               if (arg3 <= 1) {
                  return;
               } else {
                  int recoveredValue157 = (arg3 + 1);
                  int recoveredValue158 = (recoveredValue157 / 2);
                  short[] recoveredValue159 = new short[recoveredValue158];
                  short[] recoveredValue160 = recoveredValue159;
                  int recoveredValue161 = (arg3 + 1);
                  int recoveredValue162 = (recoveredValue161 / 2);
                  short[] recoveredValue163 = new short[recoveredValue162];
                  short[] recoveredValue164 = recoveredValue163;
                  int recoveredValue165 = (arg3 / 2);
                  short[] recoveredValue166 = new short[recoveredValue165];
                  short[] recoveredValue167 = recoveredValue166;
                  int recoveredValue168 = (arg3 / 2);
                  int[] recoveredValue169 = new int[recoveredValue168];
                  int[] recoveredValue170 = recoveredValue169;
                  int recoveredValue171 = 0;
                  int recoveredValue172 = (int)(arg5);
                  int recoveredValue173 = (int)(recoveredValue171);
                  int recoveredValue174 = (int)(0);
                  looprecoveredValue175: while (true) {
                     int recoveredValue176 = (arg3 - 1);
                     if (recoveredValue174 >= recoveredValue176) {
                        if (recoveredValue173 >= arg3) {
                           int recoveredValue177 = (arg3 + 1);
                           int recoveredValue178 = (recoveredValue177 / 2);
                           com.spire.presentation.packages.sprqeg.spr_u2512__u224B_((short[])(recoveredValue160), (byte[])(arg1), (short[])(recoveredValue164), (int)(recoveredValue178), (int)(arg4), (int)(recoveredValue172));
                           int recoveredValue179 = 0;
                           int recoveredValue180 = (int)(arg4);
                           int recoveredValue181 = (int)(recoveredValue179);
                           int recoveredValue182 = (int)(0);
                           looprecoveredValue183: while (true) {
                              int recoveredValue184 = (arg3 - 1);
                              if (recoveredValue182 >= recoveredValue184) {
                                 if (recoveredValue181 >= arg3) {
                                    return;
                                 } else {
                                    int recoveredValue185 = (recoveredValue181 / 2);
                                    short recoveredValue186 = recoveredValue160[recoveredValue185];
                                    arg0[recoveredValue180] = recoveredValue186;
                                    return;
                                 }
                              } else {
                                 int recoveredValue187 = (recoveredValue181 / 2);
                                 short recoveredValue188 = recoveredValue167[recoveredValue187];
                                 int recoveredValue189 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue188));
                                 int recoveredValue190 = recoveredValue189;
                                 int recoveredValue191 = (recoveredValue181 / 2);
                                 int recoveredValue192 = recoveredValue170[recoveredValue191];
                                 int recoveredValue193 = (recoveredValue181 / 2);
                                 short recoveredValue194 = recoveredValue160[recoveredValue193];
                                 int recoveredValue195 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue194));
                                 int recoveredValue196 = (recoveredValue192 * recoveredValue195);
                                 int recoveredValue197 = (recoveredValue189 + recoveredValue196);
                                 int recoveredValue198 = recoveredValue197;
                                 short recoveredValue199 = arg2[recoveredValue181];
                                 int[] recoveredValue200 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(recoveredValue197), (int)(recoveredValue199));
                                 int[] recoveredValue201 = recoveredValue200;
                                 int recoveredValue202 = recoveredValue180 + (1);
                                 int recoveredValue203 = recoveredValue201[1];
                                 short recoveredValue204 = (short)(recoveredValue203);
                                 arg0[recoveredValue180] = recoveredValue204;
                                 int recoveredValue205 = recoveredValue202 + (1);
                                 int recoveredValue206 = recoveredValue201[0];
                                 int recoveredValue207 = (recoveredValue181 + 1);
                                 short recoveredValue208 = arg2[recoveredValue207];
                                 int recoveredValue209 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue206), (int)(recoveredValue208));
                                 short recoveredValue210 = (short)(recoveredValue209);
                                 int recoveredValue211 = recoveredValue181 + (2);
                                 arg0[recoveredValue202] = recoveredValue210;
                                 int recoveredValue212 = (int)(recoveredValue205);
                                 int recoveredValue213 = (int)(recoveredValue211);
                                 int recoveredValue214 = (int)(recoveredValue211);
                                 recoveredValue180 = recoveredValue212;
                                 recoveredValue181 = recoveredValue213;
                                 recoveredValue182 = recoveredValue214;
                                 continue looprecoveredValue183;
                              }
                           }
                        } else {
                           int recoveredValue215 = (recoveredValue173 / 2);
                           short recoveredValue216 = arg2[recoveredValue173];
                           recoveredValue164[recoveredValue215] = recoveredValue216;
                           int recoveredValue217 = (arg3 + 1);
                           int recoveredValue218 = (recoveredValue217 / 2);
                           com.spire.presentation.packages.sprqeg.spr_u2512__u224B_((short[])(recoveredValue160), (byte[])(arg1), (short[])(recoveredValue164), (int)(recoveredValue218), (int)(arg4), (int)(recoveredValue172));
                           int recoveredValue219 = 0;
                           int recoveredValue220 = (int)(arg4);
                           int recoveredValue221 = (int)(recoveredValue219);
                           int recoveredValue222 = (int)(0);
                           looprecoveredValue223: while (true) {
                              int recoveredValue224 = (arg3 - 1);
                              if (recoveredValue222 >= recoveredValue224) {
                                 if (recoveredValue221 >= arg3) {
                                    return;
                                 } else {
                                    int recoveredValue225 = (recoveredValue221 / 2);
                                    short recoveredValue226 = recoveredValue160[recoveredValue225];
                                    arg0[recoveredValue220] = recoveredValue226;
                                    return;
                                 }
                              } else {
                                 int recoveredValue227 = (recoveredValue221 / 2);
                                 short recoveredValue228 = recoveredValue167[recoveredValue227];
                                 int recoveredValue229 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue228));
                                 int recoveredValue230 = recoveredValue229;
                                 int recoveredValue231 = (recoveredValue221 / 2);
                                 int recoveredValue232 = recoveredValue170[recoveredValue231];
                                 int recoveredValue233 = (recoveredValue221 / 2);
                                 short recoveredValue234 = recoveredValue160[recoveredValue233];
                                 int recoveredValue235 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue234));
                                 int recoveredValue236 = (recoveredValue232 * recoveredValue235);
                                 int recoveredValue237 = (recoveredValue229 + recoveredValue236);
                                 int recoveredValue238 = recoveredValue237;
                                 short recoveredValue239 = arg2[recoveredValue221];
                                 int[] recoveredValue240 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(recoveredValue237), (int)(recoveredValue239));
                                 int[] recoveredValue241 = recoveredValue240;
                                 int recoveredValue242 = recoveredValue220 + (1);
                                 int recoveredValue243 = recoveredValue241[1];
                                 short recoveredValue244 = (short)(recoveredValue243);
                                 arg0[recoveredValue220] = recoveredValue244;
                                 int recoveredValue245 = recoveredValue242 + (1);
                                 int recoveredValue246 = recoveredValue241[0];
                                 int recoveredValue247 = (recoveredValue221 + 1);
                                 short recoveredValue248 = arg2[recoveredValue247];
                                 int recoveredValue249 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue246), (int)(recoveredValue248));
                                 short recoveredValue250 = (short)(recoveredValue249);
                                 int recoveredValue251 = recoveredValue221 + (2);
                                 arg0[recoveredValue242] = recoveredValue250;
                                 int recoveredValue252 = (int)(recoveredValue245);
                                 int recoveredValue253 = (int)(recoveredValue251);
                                 int recoveredValue254 = (int)(recoveredValue251);
                                 recoveredValue220 = recoveredValue252;
                                 recoveredValue221 = recoveredValue253;
                                 recoveredValue222 = recoveredValue254;
                                 continue looprecoveredValue223;
                              }
                           }
                        }
                     } else {
                        short recoveredValue255 = arg2[recoveredValue173];
                        int recoveredValue256 = (recoveredValue173 + 1);
                        short recoveredValue257 = arg2[recoveredValue256];
                        int recoveredValue258 = (recoveredValue255 * recoveredValue257);
                        int recoveredValue259 = recoveredValue258;
                        if (recoveredValue258 <= 4194048) {
                           if (recoveredValue259 < 16384) {
                              int recoveredValue260 = (recoveredValue173 / 2);
                              recoveredValue170[recoveredValue260] = 1;
                              int recoveredValue261 = (recoveredValue173 / 2);
                              recoveredValue167[recoveredValue261] = (short)(0);
                              int recoveredValue262 = (recoveredValue173 / 2);
                              short recoveredValue263 = (short)(recoveredValue259);
                              recoveredValue164[recoveredValue262] = recoveredValue263;
                              int recoveredValue264 = recoveredValue173 + (2);
                              int recoveredValue265 = (int)(recoveredValue172);
                              int recoveredValue266 = (int)(recoveredValue264);
                              int recoveredValue267 = (int)(recoveredValue264);
                              recoveredValue172 = recoveredValue265;
                              recoveredValue173 = recoveredValue266;
                              recoveredValue174 = recoveredValue267;
                              continue looprecoveredValue175;
                           } else {
                              int recoveredValue268 = (recoveredValue173 / 2);
                              recoveredValue170[recoveredValue268] = 256;
                              int recoveredValue269 = (recoveredValue173 / 2);
                              byte recoveredValue270 = arg1[recoveredValue172];
                              int recoveredValue271 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue270));
                              short recoveredValue272 = (short)(recoveredValue271);
                              int recoveredValue273 = recoveredValue172 + (1);
                              recoveredValue167[recoveredValue269] = recoveredValue272;
                              int recoveredValue274 = (recoveredValue173 / 2);
                              int recoveredValue275 = (recoveredValue259 + 255);
                              int recoveredValue276 = (recoveredValue275 >>> 8);
                              short recoveredValue277 = (short)(recoveredValue276);
                              recoveredValue164[recoveredValue274] = recoveredValue277;
                              int recoveredValue278 = recoveredValue173 + (2);
                              int recoveredValue279 = (int)(recoveredValue273);
                              int recoveredValue280 = (int)(recoveredValue278);
                              int recoveredValue281 = (int)(recoveredValue278);
                              recoveredValue172 = recoveredValue279;
                              recoveredValue173 = recoveredValue280;
                              recoveredValue174 = recoveredValue281;
                              continue looprecoveredValue175;
                           }
                        } else {
                           int recoveredValue282 = (recoveredValue173 / 2);
                           recoveredValue170[recoveredValue282] = 65536;
                           int recoveredValue283 = (recoveredValue173 / 2);
                           byte recoveredValue284 = arg1[recoveredValue172];
                           int recoveredValue285 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue284));
                           int recoveredValue286 = (recoveredValue172 + 1);
                           byte recoveredValue287 = arg1[recoveredValue286];
                           int recoveredValue288 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue287));
                           int recoveredValue289 = (256 * recoveredValue288);
                           int recoveredValue290 = (recoveredValue285 + recoveredValue289);
                           short recoveredValue291 = (short)(recoveredValue290);
                           int recoveredValue292 = recoveredValue172 + (2);
                           recoveredValue167[recoveredValue283] = recoveredValue291;
                           int recoveredValue293 = (recoveredValue173 / 2);
                           int recoveredValue294 = (recoveredValue259 + 255);
                           int recoveredValue295 = (recoveredValue294 >>> 8);
                           int recoveredValue296 = (recoveredValue295 + 255);
                           int recoveredValue297 = (recoveredValue296 >>> 8);
                           short recoveredValue298 = (short)(recoveredValue297);
                           recoveredValue164[recoveredValue293] = recoveredValue298;
                           int recoveredValue299 = recoveredValue173 + (2);
                           int recoveredValue300 = (int)(recoveredValue292);
                           int recoveredValue301 = (int)(recoveredValue299);
                           int recoveredValue302 = (int)(recoveredValue299);
                           recoveredValue172 = recoveredValue300;
                           recoveredValue173 = recoveredValue301;
                           recoveredValue174 = recoveredValue302;
                           continue looprecoveredValue175;
                        }
                     }
                  }
               }
            } else {
               byte recoveredValue303 = arg1[arg5];
               int recoveredValue304 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue303));
               short recoveredValue305 = arg2[0];
               int recoveredValue306 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue304), (int)(recoveredValue305));
               short recoveredValue307 = (short)(recoveredValue306);
               arg0[arg4] = recoveredValue307;
               if (arg3 <= 1) {
                  return;
               } else {
                  int recoveredValue308 = (arg3 + 1);
                  int recoveredValue309 = (recoveredValue308 / 2);
                  short[] recoveredValue310 = new short[recoveredValue309];
                  short[] recoveredValue311 = recoveredValue310;
                  int recoveredValue312 = (arg3 + 1);
                  int recoveredValue313 = (recoveredValue312 / 2);
                  short[] recoveredValue314 = new short[recoveredValue313];
                  short[] recoveredValue315 = recoveredValue314;
                  int recoveredValue316 = (arg3 / 2);
                  short[] recoveredValue317 = new short[recoveredValue316];
                  short[] recoveredValue318 = recoveredValue317;
                  int recoveredValue319 = (arg3 / 2);
                  int[] recoveredValue320 = new int[recoveredValue319];
                  int[] recoveredValue321 = recoveredValue320;
                  int recoveredValue322 = 0;
                  int recoveredValue323 = (int)(arg5);
                  int recoveredValue324 = (int)(recoveredValue322);
                  int recoveredValue325 = (int)(0);
                  looprecoveredValue326: while (true) {
                     int recoveredValue327 = (arg3 - 1);
                     if (recoveredValue325 >= recoveredValue327) {
                        if (recoveredValue324 >= arg3) {
                           int recoveredValue328 = (arg3 + 1);
                           int recoveredValue329 = (recoveredValue328 / 2);
                           com.spire.presentation.packages.sprqeg.spr_u2512__u224B_((short[])(recoveredValue311), (byte[])(arg1), (short[])(recoveredValue315), (int)(recoveredValue329), (int)(arg4), (int)(recoveredValue323));
                           int recoveredValue330 = 0;
                           int recoveredValue331 = (int)(arg4);
                           int recoveredValue332 = (int)(recoveredValue330);
                           int recoveredValue333 = (int)(0);
                           looprecoveredValue334: while (true) {
                              int recoveredValue335 = (arg3 - 1);
                              if (recoveredValue333 >= recoveredValue335) {
                                 if (recoveredValue332 >= arg3) {
                                    return;
                                 } else {
                                    int recoveredValue336 = (recoveredValue332 / 2);
                                    short recoveredValue337 = recoveredValue311[recoveredValue336];
                                    arg0[recoveredValue331] = recoveredValue337;
                                    return;
                                 }
                              } else {
                                 int recoveredValue338 = (recoveredValue332 / 2);
                                 short recoveredValue339 = recoveredValue318[recoveredValue338];
                                 int recoveredValue340 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue339));
                                 int recoveredValue341 = recoveredValue340;
                                 int recoveredValue342 = (recoveredValue332 / 2);
                                 int recoveredValue343 = recoveredValue321[recoveredValue342];
                                 int recoveredValue344 = (recoveredValue332 / 2);
                                 short recoveredValue345 = recoveredValue311[recoveredValue344];
                                 int recoveredValue346 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue345));
                                 int recoveredValue347 = (recoveredValue343 * recoveredValue346);
                                 int recoveredValue348 = (recoveredValue340 + recoveredValue347);
                                 int recoveredValue349 = recoveredValue348;
                                 short recoveredValue350 = arg2[recoveredValue332];
                                 int[] recoveredValue351 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(recoveredValue348), (int)(recoveredValue350));
                                 int[] recoveredValue352 = recoveredValue351;
                                 int recoveredValue353 = recoveredValue331 + (1);
                                 int recoveredValue354 = recoveredValue352[1];
                                 short recoveredValue355 = (short)(recoveredValue354);
                                 arg0[recoveredValue331] = recoveredValue355;
                                 int recoveredValue356 = recoveredValue353 + (1);
                                 int recoveredValue357 = recoveredValue352[0];
                                 int recoveredValue358 = (recoveredValue332 + 1);
                                 short recoveredValue359 = arg2[recoveredValue358];
                                 int recoveredValue360 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue357), (int)(recoveredValue359));
                                 short recoveredValue361 = (short)(recoveredValue360);
                                 int recoveredValue362 = recoveredValue332 + (2);
                                 arg0[recoveredValue353] = recoveredValue361;
                                 int recoveredValue363 = (int)(recoveredValue356);
                                 int recoveredValue364 = (int)(recoveredValue362);
                                 int recoveredValue365 = (int)(recoveredValue362);
                                 recoveredValue331 = recoveredValue363;
                                 recoveredValue332 = recoveredValue364;
                                 recoveredValue333 = recoveredValue365;
                                 continue looprecoveredValue334;
                              }
                           }
                        } else {
                           int recoveredValue366 = (recoveredValue324 / 2);
                           short recoveredValue367 = arg2[recoveredValue324];
                           recoveredValue315[recoveredValue366] = recoveredValue367;
                           int recoveredValue368 = (arg3 + 1);
                           int recoveredValue369 = (recoveredValue368 / 2);
                           com.spire.presentation.packages.sprqeg.spr_u2512__u224B_((short[])(recoveredValue311), (byte[])(arg1), (short[])(recoveredValue315), (int)(recoveredValue369), (int)(arg4), (int)(recoveredValue323));
                           int recoveredValue370 = 0;
                           int recoveredValue371 = (int)(arg4);
                           int recoveredValue372 = (int)(recoveredValue370);
                           int recoveredValue373 = (int)(0);
                           looprecoveredValue374: while (true) {
                              int recoveredValue375 = (arg3 - 1);
                              if (recoveredValue373 >= recoveredValue375) {
                                 if (recoveredValue372 >= arg3) {
                                    return;
                                 } else {
                                    int recoveredValue376 = (recoveredValue372 / 2);
                                    short recoveredValue377 = recoveredValue311[recoveredValue376];
                                    arg0[recoveredValue371] = recoveredValue377;
                                    return;
                                 }
                              } else {
                                 int recoveredValue378 = (recoveredValue372 / 2);
                                 short recoveredValue379 = recoveredValue318[recoveredValue378];
                                 int recoveredValue380 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue379));
                                 int recoveredValue381 = recoveredValue380;
                                 int recoveredValue382 = (recoveredValue372 / 2);
                                 int recoveredValue383 = recoveredValue321[recoveredValue382];
                                 int recoveredValue384 = (recoveredValue372 / 2);
                                 short recoveredValue385 = recoveredValue311[recoveredValue384];
                                 int recoveredValue386 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue385));
                                 int recoveredValue387 = (recoveredValue383 * recoveredValue386);
                                 int recoveredValue388 = (recoveredValue380 + recoveredValue387);
                                 int recoveredValue389 = recoveredValue388;
                                 short recoveredValue390 = arg2[recoveredValue372];
                                 int[] recoveredValue391 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(recoveredValue388), (int)(recoveredValue390));
                                 int[] recoveredValue392 = recoveredValue391;
                                 int recoveredValue393 = recoveredValue371 + (1);
                                 int recoveredValue394 = recoveredValue392[1];
                                 short recoveredValue395 = (short)(recoveredValue394);
                                 arg0[recoveredValue371] = recoveredValue395;
                                 int recoveredValue396 = recoveredValue393 + (1);
                                 int recoveredValue397 = recoveredValue392[0];
                                 int recoveredValue398 = (recoveredValue372 + 1);
                                 short recoveredValue399 = arg2[recoveredValue398];
                                 int recoveredValue400 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue397), (int)(recoveredValue399));
                                 short recoveredValue401 = (short)(recoveredValue400);
                                 int recoveredValue402 = recoveredValue372 + (2);
                                 arg0[recoveredValue393] = recoveredValue401;
                                 int recoveredValue403 = (int)(recoveredValue396);
                                 int recoveredValue404 = (int)(recoveredValue402);
                                 int recoveredValue405 = (int)(recoveredValue402);
                                 recoveredValue371 = recoveredValue403;
                                 recoveredValue372 = recoveredValue404;
                                 recoveredValue373 = recoveredValue405;
                                 continue looprecoveredValue374;
                              }
                           }
                        }
                     } else {
                        short recoveredValue406 = arg2[recoveredValue324];
                        int recoveredValue407 = (recoveredValue324 + 1);
                        short recoveredValue408 = arg2[recoveredValue407];
                        int recoveredValue409 = (recoveredValue406 * recoveredValue408);
                        int recoveredValue410 = recoveredValue409;
                        if (recoveredValue409 <= 4194048) {
                           if (recoveredValue410 < 16384) {
                              int recoveredValue411 = (recoveredValue324 / 2);
                              recoveredValue321[recoveredValue411] = 1;
                              int recoveredValue412 = (recoveredValue324 / 2);
                              recoveredValue318[recoveredValue412] = (short)(0);
                              int recoveredValue413 = (recoveredValue324 / 2);
                              short recoveredValue414 = (short)(recoveredValue410);
                              recoveredValue315[recoveredValue413] = recoveredValue414;
                              int recoveredValue415 = recoveredValue324 + (2);
                              int recoveredValue416 = (int)(recoveredValue323);
                              int recoveredValue417 = (int)(recoveredValue415);
                              int recoveredValue418 = (int)(recoveredValue415);
                              recoveredValue323 = recoveredValue416;
                              recoveredValue324 = recoveredValue417;
                              recoveredValue325 = recoveredValue418;
                              continue looprecoveredValue326;
                           } else {
                              int recoveredValue419 = (recoveredValue324 / 2);
                              recoveredValue321[recoveredValue419] = 256;
                              int recoveredValue420 = (recoveredValue324 / 2);
                              byte recoveredValue421 = arg1[recoveredValue323];
                              int recoveredValue422 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue421));
                              short recoveredValue423 = (short)(recoveredValue422);
                              int recoveredValue424 = recoveredValue323 + (1);
                              recoveredValue318[recoveredValue420] = recoveredValue423;
                              int recoveredValue425 = (recoveredValue324 / 2);
                              int recoveredValue426 = (recoveredValue410 + 255);
                              int recoveredValue427 = (recoveredValue426 >>> 8);
                              short recoveredValue428 = (short)(recoveredValue427);
                              recoveredValue315[recoveredValue425] = recoveredValue428;
                              int recoveredValue429 = recoveredValue324 + (2);
                              int recoveredValue430 = (int)(recoveredValue424);
                              int recoveredValue431 = (int)(recoveredValue429);
                              int recoveredValue432 = (int)(recoveredValue429);
                              recoveredValue323 = recoveredValue430;
                              recoveredValue324 = recoveredValue431;
                              recoveredValue325 = recoveredValue432;
                              continue looprecoveredValue326;
                           }
                        } else {
                           int recoveredValue433 = (recoveredValue324 / 2);
                           recoveredValue321[recoveredValue433] = 65536;
                           int recoveredValue434 = (recoveredValue324 / 2);
                           byte recoveredValue435 = arg1[recoveredValue323];
                           int recoveredValue436 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue435));
                           int recoveredValue437 = (recoveredValue323 + 1);
                           byte recoveredValue438 = arg1[recoveredValue437];
                           int recoveredValue439 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue438));
                           int recoveredValue440 = (256 * recoveredValue439);
                           int recoveredValue441 = (recoveredValue436 + recoveredValue440);
                           short recoveredValue442 = (short)(recoveredValue441);
                           int recoveredValue443 = recoveredValue323 + (2);
                           recoveredValue318[recoveredValue434] = recoveredValue442;
                           int recoveredValue444 = (recoveredValue324 / 2);
                           int recoveredValue445 = (recoveredValue410 + 255);
                           int recoveredValue446 = (recoveredValue445 >>> 8);
                           int recoveredValue447 = (recoveredValue446 + 255);
                           int recoveredValue448 = (recoveredValue447 >>> 8);
                           short recoveredValue449 = (short)(recoveredValue448);
                           recoveredValue315[recoveredValue444] = recoveredValue449;
                           int recoveredValue450 = recoveredValue324 + (2);
                           int recoveredValue451 = (int)(recoveredValue443);
                           int recoveredValue452 = (int)(recoveredValue450);
                           int recoveredValue453 = (int)(recoveredValue450);
                           recoveredValue323 = recoveredValue451;
                           recoveredValue324 = recoveredValue452;
                           recoveredValue325 = recoveredValue453;
                           continue looprecoveredValue326;
                        }
                     }
                  }
               }
            }
         } else {
            arg0[arg4] = (short)(0);
            if (arg3 <= 1) {
               return;
            } else {
               int recoveredValue454 = (arg3 + 1);
               int recoveredValue455 = (recoveredValue454 / 2);
               short[] recoveredValue456 = new short[recoveredValue455];
               short[] recoveredValue457 = recoveredValue456;
               int recoveredValue458 = (arg3 + 1);
               int recoveredValue459 = (recoveredValue458 / 2);
               short[] recoveredValue460 = new short[recoveredValue459];
               short[] recoveredValue461 = recoveredValue460;
               int recoveredValue462 = (arg3 / 2);
               short[] recoveredValue463 = new short[recoveredValue462];
               short[] recoveredValue464 = recoveredValue463;
               int recoveredValue465 = (arg3 / 2);
               int[] recoveredValue466 = new int[recoveredValue465];
               int[] recoveredValue467 = recoveredValue466;
               int recoveredValue468 = 0;
               int recoveredValue469 = (int)(arg5);
               int recoveredValue470 = (int)(recoveredValue468);
               int recoveredValue471 = (int)(0);
               looprecoveredValue472: while (true) {
                  int recoveredValue473 = (arg3 - 1);
                  if (recoveredValue471 >= recoveredValue473) {
                     if (recoveredValue470 >= arg3) {
                        int recoveredValue474 = (arg3 + 1);
                        int recoveredValue475 = (recoveredValue474 / 2);
                        com.spire.presentation.packages.sprqeg.spr_u2512__u224B_((short[])(recoveredValue457), (byte[])(arg1), (short[])(recoveredValue461), (int)(recoveredValue475), (int)(arg4), (int)(recoveredValue469));
                        int recoveredValue476 = 0;
                        int recoveredValue477 = (int)(arg4);
                        int recoveredValue478 = (int)(recoveredValue476);
                        int recoveredValue479 = (int)(0);
                        looprecoveredValue480: while (true) {
                           int recoveredValue481 = (arg3 - 1);
                           if (recoveredValue479 >= recoveredValue481) {
                              if (recoveredValue478 >= arg3) {
                                 return;
                              } else {
                                 int recoveredValue482 = (recoveredValue478 / 2);
                                 short recoveredValue483 = recoveredValue457[recoveredValue482];
                                 arg0[recoveredValue477] = recoveredValue483;
                                 return;
                              }
                           } else {
                              int recoveredValue484 = (recoveredValue478 / 2);
                              short recoveredValue485 = recoveredValue464[recoveredValue484];
                              int recoveredValue486 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue485));
                              int recoveredValue487 = recoveredValue486;
                              int recoveredValue488 = (recoveredValue478 / 2);
                              int recoveredValue489 = recoveredValue467[recoveredValue488];
                              int recoveredValue490 = (recoveredValue478 / 2);
                              short recoveredValue491 = recoveredValue457[recoveredValue490];
                              int recoveredValue492 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue491));
                              int recoveredValue493 = (recoveredValue489 * recoveredValue492);
                              int recoveredValue494 = (recoveredValue486 + recoveredValue493);
                              int recoveredValue495 = recoveredValue494;
                              short recoveredValue496 = arg2[recoveredValue478];
                              int[] recoveredValue497 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(recoveredValue494), (int)(recoveredValue496));
                              int[] recoveredValue498 = recoveredValue497;
                              int recoveredValue499 = recoveredValue477 + (1);
                              int recoveredValue500 = recoveredValue498[1];
                              short recoveredValue501 = (short)(recoveredValue500);
                              arg0[recoveredValue477] = recoveredValue501;
                              int recoveredValue502 = recoveredValue499 + (1);
                              int recoveredValue503 = recoveredValue498[0];
                              int recoveredValue504 = (recoveredValue478 + 1);
                              short recoveredValue505 = arg2[recoveredValue504];
                              int recoveredValue506 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue503), (int)(recoveredValue505));
                              short recoveredValue507 = (short)(recoveredValue506);
                              int recoveredValue508 = recoveredValue478 + (2);
                              arg0[recoveredValue499] = recoveredValue507;
                              int recoveredValue509 = (int)(recoveredValue502);
                              int recoveredValue510 = (int)(recoveredValue508);
                              int recoveredValue511 = (int)(recoveredValue508);
                              recoveredValue477 = recoveredValue509;
                              recoveredValue478 = recoveredValue510;
                              recoveredValue479 = recoveredValue511;
                              continue looprecoveredValue480;
                           }
                        }
                     } else {
                        int recoveredValue512 = (recoveredValue470 / 2);
                        short recoveredValue513 = arg2[recoveredValue470];
                        recoveredValue461[recoveredValue512] = recoveredValue513;
                        int recoveredValue514 = (arg3 + 1);
                        int recoveredValue515 = (recoveredValue514 / 2);
                        com.spire.presentation.packages.sprqeg.spr_u2512__u224B_((short[])(recoveredValue457), (byte[])(arg1), (short[])(recoveredValue461), (int)(recoveredValue515), (int)(arg4), (int)(recoveredValue469));
                        int recoveredValue516 = 0;
                        int recoveredValue517 = (int)(arg4);
                        int recoveredValue518 = (int)(recoveredValue516);
                        int recoveredValue519 = (int)(0);
                        looprecoveredValue520: while (true) {
                           int recoveredValue521 = (arg3 - 1);
                           if (recoveredValue519 >= recoveredValue521) {
                              if (recoveredValue518 >= arg3) {
                                 return;
                              } else {
                                 int recoveredValue522 = (recoveredValue518 / 2);
                                 short recoveredValue523 = recoveredValue457[recoveredValue522];
                                 arg0[recoveredValue517] = recoveredValue523;
                                 return;
                              }
                           } else {
                              int recoveredValue524 = (recoveredValue518 / 2);
                              short recoveredValue525 = recoveredValue464[recoveredValue524];
                              int recoveredValue526 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue525));
                              int recoveredValue527 = recoveredValue526;
                              int recoveredValue528 = (recoveredValue518 / 2);
                              int recoveredValue529 = recoveredValue467[recoveredValue528];
                              int recoveredValue530 = (recoveredValue518 / 2);
                              short recoveredValue531 = recoveredValue457[recoveredValue530];
                              int recoveredValue532 = com.spire.presentation.packages.sprqeg.spr_u3181__u224B_((short)(recoveredValue531));
                              int recoveredValue533 = (recoveredValue529 * recoveredValue532);
                              int recoveredValue534 = (recoveredValue526 + recoveredValue533);
                              int recoveredValue535 = recoveredValue534;
                              short recoveredValue536 = arg2[recoveredValue518];
                              int[] recoveredValue537 = com.spire.presentation.packages.sprqeg.spr_u3004__u2243_((int)(recoveredValue534), (int)(recoveredValue536));
                              int[] recoveredValue538 = recoveredValue537;
                              int recoveredValue539 = recoveredValue517 + (1);
                              int recoveredValue540 = recoveredValue538[1];
                              short recoveredValue541 = (short)(recoveredValue540);
                              arg0[recoveredValue517] = recoveredValue541;
                              int recoveredValue542 = recoveredValue539 + (1);
                              int recoveredValue543 = recoveredValue538[0];
                              int recoveredValue544 = (recoveredValue518 + 1);
                              short recoveredValue545 = arg2[recoveredValue544];
                              int recoveredValue546 = com.spire.presentation.packages.sprqeg.spr_u2556__u2243_((int)(recoveredValue543), (int)(recoveredValue545));
                              short recoveredValue547 = (short)(recoveredValue546);
                              int recoveredValue548 = recoveredValue518 + (2);
                              arg0[recoveredValue539] = recoveredValue547;
                              int recoveredValue549 = (int)(recoveredValue542);
                              int recoveredValue550 = (int)(recoveredValue548);
                              int recoveredValue551 = (int)(recoveredValue548);
                              recoveredValue517 = recoveredValue549;
                              recoveredValue518 = recoveredValue550;
                              recoveredValue519 = recoveredValue551;
                              continue looprecoveredValue520;
                           }
                        }
                     }
                  } else {
                     short recoveredValue552 = arg2[recoveredValue470];
                     int recoveredValue553 = (recoveredValue470 + 1);
                     short recoveredValue554 = arg2[recoveredValue553];
                     int recoveredValue555 = (recoveredValue552 * recoveredValue554);
                     int recoveredValue556 = recoveredValue555;
                     if (recoveredValue555 <= 4194048) {
                        if (recoveredValue556 < 16384) {
                           int recoveredValue557 = (recoveredValue470 / 2);
                           recoveredValue467[recoveredValue557] = 1;
                           int recoveredValue558 = (recoveredValue470 / 2);
                           recoveredValue464[recoveredValue558] = (short)(0);
                           int recoveredValue559 = (recoveredValue470 / 2);
                           short recoveredValue560 = (short)(recoveredValue556);
                           recoveredValue461[recoveredValue559] = recoveredValue560;
                           int recoveredValue561 = recoveredValue470 + (2);
                           int recoveredValue562 = (int)(recoveredValue469);
                           int recoveredValue563 = (int)(recoveredValue561);
                           int recoveredValue564 = (int)(recoveredValue561);
                           recoveredValue469 = recoveredValue562;
                           recoveredValue470 = recoveredValue563;
                           recoveredValue471 = recoveredValue564;
                           continue looprecoveredValue472;
                        } else {
                           int recoveredValue565 = (recoveredValue470 / 2);
                           recoveredValue467[recoveredValue565] = 256;
                           int recoveredValue566 = (recoveredValue470 / 2);
                           byte recoveredValue567 = arg1[recoveredValue469];
                           int recoveredValue568 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue567));
                           short recoveredValue569 = (short)(recoveredValue568);
                           int recoveredValue570 = recoveredValue469 + (1);
                           recoveredValue464[recoveredValue566] = recoveredValue569;
                           int recoveredValue571 = (recoveredValue470 / 2);
                           int recoveredValue572 = (recoveredValue556 + 255);
                           int recoveredValue573 = (recoveredValue572 >>> 8);
                           short recoveredValue574 = (short)(recoveredValue573);
                           recoveredValue461[recoveredValue571] = recoveredValue574;
                           int recoveredValue575 = recoveredValue470 + (2);
                           int recoveredValue576 = (int)(recoveredValue570);
                           int recoveredValue577 = (int)(recoveredValue575);
                           int recoveredValue578 = (int)(recoveredValue575);
                           recoveredValue469 = recoveredValue576;
                           recoveredValue470 = recoveredValue577;
                           recoveredValue471 = recoveredValue578;
                           continue looprecoveredValue472;
                        }
                     } else {
                        int recoveredValue579 = (recoveredValue470 / 2);
                        recoveredValue467[recoveredValue579] = 65536;
                        int recoveredValue580 = (recoveredValue470 / 2);
                        byte recoveredValue581 = arg1[recoveredValue469];
                        int recoveredValue582 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue581));
                        int recoveredValue583 = (recoveredValue469 + 1);
                        byte recoveredValue584 = arg1[recoveredValue583];
                        int recoveredValue585 = com.spire.presentation.packages.sprqeg.spr_u2505__u224B_((byte)(recoveredValue584));
                        int recoveredValue586 = (256 * recoveredValue585);
                        int recoveredValue587 = (recoveredValue582 + recoveredValue586);
                        short recoveredValue588 = (short)(recoveredValue587);
                        int recoveredValue589 = recoveredValue469 + (2);
                        recoveredValue464[recoveredValue580] = recoveredValue588;
                        int recoveredValue590 = (recoveredValue470 / 2);
                        int recoveredValue591 = (recoveredValue556 + 255);
                        int recoveredValue592 = (recoveredValue591 >>> 8);
                        int recoveredValue593 = (recoveredValue592 + 255);
                        int recoveredValue594 = (recoveredValue593 >>> 8);
                        short recoveredValue595 = (short)(recoveredValue594);
                        recoveredValue461[recoveredValue590] = recoveredValue595;
                        int recoveredValue596 = recoveredValue470 + (2);
                        int recoveredValue597 = (int)(recoveredValue589);
                        int recoveredValue598 = (int)(recoveredValue596);
                        int recoveredValue599 = (int)(recoveredValue596);
                        recoveredValue469 = recoveredValue597;
                        recoveredValue470 = recoveredValue598;
                        recoveredValue471 = recoveredValue599;
                        continue looprecoveredValue472;
                     }
                  }
               }
            }
         }
      }
   }
}
