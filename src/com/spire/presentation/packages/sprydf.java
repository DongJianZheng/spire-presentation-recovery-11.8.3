package com.spire.presentation.packages;

public final class sprydf {
   public static String spr_u2511__u2020_/* $VF was: spr┑† */(int[] aint) {
      return sprnwe.spr_u252A__u201D_/* $VF was: spr┪” */(sprbaf.spr_u322C__u20DD__u2046_/* $VF was: spr㈬⃝⁆ */(aint));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 5;
      int k1 = 1 << 3;
      int l1 = 4 << 4;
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

   public static void spr_u322F__u20E0__u201D_/* $VF was: spr㈯⃠” */(int[] aint, int i) {
      int j;
      for (int k = j = aint.length - 1; k >= 0; k = j) {
         aint[j--] = i;
      }
   }

   public static String spr_u2545__u2020_/* $VF was: spr╅† */(int[] aint) {
      String s = "";

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(aint[i]);
         i++;
         s = stringbuilder.append(" ").toString();
      }

      return s;
   }

   public static int[] spr_u25A0__u2020_/* $VF was: spr■† */(int[] aint, int i, int j) {
      int[] aint2 = new int[j - i];
      boolean flag = true;
      int[] aint1 = aint2;
      System.arraycopy(aint, i, aint1, 0, j - i);
      return aint1;
   }

   public static void spr_u2520__u2021_/* $VF was: spr┠‡ */(int[] aint, int i, int j) {
      if (j > i) {
         int k = spr_u2339__u2020_/* $VF was: spr⌹† */(aint, i, j, j);
         spr_u2520__u2021_/* $VF was: spr┠‡ */(aint, i, k - 1);
         spr_u2520__u2021_/* $VF was: spr┠‡ */(aint, k + 1, j);
      }
   }

   public static void spr_u257C__u2020_/* $VF was: spr╼† */(int[] aint) {
      spr_u2520__u2021_/* $VF was: spr┠‡ */(aint, 0, aint.length - 1);
   }

   public static boolean spr_u2529__u2020_/* $VF was: spr┩† */(int[] aint, int[] aint1) {
      if (aint.length != aint1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = aint.length - 1; j >= 0; j = i) {
         boolean flag1 = flag & aint[i] == aint1[i];
         i--;
         flag = flag1;
      }

      return flag;
   }

   public static int[] spr_u2247__u2021_/* $VF was: spr≇‡ */(int[] aint) {
      int[] aint2 = new int[aint.length];
      boolean flag = true;
      int[] aint1 = aint2;
      System.arraycopy(aint, 0, aint1, 0, aint.length);
      return aint1;
   }
   private static int spr_u2339__u2020_/* $VF was: spr⌹† */(int[] arg0, int arg1, int arg2, int arg3) {
      int var4 = arg0[arg3];
      arg0[arg3] = arg0[arg2];
      arg0[arg2] = var4;
      int var5 = arg1;

      int var6;
      for (int var10000 = var6 = arg1; var10000 < arg2; var10000 = ++var6) {
         if (arg0[var6] <= var4) {
            int var7 = arg0[var5];
            arg0[var5] = arg0[var6];
            var5++;
            arg0[var6] = var7;
         }
      }

      var6 = arg0[var5];
      arg0[var5] = arg0[arg2];
      arg0[arg2] = var6;
      return var5;
   }
}
