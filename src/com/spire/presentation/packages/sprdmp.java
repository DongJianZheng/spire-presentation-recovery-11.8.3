package com.spire.presentation.packages;

@sprtea
public final class sprdmp {
   public static final int spr_u201C_ = 3;
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 5;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 6;
   public static final int spr_u2031_ = 1;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("+1\u001e+").equals(s)) {
         return 0;
      } else if (sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0014\u000b\u001a\b").equals(s)) {
         return 1;
      } else if (spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001d-\u00197").equals(s)) {
         return 2;
      } else if (sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\t\u001f\u0003\t\b").equals(s)) {
         return 3;
      } else if (spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("9'\u0018-\u001a0").equals(s)) {
         return 4;
      } else if (sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0003\u0018\t\t\u0007\u000f\u000f\r\u0003").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("?*\u0001*\u00053\u0004d,+\u00040,%\u0007-\u0006=)+\u0018!J*\u000b)\u000fj"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 4;
      int j1 = (3 ^ 5) << 4 ^ 3 << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0013\u000f\t");
         case 1:
            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0005)\u000b*");
         case 2:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\f\u000f\b\u0015");
         case 3:
            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("'+\u000e!\u0018*");
         case 4:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0005\t\u000f\u000b\u0012");
         case 5:
            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */(".!\t+\u0018%\u001e-\u001c!");
         default:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "3\u0015\r\u0015\t\f\b[ \u0014\b\u000f \u001a\u000b\u0012\n\u0002%\u0014\u0014\u001eF\r\u0007\u0017\u0013\u001eH"
            );
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("+1\u001e+");
         case 1:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0014\u000b\u001a\b");
         case 2:
            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001d-\u00197");
         case 3:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\t\u001f\u0003\t\b");
         case 4:
            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("9'\u0018-\u001a0");
         case 5:
            return sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0003\u0018\t\t\u0007\u000f\u000f\r\u0003");
         default:
            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0011\u0004/\u0004+\u001d*J\u0002\u0005*\u001e\u0002\u000b)\u0003(\u0013\u0007\u00056\u000fd\u001c%\u00061\u000fj"
            );
      }
   }
}
