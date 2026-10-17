package com.spire.presentation.packages;

public class sprang extends sprqqe {
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm();
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u201D_));
      return new sprcen(sprrvm);
   }

   public sprang(byte[] abyte, byte[] abyte1) {
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = abyte1;
   }

   public static sprang spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprang) {
         return (sprang)object;
      } else {
         return object != null ? new sprang(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   /** @deprecated */
   public sprang(sprszm sprszm) {
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public byte[] spr_u2120__u2327_/* $VF was: spr℠⌧ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public byte[] spr_u25A1__u2327_/* $VF was: spr□⌧ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
