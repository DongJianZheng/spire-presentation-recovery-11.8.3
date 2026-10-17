package com.spire.presentation.packages;

public class spripg extends sprqqe {
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public spripg(byte[] abyte, byte[] abyte1) {
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = abyte1;
   }

   public byte[] spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public byte[] spr_u215F__u224B_/* $VF was: spr⅟≋ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   /** @deprecated */
   public spripg(sprszm sprszm) {
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public static spripg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spripg) {
         return (spripg)object;
      } else {
         return object != null ? new spripg(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm();
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u201D_));
      return new sprcen(sprrvm);
   }
}
