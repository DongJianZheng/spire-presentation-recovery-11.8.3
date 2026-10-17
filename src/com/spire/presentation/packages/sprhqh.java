package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprhqh {
   private static final int spr_u2018_ = -1;
   private static final int[] spr_u2020_;
   private static final long spr_u2026_ = 4294967295L;
   private static final int[] spr_u203C_ = new int[]{1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};
   private static final int spr_u201D_ = -1;
   public static final int[] spr_u2031_;

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      int[] aint;
      if ((aint = sprinh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger))[5] == -1 && sprinh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2031_)) {
         sprinh.spr_u224B__u203B_/* $VF was: spr≋※ */(spr_u2031_, aint);
      }

      return aint;
   }

   public static void spr_u322C__u20DD__u203B_/* $VF was: spr㈬⃝※ */(int i, int[] aint) {
      long j = 0L;
      if (i != 0) {
         long k = i & 4294967295L;
         j += (aint[0] & 4294967295L) + k;
         aint[0] = (int)j;
         if ((j = j >> 32) != 0L) {
            j += aint[1] & 4294967295L;
            aint[1] = (int)j;
            j >>= 32;
         }

         j += (aint[2] & 4294967295L) + k;
         aint[2] = (int)j;
         j >>= 32;
      }

      if (j != 0L && sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(6, aint, 3) != 0 || aint[5] == -1 && sprinh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint);
      }
   }

   public static void spr_u2515__u233C_/* $VF was: spr┕⌼ */(SecureRandom securerandom, int[] aint) {
      do {
         spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      } while (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint));
   }

   public static void spr_u2512__u203C_/* $VF was: spr┒‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u3181__u203B_/* $VF was: sprㆁ※ */(6, aint, aint1) != 0 || aint1[5] == -1 && sprinh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprinh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, aint1, aint2) != 0 || aint2[5] == -1 && sprinh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint2);
      }
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      int[] aint2 = sprinh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprinh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   static {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = -1;
      aint[2] = -2;
      aint[3] = -1;
      aint[4] = -1;
      aint[5] = -1;
      spr_u2031_ = aint;
      aint = new int[9];
      flag = true;
      aint[0] = -1;
      aint[1] = -1;
      aint[2] = -3;
      aint[3] = -1;
      aint[4] = -2;
      aint[5] = -1;
      aint[6] = 1;
      aint[7] = 0;
      aint[8] = 2;
      spr_u2020_ = aint;
   }

   public static void spr_u2531__u233B_/* $VF was: spr┱⌻ */(SecureRandom securerandom, int[] aint) {
      byte[] abyte1 = new byte[24];
      boolean flag = true;
      byte[] abyte = abyte1;

      do {
         securerandom.nextBytes(abyte);
         sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte, 0, aint, 0, 6);
      } while (0 == sprvih.spr_u2103__u2339_/* $VF was: spr℃⌹ */(6, aint, spr_u2031_));
   }

   public static void spr_u25A9__u203B_/* $VF was: spr▩※ */(int[] aint, int[] aint1, int[] aint2) {
      if ((sprvih.spr_u2102__u203B_/* $VF was: sprℂ※ */(12, aint, aint1, aint2) != 0 || aint2[11] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint2, spr_u203C_))
         && sprvih.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u2020_.length, spr_u2020_, aint2) != 0) {
         sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(12, aint2, spr_u2020_.length);
      }
   }

   public static int spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i = 0;

      int j;
      for (int k = j = 0; k < 6; k = j) {
         i |= aint[j++];
      }

      return (i >>> 1 | i & 1) - 1 >> 31;
   }

   public static void spr_u2542__u203C_/* $VF was: spr╂‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprinh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint, aint1, aint2) != 0) {
         spr_u25A7__u203C_/* $VF was: spr▧‼ */(aint2);
      }
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      if (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint)) {
         sprinh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2031_, spr_u2031_, aint1);
      } else {
         sprinh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2031_, aint, aint1);
      }
   }

   public static void spr_u222F__u203C_/* $VF was: spr∯‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprvih.spr_u2580__u203C_/* $VF was: spr▀‼ */(12, aint, aint1, aint2) != 0 && sprvih.spr_u2551__u203C_/* $VF was: spr║‼ */(spr_u2020_.length, spr_u2020_, aint2) != 0) {
         sprvih.spr_u00B6__u203C_/* $VF was: spr¶‼ */(12, aint2, spr_u2020_.length);
      }
   }

   public static void spr_u2584__u203B_/* $VF was: spr▄※ */(int[] aint, int[] aint1) {
      long i = aint[6] & 4294967295L;
      long j = aint[7] & 4294967295L;
      long k = aint[8] & 4294967295L;
      long l = aint[9] & 4294967295L;
      long i1 = aint[10] & 4294967295L;
      long j1 = aint[11] & 4294967295L;
      long k1 = i + i1;
      long l1 = j + j1;
      long i2 = 0L;
      int j2 = (int)(i2 = 0L + (aint[0] & 4294967295L) + k1);
      long l2;
      i2 = (l2 = i2 >> 32) + (aint[1] & 4294967295L) + l1;
      aint1[1] = (int)i2;
      i2 >>= 32;
      k1 += k;
      l1 += l;
      long i3;
      long k2 = (i3 = i2 + (aint[2] & 4294967295L) + k1) & 4294967295L;
      i2 = (i2 = i3 >> 32) + (aint[3] & 4294967295L) + l1;
      aint1[3] = (int)i2;
      i2 >>= 32;
      k1 -= i;
      l1 -= j;
      i2 += (aint[4] & 4294967295L) + k1;
      aint1[4] = (int)i2;
      long j3;
      i2 = (j3 = i2 >> 32) + (aint[5] & 4294967295L) + l1;
      aint1[5] = (int)i2;
      i2 >>= 32;
      k2 += i2;
      i2 += j2 & 4294967295L;
      aint1[0] = (int)i2;
      if ((i2 = i2 >> 32) != 0L) {
         i2 += aint1[1] & 4294967295L;
         aint1[1] = (int)i2;
         k2 += i2 >> 32;
      }

      aint1[2] = (int)k2;
      if ((i2 = k2 >> 32) != 0L && sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(6, aint1, 3) != 0 || aint1[5] == -1 && sprinh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u253A__u203C_/* $VF was: spr┺‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u2526__u203C_/* $VF was: spr┦‼ */(6, aint, 0, aint1) != 0 || aint1[5] == -1 && sprinh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u258D__u203C_/* $VF was: spr▍‼ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3;
      int[] aint4 = aint3 = sprinh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprinh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint4, aint2);
   }

   public static void spr_u258E__u203B_/* $VF was: spr▎※ */(int[] aint, int[] aint1) {
      if ((aint[0] & 1) == 0) {
         sprvih.spr_u2444__u203C_/* $VF was: spr⑄‼ */(6, aint, 0, aint1);
      } else {
         int i = sprinh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, spr_u2031_, aint1);
         sprvih.spr_u2505__u2042_/* $VF was: spr┅⁂ */(6, aint1, i);
      }
   }

   public static void spr_u2534__u203C_/* $VF was: spr┴‼ */(int[] aint, int i, int[] aint1) {
      int[] aint2 = sprinh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprinh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         sprinh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   public static void spr_u21AE__u233A_/* $VF was: spr↮⌺ */(int[] aint, int[] aint1) {
      sprqlh.spr_u2021__u233A_/* $VF was: spr‡⌺ */(spr_u2031_, aint, aint1);
   }

   public static void spr_u2593__u203C_/* $VF was: spr▓‼ */(int[] aint, int[] aint1, int[] aint2) {
      if ((sprinh.spr_u2513__u2042_/* $VF was: spr┓⁂ */(aint, aint1, aint2) != 0 || aint2[11] == -1 && sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint2, spr_u203C_))
         && sprvih.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u2020_.length, spr_u2020_, aint2) != 0) {
         sprvih.spr_u2584__u203C_/* $VF was: spr▄‼ */(12, aint2, spr_u2020_.length);
      }
   }

   private static void spr_u252B__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) + 1L; a[0] = (int)v;
      if ((v >>= 32) != 0L) { long t = v += (long)a[1] & 0xFFFFFFFFL; a[1] = (int)t; v = t >> 32; }
      long t2 = v += ((long)a[2] & 0xFFFFFFFFL) + 1L; a[2] = (int)t2; v = t2 >> 32;
      if (v != 0L) sprvih.spr_u2584__u203C_(6, a, 3);
   }

   private static void spr_u25A7__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) - 1L; a[0] = (int)v;
      if ((v >>= 32) != 0L) { long t = v += (long)a[1] & 0xFFFFFFFFL; a[1] = (int)t; v = t >> 32; }
      long t2 = v += ((long)a[2] & 0xFFFFFFFFL) - 1L; a[2] = (int)t2; v = t2 >> 32;
      if (v != 0L) sprvih.spr_u00B6__u203C_(6, a, 3);
   }
}
