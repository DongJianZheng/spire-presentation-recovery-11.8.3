package com.spire.presentation.packages;

@sprtea
public final class sprjlp {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Default".equals(s)) {
         return 0;
      } else if (sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0004(\b4").equals(s)) {
         return 1;
      } else if (sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("syWqDzI}").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0003;\u0003?\u001a>M\u0016\u0002>\u0019\u0000\u0004$\u000e8.?\u001f5M>\f=\b~")
         );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("^L`@|");
         case 2:
            return sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(";1\u001f9\f2\u00015");
         default:
            return sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("pvNvJoK8cwKluqQ{M[Jj@8SyIm@6");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 1;
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = 5 << 4 ^ 2 ^ 5;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0004(\b4");
         case 2:
            return sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("syWqDzI}");
         default:
            return sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("8>\u0006>\u0002'\u0003p+?\u0003$=9\u00193\u0005\u0013\u0002\"\bp\u001b1\u0001%\b~");
      }
   }
}
