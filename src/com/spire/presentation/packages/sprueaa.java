package com.spire.presentation.packages;

@sprtea
public final class sprueaa {
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("aVLGGAeAMFR").equals(s)) {
         return 1;
      } else if (sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00059((#.").equals(s)) {
         return 2;
      } else if ("Left".equals(s)) {
         return 3;
      } else if ("Right".equals(s)) {
         return 4;
      } else if ("Default".equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("w]I]MDL\u0013oRV[hFQGKUKPCGK\\L\u0013LROV\f"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 ^ 5;
      int k1 = 1 << 3 ^ 1;
      int l1 = 4 << 4 ^ (3 ^ 5) << 1;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 3, 4, 1};
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f#2294\u001b433,f f\u0018#:')*(");
         case 2:
            return sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("pG]VVP");
         case 3:
            return "Left";
         case 4:
            return "Right";
         default:
            return sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00132-2)+(|\u000b=24\f)5(/:/?'(/3(|0=*)#r");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("aVLGGAeAMFR\u0013^\u0013fVDRW_V");
         case 2:
            return sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00059((#.");
         case 3:
            return "Left";
         case 4:
            return "Right";
         default:
            return sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("fLXL\\U]\u0002~CGJyW@VZDZARVZM]\u0002EC_WV\f");
      }
   }
}
