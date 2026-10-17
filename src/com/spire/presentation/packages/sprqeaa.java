package com.spire.presentation.packages;

public final class sprqeaa {
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 3;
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

            return sprlsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0017E\rD\u0016");
         case 1:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0003?\u0005$\f");
         case 2:
            return sprlsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0019N\u001d");
         default:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\f&\f\"\u0015#B\u000b\u0010,\u000f(*\"\u00107##\u0001%\r?B;\u0003!\u0017(L");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprlsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0017E\rD\u0016");
         case 1:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0003?\u0005$\f");
         case 2:
            return sprlsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0019N\u001d");
         default:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\f&\f\"\u0015#B\u000b\u0010,\u000f(*\"\u00107##\u0001%\r?B;\u0003!\u0017(L");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprlsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0017E\rD\u0016").equals(s)) {
         return 0;
      } else if (sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0003?\u0005$\f").equals(s)) {
         return 1;
      } else if (sprlsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0019N\u001d").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("7#\t#\r:\fm$?\u0003 \u0007\u0005\r?\u0018\f\f.\n\"\u0010m\f,\u000f(L"));
      }
   }
}
