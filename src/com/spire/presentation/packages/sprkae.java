package com.spire.presentation.packages;

public class sprkae extends sprkra implements sprkj {
   private spra spr_u2031_;

   public static sprkae spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprkae) {
         return (sprkae)object;
      } else if (object instanceof sprlqe) {
         return new sprkae((sprlqe)object);
      } else if (object instanceof spryte) {
         spryte spryte;
         return (spryte = (spryte)object).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1
            ? new sprkae(spruhe.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, true))
            : new sprkae(sprxue.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, true));
      } else {
         return new sprkae(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      }
   }

   public sprkae(spruhe spruhe) {
      this.spr_u2031_ = spruhe;
   }

   public spruhe spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_ instanceof sprxue ? null : spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_);
   }

   public static sprkae spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
   }

   public sprkae(sprxue sprxue) {
      this.spr_u2031_ = sprxue;
   }

   public byte[] spr_u215C__u21C7_/* $VF was: spr⅜⇇ */() {
      return this.spr_u2031_ instanceof sprxue ? ((sprxue)this.spr_u2031_).spr_u222D__u21C6_/* $VF was: spr∭⇆ */() : null;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ instanceof sprxue ? new sprhse(true, 2, this.spr_u2031_) : new sprhse(true, 1, this.spr_u2031_);
   }
}
