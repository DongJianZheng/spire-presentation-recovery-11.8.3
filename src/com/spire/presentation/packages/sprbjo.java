package com.spire.presentation.packages;

@sprtea
public final class sprbjo {
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 2;
      int l1 = (3 ^ 5) << 3 ^ 3;
      int i2 = (2 ^ 5) << 3 ^ 2 ^ 5;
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Btg");
         case 2:
            return sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=c");
         case 3:
            return sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("[uq");
         case 4:
            return sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6x\u0014w");
         case 5:
            return sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yljz");
         default:
            return sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u007f\u0019\u007f\u001df\u001c15u\u001bC\u0017v\u001b~\u001c\\\u001du\u00171\u0004p\u001ed\u0017?");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Btg");
         case 2:
            return sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=c");
         case 3:
            return sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("[uq");
         case 4:
            return sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6x\u0014w");
         case 5:
            return sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yljz");
         default:
            return sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u007f\u0019\u007f\u001df\u001c15u\u001bC\u0017v\u001b~\u001c\\\u001du\u00171\u0004p\u001ed\u0017?");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Btg").equals(s)) {
         return 1;
      } else if (sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=c").equals(s)) {
         return 2;
      } else if (sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("[uq").equals(s)) {
         return 3;
      } else if (sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6x\u0014w").equals(s)) {
         return 4;
      } else if (sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yljz").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(
            sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u001cz\u001c~\u0005\u007fRV\u0016x t\u0015x\u001d\u007f?~\u0016tR\u007f\u0013|\u0017?")
         );
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 3, 4, 5};
   }
}
