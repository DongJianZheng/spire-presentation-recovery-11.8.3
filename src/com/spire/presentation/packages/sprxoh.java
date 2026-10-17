package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprxoh {
   private static final int[] spr_u2018_ = new int[]{1, 0, 0, 4, -2, -1, 3, -4};
   private static final long spr_u2020_ = 4294967295L;
   private static final int spr_u2026_ = 2147483646;
   private static final int[] spr_u203C_;
   private static final int spr_u201D_ = 2147483646;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = -1;
      aint[2] = -1;
      aint[3] = -3;
      spr_u2031_ = aint;
      aint = new int[8];
      flag = true;
      aint[0] = -1;
      aint[1] = -1;
      aint[2] = -1;
      aint[3] = -5;
      aint[4] = 1;
      aint[5] = 0;
      aint[6] = -4;
      aint[7] = 3;
      spr_u203C_ = aint;
   }

   public static void spr_u258E__u203B_/* $VF was: spr▎※ */(int[] aint, int[] aint1) {
      if ((aint[0] & 1) == 0) {
         sprvih.spr_u2444__u203C_/* $VF was: spr⑄‼ */(4, aint, 0, aint1);
      } else {
         int i = sprthh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, spr_u2031_, aint1);
         sprvih.spr_u2505__u2042_/* $VF was: spr┅⁂ */(4, aint1, i);
      }
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      if (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint)) {
         sprthh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2031_, spr_u2031_, aint1);
      } else {
         sprthh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2031_, aint, aint1);
      }
   }

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      int[] aint;
      if ((aint = sprthh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger))[3] >>> 1 >= 2147483646 && sprthh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2031_)) {
         sprthh.spr_u224B__u203B_/* $VF was: spr≋※ */(spr_u2031_, aint);
      }

      return aint;
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      int[] aint2 = sprthh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprthh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   public static void spr_u253A__u203C_/* $VF was: spr┺‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u2526__u203C_/* $VF was: spr┦‼ */(4, aint, 0, aint1) != 0 || aint1[3] >>> 1 >= 2147483646 && sprthh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u2515__u233C_/* $VF was: spr┕⌼ */(SecureRandom securerandom, int[] aint) {
      do {
         spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      } while (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint));
   }

   public static void spr_u2542__u203C_/* $VF was: spr╂‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprthh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint, aint1, aint2) != 0) {
         spr_u25A7__u203C_/* $VF was: spr▧‼ */(aint2);
      }
   }

   public static void spr_u322C__u20DD__u203B_/* $VF was: spr㈬⃝※ */(int i, int[] aint) {
      int j1 = i;

      while (j1 != 0) {
         long k = i & 4294967295L;
         long j = (aint[0] & 4294967295L) + k;
         aint[0] = (int)j;
         if ((j = j >> 32) != 0L) {
            long l;
            long k1 = l = j + (aint[1] & 4294967295L);
            aint[1] = (int)l;
            j = (k1 >> 32) + (aint[2] & 4294967295L);
            aint[2] = (int)j;
            j >>= 32;
         }

         j += (aint[3] & 4294967295L) + (k << 1);
         aint[3] = (int)j;
         long i1;
         j1 = i = (int)(i1 = j >> 32);
      }

      if (aint[3] >>> 1 >= 2147483646 && sprthh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint);
      }
   }

   public static void spr_u21AE__u233A_/* $VF was: spr↮⌺ */(int[] aint, int[] aint1) {
      sprqlh.spr_u2021__u233A_/* $VF was: spr‡⌺ */(spr_u2031_, aint, aint1);
   }

   public static void spr_u2584__u203B_/* $VF was: spr▄※ */(int[] aint, int[] aint1) {
      long i = aint[0] & 4294967295L;
      long j = aint[1] & 4294967295L;
      long k = aint[2] & 4294967295L;
      long l = aint[3] & 4294967295L;
      long i1 = aint[4] & 4294967295L;
      long j1 = aint[5] & 4294967295L;
      long k1 = aint[6] & 4294967295L;
      long l1 = aint[7] & 4294967295L;
      l += l1;
      k1 += l1 << 1;
      k += k1;
      j1 += k1 << 1;
      j += j1;
      i1 += j1 << 1;
      i += i1;
      l += i1 << 1;
      aint1[0] = (int)i;
      j += i >>> 32;
      aint1[1] = (int)j;
      k += j >>> 32;
      aint1[2] = (int)k;
      l += k >>> 32;
      aint1[3] = (int)l;
      spr_u322C__u20DD__u203B_/* $VF was: spr㈬⃝※ */((int)(l >>> 32), aint1);
   }

   public static void spr_u25A9__u203B_/* $VF was: spr▩※ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprmeh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, aint1, aint2) != 0 || aint2[7] >>> 1 >= 2147483646 && sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, spr_u2018_)) {
         sprvih.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u203C_.length, spr_u203C_, aint2);
      }
   }

   public static void spr_u2512__u203C_/* $VF was: spr┒‼ */(int[] aint, int[] aint1) {
      if (sprvih.spr_u3181__u203B_/* $VF was: sprㆁ※ */(4, aint, aint1) != 0 || aint1[3] >>> 1 >= 2147483646 && sprthh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u2593__u203C_/* $VF was: spr▓‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprthh.spr_u2513__u2042_/* $VF was: spr┓⁂ */(aint, aint1, aint2) != 0 || aint2[7] >>> 1 >= 2147483646 && sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, spr_u2018_)) {
         sprvih.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u203C_.length, spr_u203C_, aint2);
      }
   }

   public static void spr_u2531__u233B_/* $VF was: spr┱⌻ */(SecureRandom securerandom, int[] aint) {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;

      do {
         securerandom.nextBytes(abyte);
         sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte, 0, aint, 0, 4);
      } while (0 == sprvih.spr_u2103__u2339_/* $VF was: spr℃⌹ */(4, aint, spr_u2031_));
   }

   public static int spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i = 0;

      int j;
      for (int k = j = 0; k < 4; k = j) {
         i |= aint[j++];
      }

      return (i >>> 1 | i & 1) - 1 >> 31;
   }

   public static void spr_u222F__u203C_/* $VF was: spr∯‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprvih.spr_u2580__u203C_/* $VF was: spr▀‼ */(10, aint, aint1, aint2) != 0) {
         sprvih.spr_u2551__u203C_/* $VF was: spr║‼ */(spr_u203C_.length, spr_u203C_, aint2);
      }
   }

   public static void spr_u2534__u203C_/* $VF was: spr┴‼ */(int[] aint, int i, int[] aint1) {
      int[] aint2 = sprthh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprthh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         sprthh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprthh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, aint1, aint2) != 0 || aint2[3] >>> 1 >= 2147483646 && sprthh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, spr_u2031_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint2);
      }
   }

   public static void spr_u258D__u203C_/* $VF was: spr▍‼ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3;
      int[] aint4 = aint3 = sprthh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprthh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint4, aint2);
   }

   private static void spr_u252B__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) + 1L; a[0] = (int)v;
      if ((v >>= 32) != 0L) { a[1] = (int)(v += (long)a[1] & 0xFFFFFFFFL); v >>= 32; a[2] = (int)(v += (long)a[2] & 0xFFFFFFFFL); v >>= 32; }
      a[3] = (int)(v += ((long)a[3] & 0xFFFFFFFFL) + 2L);
   }

   private static void spr_u25A7__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) - 1L; a[0] = (int)v;
      if ((v >>= 32) != 0L) { a[1] = (int)(v += (long)a[1] & 0xFFFFFFFFL); v >>= 32; a[2] = (int)(v += (long)a[2] & 0xFFFFFFFFL); v >>= 32; }
      a[3] = (int)(v += ((long)a[3] & 0xFFFFFFFFL) - 2L);
   }
}
