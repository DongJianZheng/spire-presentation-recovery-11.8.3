package com.spire.presentation.packages;

public final class sprnmy {
   public static final int spr_u203C_ = 254;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 254;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014F6O1W5");
         case 254:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("hiHc");
         default:
            return sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("v>H>L'Mpa<J `?N Q5P#J?MpU1O%F~");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("BC`JgRc").equals(s)) {
         return 0;
      } else if (sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("m?M5").equals(s)) {
         return 254;
      } else {
         throw new IllegalArgumentException(spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("SHmHiQh\u0006DJoVEIkVtCuUoIh\u0006hGkC("));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 1;
      int l1 = 4 << 3 ^ 4;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014F6O1W5");
         case 254:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("hiHc");
         default:
            return sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("v>H>L'Mpa<J `?N Q5P#J?MpU1O%F~");
      }
   }
}
