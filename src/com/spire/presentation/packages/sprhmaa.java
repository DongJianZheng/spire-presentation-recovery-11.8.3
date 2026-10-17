package com.spire.presentation.packages;

@sprtea
public final class sprhmaa {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 4 << 1;
      int k1 = (2 ^ 5) << 3;
      int l1 = 3 << 3 ^ 2 ^ 5;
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

            return sprnip.spr_u2156__u201C_/* $VF was: spr⅖“ */("!7\u0001=");
         case 1:
            return "Left";
         case 2:
            return "Right";
         case 3:
            return sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("abL");
         default:
            return sprnip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u00013\u00017\u00186O\u0014\u00066\n\u001a\u001d=\u000e3,4\n9\u001dx\u00199\u0003-\nv");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("@O`E");
         case 1:
            return "Left";
         case 2:
            return "Right";
         case 3:
            return sprnip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u00034");
         default:
            return sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("u`K`OyN.lgNkb|EoKMLkA|\u0000xAbUk\u000e");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprnip.spr_u2156__u201C_/* $VF was: spr⅖“ */("!7\u0001=").equals(s)) {
         return 0;
      } else if ("Left".equals(s)) {
         return 1;
      } else if ("Right".equals(s)) {
         return 2;
      } else if (sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("abL").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprnip.spr_u2156__u201C_/* $VF was: spr⅖“ */(":6\u00046\u0000/\u0001x#1\u0001=-*\n9\u0004\u001b\u0003=\u000e*O6\u000e5\nv"));
      }
   }
}
