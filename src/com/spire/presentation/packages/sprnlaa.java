package com.spire.presentation.packages;

public final class sprnlaa {
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 1;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k_JB[_").equals(s)) {
         return 0;
      } else if (sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d%(9:>=>&9(;").equals(s)) {
         return 1;
      } else if (sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("vDVN").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002'<'8>9i\u000f\u0001\u0003\u0004\u001b\u001f6%>-6=>&9\u001d.92i9(:,y"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 2 ^ 5;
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

            return sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k_JB[_");
         case 1:
            return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d%(9:>=>&9(;");
         case 2:
            return sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("vDVN");
         default:
            return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c9\"9& 'w\u0011\u001f\u001d\u001a\u0005\u0001(; 3(# 8'\u00030',w?6%\",y");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k_JB[_");
         case 1:
            return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d%(9:>=>&9(;");
         case 2:
            return sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("vDVN");
         default:
            return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c9\"9& 'w\u0011\u001f\u001d\u001a\u0005\u0001(; 3(# 8'\u00030',w?6%\",y");
      }
   }
}
