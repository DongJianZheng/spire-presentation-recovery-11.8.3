package com.spire.presentation.packages;

@sprtea
public final class spryym {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("QTq^").equals(s)) {
         return 0;
      } else if (sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0000B\f}\u0010]\u001dK\u0004").equals(s)) {
         return 1;
      } else if (sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("LOm^~V").equals(s)) {
         return 2;
      } else if (sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3G\u0019h\u0000B\f").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("JUtUpLq\u001bERo~qOmBLTjI|^?U~Vz\u0015"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0006@\f");
         case 1:
            return sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("YRs^LBlOzV");
         case 2:
            return sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u001d\\\fO\u0004");
         case 3:
            return sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("avKYRs^");
         default:
            return sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<@\u0002@\u0006Y\u0007\u000e3G\u0019k\u0007Z\u001bW:A\u001c\\\nKIX\bB\u001cKG");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 2 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 5;
      int l1 = 2 ^ 5;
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("QTq^");
         case 1:
            return sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0000B\f}\u0010]\u001dK\u0004");
         case 2:
            return sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("LOm^~V");
         case 3:
            return sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3G\u0019h\u0000B\f");
         default:
            return sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("nqPqThU?avKZUkIfhpNmXz\u001biZsNz\u0015");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }
}
