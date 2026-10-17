package com.spire.presentation.packages;

@sprtea
public final class sprggp {
   public static final int spr_u00A9_ = 8;
   public static final int spr_u2019_ = 6;
   public static final int spr_u00B6_ = 5;
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 9;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 7;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 4;
      int k1 = (3 ^ 5) << 4;
      int l1 = (2 ^ 5) << 4 ^ 5 << 1;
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

            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\t,\t(\u0010)");
         case 1:
            return sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0000\rY");
         case 2:
            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4/\u0006uUs");
         case 3:
            return sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0000\rZY^");
         case 4:
            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4/\u0006t_s");
         case 5:
            return sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0000\r]]Z");
         case 6:
            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n#u");
         case 7:
            return sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%(\\");
         case 8:
            return "MD5";
         default:
            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("2)\f)\b0\tg#.\u0000\"\u00143&+\u0000(\u0015.\u0013/\ng\u0011&\u000b2\u0002i");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[9];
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
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0002\u0003\u0002\u0007\u001b\u0006").equals(s)) {
         return 0;
      } else if (sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4/\u0006v").equals(s)) {
         return 1;
      } else if (sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0000\rZ^\\").equals(s)) {
         return 2;
      } else if (sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4/\u0006uRq").equals(s)) {
         return 3;
      } else if (sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0000\r[T\\").equals(s)) {
         return 4;
      } else if (sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4/\u0006rVu").equals(s)) {
         return 5;
      } else if (sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%(Z").equals(s)) {
         return 6;
      } else if (sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n#s").equals(s)) {
         return 7;
      } else if ("MD5".equals(s)) {
         return 8;
      } else {
         throw new IllegalArgumentException(
            sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=\u0002\u0003\u0002\u0007\u001b\u0006L,\u0005\u000f\t\u001b\u0018)\u0000\u000f\u0003\u001a\u0005\u001c\u0004\u0005L\u0006\r\u0005\tF"
            )
         );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\t,\t(\u0010)");
         case 1:
            return sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0000\rY");
         case 2:
            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4/\u0006uUs");
         case 3:
            return sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0000\rZY^");
         case 4:
            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("4/\u0006t_s");
         case 5:
            return sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0000\r]]Z");
         case 6:
            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n#u");
         case 7:
            return sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%(\\");
         case 8:
            return "MD5";
         default:
            return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("2)\f)\b0\tg#.\u0000\"\u00143&+\u0000(\u0015.\u0013/\ng\u0011&\u000b2\u0002i");
      }
   }
}
