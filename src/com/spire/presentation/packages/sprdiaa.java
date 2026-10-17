package com.spire.presentation.packages;

public final class sprdiaa {
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 5;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@sNRDV]^Z_K");
         case 1:
            return sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\iz\u007fr~uo");
         case 2:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fXLEZCJ");
         case 3:
            return "Texture";
         case 4:
            return "Color";
         default:
            return sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nuputlu;Yzxp|itnu\u007fObk~;mzwn~5");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@sNRDV]^Z_K");
         case 1:
            return sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\iz\u007fr~uo");
         case 2:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fXLEZCJ");
         case 3:
            return "Texture";
         case 4:
            return "Color";
         default:
            return sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nuputlu;Yzxp|itnu\u007fObk~;mzwn~5");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@sNRDV]^Z_K").equals(s)) {
         return 0;
      } else if (sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\iz\u007fr~uo").equals(s)) {
         return 1;
      } else if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fXLEZCJ").equals(s)) {
         return 2;
      } else if ("Texture".equals(s)) {
         return 3;
      } else if ("Color".equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nuputlu;Yzxp|itnu\u007fObk~;uzv~5"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = (2 ^ 5) << 3 ^ 4;
      int i2 = (2 ^ 5) << 4 ^ 3;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      return aint;
   }
}
