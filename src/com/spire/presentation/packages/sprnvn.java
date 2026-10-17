package com.spire.presentation.packages;

@sprtea
public final class sprnvn {
   public static final byte spr_u2026_ = 0;
   public static final int spr_u203C_ = 3;
   public static final byte spr_u201D_ = 2;
   public static final byte spr_u2031_ = 1;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 2;
      int l1 = 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 3;
      int j1 = l;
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

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f9(a\u001e").equals(s)) {
         return 0;
      } else if (sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("B?ebS").equals(s)) {
         return 1;
      } else if (sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f0(a\u001e").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("^I`IdPe\u0007HHgHycnW\u007fO+IjJn\t"));
      }
   }

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (0 == i) {
         return sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f9(a\u001e");
      } else if (1 == i) {
         return sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("B?ebS");
      } else {
         return 2 == i ? sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f0(a\u001e") : sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("reLeH|I+ddKdUOB{Sc\u0007}FgRn\t");
      }
   }

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (0 == i) {
         return sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f9(a\u001e");
      } else if (1 == i) {
         return sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("B?ebS");
      } else {
         return 2 == i ? sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f0(a\u001e") : sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("reLeH|I+ddKdUOB{Sc\u0007}FgRn\t");
      }
   }

   public static byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[] abyte = new byte[3];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      abyte[2] = 2;
      return abyte;
   }
}
