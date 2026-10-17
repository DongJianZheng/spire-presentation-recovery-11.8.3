package com.spire.presentation.packages;


import com.spire.presentation.packages.sprqlh;
public abstract class sprneh {
   private static final int[] spr_u2018_;
   public static final int spr_u2020_ = 10;
   private static final int spr_u2026_ = 33554431;
   private static final int spr_u203C_ = 16777215;
   private static final int spr_u201D_ = 67108863;
   private static final int[] spr_u2031_;

   public static void spr_u25A9__u2339_/* $VF was: spr▩⌹ */(int[] aint, int i, int[] aint1) {
      spr_u250F__u233A_/* $VF was: spr┏⌺ */(aint, i, aint1, 0);
      spr_u250F__u233A_/* $VF was: spr┏⌺ */(aint, i + 4, aint1, 5);
      aint1[9] &= 16777215;
   }

   public static void spr_u2522__u233A_/* $VF was: spr┢⌺ */(int[] aint) {
      int i;
      for (int j = i = aint[0] = 1; j < 10; j = i) {
         aint[i++] = 0;
      }
   }

   public static void spr_u2023__u233A_/* $VF was: spr‣⌺ */(int[] aint, int i, byte[] abyte, int j) {
      spr_u3181__u2339_/* $VF was: sprㆁ⌹ */(aint, i, abyte, j);
      spr_u3181__u2339_/* $VF was: sprㆁ⌹ */(aint, i + 5, abyte, j + 16);
   }

   public static int[] spr_u2242__u233A_/* $VF was: spr≂⌺ */(int i) {
      int[] aint = new int[10 * i];
      boolean flag = true;
      return aint;
   }

   public static void spr_u2339__u233A_/* $VF was: spr⌹⌺ */(int[] aint, int[] aint1, int i) {
      spr_u2449__u233A_/* $VF was: spr⑉⌺ */(aint, 0, aint1, i);
      spr_u2449__u233A_/* $VF was: spr⑉⌺ */(aint, 5, aint1, i + 4);
   }

   public static int spr_u21A1__u203B_/* $VF was: spr↡※ */(int[] aint) {
      int i = aint[0] ^ 1;

      int j;
      for (int k = j = 1; k < 10; k = j) {
         i |= aint[j++];
      }

      return (i >>> 1 | i & 1) - 1 >> 31;
   }

   public static int spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i = 0;

      int j;
      for (int k = j = 0; k < 10; k = j) {
         i |= aint[j++];
      }

