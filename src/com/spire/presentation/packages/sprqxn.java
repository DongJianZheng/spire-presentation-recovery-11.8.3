package com.spire.presentation.packages;

@sprtea
public final class sprqxn {
   public static final int spr_u2026_ = 3;
   public static final byte spr_u203C_ = 41;
   public static final byte spr_u201D_ = 39;
   public static final byte spr_u2031_ = 40;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int k1 = (2 ^ 5) << 3 ^ 3;
      int l1 = 4 << 4 ^ 3 << 1;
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

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (39 == i) {
         return sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("K[iAc");
      } else if (41 == i) {
         return sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u001e\u0013\u0003\u000b\u0012\"\u0019\u0003\u001e\u0006\u0019");
      } else {
         return 40 == i
            ? sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("HAmmdLcId")
            : sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0019\f\u0019\b\u0000\tW%\u000e\u0013\u0012(\u0005\u0003\u0012\u0015W\u0011\u0016\u000b\u0002\u0002Y");
      }
   }

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (39 == i) {
         return sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("K[iAc");
      } else if (41 == i) {
         return sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u001e\u0013\u0003\u000b\u0012\"\u0019\u0003\u001e\u0006\u0019");
      } else {
         return 40 == i
            ? sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("HAmmdLcId")
            : sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0019\f\u0019\b\u0000\tW%\u000e\u0013\u0012(\u0005\u0003\u0012\u0015W\u0011\u0016\u000b\u0002\u0002Y");
      }
   }

   public static byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[] abyte = new byte[3];
      boolean flag = true;
      abyte[0] = 39;
      abyte[1] = 41;
      abyte[2] = 40;
      return abyte;
   }

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("K[iAc").equals(s)) {
         return 39;
      } else if (sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u001e\u0013\u0003\u000b\u0012\"\u0019\u0003\u001e\u0006\u0019").equals(s)) {
         return 41;
      } else if (sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("HAmmdLcId").equals(s)) {
         return 40;
      } else {
         throw new IllegalArgumentException(
            sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\t\u001c\t\u0018\u0010\u0019G5\u001e\u0003\u00028\u0015\u0013\u0002\u0005G\u0019\u0006\u001a\u0002Y")
         );
      }
   }
}
