package com.spire.presentation.packages;

public final class sprkiaa {
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 6;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("|%A+C)\u000f0\u000f\bJ*N9C8");
         case 1:
            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("5j\u0004g\u001d`");
         case 2:
            return spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018G%L'{$F\"");
         case 3:
            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0019l\u001fQ\u0019l\u0012n");
         case 4:
            return spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("{>F<C)");
         default:
            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001fn\u001fj\u0006kQV\u0019d\u0001`=l\u001f`\"q\bi\u0014%\u0007d\u001dp\u0014+");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("|%A+C)\u000f0\u000f\bJ*N9C8");
         case 1:
            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("5j\u0004g\u001d`");
         case 2:
            return spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018G%L'{$F\"");
         case 3:
            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0019l\u001fQ\u0019l\u0012n");
         case 4:
            return spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("{>F<C)");
         default:
            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001fn\u001fj\u0006kQV\u0019d\u0001`=l\u001f`\"q\bi\u0014%\u0007d\u001dp\u0014+");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3 << 2 ^ 3;
      int l1 = (3 ^ 5) << 3;
      int i2 = 3 << 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("|%A+C)").equals(s)) {
         return 0;
      } else if (sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("5j\u0004g\u001d`").equals(s)) {
         return 1;
      } else if (spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018G%L'{$F\"").equals(s)) {
         return 2;
      } else if (sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0019l\u001fQ\u0019l\u0012n").equals(s)) {
         return 3;
      } else if (spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("{>F<C)").equals(s)) {
         return 4;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(
            sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$k\u001ak\u001er\u001f%\"m\u0010u\u0014I\u0018k\u0014V\u0005|\u001d`Qk\u0010h\u0014+")
         );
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
      aint[5] = 0;
      return aint;
   }
}
