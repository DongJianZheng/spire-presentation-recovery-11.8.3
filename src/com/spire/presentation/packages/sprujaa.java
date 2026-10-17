package com.spire.presentation.packages;

public final class sprujaa {
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 6;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (2 ^ 5) << 1;
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int l1 = 4 << 4 ^ 5 << 1;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e{.q`h`P%r!a,`");
         case 1:
            return sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001fp");
         case 2:
            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003{-y!U\"{6q");
         case 3:
            return sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0019v\u0013h\u0015E\u0012k\u0006a");
         case 4:
            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004{4V%x/c");
         default:
            return sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u001eo\u001ek\u0007jPA\u001dt\u0018e\u0003m\u0003$\u0006e\u001cq\u0015*");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e{.q").equals(s)) {
         return 0;
      } else if (sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001fp").equals(s)) {
         return 1;
      } else if (sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003{-y!U\"{6q").equals(s)) {
         return 2;
      } else if (sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0019v\u0013h\u0015E\u0012k\u0006a").equals(s)) {
         return 3;
      } else if (sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004{4V%x/c").equals(s)) {
         return 4;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("%j\u001bj\u001fs\u001e$5i\u0000l\u0011w\u0019wPj\u0011i\u0015*"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e{.q`h`P%r!a,`");
         case 1:
            return sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001fp");
         case 2:
            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003{-y!U\"{6q");
         case 3:
            return sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0019v\u0013h\u0015E\u0012k\u0006a");
         case 4:
            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004{4V%x/c");
         default:
            return sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u001eo\u001ek\u0007jPA\u001dt\u0018e\u0003m\u0003$\u0006e\u001cq\u0015*");
      }
   }
}
