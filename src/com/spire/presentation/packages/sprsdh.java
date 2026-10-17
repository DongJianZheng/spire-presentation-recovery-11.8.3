package com.spire.presentation.packages;

public class sprsdh extends sprzgh {
   public sprsdh(sprszm sprszm) {
      super(sprszm);
   }

   public sprsdh(sprbvg sprbvg, sprmjh sprmjh) {
      super(sprbvg, sprmjh);
   }

   public sprsdh(sprmjh sprmjh) {
      super(new sprbvg(3), sprmjh);
   }

   public static sprsdh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprsdh) {
         return (sprsdh)object;
      } else {
         return object != null ? new sprsdh(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
