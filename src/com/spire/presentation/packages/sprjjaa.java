package com.spire.presentation.packages;

public final class sprjjaa {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Left".equals(s)) {
         return 0;
      } else if (spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("7C\u001aR\u0011T").equals(s)) {
         return 1;
      } else if ("Right".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprsjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019c'c#z\"-\u001eb;L d+c!h\"ylc-`)#"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Left";
         case 1:
            return spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("7C\u001aR\u0011T");
         case 2:
            return "Right";
         default:
            return sprsjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\"f\"b;cl_#z\ra%j\"`)c8-:l x)#");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Left";
         case 1:
            return spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("7C\u001aR\u0011T");
         case 2:
            return "Right";
         default:
            return sprsjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\"f\"b;cl_#z\ra%j\"`)c8-:l x)#");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2;
      int k1 = (3 ^ 5) << 4 ^ 5 << 1;
      int l1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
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
