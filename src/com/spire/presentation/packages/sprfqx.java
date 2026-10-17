package com.spire.presentation.packages;

@sprtea
public final class sprfqx {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 3;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u001b<\u0002");
         case 1:
            return spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\b_\u000f");
         case 2:
            return sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("?%\u000f\"\u001a5\u001c");
         case 3:
            return spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0006]\f");
         default:
            return sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";>\u0005>\u0001'\u0000p><\u000f3\u000b8\u0001<\n5\u001c\u0003\u0007*\u000b\u0000\u001e$N&\u000f<\u001b5@");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u001c_\u0005");
         case 1:
            return sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u000f<\b");
         case 2:
            return spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("8F\bA\u001dV\u001b");
         case 3:
            return sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0001>\u000b");
         default:
            return spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<]\u0002]\u0006D\u0007\u00139_\bP\f[\u0006_\rV\u001b`\u0000I\fc\u0019GIE\b_\u001cVG");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u001b<\u0002").equals(s)) {
         return 0;
      } else if (spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\b_\u000f").equals(s)) {
         return 1;
      } else if (sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("?%\u000f\"\u001a5\u001c").equals(s)) {
         return 2;
      } else if (spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0006]\f").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(
            sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0000;\u0000?\u0019>N\u0000\u00021\r5\u0006?\u00024\u000b\"=9\u00145> \u001ap\u00001\u00035@")
         );
      }
   }
}
