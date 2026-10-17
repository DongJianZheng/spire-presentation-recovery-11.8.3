package com.spire.presentation.packages;

public class sprmlg {
   private sprszm spr_u2031_;

   public sprypg[] spr_u2156__u2042_/* $VF was: spr⅖⁂ */() {
      sprypg[] asprypg1 = new sprypg[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprypg[] asprypg = asprypg1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprypg sprypg = new sprypg(sprkam.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i)));
         i++;
         asprypg[k] = sprypg;
      }

      return asprypg;
   }

   public sprmlg(spruom spruom) {
      if (spruom.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2449__uFEFF__u2014_)) {
         throw new IllegalArgumentException(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("EaC}Y\u007fTjDKA{A/RjQzI}E|\u0000lOaS{RzC{O}\u0000xI{H/DjC}Y\u007fT`R!"));
      }

      this.spr_u2031_ = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(spruom.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public sprmlg(spruom spruom, sprxg sprxg) throws sprhng {
      if (spruom.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2449__uFEFF__u2014_)) {
         sprovl sprovl = new sprovl(sprlvm.spr_u2531__u201C_/* $VF was: spr┱“ */(spruom));

         try {
            this.spr_u2031_ = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprovl.spr_u2586__u246B_/* $VF was: spr▆⑫ */(sprxg));
         } catch (sprlyl sprlyl) {
            throw new sprhng(
               new StringBuilder().insert(0, sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z)N%C\"\u000f3@gJ?[5N$[gK&[&\u0015g")).append(sprlyl.getMessage()).toString(),
               sprlyl
            );
         }
      } else {
         throw new IllegalArgumentException(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("EaC}Y\u007fTjDKA{A/RjQzI}E|\u0000lOaS{RzC{O}\u0000xI{H/DjC}Y\u007fT`R!"));
      }
   }
}
