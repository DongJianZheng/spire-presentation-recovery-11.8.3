package com.spire.presentation.packages;

@sprtea
public final class sprxan {
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\t\u0015\u0003");
         case 1:
            return sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("*m\bx\u0013m\u0016");
         case 2:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001f\u0015\u0005");
         case 3:
            return sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u000f`\u0016");
         case 4:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u000f\u0015\u000f\b\u000e");
         default:
            return sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0014g\u0014c\rbZJ\u0016y\td.u\niZz\u001b`\u000fiT");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\t\u0015\u0003");
         case 1:
            return sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("*m\bx\u0013m\u0016");
         case 2:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001f\u0015\u0005");
         case 3:
            return sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u000f`\u0016");
         case 4:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u000f\u0015\u000f\b\u000e");
         default:
            return sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0014g\u0014c\rbZJ\u0016y\td.u\niZz\u001b`\u000fiT");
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\t\u0015\u0003").equals(s)) {
         return 0;
      } else if (sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("*m\bx\u0013m\u0016").equals(s)) {
         return 1;
      } else if (sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001f\u0015\u0005").equals(s)) {
         return 2;
      } else if (sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u000f`\u0016").equals(s)) {
         return 3;
      } else if (sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u000f\u0015\u000f\b\u000e").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("/b\u0011b\u0015{\u0014,<`\u000f\u007f\u0012X\u0003|\u001f,\u0014m\u0017iT"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 1;
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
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
}
