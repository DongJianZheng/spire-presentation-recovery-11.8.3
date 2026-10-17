package com.spire.presentation.packages;

@sprtea
public final class sprcnaa {
   public static final int spr_u203B_ = 8;
   public static final int spr_u00A7_ = 7;
   public static final int spr_u2046_ = 0;
   public static final int spr_u2122_ = 14;
   public static final int spr_u2021_ = 23;
   public static final int spr_u2022_ = 6;
   public static final int spr_u00AE_ = 16;
   public static final int spr_u00A9_ = 13;
   public static final int spr_u2019_ = 12;
   public static final int spr_u00B6_ = 10;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 15;
   public static final int spr_u2020_ = 11;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 9;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (3 ^ 5) << 3 ^ 4;
      int i1 = (3 ^ 5) << 4 ^ 2 << 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@_J").equals(s)) {
         return 0;
      } else if (sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("!w\u000fw\ru\u0006").equals(s)) {
         return 1;
      } else if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("s]XHY[c@^B").equals(s)) {
         return 2;
      } else if (sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u000b\u007f\u000fz\u001a").equals(s)) {
         return 23;
      } else if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("l^AE]P\\EF_H").equals(s)) {
         return 4;
      } else if (sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u000fw\u0017").equals(s)) {
         return 5;
      } else if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("i]@^K").equals(s)) {
         return 6;
      } else if (sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0011s\u0006l\nx\u0004").equals(s)) {
         return 7;
      } else if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("vC^X").equals(s)) {
         return 8;
      } else if (sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("+w\u0011e\u000b").equals(s)) {
         return 9;
      } else if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("b^]_F_H").equals(s)) {
         return 10;
      } else if (sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\fp\u0017").equals(s)) {
         return 11;
      } else if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("|DACFBJ").equals(s)) {
         return 12;
      } else if (sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0016x\u0010s\u0017").equals(s)) {
         return 13;
      } else if (sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("eGCJT\u007f^F_[").equals(s)) {
         return 14;
      } else if (sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0014y3y\nx\u0017").equals(s)) {
         return 15;
      } else {
         throw new IllegalArgumentException(sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("dAZA^X_\u000f}FVGE}XHeVAJ\u0011APBT\u0001"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[16];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 23;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 8;
      aint[9] = 9;
      aint[10] = 10;
      aint[11] = 11;
      aint[12] = 12;
      aint[13] = 13;
      aint[14] = 14;
      aint[15] = 15;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\fx\u0006");
         case 1:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("mPCPARJ");
         case 2:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0011\u007f\u0004~\u0017D\fy\u000e");
         case 3:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         default:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("6x\bx\fa\r6/\u007f\u0004~\u0017D\nq7o\u0013sC`\u0002z\u0016sM");
         case 4:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */(" y\rb\u0011w\u0010b\nx\u0004");
         case 5:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("wCP[");
         case 6:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("%z\fy\u0007");
         case 7:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("w]TJKF_H");
         case 8:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u000fy\u0014");
         case 9:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("gP]BG");
         case 10:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */(".y\u0011x\nx\u0004");
         case 11:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("b@W[");
         case 12:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("0c\rd\ne\u0006");
         case 13:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("bZ_\\T[");
         case 14:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u000bd\u0006s3y\nx\u0017");
         case 15:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("eX^\u007f^F_[");
         case 23:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("rGXC]V");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@_J");
         case 1:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("!w\u000fw\ru\u0006");
         case 2:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("s]XHY[c@^B");
         case 3:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         default:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("z_D_@FA\u0011cXHY[cFV{H_T\u000fGN]ZT\u0001");
         case 4:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("l^AE]P\\EF_H");
         case 5:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u000fw\u0017");
         case 6:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("i]@^K");
         case 7:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0011s\u0006l\nx\u0004");
         case 8:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("vC^X");
         case 9:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("+w\u0011e\u000b");
         case 10:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("b^]_F_H");
         case 11:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\fp\u0017");
         case 12:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("|DACFBJ");
         case 13:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0016x\u0010s\u0017");
         case 14:
            return sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("eGCJT\u007f^F_[");
         case 15:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0014y3y\nx\u0017");
         case 23:
            return sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u000b\u007f\u000fz\u001a");
      }
   }
}
