package com.spire.presentation.packages;

public final class sprxmaa {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 0;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0013\u000f\u0015\u0014\u001c").equals(s)) {
         return 0;
      } else if (spruofa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";p\ft").equals(s)) {
         return 1;
      } else if ("Text".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'\u0013\u0019\u0013\u001d\n\u001c]4\u000f\u0013\u0010\u0017+\u0017\u000f\u0006<\u001c\u001e\u001a\u0012\u0000]\u001c\u001c\u001f\u0018\\"
            )
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spruofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&p\u0019v\u0002\u007f");
         case 1:
            return spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0013\u001a\u0017");
         case 2:
            return "Text";
         default:
            return spruofa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u007f\u0000\u007f\u0004f\u00051-c\n|\u000eG\u000ec\u001fP\u0005r\u0003~\u00191\u001dp\u0007d\u000e?");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0013\u000f\u0015\u0014\u001c");
         case 1:
            return spruofa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";p\ft");
         case 2:
            return "Text";
         default:
            return spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(\u001c\u0016\u001c\u0012\u0005\u0013R;\u0000\u001c\u001f\u0018$\u0018\u0000\t3\u0013\u0011\u0015\u001d\u000fR\u000b\u0013\u0011\u0007\u0018\\"
            );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = 5 << 3 ^ 3;
      int i2 = (2 ^ 5) << 4;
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
}
