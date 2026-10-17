package com.spire.presentation.packages;

public final class sprclaa {
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 3;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0001m\u0010f\u0016");
         case 2:
            return sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0017g\u0013x\u001fz\u0013");
         case 3:
            return "Bottom";
         case 4:
            return sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0011w\u000b");
         default:
            return sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0018\u007f\u0018{\u0001zV@\u0013l\u0002U\u001a}\u0011z\u001bq\u0018`Vb\u0017x\u0003qX");
      }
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Top".equals(s)) {
         return 0;
      } else if (sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0001m\u0010f\u0016").equals(s)) {
         return 1;
      } else if (sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0017g\u0013x\u001fz\u0013").equals(s)) {
         return 2;
      } else if ("Bottom".equals(s)) {
         return 3;
      } else if (sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0011w\u000b").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("#z\u001dz\u0019c\u00184\"q\u000e`7x\u001fs\u0018y\u0013z\u00024\u0018u\u001bqX"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0001m\u0010f\u0016");
         case 2:
            return sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0017g\u0013x\u001fz\u0013");
         case 3:
            return "Bottom";
         case 4:
            return sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0011w\u000b");
         default:
            return sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0018\u007f\u0018{\u0001zV@\u0013l\u0002U\u001a}\u0011z\u001bq\u0018`Vb\u0017x\u0003qX");
      }
   }
}
