package com.spire.presentation.packages;

public final class sprxbaa {
   public static final int spr_u00B6_ = 0;
   public static final int spr_u201C_ = -1;
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 7;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 5;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = 0;
      aint[2] = 1;
      aint[3] = 2;
      aint[4] = 3;
      aint[5] = 4;
      aint[6] = 5;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -1:

            return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v|IsS{[D^~Jw");
         case 0:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cpChncGbCt");
         case 1:
            return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("][vww^vZ`");
         case 2:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cpCh`iIrCt");
         case 3:
            return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("][vy}PfZ`");
         case 4:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@OtUrvgAcncGbCt");
         case 5:
            return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("TV`LfosXwy}PfZ`");
         default:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("SHmHiQh\u0006NCgBcTR_vC&PgJsC(");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v|IsS{[D^~Jw").equals(s)) {
         return -1;
      } else if (spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cpChncGbCt").equals(s)) {
         return 0;
      } else if (sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("][vww^vZ`").equals(s)) {
         return 1;
      } else if (spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cpCh`iIrCt").equals(s)) {
         return 2;
      } else if (sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("][vy}PfZ`").equals(s)) {
         return 3;
      } else if (spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@OtUrvgAcncGbCt").equals(s)) {
         return 4;
      } else if (sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("TV`LfosXwy}PfZ`").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("shMhIqH&ncGbCtr\u007fVc\u0006hGkC("));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case -1:

            return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v|IsS{[D^~Jw");
         case 0:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cpChncGbCt");
         case 1:
            return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("][vww^vZ`");
         case 2:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cpCh`iIrCt");
         case 3:
            return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("][vy}PfZ`");
         case 4:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@OtUrvgAcncGbCt");
         case 5:
            return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("TV`LfosXwy}PfZ`");
         default:
            return spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("SHmHiQh\u0006NCgBcTR_vC&PgJsC(");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 1;
      int l1 = 2 << 3 ^ 2;
      int i2 = (3 ^ 5) << 4 ^ 3;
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
}
