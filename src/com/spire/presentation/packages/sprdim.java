package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprdim extends sprqqe {
   private sprddm spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprddm spr_u203B__u21AE_/* $VF was: spr※↮ */() {
      return this.spr_u201D_;
   }

   public sprdim(sprszm sprszm) {
      Enumeration enumeration;
      this.spr_u201D_ = sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */((enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement());
      this.spr_u2031_ = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public static sprdim spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprdim) {
         return (sprdim)object;
      } else {
         return object != null ? new sprdim(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_));
      return new sprcen(sprrvm);
   }

   public sprdim(sprddm sprddm, byte[] abyte) {
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = sprddm;
   }

   public static sprdim spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }
}
