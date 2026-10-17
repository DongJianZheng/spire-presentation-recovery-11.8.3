package com.spire.presentation.packages;

@sprtea
public final class sprtdo {
   public static final byte spr_u203C_ = 1;
   public static final byte spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (0 == i) {
         return sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("j@JuA]KxMA@FJH");
      } else {
         return 1 == i
            ? sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u000b\u000f\u0013%\u0019\u000e")
            : sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("zJDJ@SA\u0004iMCHbKKA\u000fRNHZA\u0001");
      }
   }

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (0 == i) {
         return sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0005\u00130\u0018\u0018\u0012=\u0014\u0004\u0019\u0003\u0013\r");
      } else {
         return 1 == i
            ? sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("jRJJ`@K")
            : sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0013\u0001\u0013\u0005\n\u0004],\u0014\u0006\u0011'\u0012\u000e\u0018J\u000b\u000b\u0011\u001f\u0018D");
      }
   }

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("j@JuA]KxMA@FJH").equals(s)) {
         return 0;
      } else if (sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u000b\u000f\u0013%\u0019\u000e").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("qAOAKXJ\u000fbFHCi@@J\u0004AEBA\u0001"));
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
