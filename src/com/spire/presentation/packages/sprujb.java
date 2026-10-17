package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprujb {
   private static final int[] spr_u2018_;
   private static final int spr_u2020_ = -1;
   public static final int[] spr_u2026_;
   public static final int[] spr_u203C_ = new int[]{1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};
   private static final long spr_u201D_ = 4294967295L;
   private static final int spr_u2031_ = -1;

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      int[] aint;
      if ((aint = sprqlb.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger))[5] == -1 && sprqlb.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2026_)) {
         sprqlb.spr_u224B__u203B_/* $VF was: spr≋※ */(spr_u2026_, aint);
      }

      return aint;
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
      if ((i2 = k2 >> 32) != 0L && sprrpb.spr_u2584__u203C_/* $VF was: spr▄‼ */(6, aint1, 3) != 0 || aint1[5] == -1 && sprqlb.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2026_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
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

      if (j != 0L && sprrpb.spr_u2584__u203C_/* $VF was: spr▄‼ */(6, aint, 3) != 0 || aint[5] == -1 && sprqlb.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2026_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint);
      }
   }

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprqlb.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, aint1, aint2) != 0 || aint2[5] == -1 && sprqlb.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, spr_u2026_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint2);
      }
   }

   public static void spr_u2542__u203C_/* $VF was: spr╂‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprqlb.spr_u2555__u2042_/* $VF was: spr╕⁂ */(aint, aint1, aint2) != 0) {
         spr_u25A7__u203C_/* $VF was: spr▧‼ */(aint2);
      }
   }

   public static void spr_u2534__u203C_/* $VF was: spr┴‼ */(int[] aint, int i, int[] aint1) {
      int[] aint2 = sprqlb.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprqlb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         sprqlb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      if (sprqlb.spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint)) {
         sprqlb.spr_uFE3C__u203B_/* $VF was: spr︼※ */(aint1);
      } else {
         sprqlb.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2026_, aint, aint1);
      }
   }

   public static void spr_u222F__u203C_/* $VF was: spr∯‼ */(int[] aint, int[] aint1, int[] aint2) {
      if (sprrpb.spr_u2580__u203C_/* $VF was: spr▀‼ */(12, aint, aint1, aint2) != 0 && sprrpb.spr_u2551__u203C_/* $VF was: spr║‼ */(spr_u2018_.length, spr_u2018_, aint2) != 0) {
         sprrpb.spr_u00B6__u203C_/* $VF was: spr¶‼ */(12, aint2, spr_u2018_.length);
      }
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      int[] aint2 = sprqlb.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprqlb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   public static void spr_u258D__u203C_/* $VF was: spr▍‼ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3;
      int[] aint4 = aint3 = sprqlb.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprqlb.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint4, aint2);
   }

   public static void spr_u258E__u203B_/* $VF was: spr▎※ */(int[] aint, int[] aint1) {
      if ((aint[0] & 1) == 0) {
         sprrpb.spr_u2444__u203C_/* $VF was: spr⑄‼ */(6, aint, 0, aint1);
      } else {
         int i = sprqlb.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, spr_u2026_, aint1);
         sprrpb.spr_u2505__u2042_/* $VF was: spr┅⁂ */(6, aint1, i);
      }
   }

   public static void spr_u2512__u203C_/* $VF was: spr┒‼ */(int[] aint, int[] aint1) {
      if (sprrpb.spr_u3181__u203B_/* $VF was: sprㆁ※ */(6, aint, aint1) != 0 || aint1[5] == -1 && sprqlb.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2026_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u253A__u203C_/* $VF was: spr┺‼ */(int[] aint, int[] aint1) {
      if (sprrpb.spr_u2526__u203C_/* $VF was: spr┦‼ */(6, aint, 0, aint1) != 0 || aint1[5] == -1 && sprqlb.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2026_)) {
         spr_u252B__u203C_/* $VF was: spr┫‼ */(aint1);
      }
   }

   public static void spr_u25A9__u203B_/* $VF was: spr▩※ */(int[] aint, int[] aint1, int[] aint2) {
      if ((sprrpb.spr_u2102__u203B_/* $VF was: sprℂ※ */(12, aint, aint1, aint2) != 0 || aint2[11] == -1 && sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint2, spr_u203C_))
         && sprrpb.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u2018_.length, spr_u2018_, aint2) != 0) {
         sprrpb.spr_u2584__u203C_/* $VF was: spr▄‼ */(12, aint2, spr_u2018_.length);
      }
   }

   public static void spr_u2593__u203C_/* $VF was: spr▓‼ */(int[] aint, int[] aint1, int[] aint2) {
      if ((sprqlb.spr_u2513__u2042_/* $VF was: spr┓⁂ */(aint, aint1, aint2) != 0 || aint2[11] == -1 && sprrpb.spr_u00A7__u203C_/* $VF was: spr§‼ */(12, aint2, spr_u203C_))
         && sprrpb.spr_u252E__u203C_/* $VF was: spr┮‼ */(spr_u2018_.length, spr_u2018_, aint2) != 0) {
         sprrpb.spr_u2584__u203C_/* $VF was: spr▄‼ */(12, aint2, spr_u2018_.length);
      }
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
      spr_u2026_ = aint;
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
      spr_u2018_ = aint;
   }

   private static void spr_u252B__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) + 1L; a[0] = (int)v;
      if ((v >>= 32) != 0L) { long t = v += (long)a[1] & 0xFFFFFFFFL; a[1] = (int)t; v = t >> 32; }
      long t2 = v += ((long)a[2] & 0xFFFFFFFFL) + 1L; a[2] = (int)t2; v = t2 >> 32;
      if (v != 0L) sprrpb.spr_u2584__u203C_(6, a, 3);
   }

   private static void spr_u25A7__u203C_(int[] a) {
      long v = ((long)a[0] & 0xFFFFFFFFL) - 1L; a[0] = (int)v;
      if ((v >>= 32) != 0L) { long t = v += (long)a[1] & 0xFFFFFFFFL; a[1] = (int)t; v = t >> 32; }
      long t2 = v += ((long)a[2] & 0xFFFFFFFFL) - 1L; a[2] = (int)t2; v = t2 >> 32;
      if (v != 0L) sprrpb.spr_u00B6__u203C_(6, a, 3);
   }
}
