package com.spire.presentation.packages;

@sprtea
public final class sprkop {
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 0;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cif|d");
         case 2:
            return sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012_)U,");
         case 3:
            return spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zwie");
         case 4:
            return sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("v7B-D\u001dQ.");
         case 5:
            return spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("]tZ~xd");
         default:
            return sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b^5^1G0\u0010\u001dX?B\u001dQ-U~F?\\+Up");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Default".equals(s)) {
         return 0;
      } else if (spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cif|d").equals(s)) {
         return 1;
      } else if (sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012_)U,").equals(s)) {
         return 2;
      } else if (spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zwie").equals(s)) {
         return 3;
      } else if (sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("v7B-D\u001dQ.").equals(s)) {
         return 4;
      } else if (spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("]tZ~xd").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("e0[0_)^~s6Q,s?C;\u00100Q3Up"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cif|d");
         case 2:
            return sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012_)U,");
         case 3:
            return spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zwie");
         case 4:
            return sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("v7B-D\u001dQ.");
         case 5:
            return spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("]tZ~xd");
         default:
            return sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b^5^1G0\u0010\u001dX?B\u001dQ-U~F?\\+Up");
      }
   }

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

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 3;
      int k1 = 5 << 3 ^ 4;
      int l1 = 5 << 4 ^ 1 << 1;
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
