package com.spire.presentation.packages;

@sprtea
public final class spriko {
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 6;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 0;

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
      if (sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("L7s8i0a").equals(s)) {
         return 0;
      } else if (sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004I5").equals(s)) {
         return 1;
      } else if (sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eh?U5d:`8g5`").equals(s)) {
         return 2;
      } else if (sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016I5k=H*").equals(s)) {
         return 3;
      } else if (sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@4c\ti,v\u0016k5|").equals(s)) {
         return 4;
      } else if (sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016I5t?Q `&E?").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fk2k6r7%\u0014c\u0014`-d?l5`\r|)`yk8h<+"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aJ%E?M7");
         case 1:
            return sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R4c");
         case 2:
            return sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("s>B\u0003H2G6E1H6");
         case 3:
            return sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@4c\u0016k5|");
         case 4:
            return sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016I5t?Q k=H*");
         case 5:
            return sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@4c\ti,v\u001dp8i");
         default:
            return sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006J8J<S=\u0004\u001eB\u001eA'E5M?A\u0007]#AsR2H&A}");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 1;
      int k1 = 5 << 3 ^ 1;
      int l1 = 4 << 3 ^ 2 ^ 5;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("L7s8i0a");
         case 1:
            return sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004I5");
         case 2:
            return sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eh?U5d:`8g5`");
         case 3:
            return sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016I5k=H*");
         case 4:
            return sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@4c\ti,v\u0016k5|");
         case 5:
            return sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016I5t?Q `&E?");
         default:
            return sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P7n7j.kyH?H<q8c0i<Q u<%/d5p<+");
      }
   }
}
