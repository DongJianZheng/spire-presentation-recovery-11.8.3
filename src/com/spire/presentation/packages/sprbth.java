package com.spire.presentation.packages;


import com.spire.presentation.packages.sprmeh;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqlh;
import com.spire.presentation.packages.sprvih;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprbth {
   private static final int[] spr_u2020_;
   public static final int[] spr_u2026_;
   private static final int spr_u203C_ = 19;
   private static final long spr_u201D_ = 4294967295L;
   private static final int spr_u2031_ = Integer.MAX_VALUE;

   public static void spr_u2584__u203B_/* $VF was: spr▄※ */(int[] aint, int[] aint1) {
      int i = aint[7];
      sprvih.spr_u232E__u203C_/* $VF was: spr⌮‼ */(8, aint, 8, i, aint1, 0);
      int j = sprmeh.spr_u2328__u203B_/* $VF was: spr⌨※ */(19, aint, aint1) << 1;
      int k = aint1[7];
      j += (k >>> 31) - (i >>> 31);
      int l;
      k = (l = k & 2147483647) + sprvih.spr_u2594__u203C_/* $VF was: spr▔‼ */(7, j * 19, aint1);
      aint1[7] = k;
      if (sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2026_)) {
         spr_u2585__u203B_/* $VF was: spr▅※ */(aint1);
      }
   }

   public static void spr_u2013__u2030_/* $VF was: spr–‰ */(int i, int[] aint) {
      int j = aint[7];
      int k = i << 1 | j >>> 31;
      int l;
      j = (l = j & 2147483647) + sprvih.spr_u2594__u203C_/* $VF was: spr▔‼ */(7, k * 19, aint);
      aint[7] = j;
      if (sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint, spr_u2026_)) {
         spr_u2585__u203B_/* $VF was: spr▅※ */(aint);
      }
   }

   public static void spr_u2512__u203C_/* $VF was: spr┒‼ */(int[] aint, int[] aint1) {
      sprvih.spr_u3181__u203B_/* $VF was: sprㆁ※ */(8, aint, aint1);
      if (sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2026_)) {
         spr_u2585__u203B_/* $VF was: spr▅※ */(aint1);
      }
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      int[] aint2 = sprmeh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprmeh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   public static void spr_u2593__u203C_/* $VF was: spr▓‼ */(int[] aint, int[] aint1, int[] aint2) {
      sprmeh.spr_u2513__u2042_/* $VF was: spr┓⁂ */(aint, aint1, aint2);
      if (sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(16, aint2, spr_u2020_)) {
         spr_u2158__u203B_/* $VF was: spr⅘※ */(aint2);
      }
   }

   public static void spr_u2531__u233B_/* $VF was: spr┱⌻ */(SecureRandom securerandom, int[] aint) {
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;

      do {
         securerandom.nextBytes(abyte);
         sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte, 0, aint, 0, 8);
         aint[7] &= Integer.MAX_VALUE;
      } while (0 == sprvih.spr_u2103__u2339_/* $VF was: spr℃⌹ */(8, aint, spr_u2026_));
   }

   public static void spr_u21AE__u233A_/* $VF was: spr↮⌺ */(int[] aint, int[] aint1) {
      sprqlh.spr_u2021__u233A_/* $VF was: spr‡⌺ */(spr_u2026_, aint, aint1);
   }

   public static void spr_u2515__u233C_/* $VF was: spr┕⌼ */(SecureRandom securerandom, int[] aint) {
      do {
         spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      } while (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint));
   }

   public static void spr_u222F__u203C_(int[] arg0, int[] arg1, int[] arg2) {
      int recoveredValue0 = com.spire.presentation.packages.sprvih.spr_u2580__u203C_((int)(16), (int[])(arg0), (int[])(arg1), (int[])(arg2));
      if (recoveredValue0 == 0) {
         return;
      } else {
         int recoveredValue1 = com.spire.presentation.packages.sprbth.spr_u25A6__u203C_((int[])(arg2));
         return;
      }
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      if (0 != spr_u2526__u2042_/* $VF was: spr┦⁂ */(aint)) {
         sprmeh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2026_, spr_u2026_, aint1);
      } else {
         sprmeh.spr_u2555__u2042_/* $VF was: spr╕⁂ */(spr_u2026_, aint, aint1);
      }
   }

   public static void spr_u25A9__u203B_/* $VF was: spr▩※ */(int[] aint, int[] aint1, int[] aint2) {
      sprvih.spr_u2102__u203B_/* $VF was: sprℂ※ */(16, aint, aint1, aint2);
      if (sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(16, aint2, spr_u2020_)) {
         spr_u2158__u203B_/* $VF was: spr⅘※ */(aint2);
      }
   }

   public static int spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i = 0;

      int j;
      for (int k = j = 0; k < 8; k = j) {
         i |= aint[j++];
      }

      return (i >>> 1 | i & 1) - 1 >> 31;
   }

   public static void spr_u258D__u203C_/* $VF was: spr▍‼ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3;
      int[] aint4 = aint3 = sprmeh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprmeh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint4, aint2);
   }

   public static void spr_u258E__u203B_/* $VF was: spr▎※ */(int[] aint, int[] aint1) {
      if ((aint[0] & 1) == 0) {
         sprvih.spr_u2444__u203C_/* $VF was: spr⑄‼ */(8, aint, 0, aint1);
      } else {
         sprmeh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, spr_u2026_, aint1);
         sprvih.spr_u2505__u2042_/* $VF was: spr┅⁂ */(8, aint1, 0);
      }
   }

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      int[] aint;
      for (int[] aint1 = aint = sprmeh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger); sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2026_); aint1 = aint) {
         sprmeh.spr_u224B__u203B_/* $VF was: spr≋※ */(spr_u2026_, aint);
      }

      return aint;
   }

   public static void spr_u2542__u203C_(int[] arg0, int[] arg1, int[] arg2) {
      int recoveredValue0 = com.spire.presentation.packages.sprmeh.spr_u2555__u2042_((int[])(arg0), (int[])(arg1), (int[])(arg2));
      if (recoveredValue0 == 0) {
         return;
      } else {
         int recoveredValue1 = com.spire.presentation.packages.sprbth.spr_u2591__u203C_((int[])(arg2));
         return;
      }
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

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      sprmeh.spr_u2247__u203B_/* $VF was: spr≇※ */(aint, aint1, aint2);
      if (sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint2, spr_u2026_)) {
         spr_u2585__u203B_/* $VF was: spr▅※ */(aint2);
      }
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
      spr_u2026_ = aint;
      aint = new int[16];
      flag = true;
      aint[0] = 361;
      aint[1] = 0;
      aint[2] = 0;
      aint[3] = 0;
      aint[4] = 0;
      aint[5] = 0;
      aint[6] = 0;
      aint[7] = 0;
      aint[8] = -19;
      aint[9] = -1;
      aint[10] = -1;
      aint[11] = -1;
      aint[12] = -1;
      aint[13] = -1;
      aint[14] = -1;
      aint[15] = 1073741823;
      spr_u2020_ = aint;
   }

   public static void spr_u253A__u203C_/* $VF was: spr┺‼ */(int[] aint, int[] aint1) {
      sprvih.spr_u2526__u203C_/* $VF was: spr┦‼ */(8, aint, 0, aint1);
      if (sprmeh.spr_uFE3B__u203B_/* $VF was: spr︻※ */(aint1, spr_u2026_)) {
         spr_u2585__u203B_/* $VF was: spr▅※ */(aint1);
      }
   }

   private static int spr_u2585__u203B_(int[] arg0) {
      long var1 = ((long)arg0[0] & 4294967295L) + 19L;
      arg0[0] = (int)var1;
      if ((var1 = var1 >> 32) != 0L) {
         var1 = (long)sprvih.spr_u2584__u203C_(7, arg0, 1);
      }

      var1 += ((long)arg0[7] & 4294967295L) - 2147483648L;
      arg0[7] = (int)var1;
      long var5;
      return (int)(var5 = var1 >> 32);
   }

   private static /* synthetic */ int spr_u2158__u203B_(int[] arg0) {
        long l = ((long)arg0[0] & 0xFFFFFFFFL) - ((long)spr_u2020_[0] & 0xFFFFFFFFL);
        arg0[0] = (int)l;
        if ((l >>= 32) != 0L) {
            l = sprvih.spr_u00B6__u203C_((int)8, (int[])arg0, (int)1);
        }
        long l2 = l += ((long)arg0[8] & 0xFFFFFFFFL) + 19L;
        arg0[8] = (int)l2;
        l = l2 >> 32;
        if (l != 0L) {
            l = sprvih.spr_u2584__u203C_((int)15, (int[])arg0, (int)9);
        }
        long l3 = l += ((long)arg0[15] & 0xFFFFFFFFL) - ((long)(spr_u2020_[15] + 1) & 0xFFFFFFFFL);
        arg0[15] = (int)l3;
        l = l3 >> 32;
        return (int)l;
    }

   private static int spr_u2591__u203C_(int[] arg0) {
      int recoveredValue0 = arg0[0];
      long recoveredValue1 = (long)(recoveredValue0);
      long recoveredValue2 = (recoveredValue1 & 4294967295L);
      long recoveredValue3 = (recoveredValue2 - 19L);
      long recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue4);
      arg0[0] = recoveredValue5;
      long recoveredValue6 = (recoveredValue4 >> 32);
      long recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue6 > 0L ? 1 : recoveredValue6 == 0L ? 0 : -1);
      if (recoveredValue8 == 0) {
         int recoveredValue9 = arg0[7];
         long recoveredValue10 = (long)(recoveredValue9);
         long recoveredValue11 = (recoveredValue10 & 4294967295L);
         long recoveredValue12 = (recoveredValue11 + 2147483648L);
         long recoveredValue13 = (recoveredValue7 + recoveredValue12);
         long recoveredValue14 = recoveredValue13;
         int recoveredValue15 = (int)(recoveredValue14);
         arg0[7] = recoveredValue15;
         long recoveredValue16 = (recoveredValue14 >> 32);
         long recoveredValue17 = recoveredValue16;
         int recoveredValue18 = (int)(recoveredValue16);
         return (int)(recoveredValue18);
      } else {
         int recoveredValue19 = com.spire.presentation.packages.sprvih.spr_u00B6__u203C_((int)(7), (int[])(arg0), (int)(1));
         long recoveredValue20 = (long)(recoveredValue19);
         long recoveredValue21 = recoveredValue20;
         int recoveredValue22 = arg0[7];
         long recoveredValue23 = (long)(recoveredValue22);
         long recoveredValue24 = (recoveredValue23 & 4294967295L);
         long recoveredValue25 = (recoveredValue24 + 2147483648L);
         long recoveredValue26 = (recoveredValue21 + recoveredValue25);
         long recoveredValue27 = recoveredValue26;
         int recoveredValue28 = (int)(recoveredValue27);
         arg0[7] = recoveredValue28;
         long recoveredValue29 = (recoveredValue27 >> 32);
         long recoveredValue30 = recoveredValue29;
         int recoveredValue31 = (int)(recoveredValue29);
         return (int)(recoveredValue31);
      }
   }

   private static int spr_u25A6__u203C_(int[] arg0) {
      int recoveredValue0 = arg0[0];
      long recoveredValue1 = (long)(recoveredValue0);
      long recoveredValue2 = (recoveredValue1 & 4294967295L);
      int[] recoveredValue3 = com.spire.presentation.packages.sprbth.spr_u2020_;
      int recoveredValue4 = recoveredValue3[0];
      long recoveredValue5 = (long)(recoveredValue4);
      long recoveredValue6 = (recoveredValue5 & 4294967295L);
      long recoveredValue7 = (recoveredValue2 + recoveredValue6);
      long recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (int)(recoveredValue8);
      arg0[0] = recoveredValue9;
      long recoveredValue10 = (recoveredValue8 >> 32);
      long recoveredValue11 = recoveredValue10;
      int recoveredValue12 = (recoveredValue10 > 0L ? 1 : recoveredValue10 == 0L ? 0 : -1);
      if (recoveredValue12 == 0) {
         int recoveredValue13 = arg0[8];
         long recoveredValue14 = (long)(recoveredValue13);
         long recoveredValue15 = (recoveredValue14 & 4294967295L);
         long recoveredValue16 = (recoveredValue15 - 19L);
         long recoveredValue17 = (recoveredValue11 + recoveredValue16);
         long recoveredValue18 = recoveredValue17;
         int recoveredValue19 = (int)(recoveredValue18);
         arg0[8] = recoveredValue19;
         long recoveredValue20 = (recoveredValue18 >> 32);
         long recoveredValue21 = recoveredValue20;
         int recoveredValue22 = (recoveredValue20 > 0L ? 1 : recoveredValue20 == 0L ? 0 : -1);
         if (recoveredValue22 == 0) {
            int recoveredValue23 = arg0[15];
            long recoveredValue24 = (long)(recoveredValue23);
            long recoveredValue25 = (recoveredValue24 & 4294967295L);
            int[] recoveredValue26 = com.spire.presentation.packages.sprbth.spr_u2020_;
            int recoveredValue27 = recoveredValue26[15];
            int recoveredValue28 = (recoveredValue27 + 1);
            long recoveredValue29 = (long)(recoveredValue28);
            long recoveredValue30 = (recoveredValue29 & 4294967295L);
            long recoveredValue31 = (recoveredValue25 + recoveredValue30);
            long recoveredValue32 = (recoveredValue21 + recoveredValue31);
            long recoveredValue33 = recoveredValue32;
            int recoveredValue34 = (int)(recoveredValue33);
            arg0[15] = recoveredValue34;
            long recoveredValue35 = (recoveredValue33 >> 32);
            long recoveredValue36 = recoveredValue35;
            int recoveredValue37 = (int)(recoveredValue35);
            return (int)(recoveredValue37);
         } else {
            int recoveredValue38 = com.spire.presentation.packages.sprvih.spr_u00B6__u203C_((int)(15), (int[])(arg0), (int)(9));
            long recoveredValue39 = (long)(recoveredValue38);
            long recoveredValue40 = recoveredValue39;
            int recoveredValue41 = arg0[15];
            long recoveredValue42 = (long)(recoveredValue41);
            long recoveredValue43 = (recoveredValue42 & 4294967295L);
            int[] recoveredValue44 = com.spire.presentation.packages.sprbth.spr_u2020_;
            int recoveredValue45 = recoveredValue44[15];
            int recoveredValue46 = (recoveredValue45 + 1);
            long recoveredValue47 = (long)(recoveredValue46);
            long recoveredValue48 = (recoveredValue47 & 4294967295L);
            long recoveredValue49 = (recoveredValue43 + recoveredValue48);
            long recoveredValue50 = (recoveredValue40 + recoveredValue49);
            long recoveredValue51 = recoveredValue50;
            int recoveredValue52 = (int)(recoveredValue51);
            arg0[15] = recoveredValue52;
            long recoveredValue53 = (recoveredValue51 >> 32);
            long recoveredValue54 = recoveredValue53;
            int recoveredValue55 = (int)(recoveredValue53);
            return (int)(recoveredValue55);
         }
      } else {
         int recoveredValue56 = com.spire.presentation.packages.sprvih.spr_u2584__u203C_((int)(8), (int[])(arg0), (int)(1));
         long recoveredValue57 = (long)(recoveredValue56);
         long recoveredValue58 = recoveredValue57;
         int recoveredValue59 = arg0[8];
         long recoveredValue60 = (long)(recoveredValue59);
         long recoveredValue61 = (recoveredValue60 & 4294967295L);
         long recoveredValue62 = (recoveredValue61 - 19L);
         long recoveredValue63 = (recoveredValue58 + recoveredValue62);
         long recoveredValue64 = recoveredValue63;
         int recoveredValue65 = (int)(recoveredValue64);
         arg0[8] = recoveredValue65;
         long recoveredValue66 = (recoveredValue64 >> 32);
         long recoveredValue67 = recoveredValue66;
         int recoveredValue68 = (recoveredValue66 > 0L ? 1 : recoveredValue66 == 0L ? 0 : -1);
         if (recoveredValue68 == 0) {
            int recoveredValue69 = arg0[15];
            long recoveredValue70 = (long)(recoveredValue69);
            long recoveredValue71 = (recoveredValue70 & 4294967295L);
            int[] recoveredValue72 = com.spire.presentation.packages.sprbth.spr_u2020_;
            int recoveredValue73 = recoveredValue72[15];
            int recoveredValue74 = (recoveredValue73 + 1);
            long recoveredValue75 = (long)(recoveredValue74);
            long recoveredValue76 = (recoveredValue75 & 4294967295L);
            long recoveredValue77 = (recoveredValue71 + recoveredValue76);
            long recoveredValue78 = (recoveredValue67 + recoveredValue77);
            long recoveredValue79 = recoveredValue78;
            int recoveredValue80 = (int)(recoveredValue79);
            arg0[15] = recoveredValue80;
            long recoveredValue81 = (recoveredValue79 >> 32);
            long recoveredValue82 = recoveredValue81;
            int recoveredValue83 = (int)(recoveredValue81);
            return (int)(recoveredValue83);
         } else {
            int recoveredValue84 = com.spire.presentation.packages.sprvih.spr_u00B6__u203C_((int)(15), (int[])(arg0), (int)(9));
            long recoveredValue85 = (long)(recoveredValue84);
            long recoveredValue86 = recoveredValue85;
            int recoveredValue87 = arg0[15];
            long recoveredValue88 = (long)(recoveredValue87);
            long recoveredValue89 = (recoveredValue88 & 4294967295L);
            int[] recoveredValue90 = com.spire.presentation.packages.sprbth.spr_u2020_;
            int recoveredValue91 = recoveredValue90[15];
            int recoveredValue92 = (recoveredValue91 + 1);
            long recoveredValue93 = (long)(recoveredValue92);
            long recoveredValue94 = (recoveredValue93 & 4294967295L);
            long recoveredValue95 = (recoveredValue89 + recoveredValue94);
            long recoveredValue96 = (recoveredValue86 + recoveredValue95);
            long recoveredValue97 = recoveredValue96;
            int recoveredValue98 = (int)(recoveredValue97);
            arg0[15] = recoveredValue98;
            long recoveredValue99 = (recoveredValue97 >> 32);
            long recoveredValue100 = recoveredValue99;
            int recoveredValue101 = (int)(recoveredValue99);
            return (int)(recoveredValue101);
         }
      }
   }
}
