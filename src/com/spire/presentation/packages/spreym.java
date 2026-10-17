package com.spire.presentation.packages;

@sprtea
public final class spreym {
   public static final int spr_u2026_ = 1952;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 1950;
   public static final int spr_u2031_ = 1951;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1950:

            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("9^*P");
         case 1951:
            return sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001c\u0015\u0015\u0012\r\u0016");
         case 1952:
            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("$H*B");
         default:
            return sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006787<.=y\t5:;\u0000-!<24\u001552/<+s/25&<}");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 1950;
      aint[1] = 1951;
      aint[2] = 1952;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 1;
      int l1 = 1 << 3;
      int i2 = 4 << 4 ^ 3;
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
      if (sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("9^*P").equals(s)) {
         return 1950;
      } else if (sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001c\u0015\u0015\u0012\r\u0016").equals(s)) {
         return 1951;
      } else if (sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("$H*B").equals(s)) {
         return 1952;
      } else {
         throw new IllegalArgumentException(sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f=2=6$7s\u0003?01\n'+68>\u001f?8%6!y=8><}"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1950:

            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("9^*P");
         case 1951:
            return sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001c\u0015\u0015\u0012\r\u0016");
         case 1952:
            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("$H*B");
         default:
            return sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006787<.=y\t5:;\u0000-!<24\u001552/<+s/25&<}");
      }
   }
}
