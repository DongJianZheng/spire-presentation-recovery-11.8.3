package com.spire.presentation.packages;

@sprtea
public final class sprhyz {
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 0;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fQAQEHD");
         case 1:
            return sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("@~zWgeztj");
         case 2:
            return sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("lZSCK^ZN");
         case 3:
            return sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wgeztj");
         case 4:
            return sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("hMO^AZN");
         default:
            return sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("D`z`~y\u007f.]ohadzBzpzt.go}{t ");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 4;
      int k1 = 4 << 4 ^ 2 << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 5;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fQAQEHD");
         case 1:
            return sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("@~zWgeztj");
         case 2:
            return sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("lZSCK^ZN");
         case 3:
            return sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wgeztj");
         case 4:
            return sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("hMO^AZN");
         default:
            return sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("D`z`~y\u007f.]ohadzBzpzt.go}{t ");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fQAQEHD").equals(s)) {
         return 0;
      } else if (sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("@~zWgeztj").equals(s)) {
         return 1;
      } else if (sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("lZSCK^ZN").equals(s)) {
         return 2;
      } else if (sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wgeztj").equals(s)) {
         return 3;
      } else if (sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("hMO^AZN").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u007fe\u007faf`1Bpw~{e]eoek1`pct "));
      }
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
}
