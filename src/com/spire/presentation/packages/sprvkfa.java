package com.spire.presentation.packages;

public class sprvkfa extends spropea implements sprgha {
   private boolean spr_u201D_;
   private sprtqea spr_u2031_;

   public sprvkfa(sprtqea sprtqea) {
      this(sprtqea, false);
   }

   @Override
   public void spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */() {
      if (this.spr_u201D_) {
         this.spr_u2031_.dispose();
      }

      super.spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */();
   }

   @Override
   public sprfpfa spr_u215D__u2018_/* $VF was: spr⅝‘ */() {
      return this.spr_u2031_.spr_u215D__u2018_/* $VF was: spr⅝‘ */();
   }

   @Override
   public void spr_u2328__u2019_/* $VF was: spr⌨’ */(sprcrfa sprcrfa, sprfpfa sprfpfa, sprwfa sprwfa) {
      this.spr_u2031_.spr_u2328__u2019_/* $VF was: spr⌨’ */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprfpfa, sprwfa);
   }

   public sprtqea spr_u251D__u00A9__uFEFF__u2014_/* $VF was: spr┝©﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2550__u2019_/* $VF was: spr═’ */(sprcrfa sprcrfa, sprhba sprhba) {
      this.spr_u2031_.spr_u2550__u2019_/* $VF was: spr═’ */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprhba);
   }

   @Override
   public boolean spr_u254B__u2018_/* $VF was: spr╋‘ */() {
      return this.spr_u2031_.spr_u254B__u2018_/* $VF was: spr╋‘ */();
   }

   public sprvkfa(sprtqea sprtqea, boolean i) {
      this.spr_u25CD__u2019__uFEFF__u2014_/* $VF was: spr◍’﻿— */(sprtqea, (boolean)i);
   }

   private void spr_u25CD__u2019__uFEFF__u2014_(com.spire.presentation.packages.sprmsea arg0, boolean arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprquha recoveredValue2 = new com.spire.presentation.packages.sprquha((java.lang.String)(("image")));
         throw recoveredValue2;
      }
      try {
         java.lang.Class recoveredValue3 = com.spire.presentation.packages.sprtqea.class;
         java.lang.Object recoveredValue4 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(arg0), (java.lang.Class)(recoveredValue3));
         com.spire.presentation.packages.sprtqea recoveredValue5 = (com.spire.presentation.packages.sprtqea)((java.lang.Object)(recoveredValue4));
         com.spire.presentation.packages.sprtqea recoveredValue6 = recoveredValue5;
         if (!(recoveredValue5 != null)) {
            com.spire.presentation.packages.sprquha recoveredValue10 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprmuea.spr_u2156__u201C_((java.lang.String)(("B\u000bsC\u007f\u000ew\u0004sC\u007f\u00106\ry\u00176\u000261w\u0010b\u0006d*{\u0002q\u00066\u0017o\u0013sM"))))));
            throw recoveredValue10;
         }
         ((com.spire.presentation.packages.sprvkfa)(this)).spr_u2031_ = recoveredValue6;
         ((com.spire.presentation.packages.sprvkfa)(this)).spr_u201D_ = arg1;
         return;
      } catch (java.lang.RuntimeException recoveredValue11) {
         if ((arg1 ? 1 : 0) == 0) {
            throw recoveredValue11;
         } else {
            ((com.spire.presentation.packages.sprmsea)(arg0)).dispose();
            throw recoveredValue11;
         }
      }
   }
}
