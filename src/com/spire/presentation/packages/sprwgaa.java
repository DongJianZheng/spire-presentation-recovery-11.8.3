package com.spire.presentation.packages;

@sprtea
public final class sprwgaa {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zzLk");
         case 1:
            return sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("=6\b2");
         case 2:
            return sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zpZz");
         default:
            return sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0003/\u0003+\u001a*M\u0000\u00047\u001d(\f'\b /=.1\u001e0\u0002)5)\u0001d\u001b%\u00011\bj");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zzLk").equals(s)) {
         return 0;
      } else if (sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("=6\b2").equals(s)) {
         return 1;
      } else if (sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zpZz").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("8*\u0006*\u00023\u0003d)-\u001e4\u0001%\u000e!\t\u0006\u0014\u0007\u00187\u0019+\u0000\u001c\u0000(M*\f)\bj")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zzLk");
         case 1:
            return sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("=6\b2");
         case 2:
            return sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zpZz");
         default:
            return sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0003/\u0003+\u001a*M\u0000\u00047\u001d(\f'\b /=.1\u001e0\u0002)5)\u0001d\u001b%\u00011\bj");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int i2 = 1 << 3 ^ 2;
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
