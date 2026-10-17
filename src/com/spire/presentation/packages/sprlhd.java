package com.spire.presentation.packages;

public class sprlhd extends sprtdd {
   public static final int spr_u2031_ = 24;

   public static boolean spr_u2545__uFE3C_/* $VF was: spr╅︼ */(byte[] abyte, int i) {
      return spr_u2122__uFE3C_/* $VF was: spr™︼ */(abyte, i, abyte.length - i);
   }

   public static boolean spr_u2122__uFE3C_/* $VF was: spr™︼ */(byte[] abyte, int i, int j) {
      int k;
      for (int l = k = i; l < j; l = k) {
         if (sprtdd.spr_u2545__uFE3C_/* $VF was: spr╅︼ */(abyte, k)) {
            return true;
         }

         k += 8;
      }

      return false;
   }

   public sprlhd(byte[] abyte) {
      super(abyte);
      if (spr_u2122__uFE3C_/* $VF was: spr™︼ */(abyte, 0, abyte.length)) {
         throw new IllegalArgumentException(
            sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0014\u0018\u0001\t\u0018\u001c\u0001L\u0001\u0003U\u000f\u0007\t\u0014\u0018\u0010L\u0002\t\u0014\u0007U(0?\u0010\b\u0010L\u001e\t\f"
            )
         );
      }
   }
}
