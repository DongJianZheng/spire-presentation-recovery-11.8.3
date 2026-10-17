package com.spire.presentation.packages;

@sprtea
public final class sprmno {
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("naXeMxhiXixq\\m|aTm@").equals(s)) {
         return 0;
      } else if (sprjmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("HG~Ck^NO~O^WzKIAg^xKy]oJ").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("yfGfC\u007fB(ieJX@}_JE|Ai\\LM|M\\UxI(BiAm\u0002"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 1;
      int l1 = 3 << 3 ^ 2;
      int i2 = 4 << 4 ^ 2 << 2 ^ 3;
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

            return sprjmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("lcZgOzjkZkzs^o~cVoB");
         case 1:
            return sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("JE|Ai\\LM|M\\UxIKCe\\zI{_mH");
         default:
            return sprjmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("_@a@eYd\u000eOCl~f[ylcZgOzjkZkzs^o\u000e|Of[o\u0000");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("naXeMxhiXixq\\m|aTm@");
         case 1:
            return sprjmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("HG~Ck^NO~O^WzKIAg^xKy]oJ");
         default:
            return sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("]BcBg[f\fMAn|dY{naXeMxhiXixq\\m\f~MdYm\u0002");
      }
   }
}
