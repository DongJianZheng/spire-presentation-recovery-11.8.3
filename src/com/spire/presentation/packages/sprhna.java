package com.spire.presentation.packages;

public final class sprhna {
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

   public static int spr_u257A__u2021_/* $VF was: spr╺‡ */(long i) {
      int j = 0;

      for (long k = i; k != 0L; i = k) {
         k = i >>> 1;
         j++;
      }

      return j - 1;
   }

   public static int spr_u2447__u2020_/* $VF was: spr⑇† */(long i, int j) {
      long k = i;
      if (j == 0) {
         System.err.println(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aJ-W-\u0002\u007fL0\u0018=]\u007f\\6N6\\:\\\u007fZ&\u0018o"));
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

   public static int spr_u257D__u2020_/* $VF was: spr╽† */(int i, int j) {
      return i ^ j;
   }

   public static int spr_u252F__u2021_/* $VF was: spr┯‡ */(int i) {
      int j = -1;

      for (int k = i; k != 0; i = k) {
         k = i >>> 1;
         j++;
      }

      return j;
   }

   public static int spr_u2026__u2020_/* $VF was: spr…† */(int i) {
      if (i < 0) {
         System.err.println(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0000\tH(\r\u000b\u001a\t\rL\u0001\u001fH\u0002\r\u000b\t\u0018\u0001\u001a\r"));
         return 0;
      }

      if (i > 31) {
         System.err.println(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("l7]\u007f|:_-]:\u00186K\u007fU0J:\u0018+P:V\u007f\u000bn"));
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

   public static int spr_u2501__u2020_/* $VF was: spr━† */(int i, int j) {
      int k = i;
      if (j == 0) {
         System.err.println(sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u001e\u001a\u0003\u001aVH\u0018\u0007L\n\tH\b\u0001\u001a\u0001\b\r\bH\u000e\u0011LX"));
         return 0;
      }

      int l = k;

      while (spr_u252F__u2021_/* $VF was: spr┯‡ */(l) >= spr_u252F__u2021_/* $VF was: spr┯‡ */(j)) {
         l = k ^= j << spr_u252F__u2021_/* $VF was: spr┯‡ */(k) - spr_u252F__u2021_/* $VF was: spr┯‡ */(j);
      }

      return k;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3;
      int k1 = (2 ^ 5) << 4 ^ 4 << 1;
      int l1 = 2 << 3 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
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
}
