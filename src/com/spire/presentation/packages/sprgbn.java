package com.spire.presentation.packages;

@sprtea
public final class sprgbn {
   public static final byte spr_u2026_ = 0;
   public static final int spr_u203C_ = 3;
   public static final byte spr_u201D_ = 1;
   public static final byte spr_u2031_ = -1;

   public static byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[] abyte = new byte[3];
      boolean flag = true;
      abyte[0] = -1;
      abyte[1] = 0;
      abyte[2] = 1;
      return abyte;
   }

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (-1 == i) {
         return sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(",-\u0016\u0006\u0007$\u000b,\u0007&");
      } else if (0 == i) {
         return "False";
      } else {
         return 1 == i ? "True" : spryoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fg1g5~4)\u0014|6e;k6l\u0018f5ez\u007f;e/lt");
      }
   }

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(",-\u0016\u0006\u0007$\u000b,\u0007&").equals(s)) {
         return -1;
      } else if ("False".equals(s)) {
         return 0;
      } else if ("True".equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(spryoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\4b4f-gzG/e6h8e?K5f6)4h7lt"));
      }
   }

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (-1 == i) {
         return sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(",-\u0016\u0006\u0007$\u000b,\u0007&");
      } else if (0 == i) {
         return "False";
      } else {
         return 1 == i ? "True" : spryoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fg1g5~4)\u0014|6e;k6l\u0018f5ez\u007f;e/lt");
      }
   }
}
