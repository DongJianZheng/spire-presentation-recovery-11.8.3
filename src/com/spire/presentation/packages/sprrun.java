package com.spire.presentation.packages;

@sprtea
public final class sprrun {
   public static final int spr_u2022_ = 0;
   public static final int spr_u00AE_ = 2;
   public static final int spr_u00A9_ = 9;
   public static final int spr_u2019_ = 7;
   public static final int spr_u00B6_ = 10;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 11;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 1;
      int k1 = (3 ^ 5) << 3 ^ 2;
      int l1 = (2 ^ 5) << 3 ^ 5;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[11];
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
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nJ*@");
         case 1:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("_2](W){\u0019Z\u0004}\u000ez\u0004");
         case 2:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0017f\rl|\u0010\u0000@'J @");
         case 3:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("-D6Z\u0004}\u000ez\u0004");
         case 4:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("c(D0@\u0000@'J @");
         case 5:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("3k\u000fR\u0004p\u0006j\tZ\u0004}\u000ez\u0004");
         case 6:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007f\rq\u0010c%]\u0000@'J @");
         case 7:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\\(YSZ\u0004}\u000ez\u0004");
         case 8:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0007q\u0000@'J @");
         case 9:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("+N9Z\u0004}\u000ez\u0004");
         case 10:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("f6\\4Q");
         default:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u000fu\u000fq\u0016pAN\u0005x'w\rj\u0004l5g\u0011{Ah\u0000r\u0014{O");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nJ*@");
         case 1:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("_2](W){\u0019Z\u0004}\u000ez\u0004");
         case 2:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0017f\rl|\u0010\u0000@'J @");
         case 3:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("-D6Z\u0004}\u000ez\u0004");
         case 4:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("c(D0@\u0000@'J @");
         case 5:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("3k\u000fR\u0004p\u0006j\tZ\u0004}\u000ez\u0004");
         case 6:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007f\rq\u0010c%]\u0000@'J @");
         case 7:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\\(YSZ\u0004}\u000ez\u0004");
         case 8:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0007q\u0000@'J @");
         case 9:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("+N9Z\u0004}\u000ez\u0004");
         case 10:
            return sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("f6\\4Q");
         default:
            return sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u000fu\u000fq\u0016pAN\u0005x'w\rj\u0004l5g\u0011{Ah\u0000r\u0014{O");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nJ*@").equals(s)) {
         return 0;
      } else if (sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("_2](W){\u0019Z\u0004}\u000ez\u0004").equals(s)) {
         return 1;
      } else if (sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0017f\rl|\u0010\u0000@'J @").equals(s)) {
         return 2;
      } else if (sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("-D6Z\u0004}\u000ez\u0004").equals(s)) {
         return 3;
      } else if (sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("c(D0@\u0000@'J @").equals(s)) {
         return 4;
      } else if (sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("3k\u000fR\u0004p\u0006j\tZ\u0004}\u000ez\u0004").equals(s)) {
         return 5;
      } else if (sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007f\rq\u0010c%]\u0000@'J @").equals(s)) {
         return 6;
      } else if (sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\\(YSZ\u0004}\u000ez\u0004").equals(s)) {
         return 7;
      } else if (sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0007q\u0000@'J @").equals(s)) {
         return 8;
      } else if (sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("+N9Z\u0004}\u000ez\u0004").equals(s)) {
         return 9;
      } else if (sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("f6\\4Q").equals(s)) {
         return 10;
      } else {
         throw new IllegalArgumentException(sprjry.spr_u2156__u201C_/* $VF was: spr⅖“ */("4p\np\u000ei\u000f>1z\u0007X\br\u0015{\u0013J\u0018n\u0004>\u000f\u007f\f{O"));
      }
   }
}
