package com.spire.presentation.packages;

@sprtea
public final class sprbco {
   public static final int spr_u2019_ = 12;
   public static final int spr_u00B6_ = 10;
   public static final int spr_u201C_ = 11;
   public static final int spr_u2018_ = 13;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 14;
   public static final int spr_u2031_ = 15;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">r o\u0015y\u0019~\u0004t\u001fs");
         case 2:
            return sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000f\u0013\u0000%\u0014\u0010\u0002\u001c\u0005\u0001\t\u0007T");
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         default:
            return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u001ev\u001er\u0007sPM\u0014{ o\u0015y\u0019~\u0004r\u0002I\tm\u0015=\u0006|\u001ch\u00153");
         case 10:
            return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001ez>r\u001ex");
         case 11:
            return sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\b\u00125\u0000\u0004");
         case 12:
            return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001ez%m");
         case 13:
            return sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\b\u0012'\u0003\u0003\u0007\u0007\u0012\u0003");
         case 14:
            return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" s\u0017M\u0011x\u0004u");
         case 15:
            return sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\b\u0012)\u0005\u0012\u001c\u000b\u0000\u000b");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 10, 11, 12, 13, 14, 15};
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 << 1;
      int k1 = 5 << 4 ^ 3;
      int l1 = (3 ^ 5) << 3;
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
         case 1:

            return sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\t%\u0014\u0010\u0002\u001c\u0005\u0001\u000f\u001a\b");
         case 2:
            return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$t\u0016{ o\u0015y\u0019~\u0004r\u0002/");
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         default:
            return sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "3\u001b\r\u001b\t\u0002\bU6\u0011\u0000%\u0014\u0010\u0002\u001c\u0005\u0001\t\u00072\f\u0016\u0010F\u0003\u0007\u0019\u0013\u0010H"
            );
         case 10:
            return sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u001b\u0001;\t\u001b\u0003");
         case 11:
            return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" s\u0017N\u0005\u007f");
         case 12:
            return sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u001b\u0001 \u0016");
         case 13:
            return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" s\u0017\\\u0006x\u0002|\u0017x");
         case 14:
            return sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\b\u00126\u0014\u0003\u0001\u000e");
         case 15:
            return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" s\u0017R\u0000i\u0019p\u0005p");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">r o\u0015y\u0019~\u0004t\u001fs").equals(s)) {
         return 1;
      } else if (sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000f\u0013\u0000%\u0014\u0010\u0002\u001c\u0005\u0001\t\u0007T").equals(s)) {
         return 2;
      } else if (sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001ez>r\u001ex").equals(s)) {
         return 10;
      } else if (sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\b\u00125\u0000\u0004").equals(s)) {
         return 11;
      } else if (sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001ez%m").equals(s)) {
         return 12;
      } else if (sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\b\u0012'\u0003\u0003\u0007\u0007\u0012\u0003").equals(s)) {
         return 13;
      } else if (sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" s\u0017M\u0011x\u0004u").equals(s)) {
         return 14;
      } else if (sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\b\u0012)\u0005\u0012\u001c\u000b\u0000\u000b").equals(s)) {
         return 15;
      } else {
         throw new IllegalArgumentException(
            sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%s\u001bs\u001fj\u001e= y\u0016M\u0002x\u0014t\u0013i\u001fo$d\u0000xPs\u0011p\u00153")
         );
      }
   }
}
