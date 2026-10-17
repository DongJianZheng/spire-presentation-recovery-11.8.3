package com.spire.presentation.packages;

@sprtea
public final class sprreaa {
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011@,N.LbUbm'O#\\.]");
         case 1:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u000bS$X\u0001~\u0004Z\u0003");
         case 2:
            return sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006F7K.L");
         case 3:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" N\u0004U\u0011Z\u001c");
         case 4:
            return sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\\.]+Y.L");
         default:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u000b]\u000bY\u0012XE{\u0004B\re\u0015W\u0006_\u000bQ7C\tSE@\u0004Z\u0010SK");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011@,N.LbUbm'O#\\.]");
         case 1:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u000bS$X\u0001~\u0004Z\u0003");
         case 2:
            return sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006F7K.L");
         case 3:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" N\u0004U\u0011Z\u001c");
         case 4:
            return sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\\.]+Y.L");
         default:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u000b]\u000bY\u0012XE{\u0004B\re\u0015W\u0006_\u000bQ7C\tSE@\u0004Z\u0010SK");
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
      aint[5] = 0;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011@,N.L").equals(s)) {
         return 0;
      } else if (sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u000bS$X\u0001~\u0004Z\u0003").equals(s)) {
         return 1;
      } else if (sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006F7K.L").equals(s)) {
         return 2;
      } else if (sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" N\u0004U\u0011Z\u001c").equals(s)) {
         return 3;
      } else if (sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\\.]+Y.L").equals(s)) {
         return 4;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(
            sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0X\u000eX\nA\u000b\u0016(W\u0011^6F\u0004U\fX\u0002d\u0010Z\u0000\u0016\u000bW\bSK")
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 3 << 1;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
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
