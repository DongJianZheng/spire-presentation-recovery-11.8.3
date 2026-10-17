package com.spire.presentation.packages;

@sprtea
public final class sprvrz {
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 4;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprpwp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eD;^");
         case 1:
            return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0002:\u00131\u0015");
         case 2:
            return "Left";
         case 3:
            return "Right";
         default:
            return sprpwp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a_$_ F!\u0011\u0002P;Y\u0002P;C&I\f^#D\"_\u000e]&V!\\*_;\u00119P#D*\u001f");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 5 << 1;
      int l1 = 1 << 3 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 3;
      int j1 = l;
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0012 \b").equals(s)) {
         return 0;
      } else if (sprpwp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fT!E*C").equals(s)) {
         return 1;
      } else if ("Left".equals(s)) {
         return 2;
      } else if ("Right".equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(
            sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2:\f:\b#\tt*5\u0013<*5\u0013&\u000e,$;\u000b!\n:&8\u000e3\t9\u0002:\u0013t\t5\n1I")
         );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprpwp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eD;^");
         case 1:
            return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0002:\u00131\u0015");
         case 2:
            return "Left";
         case 3:
            return "Right";
         default:
            return sprpwp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a_$_ F!\u0011\u0002P;Y\u0002P;C&I\f^#D\"_\u000e]&V!\\*_;\u00119P#D*\u001f");
      }
   }
}
