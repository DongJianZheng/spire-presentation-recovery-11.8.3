package com.spire.presentation.packages;

public final class sprmkaa {
   public static final int spr_u201C_ = 3;
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 6;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("K0I:d;`-");
         case 1:
            return sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("13\u0001(\u00108");
         case 2:
            return sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("M&u7`1d+`;");
         case 3:
            return sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("&5\u001b;\u00199");
         case 4:
            return sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017`>s&");
         case 5:
            return sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001c8\u00110\u0010\u0018\u001a(");
         default:
            return sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P1n1j(k\u007fQ>g\u0013`>a:w\u007fs>i*`q");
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */(";399\u00148\u0010.").equals(s)) {
         return 0;
      } else if (sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A0q+`;").equals(s)) {
         return 1;
      } else if (sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("=%\u00054\u00102\u0014(\u00108").equals(s)) {
         return 2;
      } else if (sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("V6k8i:").equals(s)) {
         return 3;
      } else if (sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0010=\u0003%").equals(s)) {
         return 4;
      } else if (sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012l;a3`\u001bj+").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u001b7\u001b3\u00022U\b\u0014>99\u00148\u0010.U2\u00141\u0010r"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("K0I:d;`-");
         case 1:
            return sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("13\u0001(\u00108");
         case 2:
            return sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("M&u7`1d+`;");
         case 3:
            return sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("&5\u001b;\u00199");
         case 4:
            return sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017`>s&");
         case 5:
            return sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001c8\u00110\u0010\u0018\u001a(");
         default:
            return sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P1n1j(k\u007fQ>g\u0013`>a:w\u007fs>i*`q");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 5;
      int k1 = 5 << 4;
      int l1 = 3 << 3 ^ 2;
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
