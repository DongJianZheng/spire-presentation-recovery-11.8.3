package com.spire.presentation.packages;

@sprtea
public final class sprwco {
   public static final int spr_u203C_ = 2;
   public static final byte spr_u201D_ = 0;
   public static final byte spr_u2031_ = 1;

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (0 == i) {
         return sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */(";B\u0006I\u0000E\u001d^");
      } else {
         return 1 == i
            ? sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0019U\u0004S\bN\u0013")
            : sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u001cG\u001cC\u0005BRo\u001eE\u0002~\u0017K\u001bC\u001c\f\u0004M\u001eY\u0017\u0002");
      }
   }

   public static byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[] abyte = new byte[2];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      return abyte;
   }

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (0 == i) {
         return sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u000fU\u0004S\bN\u0013");
      } else {
         return 1 == i
            ? sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("7T\u0006I\u0000E\u001d^")
            : sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("4O\nO\u000eV\u000f\u0001\"M\bQ3D\u0006H\u000eOAW\u0000M\u0014DO");
      }
   }

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */(";B\u0006I\u0000E\u001d^").equals(s)) {
         return 0;
      } else if (sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0019U\u0004S\bN\u0013").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'B\u0019B\u001d[\u001c\f1@\u001b\\ I\u0015E\u001dBRB\u0013A\u0017\u0002"));
      }
   }
}
