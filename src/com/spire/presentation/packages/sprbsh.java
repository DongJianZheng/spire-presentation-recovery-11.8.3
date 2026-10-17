package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprbsh {
   private static final long spr_u2018_ = 4294967295L;
   private static final int[] spr_u2020_ = new int[]{1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};
   public static final int[] spr_u2026_;
   private static final int spr_u203C_ = -1;
   private static final int spr_u201D_ = -1;
   private static final int[] spr_u2031_;

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      int[] aint;
      if ((aint = sprvih.spr_u2554__u2042_/* $VF was: spr╔⁂ */(384, biginteger))[11] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint, spr_u2026_)) {
         sprvih.spr_u2551__u203C_/* $VF was: spr║‼ */(12, spr_u2026_, aint);
      }

      return aint;
   }

   public static void spr_u258D__u203C_/* $VF was: spr▍‼ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3;
      int[] aint4 = aint3 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(24);
      sprwkh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint4, aint2);
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      int[] aint2 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(24);
      sprwkh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   public static void spr_u25A9__u203B_/* $VF was: spr▩※ */(int[] aint, int[] aint1, int[] aint2) {
      if ((sprvih.spr_u2102__u203B_/* $VF was: sprℂ※ */(24, aint, aint1, aint2) != 0 || aint2[23] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(24, aint2, spr_u2020_))
         && sprvih.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u2031_.length, spr_u2031_, aint2) != 0) {
         sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(24, aint2, spr_u2031_.length);
      }
   }

   public static int spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i = 0;

      int j;
      for (int k = j = 0; k < 12; k = j) {
         i |= aint[j++];
      }

      return (i >>> 1 | i & 1) - 1 >> 31;
   }

   public static void spr_u2503__u233B_/* $VF was: spr┃⌻ */(int[] aint, int[] aint1, int[] aint2) {
      sprwkh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   public static void spr_u21AE__u233A_/* $VF was: spr↮⌺ */(int[] aint, int[] aint1) {
      sprqlh.spr_u2021__u233A_/* $VF was: spr‡⌺ */(spr_u2026_, aint, aint1);
   }

   public static void spr_u222F__u203C_/* $VF was: spr∯‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprvih.spr_u2580__u203C_/* $VF was: spr▀‼ */(24, aint, aint1, aint2) != 0 && sprvih.spr_u2551__u203C_/* $VF was: spr║‼ */(spr_u2031_.length, spr_u2031_, aint2) != 0) {
         sprvih.spr_u00B6__u203C_/* $VF was: spr¶‼ */(24, aint2, spr_u2031_.length);
      }
   }

   public static void spr_u2247__u233B_/* $VF was: spr≇⌻ */(int[] aint, int i, int[] aint1, int[] aint2) {
      sprwkh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         sprwkh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   public static void spr_u2519__u233C_/* $VF was: spr┙⌼ */(int[] aint, int[] aint1, int[] aint2, int[] aint3) {
      sprwkh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint3, aint2);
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

      if (j != 0L && sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(12, aint, 5) != 0 || aint[11] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint, spr_u2026_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint);
      }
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
      long l3 = i2 + j3;
      long i4 = 0L;
      i4 = 0L + (aint[0] & 4294967295L) + l3;
      aint1[0] = (int)i4;
      long j4;
      i4 = (j4 = i4 >> 32) + (aint[1] & 4294967295L) + l1 - i2 + j2;
      aint1[1] = (int)i4;
      long k4;
      i4 = (k4 = i4 >> 32) + (aint[2] & 4294967295L) - j1 - j2 + k2;
      aint1[2] = (int)i4;
      long l4;
      i4 = (l4 = i4 >> 32) + (aint[3] & 4294967295L) - k2 + l2 + l3;
      aint1[3] = (int)i4;
      long i5;
      i4 = (i5 = i4 >> 32) + (aint[4] & 4294967295L) + i + j1 + j2 - l2 + l3;
      aint1[4] = (int)i4;
      long j5;
      i4 = (j5 = i4 >> 32) + (aint[5] & 4294967295L) - i + j2 + k2 + i3;
      aint1[5] = (int)i4;
      long k5;
      i4 = (k5 = i4 >> 32) + (aint[6] & 4294967295L) + k - j + k2 + l2;
      aint1[6] = (int)i4;
      long l5;
      i4 = (l5 = i4 >> 32) + (aint[7] & 4294967295L) + i + l - k + l2;
      aint1[7] = (int)i4;
      long i6;
      i4 = (i6 = i4 >> 32) + ((aint[8] & 4294967295L) + i + j + i1 - l);
      aint1[8] = (int)i4;
      long j6;
      i4 = (j6 = i4 >> 32) + (aint[9] & 4294967295L) + k - i1 + i3;
      aint1[9] = (int)i4;
      long k6;
      i4 = (k6 = i4 >> 32) + (aint[10] & 4294967295L) + k + l - j3 + k3;
      aint1[10] = (int)i4;
      long l6;
      i4 = (l6 = i4 >> 32) + ((aint[11] & 4294967295L) + l + i1 - k3);
      aint1[11] = (int)i4;
      long i7;
      spr_u322C__u20DD__u203B_/* $VF was: spr㈬⃝※ */((int)((i7 = i4 >> 32) + 1L), aint1);
   }

   public static void spr_u2531__u233B_/* $VF was: spr┱⌻ */(SecureRandom securerandom, int[] aint) {
      byte[] abyte1 = new byte[48];
      boolean flag = true;
      byte[] abyte = abyte1;

      do {
         securerandom.nextBytes(abyte);
         sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte, 0, aint, 0, 12);
      } while (0 == sprvih.spr_u2103__u2339_/* $VF was: spr℃⌹ */(12, aint, spr_u2026_));
   }

   public static void spr_u2534__u203C_/* $VF was: spr┴‼ */(int[] aint, int i, int[] aint1) {
      int[] aint2 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(24);
      sprwkh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         sprwkh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   public static void spr_u253A__u203C_/* $VF was: spr┺‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u2526__u203C_/* $VF was: spr┦‼ */(12, aint, 0, aint1) != 0 || aint1[11] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint1, spr_u2026_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      if (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint)) {
         sprvih.spr_u2580__u203C_/* $VF was: spr▀‼ */(12, spr_u2026_, spr_u2026_, aint1);
      } else {
         sprvih.spr_u2580__u203C_/* $VF was: spr▀‼ */(12, spr_u2026_, aint, aint1);
      }
   }

   public static void spr_u2512__u203C_/* $VF was: spr┒‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u3181__u203B_/* $VF was: sprㆁ※ */(12, aint, aint1) != 0 || aint1[11] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint1, spr_u2026_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u2542__u203C_/* $VF was: spr╂‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprvih.spr_u2580__u203C_/* $VF was: spr▀‼ */(12, aint, aint1, aint2) != 0) {
         spr_u25A7__u203C_/* $VF was: spr▧‼ */(aint2);
      }
   }

   public static void spr_u2515__u233C_/* $VF was: spr┕⌼ */(SecureRandom securerandom, int[] aint) {
      do {
         spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      } while (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint));
   }

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprvih.spr_u2102__u203B_/* $VF was: sprℂ※ */(12, aint, aint1, aint2) != 0 || aint2[11] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint2, spr_u2026_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint2);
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
      spr_u2026_ = aint;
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
      spr_u2031_ = aint;
   }

   public static void spr_u258E__u203B_/* $VF was: spr▎※ */(int[] aint, int[] aint1) {
      if ((aint[0] & 1) == 0) {
         sprvih.spr_u2444__u203C_/* $VF was: spr⑄‼ */(12, aint, 0, aint1);
      } else {
         int i = sprvih.spr_u2102__u203B_/* $VF was: sprℂ※ */(12, aint, spr_u2026_, aint1);
         sprvih.spr_u2505__u2042_/* $VF was: spr┅⁂ */(12, aint1, i);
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
      if ((v >>= 32) != 0L) sprvih.spr_u2584__u203C_(12, a, 5);
   }

   private static void spr_u25A7__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) - 1L; a[0] = (int)v; v >>= 32;
      a[1] = (int)(v += ((long)a[1] & 0xFFFFFFFFL) + 1L);
      if ((v >>= 32) != 0L) { long t = v += (long)a[2] & 0xFFFFFFFFL; a[2] = (int)t; v = t >> 32; }
      a[3] = (int)(v += ((long)a[3] & 0xFFFFFFFFL) - 1L); v >>= 32;
      a[4] = (int)(v += ((long)a[4] & 0xFFFFFFFFL) - 1L);
      if ((v >>= 32) != 0L) sprvih.spr_u00B6__u203C_(12, a, 5);
   }
}
