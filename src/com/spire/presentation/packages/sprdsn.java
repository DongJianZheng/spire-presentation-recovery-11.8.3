package com.spire.presentation.packages;

@sprtea
public final class sprdsn {
   public static final int spr_u201C_ = 3;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 6;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 5;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0004A");
         case 1:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0001;");
         case 2:
            return sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#A\fV");
         case 3:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0005;");
         case 4:
            return sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0007V");
         case 5:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\r>");
         default:
            return sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<_\u0002_\u0006F\u0007\u0011 \\\bV\fw\u0006C\u0004P\u001d\u0011\u001fP\u0005D\f\u001f");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0001-");
         case 1:
            return sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0004W");
         case 2:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("&-\t:");
         case 3:
            return sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0000W");
         case 4:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u0002:");
         case 5:
            return sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\bR");
         default:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("93\u00073\u0003*\u0002}%0\r:\t\u001b\u0003/\u0001<\u0018}\u001a<\u0000(\ts");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0004A").equals(s)) {
         return 0;
      } else if (spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0001;").equals(s)) {
         return 1;
      } else if (sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#A\fV").equals(s)) {
         return 2;
      } else if (spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0005;").equals(s)) {
         return 3;
      } else if (sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0007V").equals(s)) {
         return 4;
      } else if (spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\r>").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(sprxoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0007Z\u0007^\u001e_Ix\u0004P\u000eT/^\u001b\\\bEI_\b\\\f\u001f"));
      }
   }
}
