package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprrwl {
   private final sprxpm[] spr_u201D_;
   private final List<sprsom> spr_u2031_ = new ArrayList<>();

   public sprrwl(sprtpl... asprtpl) {
      sprxpm[] asprxpm1 = new sprxpm[asprtpl.length];
      boolean flag = true;
      this.spr_u201D_ = asprxpm1;

      int i;
      for (int k = i = 0; k != asprtpl.length; k = i) {
         sprxpm[] asprxpm = this.spr_u201D_;
         int j = i;
         sprxpm sprxpm = new sprxpm(asprtpl[i].spr_u2509__u201D_/* $VF was: spr┉” */());
         i++;
         asprxpm[j] = sprxpm;
      }
   }

   public spryql spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprgmm sprgmm;
      sprrwl sprrwl;
      if (this.spr_u201D_.length != 0) {
         sprxpm[] asprxpm = this.spr_u201D_;
         List<sprsom> list1 = this.spr_u2031_;
         sprsom[] asprsom1 = new sprsom[0];
         boolean flag1 = true;
         sprgmm = new sprgmm(asprxpm, list1.toArray(asprsom1));
         sprrwl = this;
      } else {
         List<sprsom> list = this.spr_u2031_;
         sprsom[] asprsom = new sprsom[0];
         boolean flag = true;
         sprgmm = new sprgmm(null, list.toArray(asprsom));
         sprrwl = this;
      }

      sprrwl.spr_u2031_.clear();
      return new spryql(sprgmm);
   }

   public sprrwl spr_u2446__u2500_/* $VF was: spr⑆─ */(sprrnl sprrnl) {
      this.spr_u2031_.add(sprrnl.spr_u2509__u201D_/* $VF was: spr┉” */());
      return this;
   }
}
