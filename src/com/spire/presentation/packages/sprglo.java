package com.spire.presentation.packages;

@sprtea
public final class sprglo {
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 4;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u000e\"\u0017");
         case 1:
            return sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0001p\u0001q\u0012f\u0000");
         case 2:
            return sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u001cs\bj\u0007j\u0010");
         case 3:
         default:
            return sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0015%\u0015!\f [\u001e\u001e\b\u0017/\u001c=[8\u001a\"\u000e+U");
         case 4:
            return sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0014-\u0014\"\u0017/\u000b=\u001e");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0011o\b");
         case 1:
            return sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u001e=\u001e<\r+\u001f");
         case 2:
            return sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0003>\u0017'\u0018'\u000f");
         case 3:
         default:
            return sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\nh\nl\u0013mDS\u0001E\bb\u0003pDu\u0005o\u0011fJ");
         case 4:
            return sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b`\u000bo\bb\u0014p\u0001");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 2;
      aint[2] = 4;
      aint[3] = 1;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u000e\"\u0017").equals(s)) {
         return 0;
      } else if (sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u001cs\bj\u0007j\u0010").equals(s)) {
         return 2;
      } else if (sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0014-\u0014\"\u0017/\u000b=\u001e").equals(s)) {
         return 4;
      } else if (sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0001p\u0001q\u0012f\u0000").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(". \u0010 \u00149\u0015n++=\"\u001a)\bn\u0015/\u0016+U"));
      }
   }
}
