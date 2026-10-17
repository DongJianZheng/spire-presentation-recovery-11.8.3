package com.spire.presentation.packages;

public final class sprrgf {
   public static int spr_u253F__u2021_/* $VF was: spr┿‡ */(int i, int j, int k) {
      int l = 0;
      int i1 = spr_u2501__u2020_/* $VF was: spr━† */(i, k);
      int j1;
      if ((j1 = spr_u2501__u2020_/* $VF was: spr━† */(j, k)) != 0) {
         int k1 = 1 << spr_u252F__u2021_/* $VF was: spr┯‡ */(k);

         while (i1 != 0) {
            if ((byte)(i1 & 1) == 1) {
               l ^= j1;
            }

            i1 >>>= 1;
            if ((j1 <<= 1) >= k1) {
               j1 ^= k;
            }
         }
      }

      return l;
   }

   public static int spr_u2501__u2020_/* $VF was: spr━† */(int i, int j) {
      int k = i;
      if (j == 0) {
         System.err.println(sprwlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("#P\u0014M\u0014\u0018FV\t\u0002\u0004GFF\u000fT\u000fF\u0003FF@\u001f\u0002V"));
         return 0;
      }

      int l = k;

      while (spr_u252F__u2021_/* $VF was: spr┯‡ */(l) >= spr_u252F__u2021_/* $VF was: spr┯‡ */(j)) {
         l = k ^= j << spr_u252F__u2021_/* $VF was: spr┯‡ */(k) - spr_u252F__u2021_/* $VF was: spr┯‡ */(j);
      }

      return k;
   }

   public static int spr_u2593__u2021_/* $VF was: spr▓‡ */(int i, int j) {
      int k = i;
      int l;
      int j1 = l = j;

      while (j1 != 0) {
         int i1 = spr_u2501__u2020_/* $VF was: spr━† */(k, l);
         k = l;
         j1 = l = i1;
      }

      return k;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 4;
      int k1 = 5 << 4 ^ 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 1;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static int spr_u257A__u2021_/* $VF was: spr╺‡ */(long i) {
      int j = 0;

      for (long k = i; k != 0L; i = k) {
         k = i >>> 1;
         j++;
      }

      return j - 1;
   }

   public static int spr_u252F__u2021_/* $VF was: spr┯‡ */(int i) {
      int j = -1;

      for (int k = i; k != 0; i = k) {
         k = i >>> 1;
         j++;
      }

      return j;
   }

   public static long spr_u246B__u2020_/* $VF was: spr⑫† */(int i, int j) {
      long k = 0L;
      if (j != 0) {
         long l = j & 4294967295L;

         for (int i1 = i; i1 != 0; i1 = i) {
            if ((byte)(i & 1) == 1) {
               k ^= l;
            }

            i >>>= 1;
            l <<= 1;
         }
      }

      return k;
   }

   public static int spr_u2447__u2020_/* $VF was: spr⑇† */(long i, int j) {
      long k = i;
      if (j == 0) {
         System.err.println(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0010&\r&Xt\u0016;B6\u0007t\u0006=\u0014=\u00061\u0006t\u0000-Bd"));
         return 0;
      }

      long l = j & 4294967295L;
      long k1 = k;

      while (k1 >>> 32 != 0L) {
         k1 = k ^= l << spr_u257A__u2021_/* $VF was: spr╺‡ */(k) - spr_u257A__u2021_/* $VF was: spr╺‡ */(l);
      }

      int i1;
      int j1 = i1 = (int)(k & -1L);

      while (spr_u252F__u2021_/* $VF was: spr┯‡ */(j1) >= spr_u252F__u2021_/* $VF was: spr┯‡ */(j)) {
         j1 = i1 ^= j << spr_u252F__u2021_/* $VF was: spr┯‡ */(i1) - spr_u252F__u2021_/* $VF was: spr┯‡ */(j);
      }

      return i1;
   }

   public static boolean spr_u203B__u2020_/* $VF was: spr※† */(int i) {
      if (i == 0) {
         return false;
      }

      int j = spr_u252F__u2021_/* $VF was: spr┯‡ */(i) >>> 1;
      int k = 2;

      int l;
      for (int i1 = l = 0; i1 < j; i1 = ++l) {
         if (spr_u2593__u2021_/* $VF was: spr▓‡ */((k = spr_u253F__u2021_/* $VF was: spr┿‡ */(k, k, i)) ^ 2, i) != 1) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u257D__u2020_/* $VF was: spr╽† */(int i, int j) {
      return i ^ j;
   }

   public static int spr_u2026__u2020_/* $VF was: spr…† */(int i) {
      if (i < 0) {
         System.err.println(sprwlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u000eGFf\u0003E\u0014G\u0003\u0002\u000fQFL\u0003E\u0007V\u000fT\u0003"));
         return 0;
      }

      if (i > 31) {
         System.err.println(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("6<\u0007t&1\u0005&\u00071B=\u0011t\u000f;\u00101B \n1\ftQe"));
         return 0;
      }

      if (i == 0) {
         return 1;
      }

      int j = 1 << i;
      j++;
      int k = 1 << i + 1;

      int l;
      for (int i1 = l = j; i1 < k; i1 = l) {
         if (spr_u203B__u2020_/* $VF was: spr※† */(l)) {
            return l;
         }

         l += 2;
      }

      return 0;
   }
}
