package com.spire.presentation.packages;

@sprtea
public final class sprbrz {
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 4;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Left".equals(s)) {
         return 0;
      } else if (sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0013z\u0002q\u0004").equals(s)) {
         return 1;
      } else if ("Right".equals(s)) {
         return 2;
      } else if (sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mctbnp~").equals(s)) {
         return 3;
      } else if (sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("2}\u0005`\u0004}\u0014a\u0002q\u0012").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Rxlxhai6Oyu\u007f}yibfzFznqi{bxs6iwjs)"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Left";
         case 1:
            return sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0013z\u0002q\u0004");
         case 2:
            return "Right";
         case 3:
            return sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mctbnp~");
         case 4:
            return sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("2}\u0005`\u0004}\u0014a\u0002q\u0012");
         default:
            return sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ci}iypx'^hdnlhxswkWk\u007f`xjsib'`fzrs)");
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

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = (2 ^ 5) << 3 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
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

            return "Left";
         case 1:
            return sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0013z\u0002q\u0004");
         case 2:
            return "Right";
         case 3:
            return sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mctbnp~");
         case 4:
            return sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("2}\u0005`\u0004}\u0014a\u0002q\u0012");
         default:
            return sprjrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ci}iypx'^hdnlhxswkWk\u007f`xjsib'`fzrs)");
      }
   }
}
