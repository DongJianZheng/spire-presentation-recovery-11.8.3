package com.spire.presentation.packages;

public final class sprrbaa {
   public static final int spr_u2021_ = 12;
   public static final int spr_u2022_ = 1;
   public static final int spr_u00AE_ = 2;
   public static final int spr_u00A9_ = 9;
   public static final int spr_u2019_ = 7;
   public static final int spr_u00B6_ = 3;
   public static final int spr_u201C_ = 10;
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 6;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 8;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 4;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
      int i2 = 5 << 4 ^ 5;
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\;c=k").equals(s)) {
         return 0;
      } else if (sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("yrN{").equals(s)) {
         return 1;
      } else if (sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K;{").equals(s)) {
         return 2;
      } else if (sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\\`UWRg").equals(s)) {
         return 3;
      } else if (sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010n'g\u0010` K;{").equals(s)) {
         return 4;
      } else if (sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("y|ITx_").equals(s)) {
         return 5;
      } else if (sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K5|<H\u0011C").equals(s)) {
         return 6;
      } else if (sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("_R}ZW\\`UTx_").equals(s)) {
         return 7;
      } else if (sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010n'g\u0010` H\u0011C").equals(s)) {
         return 8;
      } else if (sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("q|StyrN{y|ITx_").equals(s)) {
         return 9;
      } else if (sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C;a3K5|<K;{\u0010` H\u0011C").equals(s)) {
         return 10;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("FSxS|J}\u001d_T}XW\\`UzSt\u001d}\\~X="));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\;c=ktstK1i5z8{");
         case 1:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("yrN{");
         case 2:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K;{");
         case 3:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\\`UWRg");
         case 4:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010n'g\u0010` K;{");
         case 5:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("y|ITx_");
         case 6:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K5|<H\u0011C");
         case 7:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("_R}ZW\\`UTx_");
         case 8:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010n'g\u0010` H\u0011C");
         case 9:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("q|StyrN{y|ITx_");
         case 10:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C;a3K5|<K;{\u0010` H\u0011C");
         default:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("h}V}RdS3qzSvyrN{T}Z3KrQfX=");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[12];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 8;
      aint[9] = 9;
      aint[10] = 10;
      aint[11] = 0;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\;c=ktstK1i5z8{");
         case 1:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("yrN{");
         case 2:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K;{");
         case 3:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\\`UWRg");
         case 4:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010n'g\u0010` K;{");
         case 5:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("y|ITx_");
         case 6:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K5|<H\u0011C");
         case 7:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("_R}ZW\\`UTx_");
         case 8:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010n'g\u0010` H\u0011C");
         case 9:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("q|StyrN{y|ITx_");
         case 10:
            return sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C;a3K5|<K;{\u0010` H\u0011C");
         default:
            return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("h}V}RdS3qzSvyrN{T}Z3KrQfX=");
      }
   }
}
