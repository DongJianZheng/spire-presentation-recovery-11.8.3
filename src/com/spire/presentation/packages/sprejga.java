package com.spire.presentation.packages;

public class sprejga extends sprnhga {
   private sprwvn spr_u201D_ = new sprwvn();
   public sprtyga spr_u2031_;

   @Override
   public void spr_u322D__u20DF__u203C__uFEFF__u2014_/* $VF was: spr㈭⃟‼﻿— */(sprwvn sprwvn) {
      for (Object __recoveredObject9 : this.spr_u2031_.spr_u2327__uFE34__uFEFF__u2014_/* $VF was: spr⌧︴﻿— */()) { spryhga spryhga = (spryhga)__recoveredObject9;
         if (!this.spr_u201D_.contains(spryhga)) {
            sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spryhga);
         }
      }
   }

   public sprejga(sprtyga sprtyga, sprkqga sprkqga) {
      super(sprkqga);
      this.spr_u2031_ = sprtyga;
   }

   @Override
   public boolean spr_u2511__u203C__uFEFF__u2014_/* $VF was: spr┑‼﻿— */() {
      if (!this.spr_u2031_.spr_u253A__uFE3C__uFEFF__u2014_/* $VF was: spr┺︼﻿— */()
         && !sprxrja.spr_u2440__u2440__uFEFF__u2014_/* $VF was: spr⑀⑀﻿— */(this.spr_u2031_.spr_u222F__uFE34__uFEFF__u2014_/* $VF was: spr∯︴﻿— */(), sprxrja.spr_u2589__u2440__uFEFF__u2014_/* $VF was: spr▉⑀﻿— */(0))) {
         if (sprxrja.spr_u2581__u2440__uFEFF__u2014_/* $VF was: spr▁⑀﻿— */(this.spr_u2031_.spr_u222F__uFE34__uFEFF__u2014_/* $VF was: spr∯︴﻿— */(), sprxrja.spr_u2589__u2440__uFEFF__u2014_/* $VF was: spr▉⑀﻿— */(0))
            && this.spr_u201D_.size() == 0) {
            return false;
         }

         if (this.spr_u2031_.spr_u2327__uFE34__uFEFF__u2014_/* $VF was: spr⌧︴﻿— */().size() == this.spr_u201D_.size()) {
            return true;
         }

         int i;
         for (int j = i = 0; j < this.spr_u2031_.spr_u2327__uFE34__uFEFF__u2014_/* $VF was: spr⌧︴﻿— */().size(); j = ++i) {
            sprztga sprztga;
            if (sprxrja.spr_u2581__u2440__uFEFF__u2014_/* $VF was: spr▁⑀﻿— */(
                  (sprztga = (sprztga)this.spr_u2031_.spr_u2327__uFE34__uFEFF__u2014_/* $VF was: spr⌧︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u222F__uFE34__uFEFF__u2014_/* $VF was: spr∯︴﻿— */(),
                  sprxrja.spr_u2589__u2440__uFEFF__u2014_/* $VF was: spr▉⑀﻿— */(0)
               )
               && !this.spr_u201D_.contains(sprztga)) {
               return false;
            }
         }

         return true;
      } else {
         return true;
      }
   }

   @Override
   public sprnhga spr_u257A__u203C__uFEFF__u2014_/* $VF was: spr╺‼﻿— */(String s, String s1) {
      if (this.spr_u2031_.spr_u2327__uFE34__uFEFF__u2014_/* $VF was: spr⌧︴﻿— */().size() == 0) {
         return sprnhga.spr_u254B__u2030__uFEFF__u2014_/* $VF was: spr╋‰﻿— */();
      }

      int i;
      for (int j = i = 0; j < this.spr_u2031_.spr_u2327__uFE34__uFEFF__u2014_/* $VF was: spr⌧︴﻿— */().size(); j = ++i) {
         sprztga sprztga;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
               (sprztga = (sprztga)this.spr_u2031_.spr_u2327__uFE34__uFEFF__u2014_/* $VF was: spr⌧︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i))
                  .spr_u2476__u250E_/* $VF was: spr⑶┎ */()
                  .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(),
               s
            )
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprztga.spr_u2476__u250E_/* $VF was: spr⑶┎ */().spr_u257B__u2513_/* $VF was: spr╻┓ */(), s1)) {
            if (this.spr_u201D_.contains(sprztga)) {
               return sprnhga.spr_u254B__u2030__uFEFF__u2014_/* $VF was: spr╋‰﻿— */();
            }

            this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprztga);
            this.spr_u222B__u2583_/* $VF was: spr∫▃ */().spr_u201D_ = sprztga;
            this.spr_u252F__u2030__uFEFF__u2014_/* $VF was: spr┯‰﻿— */(1);
            return this;
         }
      }

      return sprnhga.spr_u254B__u2030__uFEFF__u2014_/* $VF was: spr╋‰﻿— */();
   }

   @Override
   public boolean spr_u2122__u2030__uFEFF__u2014_/* $VF was: spr™‰﻿— */() {
      if (!this.spr_u2031_.spr_u253A__uFE3C__uFEFF__u2014_/* $VF was: spr┺︼﻿— */()
         && !sprxrja.spr_u2440__u2440__uFEFF__u2014_/* $VF was: spr⑀⑀﻿— */(this.spr_u2031_.spr_u222F__uFE34__uFEFF__u2014_/* $VF was: spr∯︴﻿— */(), sprxrja.spr_u2589__u2440__uFEFF__u2014_/* $VF was: spr▉⑀﻿— */(0))) {
         int i;
         for (int j = i = 0; j < this.spr_u2031_.spr_u2327__uFE34__uFEFF__u2014_/* $VF was: spr⌧︴﻿— */().size(); j = ++i) {
            sprztga sprztga;
            if (sprxrja.spr_u2581__u2440__uFEFF__u2014_/* $VF was: spr▁⑀﻿— */(
                  (sprztga = (sprztga)this.spr_u2031_.spr_u2327__uFE34__uFEFF__u2014_/* $VF was: spr⌧︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u222F__uFE34__uFEFF__u2014_/* $VF was: spr∯︴﻿— */(),
                  sprxrja.spr_u2589__u2440__uFEFF__u2014_/* $VF was: spr▉⑀﻿— */(0)
               )
               && !this.spr_u201D_.contains(sprztga)) {
               return false;
            }
         }

         return true;
      } else {
         return true;
      }
   }
}
