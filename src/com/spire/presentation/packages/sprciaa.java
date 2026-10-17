package com.spire.presentation.packages;

@sprtea
public final class sprciaa {
   public static final int spr_u00B6_ = 0;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 6;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 7;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 1;
      int l1 = (3 ^ 5) << 3 ^ 3;
      int i2 = (3 ^ 5) << 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("])}#");
         case 1:
            return "Normal";
         case 2:
            return sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("HVmplTf@l");
         case 3:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("P.r(t#Q#u)a#");
         case 4:
            return sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vl^lFlplTf@l");
         case 5:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005{'}!v\u0007u2v4");
         case 6:
            return sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("MWeW}WH\\mqaSgUl");
         default:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013}-})d(3\u000ej6{#}\u0014f*vfe'\u007f3vh");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("|f\\l").equals(s)) {
         return 0;
      } else if ("Normal".equals(s)) {
         return 1;
      } else if (spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007w\"Q#u)a#").equals(s)) {
         return 2;
      } else if (sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("qaSgUlplTf@l").equals(s)) {
         return 3;
      } else if (spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("W#\u007f#g#Q#u)a#").equals(s)) {
         return 4;
      } else if (sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("JZh\\nWHT}W{").equals(s)) {
         return 5;
      } else if (spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002v*v2v\u0007}\"P.r(t#").equals(s)) {
         return 6;
      } else {
         throw new IllegalArgumentException(sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ggYg]~\\)zpBaWg`|^l\u0012gSdW'"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("])}#");
         case 1:
            return "Normal";
         case 2:
            return sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("HVmplTf@l");
         case 3:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("P.r(t#Q#u)a#");
         case 4:
            return sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vl^lFlplTf@l");
         case 5:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005{'}!v\u0007u2v4");
         case 6:
            return sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("MWeW}WH\\mqaSgUl");
         default:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013}-})d(3\u000ej6{#}\u0014f*vfe'\u007f3vh");
      }
   }
}
