package com.spire.presentation.packages;

@sprtea
public final class sprlkaa {
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 1;
      int k1 = (2 ^ 5) << 3 ^ 3;
      int l1 = (2 ^ 5) << 3 ^ 3 ^ 5;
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

            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8o\u001fg\u0019f\u0018f2r\u0018l){\rg");
         case 1:
            return sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qz{dJsno");
         default:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0013i\u0013m\nl]G\u0010`\u0018f\u0019g\u0019D\u0012l\tD\u0012p\u0010c\t\"\u000bc\u0011w\u0018,");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("[g|ozn{nQz{dJsno").equals(s)) {
         return 0;
      } else if (sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2r\u0018l){\rg").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kdudq}p*[g|ozn{nXep~Xelg\u007f~>d\u007fg{$"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8o\u001fg\u0019f\u0018f2r\u0018l){\rg");
         case 1:
            return sprzme.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qz{dJsno");
         default:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0013i\u0013m\nl]G\u0010`\u0018f\u0019g\u0019D\u0012l\tD\u0012p\u0010c\t\"\u000bc\u0011w\u0018,");
      }
   }
}
