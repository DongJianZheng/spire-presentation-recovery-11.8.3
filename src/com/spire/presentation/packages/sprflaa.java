package com.spire.presentation.packages;

@sprtea
public final class sprflaa {
   public static final int spr_u00B6_ = 3;
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 5;
   public static final int spr_u2026_ = 7;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 4;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fo,r:t*&3&\u000bc)g:j;");
         case 1:
            return sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("IN\u007fJjW");
         case 2:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("N;k#");
         case 3:
            return sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u007fA");
         case 4:
            return "Text";
         case 5:
            return "Unicode";
         default:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ah$h q!&\u001cn.v*I#c\u0003o!m\u001b\u007f?cop.j:ca");
      }
   }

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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("wbD\u007fRyB+[+cnAjRgS");
         case 1:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("D&r\"g?");
         case 2:
            return sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("CSfK");
         case 3:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dr)");
         case 4:
            return "Text";
         case 5:
            return "Unicode";
         default:
            return sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("reLeH|I+tcF{BDKnkbI`srWn\u0007}FgRn\t");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fo,r:t*").equals(s)) {
         return 0;
      } else if (sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("IN\u007fJjW").equals(s)) {
         return 1;
      } else if (sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("N;k#").equals(s)) {
         return 2;
      } else if (sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u007fA").equals(s)) {
         return 3;
      } else if ("Text".equals(s)) {
         return 4;
      } else if ("Unicode".equals(s)) {
         return 5;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("S!m!i8hoU'g?c\u0000j*J&h$R6v*&!g\"ca"));
      }
   }
}
