package com.spire.presentation.packages;

@sprtea
public final class spruoo {
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 5;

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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0015o\u0013g");
         case 1:
            return sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\t\r\u000b\u0011");
         case 2:
            return sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */(".f\u0002w\u000fq\u001fg");
         case 3:
            return sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0018\u001c\u0011/\u000b\t\u001d\u0001\u001c\u0006\r");
         case 4:
            return sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("6j\u0014f\u001bq=q\u001bg\u0013f\u0014w");
         default:
            return sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0006\u0012\u0006\u0016\u001f\u0017H>\f\u0010*\u000b\u001d\n\u0000-\u0011\t\rY\u001e\u0018\u0004\f\rW");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0015o\u0013g").equals(s)) {
         return 0;
      } else if (sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\t\r\u000b\u0011").equals(s)) {
         return 1;
      } else if (sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */(".f\u0002w\u000fq\u001fg").equals(s)) {
         return 2;
      } else if (sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0018\u001c\u0011/\u000b\t\u001d\u0001\u001c\u0006\r").equals(s)) {
         return 3;
      } else if (sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("6j\u0014f\u001bq=q\u001bg\u0013f\u0014w").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(
            sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0017\u0003\u0017\u0007\u000e\u0006Y/\u001d\u0001;\u001a\f\u001b\u0011<\u0000\u0018\u001cH\u0017\t\u0014\rW")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0015o\u0013g");
         case 1:
            return sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\t\r\u000b\u0011");
         case 2:
            return sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */(".f\u0002w\u000fq\u001fg");
         case 3:
            return sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0018\u001c\u0011/\u000b\t\u001d\u0001\u001c\u0006\r");
         case 4:
            return sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("6j\u0014f\u001bq=q\u001bg\u0013f\u0014w");
         default:
            return sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0006\u0012\u0006\u0016\u001f\u0017H>\f\u0010*\u000b\u001d\n\u0000-\u0011\t\rY\u001e\u0018\u0004\f\rW");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 5 << 1;
      int k1 = 3 ^ 5;
      int l1 = 4 << 3 ^ 3 ^ 5;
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
}
