package com.spire.presentation.packages;

public class sprmbs {
   private sprtyo<String, sprjbr> spr_u2031_;

   public sprmbs(sprxfa sprxfa) {
      if (null == sprxfa) {
         throw new NullPointerException("source");
      }

      this.spr_u2031_ = new sprtyo<>();
      sprjbr[] a;
      int i = (a = sprxfa.spr_u25CF__u00AE_/* $VF was: spr●® */()).length;

      int ax;
      for (int k = ax = 0; k < i; k = ++ax) {
         sprjbr sprjbr = a[ax];
         if (!this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprjbr.spr_u215A__u00A9_/* $VF was: spr⅚© */())) {
            this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprjbr.spr_u215A__u00A9_/* $VF was: spr⅚© */(), sprjbr);
         }
      }
   }

   public sprgga spr_u2535__u2544_/* $VF was: spr┵╄ */(String s) {
      return this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s)
         ? sprybr.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u322E__u20DE__u00AE_/* $VF was: spr㈮⃞® */().spr_uFEFF__u2014__u00AE_/* $VF was: spr﻿—® */(this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s))
         : null;
   }
}
