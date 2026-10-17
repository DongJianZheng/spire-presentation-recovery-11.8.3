package com.spire.presentation.packages;

public final class sprnbn {
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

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

            return sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z;\u007f\u0010u3b");
         case 1:
            return sprprc.spr_u2156__u201C_/* $VF was: spr⅖“ */("T`qKgQe`tpp");
         default:
            return sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nu4u0l1;\u001e\u007f;T-N/\u007f>o:Z<o6t1;)z3n:5");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprprc.spr_u2156__u201C_/* $VF was: spr⅖“ */("T`qK{hl");
         case 1:
            return sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z;\u007f\u0010i\nk;z+~");
         default:
            return sprprc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q{o{kbj5Eq`Zv@tqeaaTgamzj5rth`a;");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z;\u007f\u0010u3b").equals(s)) {
         return 0;
      } else if (sprprc.spr_u2156__u201C_/* $VF was: spr⅖“ */("T`qKgQe`tpp").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("N1p1t(u\u007fZ;\u007f\u0010i\nk;z+~\u001ex+r0u\u007fu>v:5"));
      }
   }
}
