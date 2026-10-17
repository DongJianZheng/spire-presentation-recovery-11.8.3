package com.spire.presentation.packages;

@sprtea
public final class sprxgo {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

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

            return sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0015_\u001f[<_\f_,G\b[-P\u0013P\u0017I\u0016");
         case 1:
            return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".9\u00063\u0002\u0010\u0006 \u0006\u0000\u001e$\u0002\u0016\u000e \n5\u0017");
         case 2:
            return sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1S\u0019Y\u001dz\u0019J\u0019j\u0001N\u001ds\u001dJ\u0019X\u0011R\u001d");
         default:
            return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2:\f:\b#\tt\"9\u0001\u0004\u000b!\u0014\u001d\n5\u00001#5\u001353-\u00171G\"\u00068\u00121I");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0015_\u001f[<_\f_,G\b[-P\u0013P\u0017I\u0016");
         case 1:
            return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".9\u00063\u0002\u0010\u0006 \u0006\u0000\u001e$\u0002\u0016\u000e \n5\u0017");
         case 2:
            return sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1S\u0019Y\u001dz\u0019J\u0019j\u0001N\u001ds\u001dJ\u0019X\u0011R\u001d");
         default:
            return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2:\f:\b#\tt\"9\u0001\u0004\u000b!\u0014\u001d\n5\u00001#5\u001353-\u00171G\"\u00068\u00121I");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0015_\u001f[<_\f_,G\b[-P\u0013P\u0017I\u0016").equals(s)) {
         return 0;
      } else if (sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".9\u00063\u0002\u0010\u0006 \u0006\u0000\u001e$\u0002\u0016\u000e \n5\u0017").equals(s)) {
         return 1;
      } else if (sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1S\u0019Y\u001dz\u0019J\u0019j\u0001N\u001ds\u001dJ\u0019X\u0011R\u001d").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\t?\t;\u0010:G\u0011\n278\u0012'.9\u00063\u0002\u0010\u0006 \u0006\u0000\u001e$\u0002t\t5\n1I")
         );
      }
   }
}
