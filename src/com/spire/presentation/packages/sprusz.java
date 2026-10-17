package com.spire.presentation.packages;

@sprtea
public final class sprusz {
   public static final int spr_u00B6_ = 4;
   public static final int spr_u201C_ = 5;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 7;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 1;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("rjMlVe");
         case 1:
            return sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0014 \u0010g\tg1\"\u0013&\u0000+\u0001");
         case 2:
            return "LeftMargin";
         case 3:
            return "RightMargin";
         case 4:
            return sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("veLb[nrjMlVe");
         case 5:
            return sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(":2\u00014\u001c#\u0010\n\u00145\u0012.\u001b");
         default:
            return sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("jeTeP|Q+mnSjKbInhb[\u007fW+IjS~Z%");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u00145\u0012.\u001b").equals(s)) {
         return 0;
      } else if (sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("ojXn").equals(s)) {
         return 1;
      } else if ("LeftMargin".equals(s)) {
         return 2;
      } else if ("RightMargin".equals(s)) {
         return 3;
      } else if (sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u001b4\u001c#\u0010\n\u00145\u0012.\u001b").equals(s)) {
         return 4;
      } else if (sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("DJ\u007fLb[nrjMlVe").equals(s)) {
         return 5;
      } else if ("Default".equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(
            sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" )\u001e)\u001a0\u001bg'\"\u0019&\u0001.\u0003\"\".\u00113\u001dg\u001b&\u0018\"[")
         );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("rjMlVe");
         case 1:
            return sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0014 \u0010g\tg1\"\u0013&\u0000+\u0001");
         case 2:
            return "LeftMargin";
         case 3:
            return "RightMargin";
         case 4:
            return sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("veLb[nrjMlVe");
         case 5:
            return sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(":2\u00014\u001c#\u0010\n\u00145\u0012.\u001b");
         default:
            return sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("jeTeP|Q+mnSjKbInhb[\u007fW+IjS~Z%");
      }
   }
}
