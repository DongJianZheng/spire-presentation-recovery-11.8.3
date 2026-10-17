package com.spire.presentation.packages;

public final class sprwxz {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u000f\u0015\u000f/#4\r+\u0012>\u0013(").equals(s)) {
         return 0;
      } else if (sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\t \u0016?\u0003>\u0015\u001d\u0013#\u00059\u0013,\u0012$\t#").equals(s)) {
         return 1;
      } else if (sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00034\r+\u0012>\u0013(0.\u000e8\u0014.\u0001/\t4\u000e\u001a\u000e?*:\u0010:\u000e>\u0013>+:\u000e:")
         .equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("3#\r#\t:\bm%%\u0007?\u0007.\u0012(\u0014\u001e\u0016,\u0005$\b*F#\u0007 \u0003c"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u000f\u0015\u000f/#4\r+\u0012>\u0013(");
         case 1:
            return sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\t \u0016?\u0003>\u0015\u001d\u0013#\u00059\u0013,\u0012$\t#");
         case 2:
            return sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00034\r+\u0012>\u0013(0.\u000e8\u0014.\u0001/\t4\u000e\u001a\u000e?*:\u0010:\u000e>\u0013>+:\u000e:");
         default:
            return sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\b&\b\"\u0011#F\u000e\u000e,\u0014,\u00059\u0003?5=\u0007.\u000f#\u0001m\u0010,\n8\u0003c");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u000f\u0015\u000f/#4\r+\u0012>\u0013(");
         case 1:
            return sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\t \u0016?\u0003>\u0015\u001d\u0013#\u00059\u0013,\u0012$\t#");
         case 2:
            return sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00034\r+\u0012>\u0013(0.\u000e8\u0014.\u0001/\t4\u000e\u001a\u000e?*:\u0010:\u000e>\u0013>+:\u000e:");
         default:
            return sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\b&\b\"\u0011#F\u000e\u000e,\u0014,\u00059\u0003?5=\u0007.\u000f#\u0001m\u0010,\n8\u0003c");
      }
   }
}
