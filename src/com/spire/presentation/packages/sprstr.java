package com.spire.presentation.packages;

public class sprstr extends sprdvr {
   private sprfcs spr_u203C_;
   private double spr_u201D_;
   private sprfcs spr_u2031_;

      public sprstr(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      com.spire.presentation.packages.sprfcs recoveredValue0 = ((com.spire.presentation.packages.sprstr)(this)).spr_u2031_;
      com.spire.presentation.packages.sprfcs recoveredValue1 = ((com.spire.presentation.packages.sprstr)(this)).spr_u203C_;
      double recoveredValue2 = this.spr_u21C7__u2545_((com.spire.presentation.packages.sprfcs)(recoveredValue0), (com.spire.presentation.packages.sprfcs)(recoveredValue1));
      this.spr_u201D_ = recoveredValue2;
      return;
   }


   @Override
   public sprubs spr_u2523__u2545_/* $VF was: spr┣╅ */(double d0, double d1, boolean i) {
      sprubs a = sprfcs.spr_u244A__u2543_/* $VF was: spr⑊╃ */(this.spr_u2031_, this.spr_u203C_).spr_u253D__u203C_/* $VF was: spr┽‼ */();
      return i
         ? new sprubs(-a.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * d1, a.spr_u2595__u253E_/* $VF was: spr▕┾ */() * d1)
         : new sprubs(a.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * d1, -a.spr_u2595__u253E_/* $VF was: spr▕┾ */() * d1);
   }

   @Override
   public sprdvr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprstr(this.spr_u2031_, this.spr_u203C_);
   }

   @Override
   public double spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_;
   }

   @Override
   public sprdvr spr_u2538__u2545_/* $VF was: spr┸╅ */(double d0) {
      sprubs sprubs = com.spire.presentation.packages.sprubs.spr_u2583__u2543_/* $VF was: spr▃╃ */(sprfcs.spr_u244A__u2543_/* $VF was: spr⑊╃ */(this.spr_u2031_, this.spr_u203C_).spr_u2502__u2544_/* $VF was: spr│╄ */(), d0);
      return new sprstr(sprubs.spr_u2595__u2543_/* $VF was: spr▕╃ */(this.spr_u2031_, sprubs), sprubs.spr_u2595__u2543_/* $VF was: spr▕╃ */(this.spr_u203C_, sprubs));
   }

   @Override
   public sprfcs spr_u258E__u2544_/* $VF was: spr▎╄ */(double d0) {
      double a = this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) * d0;
      double d2 = this.spr_u2031_.spr_u3181_() + (this.spr_u203C_.spr_u3181_() - this.spr_u2031_.spr_u3181_()) * d0;
      return new sprfcs(a, d2);
   }

   private double spr_u21C7__u2545_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      double recoveredValue0 = ((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = ((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue2 = (recoveredValue0 - recoveredValue1);
      double recoveredValue3 = recoveredValue2;
      double recoveredValue4 = ((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_();
      double recoveredValue5 = ((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_();
      double recoveredValue6 = (recoveredValue4 - recoveredValue5);
      double recoveredValue7 = recoveredValue6;
      double recoveredValue8 = (recoveredValue3 * recoveredValue3);
      double recoveredValue9 = (recoveredValue7 * recoveredValue7);
      double recoveredValue10 = (recoveredValue8 + recoveredValue9);
      double recoveredValue11 = java.lang.Math.sqrt((double)(recoveredValue10));
      return (double)(recoveredValue11);
   }
}
