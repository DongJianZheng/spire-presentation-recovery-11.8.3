package com.spire.presentation.packages;

@sprtea
public final class sprqpp {
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 5;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 3;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 << 1;
      int l1 = 5 << 3 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 1 << 1;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Windows";
         case 1:
            return sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\"c4");
         case 2:
            return sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u000e\u0005 5");
         case 3:
            return sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rd(x#c(");
         case 4:
            return sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f 5");
         default:
            return sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019d'd#}\"*\u001cf-~*e>gl|-f9ob");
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Windows".equals(s)) {
         return 0;
      } else if (sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\b\u0006\u001e").equals(s)) {
         return 1;
      } else if (sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001k/E\u001f").equals(s)) {
         return 2;
      } else if (sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0001\u0002\u001d\t\u0006\u0002").equals(s)) {
         return 3;
      } else if (sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("%E\u001f").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(
            sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\b\u0004\b\u0000\u0011\u0001F?\n\u000e\u0012\t\t\u001d\u000bO\b\u000e\u000b\nH")
         );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Windows";
         case 1:
            return sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\"c4");
         case 2:
            return sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u000e\u0005 5");
         case 3:
            return sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rd(x#c(");
         case 4:
            return sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f 5");
         default:
            return sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019d'd#}\"*\u001cf-~*e>gl|-f9ob");
      }
   }
}
