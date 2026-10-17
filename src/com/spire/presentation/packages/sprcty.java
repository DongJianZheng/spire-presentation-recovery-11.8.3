package com.spire.presentation.packages;

@sprtea
public final class sprcty {
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&+\u0002$4\u0007\n9\u001f/\u0019").equals(s)) {
         return 0;
      } else if (sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("{+N%B>").equals(s)) {
         return 1;
      } else if (sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("8&\u0002.\u000e").equals(s)) {
         return 2;
      } else if (sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("z+D>R8h\u0004X>R9").equals(s)) {
         return 3;
      } else if ("Notes".equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(
            sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">$\u0000$\u0004=\u0005j8&\u0002.\u000e\u001e\u0012:\u000e\u000f\u0005?\u0006j\u0005+\u0006/E")
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 ^ 5;
      int k1 = 5 << 4 ^ 2 << 2 ^ 3;
      int l1 = 4 << 4 ^ 2 << 1;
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
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("z+^$z+D>R8");
         case 1:
            return sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\n3\u0004?\u001f");
         case 2:
            return sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019[#S/");
         case 3:
            return sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&+\u0018>\u000e8%%\u001f/\u0018");
         case 4:
            return "Notes";
         default:
            return sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("b$\\$X=Yjd&^.R\u001eN:R\u000fY?ZjA+[?Rd");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&+\u0002$4\u0007\n9\u001f/\u0019");
         case 1:
            return sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("{+N%B>");
         case 2:
            return sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("8&\u0002.\u000e");
         case 3:
            return sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */("z+D>R8h\u0004X>R9");
         case 4:
            return "Notes";
         default:
            return sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0005!\u0005%\u001c$K\u0019\u0007#\u000f/?3\u001b/.$\u001e'K<\n&\u001e/E");
      }
   }
}
