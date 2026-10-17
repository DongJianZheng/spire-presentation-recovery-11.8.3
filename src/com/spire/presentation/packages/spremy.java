package com.spire.presentation.packages;

@sprtea
public final class spremy {
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (3 ^ 5) << 3;
      int k1 = 5 << 4 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 5;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Lines";
         case 1:
            return sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */(">k\u001cg\u0001]1n\u001dq\u0017f");
         case 2:
            return sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f^.]9X");
         case 3:
            return sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0007p\u0004g\u0001]1n\u001dq\u0017f");
         case 4:
            return sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("h3F,G9S");
         default:
            return sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("'l\u0019l\u001du\u001c\"7q!j\u0013r\u0017R\u0013v\u001a\"\u0004c\u001ew\u0017,");
      }
   }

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
      if ("Lines".equals(s)) {
         return 0;
      } else if (sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010B2N/t\u001fG3X9O").equals(s)) {
         return 1;
      } else if (sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1w\u0000t\u0017q").equals(s)) {
         return 2;
      } else if (sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("h)Y*N/t\u001fG3X9O").equals(s)) {
         return 3;
      } else if (sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u001do\u0002n\u0017z").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("~2@2D+E|n/x4J,N\fJ(C|E=F9\u0005"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Lines";
         case 1:
            return sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u001bl\u0017q1n\u001dq\u0017f");
         case 2:
            return sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f^.]9X");
         case 3:
            return sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1w\u0000t\u0017q1n\u001dq\u0017f");
         case 4:
            return sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("h3F,G9S");
         default:
            return sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("'l\u0019l\u001du\u001c\"7q!j\u0013r\u0017R\u0013v\u001a\"\u0004c\u001ew\u0017,");
      }
   }
}
