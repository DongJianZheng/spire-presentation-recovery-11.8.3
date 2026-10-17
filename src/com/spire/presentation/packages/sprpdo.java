package com.spire.presentation.packages;

@sprtea
public final class sprpdo {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u001bD\u0004F\u0007@\u0000L").equals(s)) {
         return 0;
      } else if (sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F`gwFkbw").equals(s)) {
         return 1;
      } else if (sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0000H\u001aM\u0015[\u0010}\rY\u0011\u0018").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("G|y|}e|2BvtT}|fFkbw2|s\u007fw<"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 4;
      int k1 = 3 << 3 ^ 3;
      int l1 = 4 << 4 ^ 3;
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u001bD\u0004F\u0007@\u0000L");
         case 1:
            return sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F`gwFkbw");
         case 2:
            return sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0000H\u001aM\u0015[\u0010}\rY\u0011\u0018");
         default:
            return sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("G|y|}e|2BvtT}|fFkbw2ds~gw<");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u001bD\u0004F\u0007@\u0000L");
         case 1:
            return sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F`gwFkbw");
         case 2:
            return sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0000H\u001aM\u0015[\u0010}\rY\u0011\u0018");
         default:
            return sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("G|y|}e|2BvtT}|fFkbw2ds~gw<");
      }
   }
}
