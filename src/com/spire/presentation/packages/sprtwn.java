package com.spire.presentation.packages;

@sprtea
public final class sprtwn {
   public static final byte spr_u203C_ = 1;
   public static final byte spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2 ^ 5;
      int k1 = 5 << 4 ^ 4 << 1;
      int l1 = 3 << 3 ^ 2 ^ 5;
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

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (0 == i) {
         return sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0018s\u0019g\r");
      } else {
         return 1 == i
            ? sprhpg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bq.m<s.q*m;")
            : sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0006y\u0006}\u001f|HF\u001as\u0006a\u0018s\u001aw\u0006f%}\fwHd\t~\u001dwF");
      }
   }

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprhpg.spr_u2156__u201C_/* $VF was: spr⅖“ */("L?b>v*").equals(s)) {
         return 0;
      } else if (sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<`\t|\u001bb\t`\r|\u001c").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprhpg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001am$m t!#\u001bq.m<s.q*m;N g*#!b\"fa"));
      }
   }

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (0 == i) {
         return sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0018s\u0019g\r");
      } else {
         return 1 == i
            ? sprhpg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bq.m<s.q*m;")
            : sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0006y\u0006}\u001f|HF\u001as\u0006a\u0018s\u001aw\u0006f%}\fwHd\t~\u001dwF");
      }
   }

   public static byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[] abyte = new byte[2];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      return abyte;
   }
}
