package com.spire.presentation.packages;

@sprtea
public final class sprwmaa {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Top".equals(s)) {
         return 0;
      } else if ("Bottom".equals(s)) {
         return 1;
      } else if (sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f`2q9w").equals(s)) {
         return 2;
      } else if ("Default".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019A'A#X\"\u000f\u000eN?J\u0006Z?[%I%L-[%@\"\u000f\"N!Jb"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return "Bottom";
         case 2:
            return sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f`2q9w|y|A9c=p0q");
         default:
            return spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\"D\"@;Alm-\\)e9\\8F*F/N8F#AlY-C9Jb");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 2 << 1;
      int l1 = 2 << 3 ^ 2;
      int i2 = 3 << 3 ^ 5;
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Top";
         case 1:
            return "Bottom";
         case 2:
            return sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f`2q9w|y|A9c=p0q");
         default:
            return spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\"D\"@;Alm-\\)e9\\8F*F/N8F#AlY-C9Jb");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 2;
      return aint;
   }
}
