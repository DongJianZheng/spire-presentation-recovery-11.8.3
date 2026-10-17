package com.spire.presentation.packages;

public final class sprdjy {
   public static final long spr_u2018_ = 8L;
   public static final long spr_u2020_ = 4L;
   public static final int spr_u2026_ = 5;
   public static final long spr_u203C_ = 0L;
   public static final long spr_u201D_ = 2L;
   public static final long spr_u2031_ = 1L;

   public static long spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("uVwGtLhCtD\u007fz[JuH}Kl").equals(s)) {
         return 0L;
      } else if (sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("NCLROYSVOQDoeYOU").equals(s)) {
         return 1L;
      } else if (sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("uVwGtLhCtD\u007fzMwT").equals(s)) {
         return 2L;
      } else if (sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("]P_A\\J@E\\BW|tLom_WopQUU").equals(s)) {
         return 4L;
      } else if (sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("HkJzIqU~IyBGiqKszLJGcqI}").equals(s)) {
         return 8L;
      } else {
         throw new IllegalArgumentException(sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v^H^LGM\u0010nclroysvoqdc\u0003^B]F\u001e"));
      }
   }

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      if (0L == i) {
         return sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("HkJzIqU~IyB[JuH}Kl");
      } else if (1L == i) {
         return sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("]P_A\\J@E\\BWeYOU");
      } else if (2L == i) {
         return sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("HkJzIqU~IyBMwT");
      } else if (4L == i) {
         return sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("NCLROYSVOQDtL~LDpQUU");
      } else {
         return 8L == i
            ? sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("uVwGtLhCtD\u007fiqKsqwcqI}")
            : sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("eM[M_T^\u0003}p\u007fa|j`e|bwp\u0010UQOEF\u001e");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 4;
      int l1 = 4 << 4 ^ 3 << 1;
      int i2 = 5 << 4 ^ 3 << 2 ^ 1;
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

   public static long[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      long[] along = new long[5];
      boolean flag = true;
      along[0] = 0L;
      along[1] = 1L;
      along[2] = 2L;
      along[3] = 4L;
      along[4] = 8L;
      return along;
   }

   public static String spr_u2532__u2515_/* $VF was: spr┲┕ */(long i) {
      if (0L == i) {
         return sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("uVwGtLhCtD\u007fz[JuH}Kl");
      } else if (1L == i) {
         return sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("NCLROYSVOQDoeYOU");
      } else if (2L == i) {
         return sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("uVwGtLhCtD\u007fzMwT");
      } else if (4L == i) {
         return sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("]P_A\\J@E\\BW|tLom_WopQUU");
      } else {
         return 8L == i
            ? sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("HkJzIqU~IyBGiqKszLJGcqI}")
            : sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("eM[M_T^\u0003}p\u007fa|j`e|bwp\u0010UQOEF\u001e");
      }
   }
}
