package com.spire.presentation.packages;

import javax.crypto.Mac;
import javax.crypto.spec.PBEParameterSpec;

public class sprykg implements sprpd {
   public final sprfmg spr_u201D_;
   public final sprddm spr_u2031_;

   @Override
   public sprddm spr_u251F_/* $VF was: spr┟ */() {
      return new sprddm(this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */(), sprpen.spr_u2031_);
   }

   public sprykg(sprfmg sprfmg, sprddm sprddm) {
      this.spr_u201D_ = sprfmg;
      this.spr_u2031_ = sprddm;
   }

   @Override
   public sprsf spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprhjg {
      sprqrm sprqrm = com.spire.presentation.packages.sprqrm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */());

      try {
         sprlem sprlem = this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */();
         Mac mac = sprfmg.spr_u2030__u2327_/* $VF was: spr‰⌧ */(this.spr_u201D_).spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         PBEParameterSpec pbeparameterspec = new PBEParameterSpec(sprqrm.spr_u252A_/* $VF was: spr┪ */(), sprqrm.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
         spruck spruck = new spruck(achar);
         mac.init(spruck, pbeparameterspec);
         return new sprcpg(this, sprlem, sprqrm, mac, spruck);
      } catch (Exception exception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprcll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dU\tY\u0004^HO\u0007\u001b\u000bI\rZ\u001c^Hv)xHX\tW\u000bN\u0004Z\u001cT\u001a\u0001H"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }
}
