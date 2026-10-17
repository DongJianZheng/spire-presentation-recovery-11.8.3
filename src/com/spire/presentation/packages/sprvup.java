package com.spire.presentation.packages;

@sprtea
public final class sprvup {
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 4;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u001b:");
         case 1:
            return sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b`&k:k&");
         case 2:
            return sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u000e9\u0005\u000b\u001f9\u0010=");
         case 3:
            return sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("M/w)");
         default:
            return sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u00123\u00127\u000b6\\\u001b\u00134\u0013*17\u0018=\u0010x\n9\u0010-\u0019v");
      }
   }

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

            return sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010i ");
         case 1:
            return sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0012<\u0019 \u0019<");
         case 2:
            return sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005|#w\u0011m#b'");
         case 3:
            return sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("?5\u00053");
         default:
            return sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017`)`-y,.\u0001a.a0C-j'bbx#b7kl");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u001b:").equals(s)) {
         return 0;
      } else if (sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b`&k:k&").equals(s)) {
         return 1;
      } else if (sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u000e9\u0005\u000b\u001f9\u0010=").equals(s)) {
         return 2;
      } else if (sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("M/w)").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */(")6\u00176\u0013/\u0012x?7\u00107\u000e\u0015\u0013<\u00194\\6\u001d5\u0019v"));
      }
   }
}
