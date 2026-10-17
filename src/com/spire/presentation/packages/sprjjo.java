package com.spire.presentation.packages;

@sprtea
public final class sprjjo {
   public static final int spr_u00B6_ = 2;
   public static final int spr_u201C_ = 7;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 5;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000et+w=").equals(s)) {
         return 0;
      } else if (spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("PTgMx\\m").equals(s)) {
         return 1;
      } else if (sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tr!~5").equals(s)) {
         return 2;
      } else if (spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("DR}S`").equals(s)) {
         return 3;
      } else if (sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("R7x1").equals(s)) {
         return 4;
      } else if (spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("y{^aPqS`").equals(s)) {
         return 5;
      } else if (sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014r5w0v<o+").equals(s)) {
         return 6;
      } else {
         throw new IllegalArgumentException(spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("AS\u007fS{Jz\u001dSY}zf\\dU}^ghzT`\u001dz\\yX:"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000et+w=");
         case 1:
            return spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("PTgMx\\m");
         case 2:
            return sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tr!~5");
         case 3:
            return spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("DR}S`");
         case 4:
            return sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("R7x1");
         case 5:
            return spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("y{^aPqS`");
         case 6:
            return sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014r5w0v<o+");
         default:
            return spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("hzVzRcS4zpTSOuM|TwNAS}I4KuQaX:");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000et+w=");
         case 1:
            return spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("PTgMx\\m");
         case 2:
            return sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tr!~5");
         case 3:
            return spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("DR}S`");
         case 4:
            return sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("R7x1");
         case 5:
            return spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("y{^aPqS`");
         case 6:
            return sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014r5w0v<o+");
         default:
            return spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("hzVzRcS4zpTSOuM|TwNAS}I4KuQaX:");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 1;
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
