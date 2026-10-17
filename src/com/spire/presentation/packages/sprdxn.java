package com.spire.presentation.packages;

@sprtea
public final class sprdxn {
   public static final int spr_u2022_ = 6;
   public static final int spr_u00AE_ = 8;
   public static final int spr_u00A9_ = 7;
   public static final int spr_u2019_ = 11;
   public static final int spr_u00B6_ = 3;
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 9;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 10;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 1;
      int l1 = (2 ^ 5) << 3 ^ 4;
      int i2 = 4 << 3;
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

            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0006\u001f\f");
         case 1:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("f|P)\u0003");
         case 2:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(@\u000b");
         case 3:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~n)w*\u0006(\u0007");
         case 4:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(@\b");
         case 5:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~w*T");
         case 6:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(C\b");
         case 7:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~w*C");
         case 8:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(B\u000b");
         case 9:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~w+W");
         case 10:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(B\u001c");
         default:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("MXsXwAv\u0016HR~uw[hZqWvU}uwD}\u0016nWtC}\u0018");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[11];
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
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0006\u001f\f");
         case 1:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("f|P)\u0003");
         case 2:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(@\u000b");
         case 3:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~n)w*\u0006(\u0007");
         case 4:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(@\b");
         case 5:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~w*T");
         case 6:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(C\b");
         case 7:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~w*C");
         case 8:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(B\u000b");
         case 9:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~w+W");
         case 10:
            return sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(B\u001c");
         default:
            return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("MXsXwAv\u0016HR~uw[hZqWvU}uwD}\u0016nWtC}\u0018");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0006\u001f\f").equals(s)) {
         return 0;
      } else if (sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("f|P)\u0003").equals(s)) {
         return 1;
      } else if (sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(@\u000b").equals(s)) {
         return 2;
      } else if (sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~n)w*\u0006(\u0007").equals(s)) {
         return 3;
      } else if (sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(@\b").equals(s)) {
         return 4;
      } else if (sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~w*T").equals(s)) {
         return 5;
      } else if (sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(C\b").equals(s)) {
         return 6;
      } else if (sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~w*C").equals(s)) {
         return 7;
      } else if (sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(B\u000b").equals(s)) {
         return 8;
      } else if (sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("HR~w+W").equals(s)) {
         return 9;
      } else if (sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\r\u0017(B\u001c").equals(s)) {
         return 10;
      } else {
         throw new IllegalArgumentException(sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("cv]vYoX8f|P[YuFt_yX{S[YjS8Xy[}\u0018"));
      }
   }
}
