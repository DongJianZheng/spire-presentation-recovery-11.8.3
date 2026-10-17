package com.spire.presentation.packages;

public class sprkkh extends sprplh {
   public sprkkh(byte[] abyte) {
      super(abyte);
      if (abyte.length != 32) {
         throw new IllegalArgumentException(sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("XoCf\u0010gT.^aD.\u0003<\u0010lIzU}"));
      }
   }

   public static sprkkh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprkkh) {
         return (sprkkh)object;
      } else if (object != null) {
         byte[] abyte = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
         return new sprkkh(abyte);
      } else {
         return null;
      }
   }
}
