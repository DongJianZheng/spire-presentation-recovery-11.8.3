package com.spire.presentation.packages;

@sprtea
public final class sprzxm {
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("1+\u0017,\u0012");
         case 1:
            return sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0013W\b");
         case 2:
            return sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("7&\u00111\u001c");
         case 3:
            return sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0016H\u0017U\u001d{\nL\u0017L=H\u001dP\f");
         default:
            return sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("0-\u000e-\n4\u000bc?*\u0015\u0006\u00171\n1$ \u0011*\n-E5\u0004/\u0010&K");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(",V\nQ\u000f");
         case 1:
            return sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u000e*\u0015");
         case 2:
            return sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*[\fL\u0001");
         case 3:
            return sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u000b5\n(\u0000\u0006\u00171\n1 5\u0000-\u0011");
         default:
            return sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-P\u0013P\u0017I\u0016\u001e\"W\b{\nL\u0017L9]\fW\u0017PXH\u0019R\r[V");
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("1+\u0017,\u0012").equals(s)) {
         return 0;
      } else if (sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0013W\b").equals(s)) {
         return 1;
      } else if (sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("7&\u00111\u001c").equals(s)) {
         return 2;
      } else if (sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0016H\u0017U\u001d{\nL\u0017L=H\u001dP\f").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(
            sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u000b(\u000b,\u0012-E\u0019\f3 1\u0017,\u0017\u0002\u00067\f,\u000bc\u000b\"\b&K")
         );
      }
   }
}
