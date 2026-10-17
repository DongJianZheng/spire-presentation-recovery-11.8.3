package com.spire.presentation.packages;

public final class sprniaa {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("H.f;P$v9`.E$q&b?w\"m,");
         case 1:
            return sprknf.spr_u2156__u201C_/* $VF was: spr⅖“ */("6Q\tS\u001er\u0014F\u0016U\u000f@\u0012Z\u001c");
         case 2:
            return sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("H.f;W.{?L%o2");
         case 3:
            return sprknf.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\bQ?Q\b@\u0012Z\u001a@\u0012[\u0015g\u000fM\u0017Q\b");
         default:
            return sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("V%h%l<mkJ&s$q?L;w\"l%pku*o>fe");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 5;
      int l1 = 1 << 3;
      int i2 = 5 << 3 ^ 3;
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprknf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001eQ\u000bg\u0014A\tW\u001er\u0014F\u0016U\u000f@\u0012Z\u001c");
         case 1:
            return sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006f9d.E$q&b?w\"m,");
         case 2:
            return sprknf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001eQ\u000b`\u001eL\u000f{\u0015X\u0002");
         case 3:
            return sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("V8f\u000ff8w\"m*w\"l%P?z'f8");
         default:
            return sprknf.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0015_\u0015[\fZ[}\u0016D\u0014F\u000f{\u000b@\u0012[\u0015G[B\u001aX\u000eQU");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("H.f;P$v9`.E$q&b?w\"m,").equals(s)) {
         return 0;
      } else if (sprknf.spr_u2156__u201C_/* $VF was: spr⅖“ */("6Q\tS\u001er\u0014F\u0016U\u000f@\u0012Z\u001c").equals(s)) {
         return 1;
      } else if (sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("H.f;W.{?L%o2").equals(s)) {
         return 2;
      } else if (sprknf.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\bQ?Q\b@\u0012Z\u001a@\u0012[\u0015g\u000fM\u0017Q\b").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001em m$t%#\u0002n;l9w\u0004s?j$m8#%b&fe"));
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
}
