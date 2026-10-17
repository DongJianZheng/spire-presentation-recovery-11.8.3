package com.spire.presentation.packages;

public final class sprukaa {
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 3;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Simple".equals(s)) {
         return 0;
      } else if (spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u000b\u0012\u0006\u000b\u0001").equals(s)) {
         return 1;
      } else if (sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0013\u0001\u0018\u0003/\u0000\u0012\u0006").equals(s)) {
         return 2;
      } else if (spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u000f\r\t0\u000f\r\u0004\u000f").equals(s)) {
         return 3;
      } else if (sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u001a\u0012\u0018\u0017\r").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(
            spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\n\f\n\b\u0013\tD3\u0001\u001f\u0010%\u000b\u001f(\u000e\n\u00027\u0013\u001d\u000b\u0001G\n\u0006\t\u0002J")
         );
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Simple";
         case 1:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0007\u000e\n\u0017\r");
         case 2:
            return spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u000f\r\u0004\u000f3\f\u000e\n");
         case 3:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0013\u0001\u0015<\u0013\u0001\u0018\u0003");
         case 4:
            return spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0016\u000e\u0014\u000b\u0001");
         default:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=\u0015\u0003\u0015\u0007\f\u0006[<\u001e\u0010\u000f*\u0014\u00107\u0001\u0015\r(\u001c\u0002\u0004\u001eH\r\t\u0017\u001d\u001eF"
            );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Simple";
         case 1:
            return spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u000b\u0012\u0006\u000b\u0001");
         case 2:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0013\u0001\u0018\u0003/\u0000\u0012\u0006");
         case 3:
            return spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u000f\r\t0\u000f\r\u0004\u000f");
         case 4:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u001a\u0012\u0018\u0017\r");
         default:
            return spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1\t\u000f\t\u000b\u0010\nG0\u0002\u001c\u0013&\b\u001c+\r\t\u00014\u0010\u001e\b\u0002D\u0011\u0005\u000b\u0011\u0002J"
            );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3;
      int l1 = 3 << 3 ^ 1;
      int i2 = 4 << 4 ^ 4 << 1;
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
}
