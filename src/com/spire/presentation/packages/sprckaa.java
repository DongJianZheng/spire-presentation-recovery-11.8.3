package com.spire.presentation.packages;

public final class sprckaa {
   public static final int spr_u00B6_ = 6;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 7;
   public static final int spr_u201D_ = 7;
   public static final int spr_u2031_ = 3;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Left";
         case 1:
            return sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(x\u0005i\u000eo\u000ey");
         case 2:
            return "Right";
         case 3:
            return sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("puWyYqX");
         case 4:
            return sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\no");
         case 5:
         default:
            return sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("a~_~[gZ0`qVZAc@yRyWq@y[~\u0014fU|Au\u001a");
         case 6:
            return sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\]c@");
         case 7:
            return sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0007x\no");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 6;
      aint[6] = 7;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Left";
         case 1:
            return sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(x\u0005i\u000eo\u000ey");
         case 2:
            return "Right";
         case 3:
            return sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("puWyYqX");
         case 4:
            return sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\no");
         case 5:
         default:
            return sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("a~_~[gZ0`qVZAc@yRyWq@y[~\u0014fU|Au\u001a");
         case 6:
            return sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\]c@");
         case 7:
            return sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0007x\no");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Left".equals(s)) {
         return 0;
      } else if (sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(x\u0005i\u000eo\u000ey").equals(s)) {
         return 1;
      } else if ("Right".equals(s)) {
         return 2;
      } else if (sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("puWyYqX").equals(s)) {
         return 3;
      } else if (sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\no").equals(s)) {
         return 4;
      } else if (sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\]c@").equals(s)) {
         return 6;
      } else if (sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0007x\no").equals(s)) {
         return 7;
      } else {
         throw new IllegalArgumentException(sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("EZ{Z\u007fC~\u0014DUr~eGd]v]sUd]\u007fZ0ZqYu\u001a"));
      }
   }
}
