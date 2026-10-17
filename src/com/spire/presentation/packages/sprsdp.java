package com.spire.presentation.packages;

@sprtea
public final class sprsdp {
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 2 ^ 5;
      int k1 = 5 << 3;
      int l1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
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

            return sprxjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u000e)\u0007.\u001f*");
         case 1:
            return sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("7(\u0004&");
         default:
            return sprxjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">!\u0000!\u00048\u0005o1&\u001b\u0002\u000e;\u0003 \u000fo\u001d.\u0007:\u000ea");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\b\"\u0001%\u0019!").equals(s)) {
         return 0;
      } else if (sprxjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1#\u0002-").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0003/\u0003+\u001a*M\u001e\u00044 !\u0019,\u0002 M*\f)\bj"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprxjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u000e)\u0007.\u001f*");
         case 1:
            return sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("7(\u0004&");
         default:
            return sprxjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">!\u0000!\u00048\u0005o1&\u001b\u0002\u000e;\u0003 \u000fo\u001d.\u0007:\u000ea");
      }
   }
}