      return (i >>> 1 | i & 1) - 1 >> 31;
   }

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      int i;
      for (int j = i = 0; j < 10; j = i) {
         int l = aint[i];
         int k = i;
         l += aint1[i];
         i++;
         aint2[k] = l;
      }
   }

   public static void spr_uFE3C__u203B_/* $VF was: spr︼※ */(int[] aint) {
      int i;
      for (int j = i = 0; j < 10; j = i) {
         aint[i++] = 0;
      }
   }

   public static void spr_u252D__u233A_/* $VF was: spr┭⌺ */(int[] aint, int i, int[] aint1) {
      int j = aint[0];
      int k = aint[1];
      int l = aint[2];
      int i1 = aint[3];
      int j1 = aint[4];
      int k1 = aint[5];
      int l1 = aint[6];
      int i2 = aint[7];
      int j2 = aint[8];
      int k2 = aint[9];
      long l2;
      l = (int)(l2 = (long)l * i) & 33554431;
      l2 >>= 25;
      long i3;
      j1 = (int)(i3 = (long)j1 * i) & 33554431;
      i3 >>= 25;
      long j3;
      i2 = (int)(j3 = (long)i2 * i) & 33554431;
      j3 >>= 25;
      long k3;
      k2 = (int)(k3 = (long)k2 * i) & 33554431;
      long l3;
      k3 = (l3 = k3 >> 25) * 38L + (long)j * i;
      aint1[0] = (int)k3 & 67108863;
      k3 >>= 26;
      i3 += (long)k1 * i;
      aint1[5] = (int)i3 & 67108863;
      i3 >>= 26;
      k3 += (long)k * i;
      aint1[1] = (int)k3 & 67108863;
      k3 >>= 26;
      l2 += (long)i1 * i;
      aint1[3] = (int)l2 & 67108863;
      l2 >>= 26;
      i3 += (long)l1 * i;
      aint1[6] = (int)i3 & 67108863;
      i3 >>= 26;
      j3 += (long)j2 * i;
      aint1[8] = (int)j3 & 67108863;
      j3 >>= 26;
      aint1[2] = l + (int)k3;
      aint1[4] = j1 + (int)l2;
      aint1[7] = i2 + (int)i3;
      aint1[9] = k2 + (int)j3;
   }

   public static boolean spr_u322B__u20E1__u2339_/* $VF was: spr㈫⃡⌹ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3 = spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint4 = spr_u2447__u203B_/* $VF was: spr⑇※ */();
      spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2527__u233A_/* $VF was: spr┧⌺ */(aint1, aint4);
      spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint3, aint4, aint3);
      spr_u2527__u233A_/* $VF was: spr┧⌺ */(aint4, aint4);
      spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint4, aint3, aint4);
      int[] aint5 = spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint6 = spr_u2447__u203B_/* $VF was: spr⑇※ */();
      spr_u3028__u233A_/* $VF was: spr〨⌺ */(aint4, aint5, aint6);
      spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint6, aint3, aint6);
      int[] aint7;
      spr_u2527__u233A_/* $VF was: spr┧⌺ */(aint6, aint7 = spr_u2447__u203B_/* $VF was: spr⑇※ */());
      spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint7, aint1, aint7);
      spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint7, aint, aint5);
      spr_u2544__u233A_/* $VF was: spr╄⌺ */(aint5);
      if (spr_u2518__u233A_/* $VF was: spr┘⌺ */(aint5)) {
         spr_u2594__u233A_/* $VF was: spr▔⌺ */(aint6, 0, aint2, 0);
         return true;
      } else {
         spr_u2247__u203B_/* $VF was: spr≇※ */(aint7, aint, aint5);
         spr_u2544__u233A_/* $VF was: spr╄⌺ */(aint5);
         if (spr_u2518__u233A_/* $VF was: spr┘⌺ */(aint5)) {
            spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint6, spr_u2018_, aint2);
            return true;
         } else {
            return false;
         }
      }
   }

   public static void spr_u2120__u2339_/* $VF was: spr℠⌹ */(int[] aint, byte[] abyte) {
      spr_u3181__u2339_/* $VF was: sprㆁ⌹ */(aint, 0, abyte, 0);
      spr_u3181__u2339_/* $VF was: sprㆁ⌹ */(aint, 5, abyte, 16);
   }

   public static boolean spr_u2594__u2339_/* $VF was: spr▔⌹ */(int[] aint, int[] aint1) {
      return 0 != spr_u2447__u201D_/* $VF was: spr⑇” */(aint, aint1);
   }

   public static boolean spr_u2518__u233A_/* $VF was: spr┘⌺ */(int[] aint) {
      return 0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint);
   }

   public static void spr_u21C6__u233A_/* $VF was: spr⇆⌺ */(byte[] abyte, int[] aint) {
      spr_u2540__u233A_/* $VF was: spr╀⌺ */(abyte, 0, aint, 0);
      spr_u2540__u233A_/* $VF was: spr╀⌺ */(abyte, 16, aint, 5);
      aint[9] &= 16777215;
   }

   public static void spr_u25A0__u233A_/* $VF was: spr■⌺ */(int[] aint) {
      aint[0]++;
   }

   public static boolean spr_u257B__u233A_/* $VF was: spr╻⌺ */(int[] aint) {
      return 0 != spr_u21A1__u203B_/* $VF was: spr↡※ */(aint);
   }

   public static void spr_u2555__u2042_/* $VF was: spr╕⁂ */(int[] aint, int[] aint1, int[] aint2) {
      int i;
      for (int j = i = 0; j < 10; j = i) {
         int l = aint[i];
         int k = i;
         l -= aint1[i];
         i++;
         aint2[k] = l;
      }
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      int i;
      for (int j = i = 0; j < 10; j = i) {
         int k = i;
         int l = -aint[i];
         i++;
         aint1[k] = l;
      }
   }

   public static void spr_u2526__u233A_/* $VF was: spr┦⌺ */(int[] aint, int i) {
      aint[i]++;
   }

   public static void spr_u2544__u233A_/* $VF was: spr╄⌺ */(int[] aint) {
      int i;
      spr_u2520__u233A_/* $VF was: spr┠⌺ */(aint, i = aint[9] >>> 23 & 1);
      spr_u2520__u233A_/* $VF was: spr┠⌺ */(aint, -i);
   }

   public static void spr_u2103__u233A_/* $VF was: spr℃⌺ */(int[] aint, byte[] abyte, int i) {
      spr_u3181__u2339_/* $VF was: sprㆁ⌹ */(aint, 0, abyte, i);
      spr_u3181__u2339_/* $VF was: sprㆁ⌹ */(aint, 5, abyte, i + 16);
   }

   public static void spr_u215E__u2042_/* $VF was: spr⅞⁂ */(int[] aint, int[] aint1, int[] aint2) {
      int i = aint[0];
      int j = aint1[0];
      int k = aint[1];
      int l = aint1[1];
      int i1 = aint[2];
      int j1 = aint1[2];
      int k1 = aint[3];
      int l1 = aint1[3];
      int i2 = aint[4];
      int j2 = aint1[4];
      int k2 = aint[5];
      int l2 = aint1[5];
      int i3 = aint[6];
      int j3 = aint1[6];
      int k3 = aint[7];
      int l3 = aint1[7];
      int i4 = aint[8];
      int j4 = aint1[8];
      int k4 = aint[9];
      int l4 = aint1[9];
      long i5 = (long)i * j;
      long j5 = (long)i * l + (long)k * j;
      long k5 = (long)i * j1 + (long)k * l + (long)i1 * j;
      long l5 = ((long)k * j1 + (long)i1 * l << 1) + (long)i * l1 + (long)k1 * j;
      long i6 = ((long)i1 * j1 << 1) + (long)i * j2 + (long)k * l1 + (long)k1 * l + (long)i2 * j;
      long j6 = (long)k * j2 + (long)i1 * l1 + (long)k1 * j1 + (long)i2 * l << 1;
      long k6 = ((long)i1 * j2 + (long)i2 * j1 << 1) + (long)k1 * l1;
      long l6 = (long)k1 * j2 + (long)i2 * l1;
      long i7 = (long)i2 * j2 << 1;
      long j7 = (long)k2 * l2;
      long k7 = (long)k2 * j3 + (long)i3 * l2;
      long l7 = (long)k2 * l3 + (long)i3 * j3 + (long)k3 * l2;
      long i8 = ((long)i3 * l3 + (long)k3 * j3 << 1) + (long)k2 * j4 + (long)i4 * l2;
      long j8 = ((long)k3 * l3 << 1) + (long)k2 * l4 + (long)i3 * j4 + (long)i4 * j3 + (long)k4 * l2;
      long k8 = (long)i3 * l4 + (long)k3 * j4 + (long)i4 * l3 + (long)k4 * j3;
      long l8 = ((long)k3 * l4 + (long)k4 * l3 << 1) + (long)i4 * j4;
      long i9 = (long)i4 * l4 + (long)k4 * j4;
      long j9 = (long)k4 * l4;
      i5 -= k8 * 76L;
      j5 -= l8 * 38L;
      k5 -= i9 * 38L;
      l5 -= j9 * 76L;
      j6 -= j7;
      k6 -= k7;
      l6 -= l7;
      i7 -= i8;
      i += k2;
      j += l2;
      k += i3;
      l += j3;
      i1 += k3;
      j1 += l3;
      k1 += i4;
      l1 += j4;
      i2 += k4;
      j2 += l4;
      long k9 = (long)i * j;
      long l9 = (long)i * l + (long)k * j;
      long i10 = (long)i * j1 + (long)k * l + (long)i1 * j;
      long j10 = ((long)k * j1 + (long)i1 * l << 1) + (long)i * l1 + (long)k1 * j;
      long k10 = ((long)i1 * j1 << 1) + (long)i * j2 + (long)k * l1 + (long)k1 * l + (long)i2 * j;
      long l10 = (long)k * j2 + (long)i1 * l1 + (long)k1 * j1 + (long)i2 * l << 1;
      long i11 = ((long)i1 * j2 + (long)i2 * j1 << 1) + (long)k1 * l1;
      long j11 = (long)k1 * j2 + (long)i2 * l1;
      long k11 = (long)i2 * j2 << 1;
      long j12;
      int l11 = (int)(j12 = i7 + (j10 - l5)) & 67108863;
      long k12;
      long l12;
      int i12 = (int)(l12 = (k12 = j12 >> 26) + (k10 - i6 - j8)) & 33554431;
      j12 = l12 >> 25;
      j12 = i5 + (j12 + l10 - j6) * 38L;
      aint2[0] = (int)j12 & 67108863;
      long i13;
      j12 = (i13 = j12 >> 26) + j5 + (i11 - k6) * 38L;
      aint2[1] = (int)j12 & 67108863;
      long j13;
      j12 = (j13 = j12 >> 26) + k5 + (j11 - l6) * 38L;
      aint2[2] = (int)j12 & 33554431;
      long k13;
      j12 = (k13 = j12 >> 25) + l5 + (k11 - i7) * 38L;
      aint2[3] = (int)j12 & 67108863;
      long l13;
      j12 = (l13 = j12 >> 26) + i6 + j8 * 38L;
      aint2[4] = (int)j12 & 33554431;
      long i14;
      j12 = (i14 = j12 >> 25) + j6 + (k9 - i5);
      aint2[5] = (int)j12 & 67108863;
      long j14;
      j12 = (j14 = j12 >> 26) + k6 + (l9 - j5);
      aint2[6] = (int)j12 & 67108863;
      long k14;
      j12 = (k14 = j12 >> 26) + l6 + (i10 - k5);
      aint2[7] = (int)j12 & 33554431;
      long l14;
      j12 = (l14 = j12 >> 25) + l11;
      aint2[8] = (int)j12 & 67108863;
      j12 >>= 26;
      aint2[9] = i12 + (int)j12;
   }

   public static void spr_u2527__u233A_/* $VF was: spr┧⌺ */(int[] aint, int[] aint1) {
      int i = aint[0];
      int j = aint[1];
      int k = aint[2];
      int l = aint[3];
      int i1 = aint[4];
      int j1 = aint[5];
      int k1 = aint[6];
      int l1 = aint[7];
      int i2 = aint[8];
      int j2 = aint[9];
      int k2 = j * 2;
      int l2 = k * 2;
      int i3 = l * 2;
      int j3 = i1 * 2;
      long k3 = (long)i * i;
      long l3 = (long)i * k2;
      long i4 = (long)i * l2 + (long)j * j;
      long j4 = (long)k2 * l2 + (long)i * i3;
      long k4 = (long)k * l2 + (long)i * j3 + (long)j * i3;
      long l4 = (long)k2 * j3 + (long)l2 * i3;
      long i5 = (long)l2 * j3 + (long)l * l;
      long j5 = (long)l * j3;
      long k5 = (long)i1 * j3;
      int l5 = k1 * 2;
      int i6 = l1 * 2;
      int j6 = i2 * 2;
      int k6 = j2 * 2;
      long l6 = (long)j1 * j1;
      long i7 = (long)j1 * l5;
      long j7 = (long)j1 * i6 + (long)k1 * k1;
      long k7 = (long)l5 * i6 + (long)j1 * j6;
      long l7 = (long)l1 * i6 + (long)j1 * k6 + (long)k1 * j6;
      long i8 = (long)l5 * k6 + (long)i6 * j6;
      long j8 = (long)i6 * k6 + (long)i2 * i2;
      long k8 = (long)i2 * k6;
      long l8 = (long)j2 * k6;
      k3 -= i8 * 38L;
      l3 -= j8 * 38L;
      i4 -= k8 * 38L;
      j4 -= l8 * 38L;
      l4 -= l6;
      i5 -= i7;
      j5 -= j7;
      k5 -= k7;
      i += j1;
      j += k1;
      k += l1;
      l += i2;
      i1 += j2;
      k2 = j * 2;
      l2 = k * 2;
      i3 = l * 2;
      j3 = i1 * 2;
      long i9 = (long)i * i;
      long j9 = (long)i * k2;
      long k9 = (long)i * l2 + (long)j * j;
      long l9 = (long)k2 * l2 + (long)i * i3;
      long i10 = (long)k * l2 + (long)i * j3 + (long)j * i3;
      long j10 = (long)k2 * j3 + (long)l2 * i3;
      long k10 = (long)l2 * j3 + (long)l * l;
      long l10 = (long)l * j3;
      long i11 = (long)i1 * j3;
      long l11;
      int j11 = (int)(l11 = k5 + (l9 - j4)) & 67108863;
      long i12;
      long j12;
      int k11 = (int)(j12 = (i12 = l11 >> 26) + (i10 - k4 - l7)) & 33554431;
      l11 = j12 >> 25;
      l11 = k3 + (l11 + j10 - l4) * 38L;
      aint1[0] = (int)l11 & 67108863;
      long k12;
      l11 = (k12 = l11 >> 26) + l3 + (k10 - i5) * 38L;
      aint1[1] = (int)l11 & 67108863;
      long l12;
      l11 = (l12 = l11 >> 26) + i4 + (l10 - j5) * 38L;
      aint1[2] = (int)l11 & 33554431;
      long i13;
      l11 = (i13 = l11 >> 25) + j4 + (i11 - k5) * 38L;
      aint1[3] = (int)l11 & 67108863;
      long j13;
      l11 = (j13 = l11 >> 26) + k4 + l7 * 38L;
      aint1[4] = (int)l11 & 33554431;
      long k13;
      l11 = (k13 = l11 >> 25) + l4 + (i9 - k3);
      aint1[5] = (int)l11 & 67108863;
      long l13;
      l11 = (l13 = l11 >> 26) + i5 + (j9 - l3);
      aint1[6] = (int)l11 & 67108863;
      long i14;
      l11 = (i14 = l11 >> 26) + j5 + (k9 - i4);
      aint1[7] = (int)l11 & 33554431;
      long j14;
      l11 = (j14 = l11 >> 25) + j11;
      aint1[8] = (int)l11 & 67108863;
      l11 >>= 26;
      aint1[9] = k11 + (int)l11;
   }

   public static void spr_u21A1__u233B_/* $VF was: spr↡⌻ */(int[] aint, int[] aint1, int[] aint2, int[] aint3) {
      int i;
      for (int l = i = 0; l < 10; l = i) {
         int j = aint[i];
         int k = aint1[i];
         aint2[i] = j + k;
         int i1 = i;
         int j1 = j - k;
         i++;
         aint3[i1] = j1;
      }
   }

   public static void spr_u2476__u233A_/* $VF was: spr⑶⌺ */(byte[] abyte, int i, int[] aint) {
      spr_u2540__u233A_/* $VF was: spr╀⌺ */(abyte, i, aint, 0);
      spr_u2540__u233A_/* $VF was: spr╀⌺ */(abyte, i + 16, aint, 5);
      aint[9] &= 16777215;
   }

   public static void spr_u2156__u2339_/* $VF was: spr⅖⌹ */(int[] aint) {
      int i = aint[0];
      int j = aint[1];
      int k = aint[2];
      int l = aint[3];
      int i1 = aint[4];
      int j1 = aint[5];
      int k1 = aint[6];
      int l1 = aint[7];
      int i2 = aint[8];
      int j2 = aint[9];
      k += j >> 26;
      j &= 67108863;
      i1 += l >> 26;
      l &= 67108863;
      l1 += k1 >> 26;
      k1 &= 67108863;
      j2 += i2 >> 26;
      i2 &= 67108863;
      l += k >> 25;
      k &= 33554431;
      j1 += i1 >> 25;
      i1 &= 33554431;
      i2 += l1 >> 25;
      l1 &= 33554431;
      i += (j2 >> 25) * 38;
      j2 &= 33554431;
      j += i >> 26;
      i &= 67108863;
      k1 += j1 >> 26;
      j1 &= 67108863;
      k += j >> 26;
      j &= 67108863;
      i1 += l >> 26;
      l &= 67108863;
      l1 += k1 >> 26;
      k1 &= 67108863;
      j2 += i2 >> 26;
      i2 &= 67108863;
      aint[0] = i;
      aint[1] = j;
      aint[2] = k;
      aint[3] = l;
      aint[4] = i1;
      aint[5] = j1;
      aint[6] = k1;
      aint[7] = l1;
      aint[8] = i2;
      aint[9] = j2;
   }

   public static void spr_u21AE__u233B_/* $VF was: spr↮⌻ */(int i, int[] aint, int[] aint1) {
      int j = 0 - i;

      int k;
      for (int k1 = k = 0; k1 < 10; k1 = k) {
         int l = aint[k];
         int i1 = aint1[k];
         int j1 = j & (l ^ i1);
         aint[k] = l ^ j1;
         int l1 = k;
         int i2 = i1 ^ j1;
         k++;
         aint1[l1] = i2;
      }
   }

   public static void spr_u21AE__u233A_/* $VF was: spr↮⌺ */(int[] aint, int[] aint1) {
      int[] aint2 = spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint4 = new int[8];
      boolean flag = true;
      int[] aint3 = aint4;
      spr_u2594__u233A_/* $VF was: spr▔⌺ */(aint, 0, aint2, 0);
      spr_u2544__u233A_/* $VF was: spr╄⌺ */(aint2);
      spr_u2339__u233A_/* $VF was: spr⌹⌺ */(aint2, aint4, 0);
      sprqlh.spr_u00AC__u233A_/* $VF was: spr¬⌺ */(spr_u2031_, aint3, aint3);
      spr_u25A9__u2339_/* $VF was: spr▩⌹ */(aint3, 0, aint1);
   }

   public static void spr_u2592__u233A_/* $VF was: spr▒⌺ */(int[] aint, int i, int[] aint1) {
      spr_u2527__u233A_/* $VF was: spr┧⌺ */(aint, aint1);

      while (--i > 0) {
         spr_u2527__u233A_/* $VF was: spr┧⌺ */(aint1, aint1);
      }
   }

   public static void spr_u2594__u233A_/* $VF was: spr▔⌺ */(int[] aint, int i, int[] aint1, int j) {
      int k;
      for (int l = k = 0; l < 10; l = k) {
         int i1 = j + k;
         int j1 = aint[i + k];
         k++;
         aint1[i1] = j1;
      }
   }

   public static int spr_u2447__u201D_/* $VF was: spr⑇” */(int[] aint, int[] aint1) {
      int i = 0;

      int j;
      for (int k = j = 0; k < 10; k = j) {
         int l = aint[j];
         int i1 = aint1[j];
         j++;
         i |= l ^ i1;
      }

      return (i >>> 1 | i & 1) - 1 >> 31;
   }

   static {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = -19;
      aint[1] = -1;
      aint[2] = -1;
      aint[3] = -1;
      aint[4] = -1;
      aint[5] = -1;
      aint[6] = -1;
      aint[7] = Integer.MAX_VALUE;
      spr_u2031_ = aint;
      aint = new int[10];
      flag = true;
      aint[0] = 34513072;
      aint[1] = 59165138;
      aint[2] = 4688974;
      aint[3] = 3500415;
      aint[4] = 6194736;
      aint[5] = 33281959;
      aint[6] = 54535759;
      aint[7] = 32551604;
      aint[8] = 163342;
      aint[9] = 5703241;
      spr_u2018_ = aint;
   }

   public static void spr_u2154__u233A_/* $VF was: spr⅔⌺ */(int i, int[] aint, int j, int[] aint1, int k) {
      int l;
      for (int k1 = l = 0; k1 < 10; k1 = l) {
         int i1;
         int j1 = (i1 = aint1[k + l]) ^ aint[j + l];
         i1 ^= j1 & i;
         int l1 = k + l;
         l++;
         aint1[l1] = i1;
      }
   }

   public static void spr_u233E__u233A_/* $VF was: spr⌾⌺ */(int[] aint, int[] aint1) {
      int[] aint2 = spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint4 = new int[8];
      boolean flag = true;
      int[] aint3 = aint4;
      spr_u2594__u233A_/* $VF was: spr▔⌺ */(aint, 0, aint2, 0);
      spr_u2544__u233A_/* $VF was: spr╄⌺ */(aint2);
      spr_u2339__u233A_/* $VF was: spr⌹⌺ */(aint2, aint4, 0);
      sprqlh.spr_u253A__u233A_/* $VF was: spr┺⌺ */(spr_u2031_, aint3, aint3);
      spr_u25A9__u2339_/* $VF was: spr▩⌹ */(aint3, 0, aint1);
   }

   public static int[] spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      int[] aint = new int[10];
      boolean flag = true;
      return aint;
   }

   public static void spr_u250D__u233A_/* $VF was: spr┍⌺ */(int i, int[] aint) {
      int j = 0 - i;

      int k;
      for (int l = k = 0; l < 10; l = k) {
         int i1 = k;
         int j1 = (aint[k] ^ j) - j;
         k++;
         aint[i1] = j1;
      }
   }

   public static void spr_u203C__u233A_/* $VF was: spr‼⌺ */(byte[] abyte, int i, int[] aint, int j) {
      spr_u2540__u233A_/* $VF was: spr╀⌺ */(abyte, i, aint, j);
      spr_u2540__u233A_/* $VF was: spr╀⌺ */(abyte, i + 16, aint, j + 5);
      aint[j + 9] = aint[j + 9] & 16777215;
   }

   public static void spr_u215D__u2339_/* $VF was: spr⅝⌹ */(int[] aint) {
      aint[0]--;
   }

   private static void spr_u3181__u2339_(int[] arg0, int arg1, byte[] arg2, int arg3) {
      int var4 = arg0[arg1 + 0];
      int var5 = arg0[arg1 + 1];
      int var6 = arg0[arg1 + 2];
      int var7 = arg0[arg1 + 3];
      int var8 = arg0[arg1 + 4];
      spr_u2031__u233B_(var4 | var5 << 26, arg2, arg3 + 0);
      spr_u2031__u233B_(var5 >>> 6 | var6 << 20, arg2, arg3 + 4);
      spr_u2031__u233B_(var6 >>> 12 | var7 << 13, arg2, arg3 + 8);
      spr_u2031__u233B_(var7 >>> 19 | var8 << 7, arg2, arg3 + 12);
   }

   private static void spr_u2540__u233A_(byte[] arg0, int arg1, int[] arg2, int arg3) {
      int var4 = spr_u2020__u233B_(arg0, arg1 + 0);
      int var5 = spr_u2020__u233B_(arg0, arg1 + 4);
      int var6 = spr_u2020__u233B_(arg0, arg1 + 8);
      int var7 = spr_u2020__u233B_(arg0, arg1 + 12);
      arg2[arg3 + 0] = var4 & 67108863;
      arg2[arg3 + 1] = (var5 << 6 | var4 >>> 26) & 67108863;
      arg2[arg3 + 2] = (var6 << 12 | var5 >>> 20) & 33554431;
      arg2[arg3 + 3] = (var7 << 19 | var6 >>> 13) & 67108863;
      arg2[arg3 + 4] = var7 >>> 7;
   }

   private static void spr_u2031__u233B_(int arg0, byte[] arg1, int arg2) {
      int var10004 = arg2;
      byte var10005 = (byte)arg0;
      ++arg2;
      arg1[var10004] = var10005;
      int var10003 = arg2;
      var10004 = (byte)(arg0 >>> 8);
      ++arg2;
      arg1[var10003] = (byte)var10004;
      int var10002 = arg2;
      var10003 = (byte)(arg0 >>> 16);
      ++arg2;
      arg1[var10002] = (byte)var10003;
      arg1[arg2] = (byte)(arg0 >>> 24);
   }

   private static int spr_u2020__u233B_(byte[] arg0, int arg1) {
      int var10000 = arg0[arg1] & 255;
      ++arg1;
      var10000 |= (arg0[arg1] & 255) << 8;
      ++arg1;
      var10000 |= (arg0[arg1] & 255) << 16;
      ++arg1;
      return var10000 | arg0[arg1] << 24;
   }

   private static /* synthetic */ void spr_u250F__u233A_(int[] arg0, int arg1, int[] arg2, int arg3) {
        int n = arg0[arg1 + 0];
        int n2 = arg0[arg1 + 1];
        int n3 = arg0[arg1 + 2];
        int n4 = arg0[arg1 + 3];
        int n5 = arg3;
        arg2[arg3 + 0] = n & 0x3FFFFFF;
        arg2[arg3 + 1] = (n2 << 6 | n >>> 26) & 0x3FFFFFF;
        arg2[n5 + 2] = (n3 << 12 | n2 >>> 20) & 0x1FFFFFF;
        arg2[n5 + 3] = (n4 << 19 | n3 >>> 13) & 0x3FFFFFF;
        arg2[arg3 + 4] = n4 >>> 7;
    }

   private static /* synthetic */ void spr_u2449__u233A_(int[] arg0, int arg1, int[] arg2, int arg3) {
        int n = arg0[arg1 + 0];
        int n2 = arg0[arg1 + 1];
        int n3 = arg0[arg1 + 2];
        int n4 = arg0[arg1 + 3];
        int n5 = arg0[arg1 + 4];
        int n6 = arg3;
        arg2[arg3 + 0] = n | n2 << 26;
        arg2[n6 + 1] = n2 >>> 6 | n3 << 20;
        arg2[n6 + 2] = n3 >>> 12 | n4 << 13;
        arg2[arg3 + 3] = n4 >>> 19 | n5 << 7;
    }

   private static /* synthetic */ void spr_u2520__u233A_(int[] arg0, int arg1) {
        int[] nArray = arg0;
        int[] nArray2 = arg0;
        int n = nArray[9];
        int n2 = n & 0xFFFFFF;
        n = (n >> 24) + arg1;
        long l = n * 19;
        nArray2[0] = (int)(l += (long)arg0[0]) & 0x3FFFFFF;
        l >>= 26;
        arg0[1] = (int)(l += (long)arg0[1]) & 0x3FFFFFF;
        l >>= 26;
        nArray[2] = (int)(l += (long)arg0[2]) & 0x1FFFFFF;
        l >>= 25;
        nArray2[3] = (int)(l += (long)arg0[3]) & 0x3FFFFFF;
        l >>= 26;
        nArray[4] = (int)(l += (long)arg0[4]) & 0x1FFFFFF;
        l >>= 25;
        nArray2[5] = (int)(l += (long)arg0[5]) & 0x3FFFFFF;
        l >>= 26;
        nArray[6] = (int)(l += (long)arg0[6]) & 0x3FFFFFF;
        l >>= 26;
        nArray2[7] = (int)(l += (long)arg0[7]) & 0x1FFFFFF;
        l >>= 25;
        nArray[8] = (int)(l += (long)arg0[8]) & 0x3FFFFFF;
        nArray2[9] = n2 + (int)(l >>= 26);
    }

   private static void spr_u3028__u233A_(int[] arg0, int[] arg1, int[] arg2) {
      int[] recoveredValue0 = arg1;
      com.spire.presentation.packages.sprneh.spr_u2527__u233A_((int[])(arg0), (int[])(recoveredValue0));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(arg0), (int[])(arg1), (int[])(arg1));
      int[] recoveredValue3 = com.spire.presentation.packages.sprneh.spr_u2447__u203B_();
      int[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprneh.spr_u2527__u233A_((int[])(recoveredValue0), (int[])(recoveredValue4));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(arg0), (int[])(recoveredValue4), (int[])(recoveredValue4));
      int[] recoveredValue7 = recoveredValue4;
      com.spire.presentation.packages.sprneh.spr_u2592__u233A_((int[])(recoveredValue4), (int)(2), (int[])(recoveredValue7));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(recoveredValue0), (int[])(recoveredValue7), (int[])(recoveredValue7));
      int[] recoveredValue10 = com.spire.presentation.packages.sprneh.spr_u2447__u203B_();
      int[] recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprneh.spr_u2592__u233A_((int[])(recoveredValue7), (int)(5), (int[])(recoveredValue11));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(recoveredValue7), (int[])(recoveredValue11), (int[])(recoveredValue11));
      int[] recoveredValue14 = com.spire.presentation.packages.sprneh.spr_u2447__u203B_();
      int[] recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprneh.spr_u2592__u233A_((int[])(recoveredValue11), (int)(5), (int[])(recoveredValue15));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(recoveredValue7), (int[])(recoveredValue15), (int[])(recoveredValue15));
      int[] recoveredValue18 = recoveredValue7;
      com.spire.presentation.packages.sprneh.spr_u2592__u233A_((int[])(recoveredValue15), (int)(10), (int[])(recoveredValue18));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(recoveredValue11), (int[])(recoveredValue18), (int[])(recoveredValue18));
      int[] recoveredValue21 = recoveredValue11;
      com.spire.presentation.packages.sprneh.spr_u2592__u233A_((int[])(recoveredValue18), (int)(25), (int[])(recoveredValue21));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(recoveredValue18), (int[])(recoveredValue11), (int[])(recoveredValue11));
      int[] recoveredValue24 = recoveredValue15;
      com.spire.presentation.packages.sprneh.spr_u2592__u233A_((int[])(recoveredValue21), (int)(25), (int[])(recoveredValue24));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(recoveredValue18), (int[])(recoveredValue24), (int[])(recoveredValue24));
      int[] recoveredValue27 = recoveredValue18;
      com.spire.presentation.packages.sprneh.spr_u2592__u233A_((int[])(recoveredValue24), (int)(50), (int[])(recoveredValue27));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(recoveredValue21), (int[])(recoveredValue27), (int[])(recoveredValue27));
      int[] recoveredValue30 = recoveredValue21;
      com.spire.presentation.packages.sprneh.spr_u2592__u233A_((int[])(recoveredValue27), (int)(125), (int[])(recoveredValue30));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(recoveredValue27), (int[])(recoveredValue21), (int[])(recoveredValue21));
      int[] recoveredValue33 = recoveredValue27;
      com.spire.presentation.packages.sprneh.spr_u2592__u233A_((int[])(recoveredValue30), (int)(2), (int[])(recoveredValue33));
      com.spire.presentation.packages.sprneh.spr_u215E__u2042_((int[])(recoveredValue27), (int[])(arg0), (int[])(arg2));
      return;
   }
}
