package com.spire.presentation.packages;

@sprtea
public final class sprbfaa {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 3 ^ 1;
      int j1 = 4 << 3 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 2;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("rgl~mk").equals(s)) {
         return 0;
      } else if (sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("LFBKFGJ[").equals(s)) {
         return 1;
      } else if (sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("mncqbdv").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\abafxg/J`dbham[p\u007fl/gndj'"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("rgl~mk");
         case 1:
            return sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("LFBKFGJ[");
         case 2:
            return sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("mncqbdv");
         default:
            return sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zgdg`~a)Lfbdngk]vyj)yhc|j'");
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("rgl~mk");
         case 1:
            return sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("LFBKFGJ[");
         case 2:
            return sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("mncqbdv");
         default:
            return sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zgdg`~a)Lfbdngk]vyj)yhc|j'");
      }
   }
}
