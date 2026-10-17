package com.spire.presentation.packages;

@sprtea
public final class spritz {
   public static final int spr_u00B6_ = 3;
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 7;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 0;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 0;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("#H\u0003BM[Mc\bA\fR\u0001S");
         case 1:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00132 /%");
         case 2:
            return sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0019B\fK\u0019O");
         case 3:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016)3-=.6");
         case 4:
            return sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"Q\fK");
         case 5:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\"%<");
         default:
            return sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("8I\u0006I\u0002P\u0003\u0007>S\u001fH\u0006B,U\u001fH\u001as\u0014W\b\u0007\u001bF\u0001R\b\t");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e=.7`.`\u0016%4!',&");
         case 1:
            return sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u001fU\u0002P");
         case 2:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000147!>4:");
         case 3:
            return sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0004F\u0000H\u0003C");
         case 4:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f$!>");
         case 5:
            return sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"W\bI");
         default:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015<+</%.r\u0013&2=+7\u0001 2=7\u00069\"%r63,'%|");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("#H\u0003B").equals(s)) {
         return 0;
      } else if (sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00132 /%").equals(s)) {
         return 1;
      } else if (sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0019B\fK\u0019O").equals(s)) {
         return 2;
      } else if (sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016)3-=.6").equals(s)) {
         return 3;
      } else if (sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"Q\fK").equals(s)) {
         return 4;
      } else if (sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\"%<").equals(s)) {
         return 5;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0003L\u0003H\u001aIMt\u0019U\u0002L\bf\u001fU\u0002P9^\u001dBMI\fJ\b\t"));
      }
   }
}
