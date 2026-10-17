package com.spire.presentation.packages;

@sprtea
public final class sprsyo {
   public static final int spr_u2022_ = 6;
   public static final int spr_u00AE_ = 4;
   public static final int spr_u00A9_ = 3;
   public static final int spr_u2019_ = 2;
   public static final int spr_u00B6_ = 7;
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 11;
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 9;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 10;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("5+\u0006=\u0004-\u0011,\u0002\n\u00190\u001f'\u0013");
         case 1:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<s\u0017{\u0016k4s\u0017w");
         case 2:
            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%1\u0014\u0002\u0017)\u001f(\u000f\n\u0017)\u0013");
         case 3:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<}\u0014f3v");
         case 4:
            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0003(\u001a\u0002\u0019*\u0002\n\u0017)\u0013");
         case 5:
            return "Version";
         case 6:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0015a\u000eA\u0019{\nf4s\u0017w");
         case 7:
            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"6\u0017 \u0013)\u00176\u001d");
         case 8:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7s\u0014g\u001cs\u0019f\u000f`\u001f`");
         case 9:
            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u00137\u001f#\u0018!\u0012");
         case 10:
            return "Description";
         default:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0014y\u0014}\r|Z\\\u001b\u007f\u001fA\u000e`\u0013|\u001d2\fs\u0016g\u001f<");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("5+\u0006=\u0004-\u0011,\u0002\n\u00190\u001f'\u0013").equals(s)) {
         return 0;
      } else if (sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<s\u0017{\u0016k4s\u0017w").equals(s)) {
         return 1;
      } else if (sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%1\u0014\u0002\u0017)\u001f(\u000f\n\u0017)\u0013").equals(s)) {
         return 2;
      } else if (sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<}\u0014f3v").equals(s)) {
         return 3;
      } else if (sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0003(\u001a\u0002\u0019*\u0002\n\u0017)\u0013").equals(s)) {
         return 4;
      } else if ("Version".equals(s)) {
         return 5;
      } else if (sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0015a\u000eA\u0019{\nf4s\u0017w").equals(s)) {
         return 6;
      } else if (sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"6\u0017 \u0013)\u00176\u001d").equals(s)) {
         return 7;
      } else if (sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7s\u0014g\u001cs\u0019f\u000f`\u001f`").equals(s)) {
         return 8;
      } else if (sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u00137\u001f#\u0018!\u0012").equals(s)) {
         return 9;
      } else if ("Description".equals(s)) {
         return 10;
      } else {
         throw new IllegalArgumentException(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("/|\u0011|\u0015e\u001424s\u0017w)f\b{\u0014uZ|\u001b\u007f\u001f<"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 1 << 1;
      int k1 = 4 << 4 ^ 2 ^ 5;
      int l1 = 5 << 3 ^ 5;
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

            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("5+\u0006=\u0004-\u0011,\u0002\n\u00190\u001f'\u0013");
         case 1:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<s\u0017{\u0016k4s\u0017w");
         case 2:
            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%1\u0014\u0002\u0017)\u001f(\u000f\n\u0017)\u0013");
         case 3:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<}\u0014f3v");
         case 4:
            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0003(\u001a\u0002\u0019*\u0002\n\u0017)\u0013");
         case 5:
            return "Version";
         case 6:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0015a\u000eA\u0019{\nf4s\u0017w");
         case 7:
            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"6\u0017 \u0013)\u00176\u001d");
         case 8:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7s\u0014g\u001cs\u0019f\u000f`\u001f`");
         case 9:
            return sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u00137\u001f#\u0018!\u0012");
         case 10:
            return "Description";
         default:
            return sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0014y\u0014}\r|Z\\\u001b\u007f\u001fA\u000e`\u0013|\u001d2\fs\u0016g\u001f<");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[11];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 8;
      aint[9] = 9;
      aint[10] = 10;
      return aint;
   }
}
