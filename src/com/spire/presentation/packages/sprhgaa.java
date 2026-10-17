package com.spire.presentation.packages;

@sprtea
public final class sprhgaa {
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ (2 ^ 5) << 1;
      int k1 = 3 << 3 ^ 5;
      int l1 = (2 ^ 5) << 4;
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

            return sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("VXg]h");
         case 1:
            return "Bold";
         case 2:
            return sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tg|\u007ftp=o=Wxu|fqg");
         case 3:
            return sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("viXb}rUj]e");
         default:
            return sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("H}v}rds3Pri{Ngd\u007fx3krqfx=");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("VXg]h");
         case 1:
            return "Bold";
         case 2:
            return sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tg|\u007ftp=o=Wxu|fqg");
         case 3:
            return sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("viXb}rUj]e");
         default:
            return sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("H}v}rds3Pri{Ngd\u007fx3krqfx=");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("VXg]h").equals(s)) {
         return 0;
      } else if ("Bold".equals(s)) {
         return 1;
      } else if ("Italic".equals(s)) {
         return 2;
      } else if (sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("_|qwTg|\u007ftp").equals(s)) {
         return 3;
      } else if ("Default".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("SZmZiCh\u0014KUr\\U@\u007fXc\u0014hUkQ("));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 2;
      return aint;
   }
}
