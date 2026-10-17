package com.spire.presentation.packages;

@sprtea
public final class sprxvz {
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\b:\u0002");
         case 1:
            return sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("xgMiAr");
         default:
            return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0001\t?\t;\u0010:G\u0010\b7\u00129\u0002:\u0013\u001b\u00171\u00155\u0013=\b:3-\u00171G\"\u00068\u00121I"
            );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("ziZc");
         case 1:
            return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0006-\b!\u0013");
         default:
            return sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("ah_h[qZ&piWsYcZr{vQtUr]iZRMvQ&BgXsQ(");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\b:\u0002").equals(s)) {
         return 0;
      } else if (sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("xgMiAr").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2:\f:\b#\tt#;\u0004!\n1\t ($\u0002&\u0006 \u000e;\t\u0000\u001e$\u0002t\t5\n1I"));
      }
   }
}
