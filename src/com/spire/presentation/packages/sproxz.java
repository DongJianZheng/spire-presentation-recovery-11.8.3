package com.spire.presentation.packages;

public final class sproxz {
   public static final int spr_u00AE_ = 4;
   public static final int spr_u00A9_ = 7;
   public static final int spr_u2019_ = 5;
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 9;
   public static final int spr_u203C_ = 10;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 6;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ?").equals(s)) {
         return 0;
      } else if (sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017Z").equals(s)) {
         return 1;
      } else if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ=").equals(s)) {
         return 2;
      } else if (sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017\\").equals(s)) {
         return 3;
      } else if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ;").equals(s)) {
         return 4;
      } else if (sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017^").equals(s)) {
         return 5;
      } else if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ9").equals(s)) {
         return 6;
      } else if (sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017P").equals(s)) {
         return 7;
      } else if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ7").equals(s)) {
         return 8;
      } else if (sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0007\u001f\u0011").equals(s)) {
         return 9;
      } else {
         throw new IllegalArgumentException(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("c`]`YyX.y{Bb_`SBSxSb\u0016`WcS "));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 << 1;
      int k1 = 2 << 3 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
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

            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017Y");
         case 1:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ<");
         case 2:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017[");
         case 3:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ:");
         case 4:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017]");
         case 5:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ8");
         case 6:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017_");
         case 7:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ6");
         case 8:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017Q");
         case 9:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("taRw");
         default:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0015\u0003\u0015\u0007\f\u0006['\u000e\u001c\u0017\u0001\u0015\r7\r\r\r\u0017H\r\t\u0017\u001d\u001eF");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ?");
         case 1:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017Z");
         case 2:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ=");
         case 3:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017\\");
         case 4:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ;");
         case 5:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017^");
         case 6:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ9");
         case 7:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\r\r\r\u0017P");
         case 8:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zk@kZ7");
         case 9:
            return sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0007\u001f\u0011");
         default:
            return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[XeXaA`\u0016ACzZgXkzk@kZ.@oZ{S ");
      }
   }
}
