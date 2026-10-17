package com.spire.presentation.packages;

public final class sprkyz {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return "Top";
         case 2:
            return sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001e7\u000f<\t");
         case 3:
            return "Bottom";
         default:
            return sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(". \u0010 \u00149\u0015n/+\u0003:: \u0018&\u0014<[8\u001a\"\u000e+U");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return "Top";
         case 2:
            return sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001e7\u000f<\t");
         case 3:
            return "Bottom";
         default:
            return sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(". \u0010 \u00149\u0015n/+\u0003:: \u0018&\u0014<[8\u001a\"\u000e+U");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 3};
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Top".equals(s)) {
         return 1;
      } else if (sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001e7\u000f<\t").equals(s)) {
         return 2;
      } else if ("Bottom".equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(
            sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0015%\u0015!\f [\u001a\u001e6\u000f\u000f\u0015-\u0013!\tn\u0015/\u0016+U")
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4;
      int l1 = 2 << 3 ^ 3 ^ 5;
      int i2 = 4 << 4 ^ 2 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
