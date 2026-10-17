package com.spire.presentation.packages;

@sprtea
public final class sprjnn {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"0\u001a,\u0018%\u0003'\u0001");
         case 1:
            return sprnkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\bt\u0019D\u0004k\u0005`\u0004k\u0005x");
         case 2:
            return sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0003%\u000f\b\u001e=\u000b*\u0002$\u000f'\u001e");
         default:
            return sprnkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0003g\u0003c\u001abM\\\u001eM\u0003b\u0002x\fx\u0004c\u0003X\u0014|\b,\u001bm\u0001y\b\"");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"0\u001a,\u0018%\u0003'\u0001").equals(s)) {
         return 0;
      } else if (sprnkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("9i\u0015x2D\u0004k\u0005`\u0004k\u0005x").equals(s)) {
         return 1;
      } else if (sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */(", \u0006,5\b\u001e=\u000b*\u0002$\u000f'\u001e").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprnkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("8b\u0006b\u0002{\u0003,=\u007f,b\u0003c\u0019m\u0019e\u0002b9u\u001diMb\fa\b\""));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3;
      int k1 = (2 ^ 5) << 4 ^ 5 << 1;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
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
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"0\u001a,\u0018%\u0003'\u0001");
         case 1:
            return sprnkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("9i\u0015x2D\u0004k\u0005`\u0004k\u0005x");
         case 2:
            return sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */(", \u0006,5\b\u001e=\u000b*\u0002$\u000f'\u001e");
         default:
            return sprnkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0003g\u0003c\u001abM\\\u001eM\u0003b\u0002x\fx\u0004c\u0003X\u0014|\b,\u001bm\u0001y\b\"");
      }
   }
}
