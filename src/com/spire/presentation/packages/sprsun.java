package com.spire.presentation.packages;

@sprtea
public final class sprsun {
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u001d0\u00158\u001d(\u0013.");
         case 1:
            return sprqad.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0015K\t");
         default:
            return sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u00127\u00123\u000b2\\\f\u0018:*=\u00105\u0018=\b3\u000e\b\u0005,\u0019|\n=\u0010)\u0019r");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprqad.spr_u2156__u201C_/* $VF was: spr⅖“ */("1E\u000bM\u0003E\u0013K\u0015");
         case 1:
            return sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("(.\u00132");
         default:
            return sprqad.spr_u2156__u201C_/* $VF was: spr⅖“ */("2J\fJ\bS\t\u00047@\u0001r\u0006H\u000e@\u0006P\bV3]\u0017AGR\u0006H\u0012AI");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u001d0\u00158\u001d(\u0013.").equals(s)) {
         return 0;
      } else if (sprqad.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0015K\t").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(
            sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */(")2\u00172\u0013+\u0012|,8\u001a\n\u001d0\u00158\u001d(\u0013.(%\f9\\2\u001d1\u0019r")
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2;
      int k1 = 5 << 4 ^ 4 << 1;
      int l1 = (2 ^ 5) << 4 ^ 5 << 1;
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
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }
}
