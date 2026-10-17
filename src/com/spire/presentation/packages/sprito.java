package com.spire.presentation.packages;

@sprtea
public final class sprito {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 4 ^ (2 ^ 5) << 1;
      int k1 = 5 << 4 ^ 2 << 2 ^ 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 2;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\b\u0016\u0003");
         case 1:
            return "Space";
         case 2:
            return sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q(v;x\u0016z4v");
         default:
            return sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1\t\u000f\t\u000b\u0010\nG&\u0006\u0017\u000e\u0007+\u0005\u001e\u000b\u0012\u00104\u0014\u0006\n3\u001d\u0017\u0001G\u0012\u0006\b\u0012\u0001I"
            );
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r|(w").equals(s)) {
         return 0;
      } else if ("Space".equals(s)) {
         return 1;
      } else if (sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0016\u0002\u0005\f(\u000e\n\u0002").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("F4x4|-}zQ;`3p\u0016r#|/g\tc;}\u000ej*vz};~?="));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\b\u0016\u0003");
         case 1:
            return "Space";
         case 2:
            return sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q(v;x\u0016z4v");
         default:
            return sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1\t\u000f\t\u000b\u0010\nG&\u0006\u0017\u000e\u0007+\u0005\u001e\u000b\u0012\u00104\u0014\u0006\n3\u001d\u0017\u0001G\u0012\u0006\b\u0012\u0001I"
            );
      }
   }
}
