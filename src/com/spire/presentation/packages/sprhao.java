package com.spire.presentation.packages;

@sprtea
public final class sprhao {
   public static final int spr_u00AE_ = 3;
   public static final int spr_u00A9_ = 2;
   public static final int spr_u2019_ = 5;
   public static final int spr_u00B6_ = 9;
   public static final int spr_u201C_ = 10;
   public static final int spr_u2018_ = 8;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 7;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 6;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[10];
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
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("EvsM$'");
         case 1:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_Xd\u000f\f");
         case 2:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("EvsM'\"");
         case 3:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_Xdfd\u000fd\u007fd\f\u000b\u000e\n");
         case 4:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("BqtJSJ#Js");
         case 5:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("kZ]aza\naY");
         case 6:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("BqtJSJ Js");
         case 7:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("kZ]aza\taN");
         case 8:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("BqtJSJ&");
         case 9:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_XdkZa\n");
         default:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("G{y{}b|5BqtFft|qsgvCwga|}{2csygp<");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("kZ]\u000f\u000e");
         case 1:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("Bqt$%");
         case 2:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("kZ]\f\u000b");
         case 3:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("EvsJ$S'\"%#");
         case 4:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_Xz\u000fZ");
         case 5:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("EvsS$p");
         case 6:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_Xz\fZ");
         case 7:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("EvsS'g");
         case 8:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("kZ]\u007f\u000f");
         case 9:
            return sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("EvsGt#");
         default:
            return sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("nPPPTIU\u001ekZ]mO_UZZL_h^LHWTP\u001bHZRN[\u0015");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 1;
      int l1 = 4 << 4 ^ 2 << 2 ^ 1;
      int i2 = 2 << 3 ^ 5;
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("EvsM$'").equals(s)) {
         return 0;
      } else if (sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_Xd\u000f\f").equals(s)) {
         return 1;
      } else if (sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("EvsM'\"").equals(s)) {
         return 2;
      } else if (sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_Xdfd\u000fd\u007fd\f\u000b\u000e\n").equals(s)) {
         return 3;
      } else if (sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("BqtJSJ#Js").equals(s)) {
         return 4;
      } else if (sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("kZ]aza\naY").equals(s)) {
         return 5;
      } else if (sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("BqtJSJ Js").equals(s)) {
         return 6;
      } else if (sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("kZ]aza\taN").equals(s)) {
         return 7;
      } else if (sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("BqtJSJ&").equals(s)) {
         return 8;
      } else if (sprlkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_XdkZa\n").equals(s)) {
         return 9;
      } else {
         throw new IllegalArgumentException(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("@|~|ze{2EvsAas{vt`qDp`f{z|5|t\u007fp<"));
      }
   }
}
