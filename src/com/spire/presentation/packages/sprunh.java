package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprunh {
   public static final int[] spr_u2020_;
   private static final long spr_u2026_ = 4294967295L;
   private static final int spr_u203C_ = Integer.MAX_VALUE;
   private static final int[] spr_u201D_ = new int[]{1, 0, 0, -2, -1, -1, -2, 1, -2, 1, -2, 1, 1, -2, 2, -2};
   private static final int spr_u2031_ = -1;

   static {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = -1;
      aint[2] = -1;
      aint[3] = 0;
      aint[4] = 0;
      aint[5] = 0;
      aint[6] = 1;
      aint[7] = -1;
      spr_u2020_ = aint;
   }

   public static int spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i = 0;

      int j;
      for (int k = j = 0; k < 8; k = j) {
         i |= aint[j++];
      }

      return (i >>> 1 | i & 1) - 1 >> 31;
   }

   public static void spr_u2515__u233C_/* $VF was: spr┕⌼ */(SecureRandom securerandom, int[] aint) {
      do {
         spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      } while (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint));
   }

   public static void spr_u258E__u203B_/* $VF was: spr▎※ */(int[] aint, int[] aint1) {
      if ((aint[0] & 1) == 0) {
         sprvih.spr_u2444__u203C_/* $VF was: spr⑄‼ */(8, aint, 0, aint1);
      } else {
         int i = sprmeh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, spr_u2020_, aint1);
         sprvih.spr_u2505__u2042_/* $VF was: spr┅⁂ */(8, aint1, i);
      }
   }

   public static void spr_u322C__u20DD__u203B_/* $VF was: spr㈬⃝※ */(int i, int[] aint) {
      long j = 0L;
      if (i != 0) {
         long k = i & 4294967295L;
         j += (aint[0] & 4294967295L) + k;
         aint[0] = (int)j;
         if ((j = j >> 32) != 0L) {
            long l;
            long i2 = l = j + (aint[1] & 4294967295L);
            aint[1] = (int)l;
            j = (i2 >> 32) + (aint[2] & 4294967295L);
            aint[2] = (int)j;
            j >>= 32;
         }

         j += (aint[3] & 4294967295L) - k;
         aint[3] = (int)j;
         if ((j = j >> 32) != 0L) {
            long i1;
            long k1 = i1 = j + (aint[4] & 4294967295L);
            aint[4] = (int)i1;
            j = (k1 >> 32) + (aint[5] & 4294967295L);
            aint[5] = (int)j;
            j >>= 32;
         }

         long j1;
         long l1 = j1 = j + ((aint[6] & 4294967295L) - k);
         aint[6] = (int)j1;
         j = (l1 >> 32) + (aint[7] & 4294967295L) + k;
         aint[7] = (int)j;
         j >>= 32;
      }

      if (j != 0L || aint[7] == -1 && sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2020_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint);
      }
   }

   public static void spr_u2503__u233B_/* $VF was: spr┃⌻ */(int[] aint, int[] aint1, int[] aint2) {
      sprmeh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   public static void spr_u2534__u203C_/* $VF was: spr┴‼ */(int[] aint, int i, int[] aint1) {
      int[] aint2 = sprmeh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprmeh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         sprmeh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      int[] aint2 = sprmeh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprmeh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   public static void spr_u2519__u233C_/* $VF was: spr┙⌼ */(int[] aint, int[] aint1, int[] aint2, int[] aint3) {
      sprmeh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint3, aint2);
   }

   public static void spr_u2512__u203C_/* $VF was: spr┒‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u3181__u203B_/* $VF was: sprㆁ※ */(8, aint, aint1) != 0 || aint1[7] == -1 && sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2020_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u2593__u203C_/* $VF was: spr▓‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprmeh.spr_u2513__u2042_/* $VF was: spr┓⁂ */(aint, aint1, aint2) != 0
         || aint2[15] >>> 1 >= Integer.MAX_VALUE && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(16, aint2, spr_u201D_)) {
         sprvih.spr_u2551__u203C_/* $VF was: spr║‼ */(16, spr_u201D_, aint2);
      }
   }

   public static void spr_u2542__u203C_/* $VF was: spr╂‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprmeh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint, aint1, aint2) != 0) {
         spr_u25A7__u203C_/* $VF was: spr▧‼ */(aint2);
      }
   }

   public static void spr_u2584__u203B_/* $VF was: spr▄※ */(int[] aint, int[] aint1) {
      long i = aint[8] & 4294967295L;
      long j = aint[9] & 4294967295L;
      long k = aint[10] & 4294967295L;
      long l = aint[11] & 4294967295L;
      long i1 = aint[12] & 4294967295L;
      long j1 = aint[13] & 4294967295L;
      long k1 = aint[14] & 4294967295L;
      long l1 = aint[15] & 4294967295L;
      long j4;
      long i2 = (j4 = i - 6L) + j;
      long j2 = j + k;
      long k2 = k + l - l1;
      long l2 = l + i1;
      long i3 = i1 + j1;
      long j3 = j1 + k1;
      long k3 = k1 + l1;
      long l3 = j3 - i2;
      long i4 = 0L;
      i4 = 0L + ((aint[0] & 4294967295L) - l2 - l3);
      aint1[0] = (int)i4;
      long k4;
      i4 = (k4 = i4 >> 32) + ((aint[1] & 4294967295L) + j2 - i3 - k3);
      aint1[1] = (int)i4;
      long l4;
      i4 = (l4 = i4 >> 32) + ((aint[2] & 4294967295L) + k2 - j3);
      aint1[2] = (int)i4;
      long i5;
      i4 = (i5 = i4 >> 32) + ((aint[3] & 4294967295L) + (l2 << 1) + l3 - k3);
      aint1[3] = (int)i4;
      long j5;
      i4 = (j5 = i4 >> 32) + ((aint[4] & 4294967295L) + (i3 << 1) + k1 - j2);
      aint1[4] = (int)i4;
      long k5;
      i4 = (k5 = i4 >> 32) + ((aint[5] & 4294967295L) + (j3 << 1) - k2);
      aint1[5] = (int)i4;
      long l5;
      i4 = (l5 = i4 >> 32) + (aint[6] & 4294967295L) + (k3 << 1) + l3;
      aint1[6] = (int)i4;
      long i6;
      i4 = (i6 = i4 >> 32) + ((aint[7] & 4294967295L) + (l1 << 1) + j4 - k2 - i3);
      aint1[7] = (int)i4;
      long j6;
      spr_u322C__u20DD__u203B_/* $VF was: spr㈬⃝※ */((int)((j6 = i4 >> 32) + 6L), aint1);
   }

   public static void spr_u222F__u203C_/* $VF was: spr∯‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprvih.spr_u2580__u203C_/* $VF was: spr▀‼ */(16, aint, aint1, aint2) != 0) {
         sprvih.spr_u252E__u203C_/* $VF was: spr┮‼ */(16, spr_u201D_, aint2);
      }
   }

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprmeh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, aint1, aint2) != 0 || aint2[7] == -1 && sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, spr_u2020_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint2);
      }
   }

   public static void spr_u2247__u233B_/* $VF was: spr≇⌻ */(int[] aint, int i, int[] aint1, int[] aint2) {
      sprmeh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         sprmeh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      if (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint)) {
         sprmeh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2020_, spr_u2020_, aint1);
      } else {
         sprmeh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2020_, aint, aint1);
      }
   }

   public static void spr_u25A9__u203B_/* $VF was: spr▩※ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprvih.spr_u2102__u203B_/* $VF was: sprℂ※ */(16, aint, aint1, aint2) != 0
         || aint2[15] >>> 1 >= Integer.MAX_VALUE && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(16, aint2, spr_u201D_)) {
         sprvih.spr_u2551__u203C_/* $VF was: spr║‼ */(16, spr_u201D_, aint2);
      }
   }

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      int[] aint;
      if ((aint = sprmeh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger))[7] == -1 && sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2020_)) {
         sprmeh.spr_u224B__u203B_/* $VF was: spr≋※ */(spr_u2020_, aint);
      }

      return aint;
   }

   public static void spr_u21AE__u233A_/* $VF was: spr↮⌺ */(int[] aint, int[] aint1) {
      sprqlh.spr_u2021__u233A_/* $VF was: spr‡⌺ */(spr_u2020_, aint, aint1);
   }

   public static void spr_u258D__u203C_/* $VF was: spr▍‼ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3;
      int[] aint4 = aint3 = sprmeh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprmeh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint4, aint2);
   }

   public static void spr_u2531__u233B_/* $VF was: spr┱⌻ */(SecureRandom securerandom, int[] aint) {
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;

      do {
         securerandom.nextBytes(abyte);
         sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte, 0, aint, 0, 8);
      } while (0 == sprvih.spr_u2103__u2339_/* $VF was: spr℃⌹ */(8, aint, spr_u2020_));
   }

   public static void spr_u253A__u203C_/* $VF was: spr┺‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u2526__u203C_/* $VF was: spr┦‼ */(8, aint, 0, aint1) != 0 || aint1[7] == -1 && sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2020_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   private static void spr_u252B__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) + 1L;
      a[0] = (int)v;
      if ((v >>= 32) != 0L) {
         a[1] = (int)(v += (long)a[1] & 0xFFFFFFFFL); v >>= 32;
         a[2] = (int)(v += (long)a[2] & 0xFFFFFFFFL); v >>= 32;
      }
      long t = v += ((long)a[3] & 0xFFFFFFFFL) - 1L; a[3] = (int)t; v = t >> 32;
      if (v != 0L) {
         a[4] = (int)(v += (long)a[4] & 0xFFFFFFFFL); v >>= 32;
         a[5] = (int)(v += (long)a[5] & 0xFFFFFFFFL); v >>= 32;
      }
      a[6] = (int)(v += ((long)a[6] & 0xFFFFFFFFL) - 1L); v >>= 32;
      a[7] = (int)(v += ((long)a[7] & 0xFFFFFFFFL) + 1L);
   }

   private static void spr_u25A7__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) - 1L; a[0] = (int)v;
      if ((v >>= 32) != 0L) { a[1] = (int)(v += (long)a[1] & 0xFFFFFFFFL); v >>= 32; a[2] = (int)(v += (long)a[2] & 0xFFFFFFFFL); v >>= 32; }
      long t = v += ((long)a[3] & 0xFFFFFFFFL) + 1L; a[3] = (int)t; v = t >> 32;
      if (v != 0L) { a[4] = (int)(v += (long)a[4] & 0xFFFFFFFFL); v >>= 32; a[5] = (int)(v += (long)a[5] & 0xFFFFFFFFL); v >>= 32; }
      a[6] = (int)(v += ((long)a[6] & 0xFFFFFFFFL) + 1L); v >>= 32; a[7] = (int)(v += ((long)a[7] & 0xFFFFFFFFL) - 1L);
   }
}
