package com.spire.presentation.packages;

@sprtea
public final class sprwtz {
   public static final int spr_u2122_ = 9;
   public static final int spr_u2021_ = 11;
   public static final int spr_u2022_ = 13;
   public static final int spr_u00AE_ = 12;
   public static final int spr_u00A9_ = 6;
   public static final int spr_u2019_ = 2;
   public static final int spr_u00B6_ = 5;
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 10;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 7;
   public static final int spr_u201D_ = 8;
   public static final int spr_u2031_ = 1;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 3;
      int k1 = 2 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d&\u001b!\u00111\u0012 \u00037\u0013:\b5\u0015:\u0019&").equals(s)) {
         return 0;
      } else if (spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0011|\u0000x\u001c~\fs\u0017|\ns\u0006o").equals(s)) {
         return 1;
      } else if (sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0012\"\u0015&\u0013:\u00111\u0012 ").equals(s)) {
         return 2;
      } else if (spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\fp\u000e|\ry").equals(s)) {
         return 3;
      } else if (sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u000e&\u0013&").equals(s)) {
         return 4;
      } else if (spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0006j\u001cm\u0002o\u0002z\u0011|\u0013u").equals(s)) {
         return 5;
      } else if (sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u001d6\u00037\u00145\u000e5\u001f \u0019&").equals(s)) {
         return 6;
      } else if (spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017x\u001bi\u001cp\fy\u0006b\u0017x\u001bi").equals(s)) {
         return 7;
      } else if (sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u000e+\u0011;\u00181\u0003:\u0019#\u0003$\u001d&\u001d3\u000e5\f<").equals(s)) {
         return 8;
      } else if (spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015x\u0011\u007f\u0002i\np\u001cp\fy\u0006b\u0017x\u001bi").equals(s)) {
         return 9;
      } else if (sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u001d \u0014+\u0012!\u00116\u0019&").equals(s)) {
         return 10;
      } else if (spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010t\rz\u000fx\u001c~\u000b|\u0011|\u0000i\u0006o\u001cp\u0002i\u000bb\ny\u0006s\u0017t\u0005t\u0006o")
         .equals(s)) {
         return 11;
      } else if (sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0015:\u001b8\u0019+\u001f<\u001d&\u001d7\b1\u000e+\u00115\b<\u0003'\f1\u001f=\u001d8").equals(s)) {
         return 12;
      } else {
         throw new IllegalArgumentException(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("h-V-R4Sci,V&S\u0017D3XcS\"P&\u0013"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[13];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 8;
      aint[9] = 9;
      aint[10] = 10;
      aint[11] = 11;
      aint[12] = 12;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d&\u001b!\u00111\u0012 \u00037\u0013:\b5\u0015:\u0019&");
         case 1:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0011|\u0000x\u001c~\fs\u0017|\ns\u0006o");
         case 2:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0012\"\u0015&\u0013:\u00111\u0012 ");
         case 3:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\fp\u000e|\ry");
         case 4:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u000e&\u0013&");
         case 5:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0006j\u001cm\u0002o\u0002z\u0011|\u0013u");
         case 6:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u001d6\u00037\u00145\u000e5\u001f \u0019&");
         case 7:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017x\u001bi\u001cp\fy\u0006b\u0017x\u001bi");
         case 8:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u000e+\u0011;\u00181\u0003:\u0019#\u0003$\u001d&\u001d3\u000e5\f<");
         case 9:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015x\u0011\u007f\u0002i\np\u001cp\fy\u0006b\u0017x\u001bi");
         case 10:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u001d \u0014+\u0012!\u00116\u0019&");
         case 11:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010t\rz\u000fx\u001c~\u000b|\u0011|\u0000i\u0006o\u001cp\u0002i\u000bb\ny\u0006s\u0017t\u0005t\u0006o");
         case 12:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0015:\u001b8\u0019+\u001f<\u001d&\u001d7\b1\u000e+\u00115\b<\u0003'\f1\u001f=\u001d8");
         default:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016S(S,J-\u001d\u0017R(X-i:M&\u001d5\\/H&\u0013");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d&\u001b!\u00111\u0012 \u00037\u0013:\b5\u0015:\u0019&");
         case 1:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0011|\u0000x\u001c~\fs\u0017|\ns\u0006o");
         case 2:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0012\"\u0015&\u0013:\u00111\u0012 ");
         case 3:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\fp\u000e|\ry");
         case 4:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u000e&\u0013&");
         case 5:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0006j\u001cm\u0002o\u0002z\u0011|\u0013u");
         case 6:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u001d6\u00037\u00145\u000e5\u001f \u0019&");
         case 7:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017x\u001bi\u001cp\fy\u0006b\u0017x\u001bi");
         case 8:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u000e+\u0011;\u00181\u0003:\u0019#\u0003$\u001d&\u001d3\u000e5\f<");
         case 9:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015x\u0011\u007f\u0002i\np\u001cp\fy\u0006b\u0017x\u001bi");
         case 10:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u001d \u0014+\u0012!\u00116\u0019&");
         case 11:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010t\rz\u000fx\u001c~\u000b|\u0011|\u0000i\u0006o\u001cp\u0002i\u000bb\ny\u0006s\u0017t\u0005t\u0006o");
         case 12:
            return sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0015:\u001b8\u0019+\u001f<\u001d&\u001d7\b1\u000e+\u00115\b<\u0003'\f1\u001f=\u001d8");
         default:
            return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016S(S,J-\u001d\u0017R(X-i:M&\u001d5\\/H&\u0013");
      }
   }
}
