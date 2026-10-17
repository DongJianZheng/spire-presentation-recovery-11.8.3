package com.spire.presentation.packages;

@sprtea
public final class sprymaa {
   public static final int spr_u2018_ = -8;
   public static final int spr_u2020_ = -4;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = -16;
   public static final int spr_u2031_ = -12;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = -4;
      aint[2] = -8;
      aint[3] = -12;
      aint[4] = -16;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -16:

            return sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0007X\u0001E\u0016I");
         case -12:
            return sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("[@aGvK");
         case -8:
            return "Right";
         case -4:
            return sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("1I\u001cX\u0017^");
         case 0:
            return "Left";
         default:
            return sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("{|E|Ae@2h`O\u007fKZA`GhA|ZsBSB{I|\u000edO~[w\u0000");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case -16:

            return sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0007X\u0001E\u0016I");
         case -12:
            return sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("[@aGvK");
         case -8:
            return "Right";
         case -4:
            return sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("1I\u001cX\u0017^");
         case 0:
            return "Left";
         default:
            return sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("{|E|Ae@2h`O\u007fKZA`GhA|ZsBSB{I|\u000edO~[w\u0000");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Left".equals(s)) {
         return 0;
      } else if (sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("1I\u001cX\u0017^").equals(s)) {
         return -4;
      } else if ("Right".equals(s)) {
         return -8;
      } else if (sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("[@aGvK").equals(s)) {
         return -12;
      } else if (sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0007X\u0001E\u0016I").equals(s)) {
         return -16;
      } else {
         throw new IllegalArgumentException(sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("G@y@}Y|\u000eT\\sCwf}\\{T}@fO~o~Gu@2@sCw\u0000"));
      }
   }
}
