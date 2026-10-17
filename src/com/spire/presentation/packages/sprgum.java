package com.spire.presentation.packages;

public class sprgum extends sprqqe implements sprlm {
   private sprco spr_u2031_;

   public static sprgum spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(sprxfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("bGnFbJ!FuJl\u000flZr[!Md\u000fdWqChLh[mV![`HfJe"));
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ instanceof sproug ? new sprycn(true, 2, this.spr_u2031_) : new sprycn(true, 1, this.spr_u2031_);
   }

   public byte[] spr_u215C__u21C7_/* $VF was: spr⅜⇇ */() {
      return this.spr_u2031_ instanceof sproug ? ((sproug)this.spr_u2031_).spr_u222D__u21C6_/* $VF was: spr∭⇆ */() : null;
   }

   public sprgum(sprnbm sprnbm) {
      this.spr_u2031_ = sprnbm;
   }

   public sprnbm spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_ instanceof sproug ? null : sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_);
   }

   public static sprgum spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprgum) {
         return (sprgum)object;
      } else if (object instanceof sprfvg) {
         return new sprgum((sprfvg)object);
      } else if (object instanceof sprnvm) {
         sprnvm sprnvm;
         return (sprnvm = (sprnvm)object).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1
            ? new sprgum(sprnbm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, true))
            : new sprgum(sproug.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, true));
      } else {
         return new sprgum(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      }
   }

   public sprgum(sproug sproug) {
      this.spr_u2031_ = sproug;
   }
}
