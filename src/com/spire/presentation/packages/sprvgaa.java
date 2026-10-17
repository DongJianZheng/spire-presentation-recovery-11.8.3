package com.spire.presentation.packages;

public final class sprvgaa {
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 0;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return sprtmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I#`.h/");
         case 2:
            return "Bottom";
         default:
            return spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Duzu~l\u007f;G~coxxpwPwx|\u007fvtue;gz}nt5");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return sprtmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I#`.h/");
         case 2:
            return "Bottom";
         default:
            return spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Duzu~l\u007f;G~coxxpwPwx|\u007fvtue;gz}nt5");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Top".equals(s)) {
         return 0;
      } else if (sprtmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I#`.h/").equals(s)) {
         return 1;
      } else if ("Bottom".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u007fp\u007ftfu1Mtierrz}Z}rvu|~\u007fo1upvt5"));
      }
   }
}
