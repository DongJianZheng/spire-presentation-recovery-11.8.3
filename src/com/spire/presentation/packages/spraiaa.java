package com.spire.presentation.packages;

public final class spraiaa {
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 4;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013j%m");
         case 1:
            return "Left";
         case 2:
            return "Right";
         case 3:
            return sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\no\fx\u0018i");
         default:
            return spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P?n?j&kqQ4}%R#d!u8k6Q(u4%'d=p4+");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 5;
      int l1 = 5 << 4 ^ 2 << 2 ^ 3;
      int i2 = 5 << 4 ^ 5 << 1;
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

            return sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(")r\u001fu");
         case 1:
            return "Left";
         case 2:
            return "Right";
         case 3:
            return spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("I0w6`\"q");
         default:
            return sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0005v\u0005r\u001csKI\u000ee\u001fJ\u0019|\u001bm\u0002s\fI\u0012m\u000e=\u001d|\u0007h\u000e3");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013j%m").equals(s)) {
         return 0;
      } else if ("Left".equals(s)) {
         return 1;
      } else if ("Right".equals(s)) {
         return 2;
      } else if (sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\no\fx\u0018i").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004k:k>r?%\u0005`)q\u0006w0u!l?b\u0005|!`qk0h4+"));
      }
   }
}
