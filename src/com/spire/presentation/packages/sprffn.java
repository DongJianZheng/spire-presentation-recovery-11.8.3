package com.spire.presentation.packages;

@sprtea
public final class sprffn {
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012>491");
         case 1:
            return sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("-s\u0007w\u0015w\u000bq\u0007V\u000bi\u0007k\u0016i\u001b");
         case 2:
            return sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012)\u0018)\"\t #$1$/\"#");
         case 3:
            return sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\fs\rn\u0007@\u001aq\u0010d\u0001q2w\rb\u0010`\u0011v's\u0007k\u0016");
         default:
            return sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003(=(918f\u0013>\"47%\"\u0003./%2?(1\u0000?*3\u000752?)8f ':33h");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("6m\u0010j\u0015");
         case 1:
            return sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t #$1$/\"#\u0005/:#82:?");
         case 2:
            return sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\rK\rq-s\u0007w\u0015w\u000bq\u0007");
         case 3:
            return sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f( )=#\u0013>\"47%\"\u0016$)1435%\u0003 #82");
         default:
            return sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\fn\fj\u0015kB@\u001aq\u0010d\u0001q'}\u000bv\u0016l\fb$l\u000e`#f\u0016l\rkBs\u0003i\u0017`L");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012>491").equals(s)) {
         return 0;
      } else if (sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("-s\u0007w\u0015w\u000bq\u0007V\u000bi\u0007k\u0016i\u001b").equals(s)) {
         return 1;
      } else if (sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012)\u0018)\"\t #$1$/\"#").equals(s)) {
         return 2;
      } else if (sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\fs\rn\u0007@\u001aq\u0010d\u0001q2w\rb\u0010`\u0011v's\u0007k\u0016").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00138-8)!(v\u0003.2$'52\u0013>?5\"/8!\u0010/:#\u0017%\"/9(v(7+3h"));
      }
   }
}
