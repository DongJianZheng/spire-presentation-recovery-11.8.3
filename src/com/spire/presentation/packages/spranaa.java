package com.spire.presentation.packages;

public final class spranaa {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 3;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Default".equals(s)) {
         return 0;
      } else if (sprcvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("tpBepbXp").equals(s)) {
         return 1;
      } else if (sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\b\u001a\u0017\u001b\u0002\u000f4\u0014\u0015\u001e\u0017\u0003").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprcvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u007fZ\u007f^f_1w~_eehAtyx_e\u0011\u007fP|T?"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u0016\u0014\u0003&\u0004\u000e\u0016");
         case 2:
            return sprcvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("R^|A}TibrCxAe");
         default:
            return sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"\t\u001c\t\u0018\u0010\u0019G1\b\u0019\u0013#\u001e\u0007\u0002?\u000e\u0019\u0013W\u0011\u0016\u000b\u0002\u0002Y"
            );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprcvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("tpBepbXp");
         case 2:
            return sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\b\u001a\u0017\u001b\u0002\u000f4\u0014\u0015\u001e\u0017\u0003");
         default:
            return sprcvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("D_z_~F\u007f\u0011W^\u007fEEHaTYX\u007fE1Gp]dT?");
      }
   }
}
