package com.spire.presentation.packages;

public final class sprnnaa {
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 7;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 9;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int k1 = 5 << 3 ^ 2 ^ 5;
      int l1 = 5 << 3 ^ 3;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 6:

            return spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0013[\u0017I\u001fC\u0013");
         case 7:
            return sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\qju\u007fh");
         case 8:
            return spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0017B\u001a");
         case 9:
            return sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zj\u007fowvy_lwkh");
         default:
            return spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0018D\u0018@\u0001AVf\u001bN\u0011J\"V\u0006JVY\u0017C\u0003JX");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 6;
      aint[1] = 7;
      aint[2] = 8;
      aint[3] = 9;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("S}jyxqr}").equals(s)) {
         return 6;
      } else if (spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u001f[\u001bN\u0006").equals(s)) {
         return 7;
      } else if (sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fyst").equals(s)) {
         return 8;
      } else if (spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0004N\u0001F\u0018H1]\u0019Z\u0006").equals(s)) {
         return 9;
      } else {
         throw new IllegalArgumentException(sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mpspwiv>Qsyy}Jan}>v\u007fu{6"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 6:

            return spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0013[\u0017I\u001fC\u0013");
         case 7:
            return sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\qju\u007fh");
         case 8:
            return spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0017B\u001a");
         case 9:
            return sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zj\u007fowvy_lwkh");
         default:
            return spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0018D\u0018@\u0001AVf\u001bN\u0011J\"V\u0006JVY\u0017C\u0003JX");
      }
   }
}
