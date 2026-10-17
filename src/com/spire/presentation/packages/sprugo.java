package com.spire.presentation.packages;

@sprtea
public final class sprugo {
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 0;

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

            return sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y8h1");
         case 1:
            return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003=1");
         default:
            return sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002`<`8y9.\u0012v'a%z\u0011a9z\u0011a%c6z\u0014a%kwx6b\"ky");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e8/1");
         case 1:
            return sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003z1");
         default:
            return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002'<'8>9i\u00121'&%=\u0011&9=\u0011&%$6=\u0014&%,w?6%\",y");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y8h1").equals(s)) {
         return 0;
      } else if (sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003=1").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("[9e9a `wK/~8|#H8`#H8|:o#M8|2.9o:ky"));
      }
   }
}
