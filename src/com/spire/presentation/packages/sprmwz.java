package com.spire.presentation.packages;

public final class sprmwz {
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 6;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u000fl\u0005").equals(s)) {
         return 0;
      } else if ("Left".equals(s)) {
         return 1;
      } else if (sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00164;%0#").equals(s)) {
         return 2;
      } else if ("Right".equals(s)) {
         return 3;
      } else if (sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u000eq\tf\u0005").equals(s)) {
         return 4;
      } else if (sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e %&814").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(
            sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u000ei\u000em\u0017l@Q\bc\u0010g(m\u0012k\u001am\u000ev\u0001n!n\te\u000eo\u0005l\u0014\"\u000ec\rgN")
         );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b>;4");
         case 1:
            return "Left";
         case 2:
            return sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0005l\u0014g\u0012");
         case 3:
            return "Right";
         case 4:
            return sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c?&814");
         case 5:
            return sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("/w\u0014q\tf\u0005");
         default:
            return sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004;:;>\"?u\u0002=0%4\u001d>'8/>;%4=\u0014=<6;<0?!q#09$0\u007f");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u000fl\u0005");
         case 1:
            return "Left";
         case 2:
            return sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00164;%0#");
         case 3:
            return "Right";
         case 4:
            return sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u000eq\tf\u0005");
         case 5:
            return sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e %&814");
         default:
            return sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("5l\u000bl\u000fu\u000e\"3j\u0001r\u0005J\u000fp\tx\u000fl\u0014c\fC\fk\u0007l\rg\u000ev@t\u0001n\u0015gN");
      }
   }
}
