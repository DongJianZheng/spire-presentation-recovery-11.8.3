package com.spire.presentation.packages;

@sprtea
public final class sprbdo {
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f8\"2\u00028").equals(s)) {
         return 0;
      } else if (sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */(">[\u000eg\u001e\\\u0007A\u0005M\u0018").equals(s)) {
         return 1;
      } else if (spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f885\u00190\u000e.").equals(s)) {
         return 2;
      } else if (sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001eD\u0007{\bZ\u000eM\u0005").equals(s)) {
         return 3;
      } else if (spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f8#\u001e").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(
            sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */(">F\u0000F\u0004_\u0005\b;L\rx\nO\u000ee\u0004L\u000ek\u0004Z\u000e\b\u0005I\u0006ME")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f8\"2\u00028");
         case 1:
            return sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */(">[\u000eg\u001e\\\u0007A\u0005M\u0018");
         case 2:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f885\u00190\u000e.");
         case 3:
            return sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001eD\u0007{\bZ\u000eM\u0005");
         case 4:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f8#\u001e");
         default:
            return sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0005C\u0005G\u001cFKx\u000fN;I\fM&G\u000fM(G\u0019MK^\nD\u001eME");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f8\"2\u00028");
         case 1:
            return sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */(">[\u000eg\u001e\\\u0007A\u0005M\u0018");
         case 2:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f885\u00190\u000e.");
         case 3:
            return sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001eD\u0007{\bZ\u000eM\u0005");
         case 4:
            return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001f8#\u001e");
         default:
            return sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0005C\u0005G\u001cFKx\u000fN;I\fM&G\u000fM(G\u0019MK^\nD\u001eME");
      }
   }
}
