package com.spire.presentation.packages;

public final class sprqnaa {
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 6;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 3;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */(",#\u0004$\u001b\u0002\u001f0\u0019%");
         case 1:
            return sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0013A\u0014^$@\u0005");
         case 2:
            return sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0004?\u001f#\u0004=<>\u00195");
         case 3:
            return "Text";
         case 4:
            return sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0000L\rK$@\u0015\\\u0018");
         case 5:
            return sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0005:\u0005>\u001c?");
         default:
            return sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("4@\n@\u000eY\u000f\u000e3Z\u0007z\u000eE\u0004@5W\u0011KAX\u0000B\u0014KO");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2 ^ 5;
      int k1 = 5 << 4;
      int l1 = 4 << 4 ^ 5;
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
         case 0:

            return sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */(",#\u0004$\u001b\u0002\u001f0\u0019%");
         case 1:
            return sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0013A\u0014^$@\u0005");
         case 2:
            return sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0004?\u001f#\u0004=<>\u00195");
         case 3:
            return "Text";
         case 4:
            return sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0000L\rK$@\u0015\\\u0018");
         case 5:
            return sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0005:\u0005>\u001c?");
         default:
            return sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("4@\n@\u000eY\u000f\u000e3Z\u0007z\u000eE\u0004@5W\u0011KAX\u0000B\u0014KO");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */(",#\u0004$\u001b\u0002\u001f0\u0019%").equals(s)) {
         return 0;
      } else if (sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0013A\u0014^$@\u0005").equals(s)) {
         return 1;
      } else if (sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0004?\u001f#\u0004=<>\u00195").equals(s)) {
         return 2;
      } else if ("Text".equals(s)) {
         return 3;
      } else if (sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0000L\rK$@\u0015\\\u0018").equals(s)) {
         return 4;
      } else if (sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0005:\u0005>\u001c?").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u000fE\u000fA\u0016@A|\u0015H5A\nK\u000fz\u0018^\u0004\u000e\u000fO\fKO"));
      }
   }
}
