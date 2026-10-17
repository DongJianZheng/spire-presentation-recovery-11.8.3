package com.spire.presentation.packages;

public final class spravz {
   public static final int spr_u2019_ = 0;
   public static final int spr_u00B6_ = 0;
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 8;
   public static final int spr_u2020_ = 5;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = -1;
   public static final int spr_u2031_ = 3;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -1:

            return sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\r\r\n\u000f\u0006");
         case 0:
            return sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\f\u000f\u0006A\u001fA'\u0004\u0005\u0000\u0016\r\u0017");
         case 1:
            return "Top";
         case 2:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0012\u001d\u0003\u0016\u0005");
         case 3:
            return "Bottom";
         case 4:
            return sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\r\u0012\n\u0005\u0006");
         case 5:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0006\u0003\u0000\u001e\u0017\u0012");
         default:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"\u001d\u001c\u001d\u0018\u0004\u0019S!\u0016\u0005\u0007\u001e\u0010\u0016\u001f'\u001c\u0004\u001a\u0003\u001a\u0018\u001dW\u0005\u0016\u001f\u0002\u0016Y"
            );
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\f\u000f\u0006").equals(s)) {
         return 0;
      } else if ("Top".equals(s)) {
         return 1;
      } else if (sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0012\u001d\u0003\u0016\u0005").equals(s)) {
         return 2;
      } else if ("Bottom".equals(s)) {
         return 3;
      } else if (sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\r\u0012\n\u0005\u0006").equals(s)) {
         return 4;
      } else if (sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0006\u0003\u0000\u001e\u0017\u0012").equals(s)) {
         return 5;
      } else if (sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\r\r\n\u000f\u0006").equals(s)) {
         return -1;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(
            sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "&\u0019\u0018\u0019\u001c\u0000\u001dW%\u0012\u0001\u0003\u001a\u0014\u0012\u001b#\u0018\u0000\u001e\u0007\u001e\u001c\u0019S\u0019\u0012\u001a\u0016Y"
            )
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case -1:

            return sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\r\r\n\u000f\u0006");
         case 0:
            return sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\f\u000f\u0006A\u001fA'\u0004\u0005\u0000\u0016\r\u0017");
         case 1:
            return "Top";
         case 2:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0012\u001d\u0003\u0016\u0005");
         case 3:
            return "Bottom";
         case 4:
            return sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\r\u0012\n\u0005\u0006");
         case 5:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0006\u0003\u0000\u001e\u0017\u0012");
         default:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"\u001d\u001c\u001d\u0018\u0004\u0019S!\u0016\u0005\u0007\u001e\u0010\u0016\u001f'\u001c\u0004\u001a\u0003\u001a\u0018\u001dW\u0005\u0016\u001f\u0002\u0016Y"
            );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = (3 ^ 5) << 3 ^ 3;
      int i2 = (2 ^ 5) << 4 ^ 5;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = -1;
      aint[7] = 0;
      return aint;
   }
}
