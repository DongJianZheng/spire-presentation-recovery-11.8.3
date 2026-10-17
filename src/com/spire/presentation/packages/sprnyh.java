package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprnyh {
   private static final int spr_u2018_ = -1;
   private static final long spr_u2020_ = 4294967295L;
   private static final int spr_u2026_ = -1;
   private static final int[] spr_u203C_ = new int[]{1, 0, 0, -2, -1, -1, 0, 2, 0, 0, -2, -1, -1, -1};
   private static final int[] spr_u201D_;
   public static final int[] spr_u2031_ = new int[]{1, 0, 0, -1, -1, -1, -1};

   public static void spr_u258E__u203B_/* $VF was: spr▎※ */(int[] aint, int[] aint1) {
      if ((aint[0] & 1) == 0) {
         sprvih.spr_u2444__u203C_/* $VF was: spr⑄‼ */(7, aint, 0, aint1);
      } else {
         int i = sprekh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, spr_u2031_, aint1);
         sprvih.spr_u2505__u2042_/* $VF was: spr┅⁂ */(7, aint1, i);
      }
   }

   public static int spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i = 0;

      int j;
      for (int k = j = 0; k < 7; k = j) {
         i |= aint[j++];
      }

      return (i >>> 1 | i & 1) - 1 >> 31;
   }

   public static void spr_u322C__u20DD__u203B_/* $VF was: spr㈬⃝※ */(int i, int[] aint) {
      long j = 0L;
      if (i != 0) {
         long k = i & 4294967295L;
         j += (aint[0] & 4294967295L) - k;
         aint[0] = (int)j;
         if ((j = j >> 32) != 0L) {
            long l;
            long i1 = l = j + (aint[1] & 4294967295L);
            aint[1] = (int)l;
            j = (i1 >> 32) + (aint[2] & 4294967295L);
            aint[2] = (int)j;
            j >>= 32;
         }

         j += (aint[3] & 4294967295L) + k;
         aint[3] = (int)j;
         j >>= 32;
      }

      if (j != 0L && sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(7, aint, 4) != 0 || aint[6] == -1 && sprekh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint);
      }
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      if (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint)) {
         sprekh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2031_, spr_u2031_, aint1);
      } else {
         sprekh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2031_, aint, aint1);
      }
   }

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      int[] aint;
      if ((aint = sprekh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger))[6] == -1 && sprekh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2031_)) {
         sprekh.spr_u224B__u203B_/* $VF was: spr≋※ */(spr_u2031_, aint);
      }

      return aint;
   }

   public static void spr_u2515__u233C_/* $VF was: spr┕⌼ */(SecureRandom securerandom, int[] aint) {
      do {
         spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      } while (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint));
   }

   public static void spr_u21AE__u233A_/* $VF was: spr↮⌺ */(int[] aint, int[] aint1) {
      sprqlh.spr_u2021__u233A_/* $VF was: spr‡⌺ */(spr_u2031_, aint, aint1);
   }

   public static void spr_u2542__u203C_/* $VF was: spr╂‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprekh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint, aint1, aint2) != 0) {
         spr_u25A7__u203C_/* $VF was: spr▧‼ */(aint2);
      }
   }

   static {
      int[] aint = new int[11];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = -1;
      aint[2] = -1;
      aint[3] = 1;
      aint[4] = 0;
      aint[5] = 0;
      aint[6] = -1;
      aint[7] = -3;
      aint[8] = -1;
      aint[9] = -1;
      aint[10] = 1;
      spr_u201D_ = aint;
   }

   public static void spr_u2531__u233B_/* $VF was: spr┱⌻ */(SecureRandom securerandom, int[] aint) {
      byte[] abyte1 = new byte[28];
      boolean flag = true;
      byte[] abyte = abyte1;

      do {
         securerandom.nextBytes(abyte);
         sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte, 0, aint, 0, 7);
      } while (0 == sprvih.spr_u2103__u2339_/* $VF was: spr℃⌹ */(7, aint, spr_u2031_));
   }

   public static void spr_u2584__u203B_/* $VF was: spr▄※ */(int[] aint, int[] aint1) {
      long i = aint[10] & 4294967295L;
      long j = aint[11] & 4294967295L;
      long k = aint[12] & 4294967295L;
      long l = aint[13] & 4294967295L;
      long i1 = (aint[7] & 4294967295L) + j - 1L;
      long j1 = (aint[8] & 4294967295L) + k;
      long k1 = (aint[9] & 4294967295L) + l;
      long l1 = 0L;
      long i2 = (l1 = 0L + ((aint[0] & 4294967295L) - i1)) & 4294967295L;
      long k2;
      l1 = (k2 = l1 >> 32) + ((aint[1] & 4294967295L) - j1);
      aint1[1] = (int)l1;
      long l2;
      l1 = (l2 = l1 >> 32) + ((aint[2] & 4294967295L) - k1);
      aint1[2] = (int)l1;
      long i3;
      long j3;
      long j2 = (j3 = (i3 = l1 >> 32) + ((aint[3] & 4294967295L) + i1 - i)) & 4294967295L;
      l1 = (l1 = j3 >> 32) + ((aint[4] & 4294967295L) + j1 - j);
      aint1[4] = (int)l1;
      long k3;
      l1 = (k3 = l1 >> 32) + ((aint[5] & 4294967295L) + k1 - k);
      aint1[5] = (int)l1;
      long l3;
      l1 = (l3 = l1 >> 32) + ((aint[6] & 4294967295L) + i - l);
      aint1[6] = (int)l1;
      long i4;
      l1 = (i4 = l1 >> 32) + 1L;
      j2 += l1;
      i2 -= l1;
      aint1[0] = (int)i2;
      if ((l1 = i2 >> 32) != 0L) {
         long j4;
         long k4 = j4 = l1 + (aint1[1] & 4294967295L);
         aint1[1] = (int)j4;
         l1 = (k4 >> 32) + (aint1[2] & 4294967295L);
         aint1[2] = (int)l1;
         j2 += l1 >> 32;
      }

      aint1[3] = (int)j2;
      if ((l1 = j2 >> 32) != 0L && sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(7, aint1, 4) != 0 || aint1[6] == -1 && sprekh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u2534__u203C_/* $VF was: spr┴‼ */(int[] aint, int i, int[] aint1) {
      int[] aint2 = sprekh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprekh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         sprekh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprekh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, aint1, aint2) != 0 || aint2[6] == -1 && sprekh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint2);
      }
   }

   public static void spr_u258D__u203C_/* $VF was: spr▍‼ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3;
      int[] aint4 = aint3 = sprekh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprekh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint4, aint2);
   }

   public static void spr_u253A__u203C_/* $VF was: spr┺‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u2526__u203C_/* $VF was: spr┦‼ */(7, aint, 0, aint1) != 0 || aint1[6] == -1 && sprekh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u2593__u203C_/* $VF was: spr▓‼ */(int[] aint, int[] aint1, int[] aint2) {
      if ((sprekh.spr_u2513__u2042_/* $VF was: spr┓⁂ */(aint, aint1, aint2) != 0 || aint2[13] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(14, aint2, spr_u203C_))
         && sprvih.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u201D_.length, spr_u201D_, aint2) != 0) {
         sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(14, aint2, spr_u201D_.length);
      }
   }

   public static void spr_u2512__u203C_/* $VF was: spr┒‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u3181__u203B_/* $VF was: sprㆁ※ */(7, aint, aint1) != 0 || aint1[6] == -1 && sprekh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u25A9__u203B_/* $VF was: spr▩※ */(int[] aint, int[] aint1, int[] aint2) {
      if ((sprvih.spr_u2102__u203B_/* $VF was: sprℂ※ */(14, aint, aint1, aint2) != 0 || aint2[13] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(14, aint2, spr_u203C_))
         && sprvih.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u201D_.length, spr_u201D_, aint2) != 0) {
         sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(14, aint2, spr_u201D_.length);
      }
   }

   public static void spr_u222F__u203C_/* $VF was: spr∯‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprvih.spr_u2580__u203C_/* $VF was: spr▀‼ */(14, aint, aint1, aint2) != 0 && sprvih.spr_u2551__u203C_/* $VF was: spr║‼ */(spr_u201D_.length, spr_u201D_, aint2) != 0) {
         sprvih.spr_u00B6__u203C_/* $VF was: spr¶‼ */(14, aint2, spr_u201D_.length);
      }
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      int[] aint2 = sprekh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprekh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   private static void spr_u252B__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) - 1L; a[0] = (int)v;
      if ((v >>= 32) != 0L) { a[1] = (int)(v += (long)a[1] & 0xFFFFFFFFL); v >>= 32; a[2] = (int)(v += (long)a[2] & 0xFFFFFFFFL); v >>= 32; }
      long t = v += ((long)a[3] & 0xFFFFFFFFL) + 1L; a[3] = (int)t; v = t >> 32;
      if (v != 0L) sprvih.spr_u2584__u203C_(7, a, 4);
   }

   private static void spr_u25A7__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) + 1L; a[0] = (int)v;
      if ((v >>= 32) != 0L) { a[1] = (int)(v += (long)a[1] & 0xFFFFFFFFL); v >>= 32; a[2] = (int)(v += (long)a[2] & 0xFFFFFFFFL); v >>= 32; }
      long t = v += ((long)a[3] & 0xFFFFFFFFL) - 1L; a[3] = (int)t; v = t >> 32;
      if (v != 0L) sprvih.spr_u00B6__u203C_(7, a, 4);
   }
}
