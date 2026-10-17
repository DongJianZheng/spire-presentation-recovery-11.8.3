package com.spire.presentation.packages;

public class spraih extends sprplh {
   public spraih(byte[] abyte) {
      super(abyte);
      if (abyte.length != 3) {
         throw new IllegalArgumentException(sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("pDkM8L|\u0005vJl\u0005+\u0005z\\l@k"));
      }
   }

   public static spraih spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spraih) {
         return (spraih)object;
      } else if (object != null) {
         byte[] abyte = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
         return new spraih(abyte);
      } else {
         return null;
      }
   }
}
