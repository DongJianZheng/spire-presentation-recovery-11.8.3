package com.spire.presentation.packages;

public final class sprrpr {
   public static final int spr_u2019_ = 8;
   public static final int spr_u00B6_ = 2;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 64;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 32;
   public static final int spr_u2031_ = 16;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0017j\u0010w\u0016y");
         case 1:
            return "Delete";
         case 2:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qnshuc");
         case 4:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("T}j~ipgqm");
         case 8:
            return spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";q\u0015s\u0011j");
         case 16:
            return spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001cz");
         case 32:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qnshuc]t{a{hsj");
         case 64:
            return spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0010\u007f\u0016y\u001d]\rl\n{\u0016j9p\u001cQ\nw\u0016y\u0011p\u0019r");
         default:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("S|m|ieh2Vv`FgpjwBsrsU}s`ewRkvw&dg~sw(");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 16;
      aint[1] = 2;
      aint[2] = 64;
      aint[3] = 32;
      aint[4] = 8;
      aint[5] = 1;
      aint[6] = 4;
      aint[7] = 0;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0017j\u0010w\u0016y");
         case 1:
            return "Delete";
         case 2:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qnshuc");
         case 4:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("T}j~ipgqm");
         case 8:
            return spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";q\u0015s\u0011j");
         case 16:
            return spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001cz");
         case 32:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qnshuc]t{a{hsj");
         case 64:
            return spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0010\u007f\u0016y\u001d]\rl\n{\u0016j9p\u001cQ\nw\u0016y\u0011p\u0019r");
         default:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("S|m|ieh2Vv`FgpjwBsrsU}s`ewRkvw&dg~sw(");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001cz").equals(s)) {
         return 16;
      } else if (sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qnshuc").equals(s)) {
         return 2;
      } else if (spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0010\u007f\u0016y\u001d]\rl\n{\u0016j9p\u001cQ\nw\u0016y\u0011p\u0019r").equals(s)) {
         return 64;
      } else if (sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qnshuc]t{a{hsj").equals(s)) {
         return 32;
      } else if (spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";q\u0015s\u0011j").equals(s)) {
         return 8;
      } else if ("Delete".equals(s)) {
         return 1;
      } else if (sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("T}j~ipgqm").equals(s)) {
         return 4;
      } else if (spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0017j\u0010w\u0016y").equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ghyh}q|&BbtRsd~cVgfgAigtqcF\u007fbc2hskw("));
      }
   }
}
