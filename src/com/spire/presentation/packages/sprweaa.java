package com.spire.presentation.packages;

@sprtea
public final class sprweaa {
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (3 ^ 5) << 3 ^ 2;
      int i1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Tab".equals(s)) {
         return 0;
      } else if ("Space".equals(s)) {
         return 1;
      } else if (sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019&#!>'0").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprthaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cV\"V&O'\u0018\u0005Q:L\u001dJ(Q%Q'_\nP(J([=];\u0018'Y$]g"));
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Tab";
         case 1:
            return "Space";
         case 2:
            return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019&#!>'0");
         default:
            return sprthaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m'S'W>Vit K=l;Y T V.{!Y;Y*L,JiN(T<]g");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Tab";
         case 1:
            return "Space";
         case 2:
            return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019&#!>'0");
         default:
            return sprthaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m'S'W>Vit K=l;Y T V.{!Y;Y*L,JiN(T<]g");
      }
   }
}
