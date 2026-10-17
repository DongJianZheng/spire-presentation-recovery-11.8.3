package com.spire.presentation.packages;

public class sprkgz {
   private sprylz[] spr_u2031_;

   public sprkgz() {
      sprylz[] asprylz = new sprylz[0];
      boolean flag = true;
      this.spr_u2031_ = asprylz;
   }

   public int spr_u322D__u20DF__u2594_/* $VF was: spr㈭⃟▔ */(sprvgz sprvgz) throws Exception {
      String s = sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(sprvgz.spr_u203C_);

      int a;
      for (int l = a = 0; l < this.spr_u2031_.length; l = ++a) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_[a].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
            return a;
         }
      }

      sprylz[] asprylz1 = new sprylz[this.spr_u2031_.length + 1];
      boolean flag = true;
      sprylz[] asprylz = asprylz1;

      int ax;
      for (int k = ax = 0; k < this.spr_u2031_.length; k = ax) {
         int i1 = ax;
         sprylz sprylz = this.spr_u2031_[ax];
         ax++;
         asprylz[i1] = sprylz;
      }

      asprylz[asprylz.length - 1] = new sprylz(s, sprvgz.spr_u203C_);
      this.spr_u2031_ = asprylz;
      return this.spr_u2031_.length - 1;
   }

   public sprylz spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_[i];
   }
}
