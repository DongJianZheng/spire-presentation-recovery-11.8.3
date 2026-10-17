package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprvih {
   private static final long spr_u2031_ = 4294967295L;

   public static int spr_u215C__u2339_/* $VF was: spr⅜⌹ */(int i, int j, int[] aint, int k, int[] aint1, int l, int[] aint2, int i1) {
      long j1 = -(j & 1) & 4294967295L;
      long k1 = 0L;

      int l1;
      for (int i2 = l1 = 0; i2 < i; i2 = l1) {
         k1 += (aint[k + l1] & 4294967295L) - (aint1[l + l1] & j1);
         aint2[i1 + l1] = (int)k1;
         l1++;
         k1 >>= 32;
      }

      return (int)k1;
   }

   public static int spr_u3181__u233A_/* $VF was: sprㆁ⌺ */(int i, int j, int[] aint, int[] aint1, int[] aint2) {
      long k = -(j & 1) & 4294967295L;
      long l = 0L;

      int i1;
      for (int j1 = i1 = 0; j1 < i; j1 = i1) {
         l += (aint[i1] & 4294967295L) - (aint1[i1] & k);
         aint2[i1] = (int)l;
         i1++;
         l >>= 32;
      }

      return (int)l;
   }

   public static int spr_u2587__u203C_/* $VF was: spr▇‼ */(int i, int j, int[] aint, int k) {
      long l = (j & 4294967295L) + (aint[k] & 4294967295L);
      aint[k] = (int)l;
      long i1;
      return (i1 = l >>> 32) == 0L ? 0 : spr_u2584__u203C_/* $VF was: spr▄‼ */(i, aint, k + 1);
   }

   public static long spr_u252F__u233A_/* $VF was: spr┯⌺ */(int i, long[] along, int j, int k, long l, long[] along1, int i1) {
      int j1;
      for (int l1 = j1 = 0; l1 < i; l1 = j1) {
         long k1 = along[j + j1];
         int i2 = i1 + j1;
         long j2 = k1 << k | l >>> -k;
         j1++;
         along1[i2] = j2;
         l = k1;
      }

      return l >>> -k;
   }

   public static int spr_u2103__u2339_/* $VF was: spr℃⌹ */(int i, int[] aint, int[] aint1) {
      long j = 0L;

      int k;
      for (int j1 = k = 0; j1 < i; j1 = k) {
         long l;
         long i1 = l = j + ((aint[k] & 4294967295L) - (aint1[k] & 4294967295L));
         k++;
         j = i1 >> 32;
      }

      return (int)j;
   }

   public static int spr_u3181__u203B_/* $VF was: sprㆁ※ */(int i, int[] aint, int[] aint1) {
      int j = 0;

      while (j < i) {
         int k = aint[j] + 1;
         aint1[j++] = k;
         if (k != 0) {
            for (int i1 = j; i1 < i; i1 = j) {
               int l = j;
               int j1 = aint[j];
               j++;
               aint1[l] = j1;
            }

            return 0;
         }
      }

      return 1;
   }

   public static int spr_u2526__u203C_/* $VF was: spr┦‼ */(int i, int[] aint, int j, int[] aint1) {
      int k;
      for (int i1 = k = 0; i1 < i; i1 = k) {
         int l = aint[k];
         int j1 = k;
         int k1 = l << 1 | j >>> 31;
         k++;
         aint1[j1] = k1;
         j = l;
      }

      return j >>> 31;
   }

   public static int spr_u2120__u233A_/* $VF was: spr℠⌺ */(int i, int[] aint, int j, int[] aint1, int k) {
      int l = 0;

      int i1;
      for (int j1 = i1 = 0; j1 < i; j1 = i1) {
         int k1 = aint[j + i1];
         int l1 = aint1[k + i1];
         i1++;
         l |= k1 ^ l1;
      }

      return (l >>> 1 | l & 1) - 1 >> 31;
   }

   public static int spr_u246B__u203C_/* $VF was: spr⑫‼ */(int i, int[] aint, int j, int k, int[] aint1, int l) {
      int i1 = i;

      while (--i1 >= 0) {
         int j1 = aint[j + i1];
         aint1[l + i1] = j1 >>> 1 | k << 31;
         k = j1;
      }

      return k << 31;
   }

   public static int spr_u25A0__u2339_/* $VF was: spr■⌹ */(int i, int[] aint, int j, int k) {
      int l = aint[j] ^ k;

      int i1;
      for (int j1 = i1 = 1; j1 < i; j1 = i1) {
         int k1 = j + i1;
         i1++;
         l |= aint[k1];
      }

      return (l >>> 1 | l & 1) - 1 >> 31;
   }

   public static void spr_u251C__u203B_/* $VF was: spr├※ */(int i, int[] aint, int[] aint1) {
      int j = i << 1;
      int k = 0;
      int l = i;
      int i1 = j;

      do {
         long j3 = (aint[--l] & 4294967295L) * (aint[l] & 4294967295L);
         i1--;
         long k1 = j3;
         int l3 = i1;
         int i4 = k << 31 | (int)(k1 >>> 33);
         i1--;
         aint1[l3] = i4;
         aint1[i1] = (int)(k1 >>> 1);
         k = (int)k1;
      } while (l > 0);

      long j1 = 0L;
      int k2 = 2;

      int l1;
      for (int l2 = l1 = 1; l2 < i; l2 = l1) {
         long i2;
         j1 = (i2 = j1 + (spr_u322B__u20E1__u233A_/* $VF was: spr㈫⃡⌺ */(aint, l1, aint1) & 4294967295L)) + (aint1[k2] & 4294967295L);
         int k3 = k2;
         int i3 = (int)j1;
         k2++;
         aint1[k3] = i3;
         long j2;
         j1 = (j2 = j1 >>> 32) + (aint1[k2] & 4294967295L);
         k3 = k2;
         i3 = (int)j1;
         k2++;
         aint1[k3] = i3;
         l1++;
         j1 >>>= 32;
      }

      spr_u250B__u2042_/* $VF was: spr┋⁂ */(j, aint1, aint[0] << 31);
   }

   public static int spr_u2592__u2042_/* $VF was: spr▒⁂ */(int[] aint, int i) {
      if (i == 0) {
         return aint[0] & 1;
      } else {
         int j;
         if ((j = i >> 5) >= 0 && j < aint.length) {
            int k = i & 31;
            return aint[j] >>> k & 1;
         } else {
            return 0;
         }
      }
   }

   public static boolean spr_u00A9__u233B_/* $VF was: spr©⌻ */(int i, int[] aint, int j, int[] aint1, int k, int[] aint2, int l) {
      boolean flag;
      if (flag = spr_u215F__u233A_/* $VF was: spr⅟⌺ */(i, aint, j, aint1, k)) {
         spr_u2026__u203C_/* $VF was: spr…‼ */(i, aint, j, aint1, k, aint2, l);
         return flag;
      } else {
         spr_u2026__u203C_/* $VF was: spr…‼ */(i, aint1, k, aint, j, aint2, l);
         return flag;
      }
   }

   public static boolean spr_u215F__u233A_/* $VF was: spr⅟⌺ */(int i, int[] aint, int j, int[] aint1, int k) {
      int l;
      for (int k1 = l = i - 1; k1 >= 0; k1 = --l) {
         int i1 = aint[j + l] ^ Integer.MIN_VALUE;
         int j1 = aint1[k + l] ^ Integer.MIN_VALUE;
         if (i1 < j1) {
            return false;
         }

         if (i1 > j1) {
            return true;
         }
      }

      return true;
   }

   public static void spr_u00A9__u2030_/* $VF was: spr©‰ */(int i, int[] aint, int j, int[] aint1, int k) {
      int l = i << 1;
      int i1 = 0;
      int j1 = i;
      int k1 = l;

      do {
         long i2 = (aint[j + --j1] & 4294967295L) * (aint[j + j1] & 4294967295L);
         int i4 = k + --k1;
         int j4 = i1 << 31 | (int)(i2 >>> 33);
         k1--;
         aint1[i4] = j4;
         aint1[k + k1] = (int)(i2 >>> 1);
         i1 = (int)i2;
      } while (j1 > 0);

      long l1 = 0L;
      int i3 = k + 2;

      int j2;
      for (int k3 = j2 = 1; k3 < i; k3 = j2) {
         long k2;
         l1 = (k2 = l1 + (spr_u2512__u233A_/* $VF was: spr┒⌺ */(aint, j, j2, aint1, k) & 4294967295L)) + (aint1[i3] & 4294967295L);
         int l3 = i3;
         int j3 = (int)l1;
         i3++;
         aint1[l3] = j3;
         long l2;
         l1 = (l2 = l1 >>> 32) + (aint1[i3] & 4294967295L);
         l3 = i3;
         j3 = (int)l1;
         i3++;
         aint1[l3] = j3;
         j2++;
         l1 >>>= 32;
      }

      spr_u25A4__u203B_/* $VF was: spr▤※ */(l, aint1, k, aint[j] << 31);
   }

   public static int spr_u2506__u2042_/* $VF was: spr┆⁂ */(int i, long j, int[] aint) {
      long k = (aint[0] & 4294967295L) + (j & 4294967295L);
      aint[0] = (int)k;
      long l;
      k = (l = k >>> 32) + (aint[1] & 4294967295L) + (j >>> 32);
      aint[1] = (int)k;
      long i1;
      return (i1 = k >>> 32) == 0L ? 0 : spr_u2584__u203C_/* $VF was: spr▄‼ */(i, aint, 2);
   }

   public static int spr_u252A__u203B_/* $VF was: spr┪※ */(int i, int[] aint, int[] aint1, int[] aint2) {
      long j = 0L;

      int k;
      for (int i1 = k = 0; i1 < i; i1 = k) {
         long l;
         j = (l = j + (spr_u257A__u203B_/* $VF was: spr╺※ */(i, aint[k], aint1, 0, aint2, k) & 4294967295L)) + (aint2[k + i] & 4294967295L);
         aint2[k + i] = (int)j;
         k++;
         j >>>= 32;
      }

      return (int)j;
   }

   public static int spr_u2529__u203B_/* $VF was: spr┩※ */(int i, int[] aint, int j, int[] aint1, int k) {
      long l = 0L;

      int i1;
      for (int j1 = i1 = 0; j1 < i; j1 = i1) {
         l += (aint[j + i1] & 4294967295L) + (aint1[k + i1] & 4294967295L);
         aint1[k + i1] = (int)l;
         i1++;
         l >>>= 32;
      }

      return (int)l;
   }

   public static int spr_u2476__u203B_/* $VF was: spr⑶※ */(int i, int j, int[] aint, int[] aint1) {
      long k = 0L;
      long l = j & 4294967295L;
      int i1 = 0;

      do {
         k += l * (aint[i1] & 4294967295L);
         aint1[i1] = (int)k;
         i1++;
         k >>>= 32;
      } while (i1 < i);

      return (int)k;
   }

   public static int spr_u250D__u2042_/* $VF was: spr┍⁂ */(int i, int j, int[] aint, int k, int l) {
      long i1 = (aint[k + l] & 4294967295L) - (j & 4294967295L);
      aint[k + l] = (int)i1;
      long j1;
      i1 = (j1 = i1 >> 32) + ((aint[k + l + 1] & 4294967295L) - 1L);
      aint[k + l + 1] = (int)i1;
      long k1;
      return (k1 = i1 >> 32) == 0L ? 0 : spr_u2502__u203C_/* $VF was: spr│‼ */(i, aint, k, l + 2);
   }

   public static int spr_u00A7__u2030_/* $VF was: spr§‰ */(int i, int[] aint, int j, int k, int l, int[] aint1, int i1) {
      int j1;
      for (int l1 = j1 = 0; l1 < i; l1 = j1) {
         int k1 = aint[j + j1];
         int i2 = i1 + j1;
         int j2 = k1 << k | l >>> -k;
         j1++;
         aint1[i2] = j2;
         l = k1;
      }

      return l >>> -k;
   }

   public static int spr_u2153__u203C_/* $VF was: spr⅓‼ */(int i, int[] aint, int j, int[] aint1, int k, int[] aint2, int l) {
      long i1 = 0L;

      int j1;
      for (int l1 = j1 = 0; l1 < i; l1 = ++j1) {
         long k1;
         i1 = (k1 = i1 + (spr_u257A__u203B_/* $VF was: spr╺※ */(i, aint[j + j1], aint1, k, aint2, l) & 4294967295L)) + (aint2[l + i] & 4294967295L);
         aint2[l + i] = (int)i1;
         l++;
         i1 >>>= 32;
      }

      return (int)i1;
   }

   public static long[] spr_u253C__u233A_/* $VF was: spr┼⌺ */(int i, BigInteger biginteger) {
      if (biginteger.signum() >= 0 && biginteger.bitLength() <= i) {
         int j;
         long[] along = spr_u251F__u233A_/* $VF was: spr┟⌺ */(j = i + 63 >> 6);

         int k;
         for (int l = k = 0; l < j; l = k) {
            int i1 = k;
            long j1 = biginteger.longValue();
            k++;
            along[i1] = j1;
            biginteger = biginteger.shiftRight(64);
         }

         return along;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static int spr_u2591__u2042_/* $VF was: spr░⁂ */(int i, int j, long k, int[] aint, int l) {
      long i1 = 0L;
      long j1 = j & 4294967295L;
      i1 += j1 * (k & 4294967295L) + (aint[l + 0] & 4294967295L);
      aint[l + 0] = (int)i1;
      long k1;
      i1 = (k1 = i1 >>> 32) + j1 * (k >>> 32) + (aint[l + 1] & 4294967295L);
      aint[l + 1] = (int)i1;
      long l1;
      i1 = (l1 = i1 >>> 32) + (aint[l + 2] & 4294967295L);
      aint[l + 2] = (int)i1;
      long i2;
      return (i2 = i1 >>> 32) == 0L ? 0 : spr_u2584__u203C_/* $VF was: spr▄‼ */(i, aint, l + 3);
   }

   public static int spr_u2502__u203C_/* $VF was: spr│‼ */(int i, int[] aint, int j, int k) {
      int l;
      for (int i1 = l = k; i1 < i; i1 = ++l) {
         if (--aint[j + l] != -1) {
            return 0;
         }
      }

      return -1;
   }

   public static int spr_u25A1__u203B_/* $VF was: spr□※ */(int i, int j, int[] aint, int k, int l) {
      long i1 = (j & 4294967295L) + (aint[k + l] & 4294967295L);
      aint[k + l] = (int)i1;
      long j1;
      return (j1 = i1 >>> 32) == 0L ? 0 : spr_u257B__u203C_/* $VF was: spr╻‼ */(i, aint, k, l + 1);
   }

   public static int spr_u2155__u233A_/* $VF was: spr⅕⌺ */(int i, int[] aint, int j, int[] aint1, int k) {
      long l = 0L;

      int i1;
      for (int j1 = i1 = 0; j1 < i; j1 = i1) {
         l += (aint[j + i1] & 4294967295L) + (aint1[k + i1] & 4294967295L);
         aint[j + i1] = (int)l;
         aint1[k + i1] = (int)l;
         i1++;
         l >>>= 32;
      }

      return (int)l;
   }

   public static int spr_u2591__u203B_/* $VF was: spr░※ */(int i, int j, int[] aint, int k, int l) {
      long i1 = (aint[k + l] & 4294967295L) + (j & 4294967295L);
      aint[k + l] = (int)i1;
      long j1;
      i1 = (j1 = i1 >>> 32) + (aint[k + l + 1] & 4294967295L) + 1L;
      aint[k + l + 1] = (int)i1;
      long k1;
      return (k1 = i1 >>> 32) == 0L ? 0 : spr_u257B__u203C_/* $VF was: spr╻‼ */(i, aint, k, l + 2);
   }

   public static int spr_u258B__u233A_/* $VF was: spr▋⌺ */(int i, int[] aint, int[] aint1) {
      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = aint[k];
         int j1 = aint1[k];
         k++;
         j |= i1 ^ j1;
      }

      return (j >>> 1 | j & 1) - 1 >> 31;
   }

   public static int spr_u2591__u233A_/* $VF was: spr░⌺ */(int i, int[] aint) {
      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = k) {
         j |= aint[k++];
      }

      return (j >>> 1 | j & 1) - 1 >> 31;
   }

   public static void spr_u2155__u2339_/* $VF was: spr⅕⌹ */(int i, long[] along) {
      int j;
      for (int k = j = 0; k < i; k = j) {
         along[j++] = 0L;
      }
   }

   public static int spr_u3020__u233A_/* $VF was: spr〠⌺ */(int i, int[] aint, int j, int[] aint1, int k, int l) {
      long i1 = l & 4294967295L;

      int j1;
      for (int k1 = j1 = 0; k1 < i; k1 = j1) {
         i1 += (aint[j + j1] & 4294967295L) + (aint1[k + j1] & 4294967295L);
         aint1[k + j1] = (int)i1;
         j1++;
         i1 >>>= 32;
      }

      return (int)i1;
   }

   public static BigInteger spr_u232D__u203C_/* $VF was: spr⌭‼ */(int i, int[] aint) {
      byte[] abyte1 = new byte[i << 2];
      boolean flag = true;
      byte[] abyte = abyte1;

      int j;
      for (int l = j = 0; l < i; l = ++j) {
         int k;
         if ((k = aint[j]) != 0) {
            sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(k, abyte, i - 1 - j << 2);
         }
      }

      return new BigInteger(1, abyte);
   }

   public static int spr_u25A4__u203B_/* $VF was: spr▤※ */(int i, int[] aint, int j, int k) {
      int l;
      for (int j1 = l = 0; j1 < i; j1 = l) {
         int i1 = aint[j + l];
         int k1 = j + l;
         int l1 = i1 << 1 | k >>> 31;
         l++;
         aint[k1] = l1;
         k = i1;
      }

      return k >>> 31;
   }

   public static void spr_u254B__u203B_/* $VF was: spr╋※ */(int i, int[] aint, int j, int[] aint1, int k, int[] aint2, int l) {
      int j1 = 1;
      aint2[l + i] = spr_u2018__u203C_/* $VF was: spr‘‼ */(i, aint[j], aint1, k, aint2, l);

      for (int i1 = 1; j1 < i; j1 = i1) {
         int k1 = l + i1 + i;
         int l1 = spr_u257A__u203B_/* $VF was: spr╺※ */(i, aint[j + i1], aint1, k, aint2, l + i1);
         i1++;
         aint2[k1] = l1;
      }
   }

   public static long[] spr_u251F__u233A_/* $VF was: spr┟⌺ */(int i) {
      long[] along = new long[i];
      boolean flag = true;
      return along;
   }

   public static int spr_u2018__u203C_/* $VF was: spr‘‼ */(int i, int j, int[] aint, int k, int[] aint1, int l) {
      long i1 = 0L;
      long j1 = j & 4294967295L;
      int k1 = 0;

      do {
         i1 += j1 * (aint[k + k1] & 4294967295L);
         aint1[l + k1] = (int)i1;
         k1++;
         i1 >>>= 32;
      } while (k1 < i);

      return (int)i1;
   }

   public static int spr_u232E__u203C_/* $VF was: spr⌮‼ */(int i, int[] aint, int j, int k, int[] aint1, int l) {
      int i1;
      for (int k1 = i1 = 0; k1 < i; k1 = i1) {
         int j1 = aint[j + i1];
         int l1 = l + i1;
         int i2 = j1 << 1 | k >>> 31;
         i1++;
         aint1[l1] = i2;
         k = j1;
      }

      return k >>> 31;
   }

   public static int spr_u250E__u2042_/* $VF was: spr┎⁂ */(int i, long j, int[] aint, int k) {
      long l = (aint[k + 0] & 4294967295L) - (j & 4294967295L);
      aint[k + 0] = (int)l;
      long i1;
      l = (i1 = l >> 32) + ((aint[k + 1] & 4294967295L) - (j >>> 32));
      aint[k + 1] = (int)l;
      long j1;
      return (j1 = l >> 32) == 0L ? 0 : spr_u00B6__u203C_/* $VF was: spr¶‼ */(i, aint, k + 2);
   }

   public static int spr_u250A__u2042_/* $VF was: spr┊⁂ */(int i, int[] aint, int j, int[] aint1, int k, int[] aint2, int l) {
      long i1 = 0L;

      int j1;
      for (int k1 = j1 = 0; k1 < i; k1 = j1) {
         i1 += (aint2[l + j1] & 4294967295L) - (aint[j + j1] & 4294967295L) - (aint1[k + j1] & 4294967295L);
         aint2[l + j1] = (int)i1;
         j1++;
         i1 >>= 32;
      }

      return (int)i1;
   }

   public static int spr_u00B6__u203C_/* $VF was: spr¶‼ */(int i, int[] aint, int j) {
      int k;
      for (int l = k = j; l < i; l = ++k) {
         if (--aint[k] != -1) {
            return 0;
         }
      }

      return -1;
   }

   public static int spr_u2109__u203B_/* $VF was: spr℉※ */(int i, int[] aint, int[] aint1) {
      int j = 0;

      while (j < i) {
         int k = aint[j] - 1;
         aint1[j++] = k;
         if (k != -1) {
            for (int i1 = j; i1 < i; i1 = j) {
               int l = j;
               int j1 = aint[j];
               j++;
               aint1[l] = j1;
            }

            return 0;
         }
      }

      return -1;
   }

   public static boolean spr_u00A7__u203C_/* $VF was: spr§‼ */(int i, int[] aint, int[] aint1) {
      int j;
      for (int i1 = j = i - 1; i1 >= 0; i1 = --j) {
         int k = aint[j] ^ Integer.MIN_VALUE;
         int l = aint1[j] ^ Integer.MIN_VALUE;
         if (k < l) {
            return false;
         }

         if (k > l) {
            return true;
         }
      }

      return true;
   }

   public static int[] spr_u2539__u2042_/* $VF was: spr┹⁂ */(int i, int[] aint) {
      int[] aint2 = new int[i];
      boolean flag = true;
      int[] aint1 = aint2;
      System.arraycopy(aint, 0, aint1, 0, i);
      return aint1;
   }

   public static int spr_u00A9__u203B_/* $VF was: spr©※ */(int i, int j, int[] aint, int k) {
      long l = (aint[k + 0] & 4294967295L) + (j & 4294967295L);
      aint[k + 0] = (int)l;
      long i1;
      l = (i1 = l >>> 32) + (aint[k + 1] & 4294967295L) + 1L;
      aint[k + 1] = (int)l;
      long j1;
      return (j1 = l >>> 32) == 0L ? 0 : spr_u257B__u203C_/* $VF was: spr╻‼ */(i, aint, k, 2);
   }

   public static int spr_u2102__u203B_/* $VF was: sprℂ※ */(int i, int[] aint, int[] aint1, int[] aint2) {
      long j = 0L;

      int k;
      for (int l = k = 0; l < i; l = k) {
         j += (aint[k] & 4294967295L) + (aint1[k] & 4294967295L);
         aint2[k] = (int)j;
         k++;
         j >>>= 32;
      }

      return (int)j;
   }

   public static void spr_u201C__u203C_/* $VF was: spr“‼ */(int i, int[] aint, int[] aint1) {
      System.arraycopy(aint, 0, aint1, 0, i);
   }

   public static int spr_u25CD__u203C_/* $VF was: spr◍‼ */(int i, int[] aint, int j, int k, int l, int[] aint1, int i1) {
      int j1 = i;

      while (--j1 >= 0) {
         int k1 = aint[j + j1];
         aint1[i1 + j1] = k1 >>> k | l << -k;
         l = k1;
      }

      return l << -k;
   }

   public static int spr_u2122__u203C_/* $VF was: spr™‼ */(int i, int j, int[] aint, int k, int[] aint1, int[] aint2, int l) {
      long i1 = 0L;
      long j1 = j & 4294967295L;
      long k1 = k & 4294967295L;
      int l1 = 0;

      do {
         i1 += j1 * (aint[l1] & 4294967295L) + k1 * (aint1[l1] & 4294967295L) + (aint2[l + l1] & 4294967295L);
         aint2[l + l1] = (int)i1;
         l1++;
         i1 >>>= 32;
      } while (l1 < i);

      return (int)i1;
   }

   public static void spr_u201C__u233A_/* $VF was: spr“⌺ */(int i, int[] aint, int j, int[] aint1, int k) {
      System.arraycopy(aint, j, aint1, k, i);
   }

   public static int spr_u233A__u203C_/* $VF was: spr⌺‼ */(int i, int[] aint, int j, int k) {
      int l;
      for (int j1 = l = 0; j1 < i; j1 = l) {
         int i1 = aint[l];
         int k1 = l;
         int l1 = i1 << j | k >>> -j;
         l++;
         aint[k1] = l1;
         k = i1;
      }

      return k >>> -j;
   }

   public static void spr_u253D__u233A_/* $VF was: spr┽⌺ */(int i, long[] along, int j, long[] along1, int k) {
      System.arraycopy(along, j, along1, k, i);
   }

   public static int spr_u2527__u2042_/* $VF was: spr┧⁂ */(int i, long j, int[] aint, int k) {
      long l = (aint[k + 0] & 4294967295L) + (j & 4294967295L);
      aint[k + 0] = (int)l;
      long i1;
      l = (i1 = l >>> 32) + (aint[k + 1] & 4294967295L) + (j >>> 32);
      aint[k + 1] = (int)l;
      long j1;
      return (j1 = l >>> 32) == 0L ? 0 : spr_u257B__u203C_/* $VF was: spr╻‼ */(i, aint, k, 2);
   }

   public static int spr_u2026__u203C_/* $VF was: spr…‼ */(int i, int[] aint, int j, int[] aint1, int k, int[] aint2, int l) {
      long i1 = 0L;

      int j1;
      for (int k1 = j1 = 0; k1 < i; k1 = j1) {
         i1 += (aint[j + j1] & 4294967295L) - (aint1[k + j1] & 4294967295L);
         aint2[l + j1] = (int)i1;
         j1++;
         i1 >>= 32;
      }

      return (int)i1;
   }

   public static int spr_u254B__u2042_/* $VF was: spr╋⁂ */(int i, int j, int[] aint, int k) {
      long l = (aint[k] & 4294967295L) - (j & 4294967295L);
      aint[k] = (int)l;
      long i1;
      return (i1 = l >> 32) == 0L ? 0 : spr_u00B6__u203C_/* $VF was: spr¶‼ */(i, aint, k + 1);
   }

   public static long spr_u2247__u233A_/* $VF was: spr≇⌺ */(int i, long[] along, int j, int k, long l) {
      int i1;
      for (int k1 = i1 = 0; k1 < i; k1 = i1) {
         long j1 = along[j + i1];
         int l1 = j + i1;
         long i2 = j1 << k | l >>> -k;
         i1++;
         along[l1] = i2;
         l = j1;
      }

      return l >>> -k;
   }

   public static int spr_u2533__u2042_/* $VF was: spr┳⁂ */(int i, long j, int[] aint, int k, int l) {
      long i1 = (aint[k + l] & 4294967295L) - (j & 4294967295L);
      aint[k + l] = (int)i1;
      long j1;
      i1 = (j1 = i1 >> 32) + ((aint[k + l + 1] & 4294967295L) - (j >>> 32));
      aint[k + l + 1] = (int)i1;
      long k1;
      return (k1 = i1 >> 32) == 0L ? 0 : spr_u2502__u203C_/* $VF was: spr│‼ */(i, aint, k, l + 2);
   }

   public static long spr_u2042__u233B_/* $VF was: spr⁂⌻ */(int i, long[] along, int j, long k, long[] along1, int l) {
      int i1;
      for (int k1 = i1 = 0; k1 < i; k1 = i1) {
         long j1 = along[j + i1];
         int l1 = l + i1;
         long i2 = j1 << 1 | k >>> 63;
         i1++;
         along1[l1] = i2;
         k = j1;
      }

      return k >>> 63;
   }

   public static int spr_u2532__u203B_/* $VF was: spr┲※ */(int i, int[] aint, int[] aint1, int[] aint2) {
      long j = 0L;

      int k;
      for (int l = k = 0; l < i; l = k) {
         j += (aint[k] & 4294967295L) + (aint1[k] & 4294967295L) + (aint2[k] & 4294967295L);
         aint2[k] = (int)j;
         k++;
         j >>>= 32;
      }

      return (int)j;
   }

   public static int spr_u25A0__u2042_/* $VF was: spr■⁂ */(int i, int[] aint, int j, int k, int l) {
      int i1;
      for (int k1 = i1 = 0; k1 < i; k1 = i1) {
         int j1 = aint[j + i1];
         int l1 = j + i1;
         int i2 = j1 << k | l >>> -k;
         i1++;
         aint[l1] = i2;
         l = j1;
      }

      return l >>> -k;
   }

   public static int spr_u2594__u203C_/* $VF was: spr▔‼ */(int i, int j, int[] aint) {
      long k = (j & 4294967295L) + (aint[0] & 4294967295L);
      aint[0] = (int)k;
      long l;
      return (l = k >>> 32) == 0L ? 0 : spr_u2584__u203C_/* $VF was: spr▄‼ */(i, aint, 1);
   }

   public static int spr_u252E__u203C_/* $VF was: spr┮‼ */(int i, int[] aint, int[] aint1) {
      long j = 0L;

      int k;
      for (int l = k = 0; l < i; l = k) {
         j += (aint[k] & 4294967295L) + (aint1[k] & 4294967295L);
         aint1[k] = (int)j;
         k++;
         j >>>= 32;
      }

      return (int)j;
   }

   public static int spr_u2328__u203C_/* $VF was: spr⌨‼ */(int i, long j, int[] aint, int k) {
      long l = (aint[k + 0] & 4294967295L) + (j & 4294967295L);
      aint[k + 0] = (int)l;
      long i1;
      l = (i1 = l >>> 32) + (aint[k + 1] & 4294967295L) + (j >>> 32);
      aint[k + 1] = (int)l;
      long j1;
      return (j1 = l >>> 32) == 0L ? 0 : spr_u2584__u203C_/* $VF was: spr▄‼ */(i, aint, k + 2);
   }

   public static int[] spr_u2554__u2042_/* $VF was: spr╔⁂ */(int i, BigInteger biginteger) {
      if (biginteger.signum() >= 0 && biginteger.bitLength() <= i) {
         int j;
         int[] aint = spr_u25D0__u203C_/* $VF was: spr◐‼ */(j = i + 31 >> 5);

         int k;
         for (int l = k = 0; l < j; l = k) {
            int i1 = k;
            int j1 = biginteger.intValue();
            k++;
            aint[i1] = j1;
            biginteger = biginteger.shiftRight(32);
         }

         return aint;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static boolean spr_u2578__u2042_/* $VF was: spr╸⁂ */(int i, int[] aint) {
      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (aint[j] != 0) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u257B__u2042_/* $VF was: spr╻⁂ */(int i, int[] aint, int[] aint1) {
      int j;
      for (int k = j = i - 1; k >= 0; k = --j) {
         if (aint[j] != aint1[j]) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u203C__u203C_/* $VF was: spr‼‼ */(int i, int[] aint, int j, int k, int[] aint1) {
      int l = i;

      while (--l >= 0) {
         int i1 = aint[l];
         aint1[l] = i1 >>> j | k << -j;
         k = i1;
      }

      return k << -j;
   }

   public static int spr_u25A2__u203C_/* $VF was: spr▢‼ */(int i, int[] aint) {
      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (--aint[j] != -1) {
            return 0;
         }
      }

      return -1;
   }

   public static int spr_u215B__u203C_/* $VF was: spr⅛‼ */(int i, int[] aint, int j, int[] aint1, int k, int[] aint2, int l) {
      long i1 = 0L;

      int j1;
      for (int k1 = j1 = 0; k1 < i; k1 = j1) {
         i1 += (aint[j + j1] & 4294967295L) + (aint1[k + j1] & 4294967295L) + (aint2[l + j1] & 4294967295L);
         aint2[l + j1] = (int)i1;
         j1++;
         i1 >>>= 32;
      }

      return (int)i1;
   }

   public static int spr_u250B__u2042_/* $VF was: spr┋⁂ */(int i, int[] aint, int j) {
      int k;
      for (int i1 = k = 0; i1 < i; i1 = k) {
         int l = aint[k];
         int j1 = k;
         int k1 = l << 1 | j >>> 31;
         k++;
         aint[j1] = k1;
         j = l;
      }

      return j >>> 31;
   }

   public static int spr_u257A__u203B_/* $VF was: spr╺※ */(int i, int j, int[] aint, int k, int[] aint1, int l) {
      long i1 = 0L;
      long j1 = j & 4294967295L;
      int k1 = 0;

      do {
         i1 += j1 * (aint[k + k1] & 4294967295L) + (aint1[l + k1] & 4294967295L);
         aint1[l + k1] = (int)i1;
         k1++;
         i1 >>>= 32;
      } while (k1 < i);

      return (int)i1;
   }

   public static int spr_u250C__u203C_/* $VF was: spr┌‼ */(int i, int[] aint, int[] aint1, int[] aint2) {
      long j = 0L;

      int k;
      for (int l = k = 0; l < i; l = k) {
         j += (aint2[k] & 4294967295L) - (aint[k] & 4294967295L) - (aint1[k] & 4294967295L);
         aint2[k] = (int)j;
         k++;
         j >>= 32;
      }

      return (int)j;
   }

   public static int spr_u2505__u2042_/* $VF was: spr┅⁂ */(int i, int[] aint, int j) {
      int k = i;

      while (--k >= 0) {
         int l = aint[k];
         aint[k] = l >>> 1 | j << 31;
         j = l;
      }

      return j << 31;
   }

   public static int spr_u2535__u203C_/* $VF was: spr┵‼ */(int i, int j, int[] aint, int k) {
      long l = (aint[k + 0] & 4294967295L) + (j & 4294967295L);
      aint[k + 0] = (int)l;
      long i1;
      l = (i1 = l >>> 32) + (aint[k + 1] & 4294967295L) + 1L;
      aint[k + 1] = (int)l;
      long j1;
      return (j1 = l >>> 32) == 0L ? 0 : spr_u2584__u203C_/* $VF was: spr▄‼ */(i, aint, k + 2);
   }

   public static int spr_u2543__u233A_/* $VF was: spr╃⌺ */(int i, int[] aint, int j, int[] aint1, int k) {
      long l = 0L;

      int i1;
      for (int l1 = i1 = 0; l1 < i; l1 = i1) {
         long j1;
         long k1 = j1 = l + ((aint[j + i1] & 4294967295L) - (aint1[k + i1] & 4294967295L));
         i1++;
         l = k1 >> 32;
      }

      return (int)l;
   }

   public static int spr_u257D__u203C_/* $VF was: spr╽‼ */(int i, int j, int[] aint, int k) {
      long l = (j & 4294967295L) + (aint[k] & 4294967295L);
      aint[k] = (int)l;
      long i1;
      return (i1 = l >>> 32) == 0L ? 0 : spr_u257B__u203C_/* $VF was: spr╻‼ */(i, aint, k, 1);
   }

   public static int spr_u322B__u20E1__u233A_/* $VF was: spr㈫⃡⌺ */(int[] aint, int i, int[] aint1) {
      long j = 0L;
      long k = aint[i] & 4294967295L;
      int l = 0;

      do {
         j += k * (aint[l] & 4294967295L) + (aint1[i + l] & 4294967295L);
         aint1[i + l] = (int)j;
         l++;
         j >>>= 32;
      } while (l < i);

      return (int)j;
   }

   public static int spr_u2512__u233A_/* $VF was: spr┒⌺ */(int[] aint, int i, int j, int[] aint1, int k) {
      long l = 0L;
      long i1 = aint[i + j] & 4294967295L;
      int j1 = 0;

      do {
         l += i1 * (aint[i + j1] & 4294967295L) + (aint1[j + k] & 4294967295L);
         aint1[j + k] = (int)l;
         k++;
         l >>>= 32;
      } while (++j1 < j);

      return (int)l;
   }

   public static void spr_u233A__u233A_/* $VF was: spr⌺⌺ */(int i, int[] aint, int j) {
      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = j + k;
         k++;
         aint[i1] = 0;
      }
   }

   public static boolean spr_u253F__u203C_/* $VF was: spr┿‼ */(int i, int[] aint) {
      if (aint[0] != 1) {
         return false;
      }

      int j;
      for (int k = j = 1; k < i; k = ++j) {
         if (aint[j] != 0) {
            return false;
         }
      }

      return true;
   }

   public static void spr_u222D__u233A_/* $VF was: spr∭⌺ */(int i, long[] along, long[] along1) {
      System.arraycopy(along, 0, along1, 0, i);
   }

   public static int spr_u3004__u2042_/* $VF was: spr〄⁂ */(int i, long j, int[] aint, int k, int l) {
      long i1 = (aint[k + l] & 4294967295L) + (j & 4294967295L);
      aint[k + l] = (int)i1;
      long j1;
      i1 = (j1 = i1 >>> 32) + (aint[k + l + 1] & 4294967295L) + (j >>> 32);
      aint[k + l + 1] = (int)i1;
      long k1;
      return (k1 = i1 >>> 32) == 0L ? 0 : spr_u257B__u203C_/* $VF was: spr╻‼ */(i, aint, k, l + 2);
   }

   public static void spr_u2247__u203C_/* $VF was: spr≇‼ */(int i, int[] aint) {
      int j;
      for (int k = j = 0; k < i; k = j) {
         aint[j++] = 0;
      }
   }

   public static void spr_u2588__u203C_/* $VF was: spr█‼ */(int i, int[] aint, int[] aint1, int[] aint2) {
      int k = 1;
      aint2[i] = spr_u2476__u203B_/* $VF was: spr⑶※ */(i, aint[0], aint1, aint2);

      for (int j = 1; k < i; k = j) {
         int l = j + i;
         int i1 = spr_u257A__u203B_/* $VF was: spr╺※ */(i, aint[j], aint1, 0, aint2, j);
         j++;
         aint2[l] = i1;
      }
   }

   public static int spr_u2506__u203B_/* $VF was: spr┆※ */(int i, int j, int[] aint, int k) {
      long l = (aint[k + 0] & 4294967295L) - (j & 4294967295L);
      aint[k + 0] = (int)l;
      long i1;
      l = (i1 = l >> 32) + ((aint[k + 1] & 4294967295L) - 1L);
      aint[k + 1] = (int)l;
      long j1;
      return (j1 = l >> 32) == 0L ? 0 : spr_u00B6__u203C_/* $VF was: spr¶‼ */(i, aint, k + 2);
   }

   public static int spr_u251E__u203B_/* $VF was: spr┞※ */(int i, int j, int[] aint) {
      long k = (aint[0] & 4294967295L) - (j & 4294967295L);
      aint[0] = (int)k;
      long l;
      k = (l = k >> 32) + ((aint[1] & 4294967295L) - 1L);
      aint[1] = (int)k;
      long i1;
      return (i1 = k >> 32) == 0L ? 0 : spr_u00B6__u203C_/* $VF was: spr¶‼ */(i, aint, 2);
   }

   public static int spr_u2543__u203C_/* $VF was: spr╃‼ */(int i, int[] aint, int j, int[] aint1, int k) {
      long l = 0L;

      int i1;
      for (int j1 = i1 = 0; j1 < i; j1 = i1) {
         l += (aint1[k + i1] & 4294967295L) - (aint[j + i1] & 4294967295L);
         aint1[k + i1] = (int)l;
         i1++;
         l >>= 32;
      }

      return (int)l;
   }

   public static int spr_u246B__u2042_/* $VF was: spr⑫⁂ */(int i, int j, int[] aint) {
      long k = (aint[0] & 4294967295L) - (j & 4294967295L);
      aint[0] = (int)k;
      long l;
      return (l = k >> 32) == 0L ? 0 : spr_u00B6__u203C_/* $VF was: spr¶‼ */(i, aint, 1);
   }

   public static long[] spr_u25A2__u2339_/* $VF was: spr▢⌹ */(int i, long[] along) {
      long[] along2 = new long[i];
      boolean flag = true;
      long[] along1 = along2;
      System.arraycopy(along, 0, along1, 0, i);
      return along1;
   }

   public static int spr_u2536__u203B_/* $VF was: spr┶※ */(int i, long j, int[] aint) {
      long k = (aint[0] & 4294967295L) - (j & 4294967295L);
      aint[0] = (int)k;
      long l;
      k = (l = k >> 32) + ((aint[1] & 4294967295L) - (j >>> 32));
      aint[1] = (int)k;
      long i1;
      return (i1 = k >> 32) == 0L ? 0 : spr_u00B6__u203C_/* $VF was: spr¶‼ */(i, aint, 2);
   }

   public static int[] spr_u25D0__u203C_/* $VF was: spr◐‼ */(int i) {
      int[] aint = new int[i];
      boolean flag = true;
      return aint;
   }

   public static int spr_u2030__u233A_/* $VF was: spr‰⌺ */(int i, int[] aint, int[] aint1) {
      int j;
      for (int i1 = j = i - 1; i1 >= 0; i1 = --j) {
         int k = aint[j] ^ Integer.MIN_VALUE;
         int l = aint1[j] ^ Integer.MIN_VALUE;
         if (k < l) {
            return -1;
         }

         if (k > l) {
            return 1;
         }
      }

      return 0;
   }

   public static void spr_u2532__u233A_/* $VF was: spr┲⌺ */(int i, int j, int[] aint, int k, int[] aint1, int l) {
      j = -(j & 1);

      int i1;
      for (int l1 = i1 = 0; l1 < i; l1 = i1) {
         int j1;
         int k1 = (j1 = aint1[l + i1]) ^ aint[k + i1];
         j1 ^= k1 & j;
         int i2 = l + i1;
         i1++;
         aint1[i2] = j1;
      }
   }

   public static int spr_u2580__u203C_/* $VF was: spr▀‼ */(int i, int[] aint, int[] aint1, int[] aint2) {
      long j = 0L;

      int k;
      for (int l = k = 0; l < i; l = k) {
         j += (aint[k] & 4294967295L) - (aint1[k] & 4294967295L);
         aint2[k] = (int)j;
         k++;
         j >>= 32;
      }

      return (int)j;
   }

   public static int spr_u2046__u233A_/* $VF was: spr⁆⌺ */(int i, int[] aint, int j) {
      int k = 0;

      int l;
      for (int i1 = l = 0; i1 < i; i1 = l) {
         int j1 = j + l;
         l++;
         k |= aint[j1];
      }

      return (k >>> 1 | k & 1) - 1 >> 31;
   }

   public static int spr_u3027__u203C_/* $VF was: spr〧‼ */(int i, int j, int[] aint) {
      long k = (aint[0] & 4294967295L) + (j & 4294967295L);
      aint[0] = (int)k;
      long l;
      k = (l = k >>> 32) + (aint[1] & 4294967295L) + 1L;
      aint[1] = (int)k;
      long i1;
      return (i1 = k >>> 32) == 0L ? 0 : spr_u2584__u203C_/* $VF was: spr▄‼ */(i, aint, 2);
   }

   public static int spr_u21C6__u203C_/* $VF was: spr⇆‼ */(int i, int[] aint) {
      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (++aint[j] != 0) {
            return 0;
         }
      }

      return 1;
   }

   public static int spr_u257B__u203C_/* $VF was: spr╻‼ */(int i, int[] aint, int j, int k) {
      int l;
      for (int i1 = l = k; i1 < i; i1 = ++l) {
         if (++aint[j + l] != 0) {
            return 0;
         }
      }

      return 1;
   }

   public static int spr_u2541__u203B_/* $VF was: spr╁※ */(int i, int[] aint, int j, int k, int[] aint1) {
      int l;
      for (int j1 = l = 0; j1 < i; j1 = l) {
         int i1 = aint[l];
         int k1 = l;
         int l1 = i1 << j | k >>> -j;
         l++;
         aint1[k1] = l1;
         k = i1;
      }

      return k >>> -j;
   }

   public static int spr_u258D__u2042_/* $VF was: spr▍⁂ */(int i, int j, int[] aint, int k) {
      long l = (aint[k + 0] & 4294967295L) - (j & 4294967295L);
      aint[k + 0] = (int)l;
      long i1;
      return (i1 = l >> 32) == 0L ? 0 : spr_u2502__u203C_/* $VF was: spr│‼ */(i, aint, k, 1);
   }

   public static int spr_u2155__u203C_/* $VF was: spr⅕‼ */(int i, int[] aint, int j, int k) {
      int l = i;

      while (--l >= 0) {
         int i1 = aint[j + l];
         aint[j + l] = i1 >>> 1 | k << 31;
         k = i1;
      }

      return k << 31;
   }

   public static int spr_u2550__u203B_/* $VF was: spr═※ */(int i, int[] aint, int j, int k) {
      int l = i;

      while (--l >= 0) {
         int i1 = aint[l];
         aint[l] = i1 >>> j | k << -j;
         k = i1;
      }

      return k << -j;
   }

   public static int spr_u252C__u233A_/* $VF was: spr┬⌺ */(int i, int[] aint, int j, int[] aint1, int k) {
      int l;
      for (int k1 = l = i - 1; k1 >= 0; k1 = --l) {
         int i1 = aint[j + l] ^ Integer.MIN_VALUE;
         int j1 = aint1[k + l] ^ Integer.MIN_VALUE;
         if (i1 < j1) {
            return -1;
         }

         if (i1 > j1) {
            return 1;
         }
      }

      return 0;
   }

   public static int spr_u2153__u2042_/* $VF was: spr⅓⁂ */(int i, int j, int[] aint, int k, int l) {
      long i1 = (aint[k + l] & 4294967295L) - (j & 4294967295L);
      aint[k + l] = (int)i1;
      long j1;
      return (j1 = i1 >> 32) == 0L ? 0 : spr_u2502__u203C_/* $VF was: spr│‼ */(i, aint, k, l + 1);
   }

   public static int spr_u2582__u233A_/* $VF was: spr▂⌺ */(int i, int j, int[] aint, int[] aint1, int[] aint2) {
      long k = -(j & 1) & 4294967295L;
      long l = 0L;

      int i1;
      for (int j1 = i1 = 0; j1 < i; j1 = i1) {
         l += (aint[i1] & 4294967295L) + (aint1[i1] & k);
         aint2[i1] = (int)l;
         i1++;
         l >>>= 32;
      }

      return (int)l;
   }

   public static int spr_u246B__u203B_/* $VF was: spr⑫※ */(int i, int[] aint, int j) {
      int k = i;

      while (--k >= 0) {
         int l = aint[k];
         aint[k] = j;
         j = l;
      }

      return j;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int j1 = 4 << 4 ^ 2 << 2 ^ 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 4;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public static int spr_u2444__u203C_/* $VF was: spr⑄‼ */(int i, int[] aint, int j, int[] aint1) {
      int k = i;

      while (--k >= 0) {
         int l = aint[k];
         aint1[k] = l >>> 1 | j << 31;
         j = l;
      }

      return j << 31;
   }

   public static int spr_u2584__u203C_/* $VF was: spr▄‼ */(int i, int[] aint, int j) {
      int k;
      for (int l = k = j; l < i; l = ++k) {
         if (++aint[k] != 0) {
            return 0;
         }
      }

      return 1;
   }

   public static int spr_u251B__u2042_/* $VF was: spr┛⁂ */(int i, int j, int[] aint, int k) {
      long l = (aint[k + 0] & 4294967295L) - (j & 4294967295L);
      aint[k + 0] = (int)l;
      long i1;
      l = (i1 = l >> 32) + ((aint[k + 1] & 4294967295L) - 1L);
      aint[k + 1] = (int)l;
      long j1;
      return (j1 = l >> 32) == 0L ? 0 : spr_u2502__u203C_/* $VF was: spr│‼ */(i, aint, k, 2);
   }

   public static int spr_u25A2__u203B_/* $VF was: spr▢※ */(int i, int[] aint, int j, int k, int l) {
      int i1 = i;

      while (--i1 >= 0) {
         int j1 = aint[j + i1];
         aint[j + i1] = j1 >>> k | l << -k;
         l = j1;
      }

      return l << -k;
   }

   public static int spr_u2102__u203C_/* $VF was: sprℂ‼ */(int i, long j, int[] aint, int k) {
      long l = (aint[k + 0] & 4294967295L) - (j & 4294967295L);
      aint[k + 0] = (int)l;
      long i1;
      l = (i1 = l >> 32) + ((aint[k + 1] & 4294967295L) - (j >>> 32));
      aint[k + 1] = (int)l;
      long j1;
      return (j1 = l >> 32) == 0L ? 0 : spr_u2502__u203C_/* $VF was: spr│‼ */(i, aint, k, 2);
   }

   public static void spr_u257D__u233A_/* $VF was: spr╽⌺ */(int[] aint, int i, int j, int[] aint1, int k, int l, int[] aint2, int i1) {
      int k1 = 1;
      aint2[i1 + l] = spr_u2018__u203C_/* $VF was: spr‘‼ */(l, aint[i], aint1, k, aint2, i1);

      for (int j1 = 1; k1 < j; k1 = j1) {
         int l1 = i1 + j1 + l;
         int i2 = spr_u257A__u203B_/* $VF was: spr╺※ */(l, aint[i + j1], aint1, k, aint2, i1 + j1);
         j1++;
         aint2[l1] = i2;
      }
   }

   public static int spr_u2508__u233A_/* $VF was: spr┈⌺ */(int i, int[] aint, int j) {
      int k = aint[0] ^ j;

      int l;
      for (int i1 = l = 1; i1 < i; i1 = l) {
         k |= aint[l++];
      }

      return (k >>> 1 | k & 1) - 1 >> 31;
   }

   public static int spr_u2551__u203C_/* $VF was: spr║‼ */(int i, int[] aint, int[] aint1) {
      long j = 0L;

      int k;
      for (int l = k = 0; l < i; l = k) {
         j += (aint1[k] & 4294967295L) - (aint[k] & 4294967295L);
         aint1[k] = (int)j;
         k++;
         j >>= 32;
      }

      return (int)j;
   }
}
