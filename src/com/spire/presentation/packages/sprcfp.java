package com.spire.presentation.packages;

@sprtea
public final class sprcfp {
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%'\u00011\u001a-\u001dr").equals(s)) {
         return 0;
      } else if (sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011z5l.p).").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(
            sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001d)\u001d-\u0004,S\u000e\t\u0001\u001c/\u0003\u0014\u00160\u0000+\u001c,S,\u0012/\u0016l")
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 2 << 1;
      int l1 = 5 << 3;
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

            return sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011z5l.p)/");
         case 1:
            return sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%'\u00011\u001a-\u001ds");
         default:
            return sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012q,q(h)?\u000be\u0004p*o\u0011z5l.p)?1~+j\"1");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%'\u00011\u001a-\u001dr");
         case 1:
            return sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011z5l.p).");
         default:
            return sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&,\u0018,\u001c5\u001db?80-\u001e2%'\u00011\u001a-\u001db\u0005#\u001f7\u0016l");
      }
   }
}
