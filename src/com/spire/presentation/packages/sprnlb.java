package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprnlb {
   private static final long spr_u2018_ = 4294967295L;
   public static final int[] spr_u2020_;
   private static final int[] spr_u2026_;
   private static final int spr_u203C_ = -1;
   private static final int spr_u201D_ = -1;
   public static final int[] spr_u2031_ = new int[]{1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};

   public static void spr_u25A9__u203B_/* $VF was: spr▩※ */(int[] aint, int[] aint1, int[] aint2) {
      if ((sprrpb.spr_u2102__u203B_/* $VF was: sprℂ※ */(24, aint, aint1, aint2) != 0 || aint2[23] == -1 && sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(24, aint2, spr_u2031_))
         && sprrpb.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u2026_.length, spr_u2026_, aint2) != 0) {
         sprrpb.spr_u2584__u203C_/* $VF was: spr▄‼ */(24, aint2, spr_u2026_.length);
      }
   }

   public static void spr_u222F__u203C_/* $VF was: spr∯‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprrpb.spr_u2580__u203C_/* $VF was: spr▀‼ */(24, aint, aint1, aint2) != 0 && sprrpb.spr_u2551__u203C_/* $VF was: spr║‼ */(spr_u2026_.length, spr_u2026_, aint2) != 0) {
         sprrpb.spr_u00B6__u203C_/* $VF was: spr¶‼ */(24, aint2, spr_u2026_.length);
      }
   }

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprrpb.spr_u2102__u203B_/* $VF was: sprℂ※ */(12, aint, aint1, aint2) != 0 || aint2[11] == -1 && sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint2, spr_u2020_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint2);
      }
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      if (sprrpb.spr_u2578__u2042_/* $VF was: spr╸⁂ */(12, aint)) {
         sprrpb.spr_u2247__u203C_/* $VF was: spr≇‼ */(12, aint1);
      } else {
         sprrpb.spr_u2580__u203C_/* $VF was: spr▀‼ */(12, spr_u2020_, aint, aint1);
      }
   }

   public static void spr_u322C__u20DD__u203B_/* $VF was: spr㈬⃝※ */(int i, int[] aint) {
      long j = 0L;
      if (i != 0) {
         long k = i & 4294967295L;
         long l;
         long j1 = l = j + (aint[0] & 4294967295L) + k;
         aint[0] = (int)l;
         j = (j1 >> 32) + ((aint[1] & 4294967295L) - k);
         aint[1] = (int)j;
         if ((j = j >> 32) != 0L) {
            j += aint[2] & 4294967295L;
            aint[2] = (int)j;
            j >>= 32;
         }

         long i1;
         j1 = i1 = j + (aint[3] & 4294967295L) + k;
         aint[3] = (int)i1;
         j = (j1 >> 32) + (aint[4] & 4294967295L) + k;
         aint[4] = (int)j;
         j >>= 32;
      }

      if (j != 0L && sprrpb.spr_u2584__u203C_/* $VF was: spr▄‼ */(12, aint, 5) != 0 || aint[11] == -1 && sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint, spr_u2020_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint);
      }
   }

   public static void spr_u2512__u203C_/* $VF was: spr┒‼ */(int[] aint, int[] aint1) {
      if (sprrpb.spr_u3181__u203B_/* $VF was: sprㆁ※ */(12, aint, aint1) != 0 || aint1[11] == -1 && sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint1, spr_u2020_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   static {
      int[] aint = new int[12];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = 0;
      aint[2] = 0;
      aint[3] = -1;
      aint[4] = -2;
      aint[5] = -1;
      aint[6] = -1;
      aint[7] = -1;
      aint[8] = -1;
      aint[9] = -1;
      aint[10] = -1;
      aint[11] = -1;
      spr_u2020_ = aint;
      aint = new int[17];
      flag = true;
      aint[0] = -1;
      aint[1] = 1;
      aint[2] = -1;
      aint[3] = -3;
      aint[4] = -1;
      aint[5] = 1;
      aint[6] = -1;
      aint[7] = -3;
      aint[8] = -2;
      aint[9] = -1;
      aint[10] = -1;
      aint[11] = -1;
      aint[12] = 1;
      aint[13] = -2;
      aint[14] = -1;
      aint[15] = 1;
      aint[16] = 2;
      spr_u2026_ = aint;
   }

   public static void spr_u253A__u203C_/* $VF was: spr┺‼ */(int[] aint, int[] aint1) {
      if (sprrpb.spr_u2526__u203C_/* $VF was: spr┦‼ */(12, aint, 0, aint1) != 0 || aint1[11] == -1 && sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint1, spr_u2020_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      int[] aint2 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(24);
      sprksb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   public static void spr_u2542__u203C_/* $VF was: spr╂‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprrpb.spr_u2580__u203C_/* $VF was: spr▀‼ */(12, aint, aint1, aint2) != 0) {
         spr_u25A7__u203C_/* $VF was: spr▧‼ */(aint2);
      }
   }

   public static void spr_u258E__u203B_/* $VF was: spr▎※ */(int[] aint, int[] aint1) {
      if ((aint[0] & 1) == 0) {
         sprrpb.spr_u2444__u203C_/* $VF was: spr⑄‼ */(12, aint, 0, aint1);
      } else {
         int i = sprrpb.spr_u2102__u203B_/* $VF was: sprℂ※ */(12, aint, spr_u2020_, aint1);
         sprrpb.spr_u2505__u2042_/* $VF was: spr┅⁂ */(12, aint1, i);
      }
   }

   public static void spr_u258D__u203C_/* $VF was: spr▍‼ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3;
      int[] aint4 = aint3 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(24);
      sprksb.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint4, aint2);
   }

   public static void spr_u2584__u203B_/* $VF was: spr▄※ */(int[] aint, int[] aint1) {
      long i = aint[16] & 4294967295L;
      long j = aint[17] & 4294967295L;
      long k = aint[18] & 4294967295L;
      long l = aint[19] & 4294967295L;
      long i1 = aint[20] & 4294967295L;
      long j1 = aint[21] & 4294967295L;
      long k1 = aint[22] & 4294967295L;
      long l1 = aint[23] & 4294967295L;
      long i2 = (aint[12] & 4294967295L) + i1 - 1L;
      long j2 = (aint[13] & 4294967295L) + k1;
      long k2 = (aint[14] & 4294967295L) + k1 + l1;
      long l2 = (aint[15] & 4294967295L) + l1;
      long i3 = j + j1;
      long j3 = j1 - l1;
      long k3 = k1 - l1;
      long l3 = 0L;
      l3 = 0L + (aint[0] & 4294967295L) + i2 + j3;
      aint1[0] = (int)l3;
      long i4;
      l3 = (i4 = l3 >> 32) + (aint[1] & 4294967295L) + l1 - i2 + j2;
      aint1[1] = (int)l3;
      long j4;
      l3 = (j4 = l3 >> 32) + (aint[2] & 4294967295L) - j1 - j2 + k2;
      aint1[2] = (int)l3;
      long k4;
      l3 = (k4 = l3 >> 32) + (aint[3] & 4294967295L) + i2 - k2 + l2 + j3;
      aint1[3] = (int)l3;
      long l4;
      l3 = (l4 = l3 >> 32) + (aint[4] & 4294967295L) + i + j1 + i2 + j2 - l2 + j3;
      aint1[4] = (int)l3;
      long i5;
      l3 = (i5 = l3 >> 32) + (aint[5] & 4294967295L) - i + j2 + k2 + i3;
      aint1[5] = (int)l3;
      long j5;
      l3 = (j5 = l3 >> 32) + (aint[6] & 4294967295L) + k - j + k2 + l2;
      aint1[6] = (int)l3;
      long k5;
      l3 = (k5 = l3 >> 32) + (aint[7] & 4294967295L) + i + l - k + l2;
      aint1[7] = (int)l3;
      long l5;
      l3 = (l5 = l3 >> 32) + ((aint[8] & 4294967295L) + i + j + i1 - l);
      aint1[8] = (int)l3;
      long i6;
      l3 = (i6 = l3 >> 32) + (aint[9] & 4294967295L) + k - i1 + i3;
      aint1[9] = (int)l3;
      long j6;
      l3 = (j6 = l3 >> 32) + (aint[10] & 4294967295L) + k + l - j3 + k3;
      aint1[10] = (int)l3;
      long k6;
      l3 = (k6 = l3 >> 32) + ((aint[11] & 4294967295L) + l + i1 - k3);
      aint1[11] = (int)l3;
      long l6;
      spr_u322C__u20DD__u203B_/* $VF was: spr㈬⃝※ */((int)((l6 = l3 >> 32) + 1L), aint1);
   }

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      int[] aint;
      if ((aint = sprrpb.spr_u2554__u2042_/* $VF was: spr╔⁂ */(384, biginteger))[11] == -1 && sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint, spr_u2020_)) {
         sprrpb.spr_u2551__u203C_/* $VF was: spr║‼ */(12, spr_u2020_, aint);
      }

      return aint;
   }

   public static void spr_u2534__u203C_/* $VF was: spr┴‼ */(int[] aint, int i, int[] aint1) {
      int[] aint2 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(24);
      sprksb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         sprksb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   private static void spr_u252B__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) + 1L;
      a[0] = (int)v;
      v >>= 32;
      a[1] = (int)(v += ((long)a[1] & 0xFFFFFFFFL) - 1L);
      if ((v >>= 32) != 0L) {
         long next = v += (long)a[2] & 0xFFFFFFFFL;
         a[2] = (int)next;
         v = next >> 32;
      }
      a[3] = (int)(v += ((long)a[3] & 0xFFFFFFFFL) + 1L);
      v >>= 32;
      a[4] = (int)(v += ((long)a[4] & 0xFFFFFFFFL) + 1L);
      if ((v >>= 32) != 0L) sprrpb.spr_u2584__u203C_(12, a, 5);
   }

   private static void spr_u25A7__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) - 1L; a[0] = (int)v; v >>= 32;
      a[1] = (int)(v += ((long)a[1] & 0xFFFFFFFFL) + 1L);
      if ((v >>= 32) != 0L) { long t = v += (long)a[2] & 0xFFFFFFFFL; a[2] = (int)t; v = t >> 32; }
      a[3] = (int)(v += ((long)a[3] & 0xFFFFFFFFL) - 1L); v >>= 32;
      a[4] = (int)(v += ((long)a[4] & 0xFFFFFFFFL) - 1L);
      if ((v >>= 32) != 0L) sprrpb.spr_u00B6__u203C_(12, a, 5);
   }
}
