package com.spire.presentation.packages;

@sprtea
public final class sprozn {
   public static final byte spr_u2026_ = 0;
   public static final int spr_u203C_ = 3;
   public static final byte spr_u201D_ = 1;
   public static final byte spr_u2031_ = 2;

   public static byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[] abyte = new byte[3];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      abyte[2] = 2;
      return abyte;
   }

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (0 == i) {
         return sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6c\u0016i");
      } else if (1 == i) {
         return sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0003$");
      } else {
         return 2 == i
            ? sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\\=K")
            : sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4!\n!\u000e8\u000fo\" \f?\u0013*\u0012<, \u0005*A9\u0000#\u0014*O");
      }
   }

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (0 == i) {
         return sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6c\u0016i");
      } else if (1 == i) {
         return sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0003$");
      } else {
         return 2 == i
            ? sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\\=K")
            : sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4!\n!\u000e8\u000fo\" \f?\u0013*\u0012<, \u0005*A9\u0000#\u0014*O");
      }
   }

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6c\u0016i").equals(s)) {
         return 0;
      } else if (sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0003$").equals(s)) {
         return 1;
      } else if (sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\\=K").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u000f$\u000f \u0016!A\f\u000e\"\u0011=\u0004<\u0012\u0002\u000e+\u0004o\u000f.\f*O")
         );
      }
   }
}
