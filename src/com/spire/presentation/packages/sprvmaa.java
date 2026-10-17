package com.spire.presentation.packages;

public final class sprvmaa {
   public static final int spr_u2019_ = 6;
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 5;
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 7;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Left";
         case 1:
            return sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */(">E\u0013T\u0018R");
         case 2:
            return "Right";
         case 3:
            return sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("g~^\u007fDmT");
         case 4:
            return sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("9I\u000eT\u000fI\u001fU\tE");
         case 5:
            return sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("CDlE\u007ffj^cDoL");
         case 6:
            return sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("1O\nk\u001cS\u0015I\u0019A");
         case 7:
            return sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("`nIbXffj^cDoL");
         default:
            return sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(N\u0016N\u0012W\u0013\u00005O\u000fI\u0007O\u0013T\u001cL<L\u0014G\u0013M\u0018N\t\u0000\u000bA\u0011U\u0018\u000e"
            );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Left";
         case 1:
            return sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("HHeYn_");
         case 2:
            return "Right";
         case 3:
            return sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\bS\tI\u001bY");
         case 4:
            return sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("ODxYyDiX\u007fH");
         case 5:
            return sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("5I\u001aH\tk\u001cS\u0015I\u0019A");
         case 6:
            return sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("GB|fj^cDoL");
         case 7:
            return sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0018D\u0014U\u0010k\u001cS\u0015I\u0019A");
         default:
            return sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("^C`CdZe\rCByDqBeYjAJAbJe@nC\u007f\r}LgXn\u0003");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 4 << 1;
      int k1 = 4 << 3 ^ 1;
      int l1 = 5 << 4 ^ 2 << 1;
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Left".equals(s)) {
         return 0;
      } else if (sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */(">E\u0013T\u0018R").equals(s)) {
         return 1;
      } else if ("Right".equals(s)) {
         return 2;
      } else if (sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("g~^\u007fDmT").equals(s)) {
         return 3;
      } else if (sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("9I\u000eT\u000fI\u001fU\tE").equals(s)) {
         return 4;
      } else if (sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("CDlE\u007ffj^cDoL").equals(s)) {
         return 5;
      } else if (sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("1O\nk\u001cS\u0015I\u0019A").equals(s)) {
         return 6;
      } else if (sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("`nIbXffj^cDoL").equals(s)) {
         return 7;
      } else {
         throw new IllegalArgumentException(
            sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0013K\u0013O\nN]h\u0012R\u0014Z\u0012N\tA\u0011a\u0011I\u001aN\u0010E\u0013T]N\u001cM\u0018\u000e")
         );
      }
   }
}
