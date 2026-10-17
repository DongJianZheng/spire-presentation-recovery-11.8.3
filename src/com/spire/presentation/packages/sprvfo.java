package com.spire.presentation.packages;

public final class sprvfo {
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 5;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("f3Q2L\u0015]1A\u0012K-M%g.H.V");
         case 1:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0005\u0006\u0004\u001b#\n\u0007\u0016?\u0012\u0003\u0010\u001f5\u001e\u001f\u001b");
         case 2:
            return sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003V4W)p8T$p$\\5Q3A\u0007M-H");
         case 3:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5\u0001\u0002\u0000\u001f'\u000e\u0003\u0012#\u0016\u0007\u001f4\u0005\u0012\u0013\u001a\u0012\u001d\u0003"
            );
         case 4:
            return sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("f3Q2L\u0015]1A\rM/A V\u0006V @(A/P");
         default:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"\u001d\u001c\u001d\u0018\u0004\u0019S2\u001e\u0011#\u001b\u0006\u00041\u0005\u0006\u0004\u001b#\n\u0007\u0016W\u0005\u0016\u001f\u0002\u0016Y"
            );
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("f3Q2L\u0015]1A\u0012K-M%g.H.V").equals(s)) {
         return 0;
      } else if (sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0005\u0006\u0004\u001b#\n\u0007\u0016?\u0012\u0003\u0010\u001f5\u001e\u001f\u001b").equals(s)) {
         return 1;
      } else if (sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003V4W)p8T$p$\\5Q3A\u0007M-H").equals(s)) {
         return 2;
      } else if (sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0001\u0002\u0000\u001f'\u000e\u0003\u0012#\u0016\u0007\u001f4\u0005\u0012\u0013\u001a\u0012\u001d\u0003")
         .equals(s)) {
         return 3;
      } else if (sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("f3Q2L\u0015]1A\rM/A V\u0006V @(A/P").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(
            sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "&\u0019\u0018\u0019\u001c\u0000\u001dW6\u001a\u0015'\u001f\u0002\u00005\u0001\u0002\u0000\u001f'\u000e\u0003\u0012S\u0019\u0012\u001a\u0016Y"
            )
         );
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 2;
      int l1 = (2 ^ 5) << 3 ^ 1;
      int i2 = 5 << 4 ^ 3 << 2 ^ 3;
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

            return sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("f3Q2L\u0015]1A\u0012K-M%g.H.V");
         case 1:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0005\u0006\u0004\u001b#\n\u0007\u0016?\u0012\u0003\u0010\u001f5\u001e\u001f\u001b");
         case 2:
            return sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003V4W)p8T$p$\\5Q3A\u0007M-H");
         case 3:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5\u0001\u0002\u0000\u001f'\u000e\u0003\u0012#\u0016\u0007\u001f4\u0005\u0012\u0013\u001a\u0012\u001d\u0003"
            );
         case 4:
            return sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("f3Q2L\u0015]1A\rM/A V\u0006V @(A/P");
         default:
            return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"\u001d\u001c\u001d\u0018\u0004\u0019S2\u001e\u0011#\u001b\u0006\u00041\u0005\u0006\u0004\u001b#\n\u0007\u0016W\u0005\u0016\u001f\u0002\u0016Y"
            );
      }
   }
}
