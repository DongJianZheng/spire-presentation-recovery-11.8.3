package com.spire.presentation.packages;

public final class sprdus {
   public static final int spr_u00AE_ = 8;
   public static final int spr_u00A9_ = 2;
   public static final int spr_u2019_ = 9;
   public static final int spr_u00B6_ = 5;
   public static final int spr_u201C_ = 3;
   public static final int spr_u2018_ = 6;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 10;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 7;

   public static String getName(int i) {
      switch (i) {
         case 0:

            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0002D\u0012T\bV\u0004^\bT");
         case 1:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("7;8?+%#)4");
         case 2:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001aO\u0005Q\u0003T\u0002E\u0019C\u0012!");
         case 3:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("7;8$&\"##2843U");
         case 4:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001aO\u0005Q\u0003T\u0002E\u0019C\u0012#");
         case 5:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("7;8$&\"##2843S");
         case 6:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001aO\u0005Q\u0003T\u0002E\u0019C\u0012&");
         case 7:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("7;8$&\"##2843^");
         case 8:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dG\u0012^\u0002D\bC");
         case 9:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("<03(93 .\"\"");
         default:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018~&~\"g#0=O\u001db$~9G%q90;q!e(>");
      }
   }

   public static String toString(int i) {
      switch (i) {
         case 0:

            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\b\u0018#\t\u0001\u0005\t\t\u0003");
         case 1:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("=g\u001e|$t(c");
         case 2:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001b/\r\t\b\b\u0019\u0013\u001fV");
         case 3:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("`:X,~)\u007f8d>\"");
         case 4:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001b/\r\t\b\b\u0019\u0013\u001fT");
         case 5:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("`:X,~)\u007f8d>$");
         case 6:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001b/\r\t\b\b\u0019\u0013\u001fQ");
         case 7:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("`:X,~)\u007f8d>)");
         case 8:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001b)\u0003\u0013\t\u0014");
         case 9:
            return sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("`:_8d!y#u");
         default:
            return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\t\u0007\t\u0003\u0010\u0002G\u001c8<\u0015\u0005\t\u00180\u0004\u0006\u0018G\u001a\u0006\u0000\u0012\tI");
      }
   }

   public static int[] getValues() {
      int[] aint = new int[10];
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
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 2 ^ 3;
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int l1 = 5 << 4 ^ 2 << 2 ^ 1;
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

   public static int fromName(String s) {
      if (sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0002D\u0012T\bV\u0004^\bT").equals(s)) {
         return 0;
      } else if (sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("7;8?+%#)4").equals(s)) {
         return 1;
      } else if (sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001aO\u0005Q\u0003T\u0002E\u0019C\u0012!").equals(s)) {
         return 2;
      } else if (sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("7;8$&\"##2843U").equals(s)) {
         return 3;
      } else if (sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001aO\u0005Q\u0003T\u0002E\u0019C\u0012#").equals(s)) {
         return 4;
      } else if (sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("7;8$&\"##2843S").equals(s)) {
         return 5;
      } else if (sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001aO\u0005Q\u0003T\u0002E\u0019C\u0012&").equals(s)) {
         return 6;
      } else if (sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("7;8$&\"##2843^").equals(s)) {
         return 7;
      } else if (sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dG\u0012^\u0002D\bC").equals(s)) {
         return 8;
      } else if (sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("<03(93 .\"\"").equals(s)) {
         return 9;
      } else {
         throw new IllegalArgumentException(sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("E#{#\u007f:~m`\u0012@?y#d\u001ax,dm~,}(>"));
      }
   }
}
