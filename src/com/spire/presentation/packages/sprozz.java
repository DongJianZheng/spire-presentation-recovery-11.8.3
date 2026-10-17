package com.spire.presentation.packages;

public final class sprozz {
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("fw_kBDE@Xayce`Uq_jX").equals(s)) {
         return 0;
      } else if (sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0017\"\u000b?$?'$\u0011?\n&*-5*\u0002.").equals(s)) {
         return 1;
      } else if (sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("fw_kBL[hSa_dB`Z|t`X`Wq^QS}B").equals(s)) {
         return 2;
      } else if (sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("59\f%\u0011\n\u0016\u000e\u000b/*-!$\u0006>\b.\u000b?").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("PXnXjAk\u0016CYjBkYqSUYv_q_jX%Xd[`\u0018"));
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0017\"\u000b?$8 %\u0001\u0004\u0003\u0018\u0000(\u0011\"\n%");
         case 1:
            return sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("fw_kBDBGYqBj[JPUWbS");
         case 2:
            return sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0017\"\u000b?,&\b.\u0001\"\u0004?\u0000'\u001c\t\u0000%\u0000*\u0011#1.\u001d?");
         case 3:
            return sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("UDlXqwvskRJPAYfChSkB");
         default:
            return sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u000b \u000b$\u0012%E\r\n$\u0011%\n?\u0000\u001b\n8\f?\f$\u000bk\u0013*\t>\u0000e");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int k1 = 5 << 4 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 3;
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("fw_kBDE@Xayce`Uq_jX");
         case 1:
            return sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0017\"\u000b?$?'$\u0011?\n&*-5*\u0002.");
         case 2:
            return sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("fw_kBL[hSa_dB`Z|t`X`Wq^QS}B");
         case 3:
            return sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("59\f%\u0011\n\u0016\u000e\u000b/*-!$\u0006>\b.\u000b?");
         default:
            return sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("ck]kYrX%pjYqXjB`fjElBlYk\u0016sWiC`\u0018");
      }
   }
}
