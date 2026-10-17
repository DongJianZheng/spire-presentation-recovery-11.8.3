package com.spire.presentation.packages;

@sprtea
public class sprdln {
   private sprwvn spr_u2020_;
   private sprwvn spr_u2026_ = new sprwvn();
   private sprwvn spr_u203C_;
   private sprwvn spr_u201D_ = new sprwvn();
   private sprwvn spr_u2031_;

   @sprtea
   public void spr_u322B__u20E1__u2509_/* $VF was: spr㈫⃡┉ */(sprekn sprekn, float f, float f1, float f2) {
      byte b0 = 0;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, Math.abs(f));
      b0 = (byte)(b0 | 1);
      if (f1 != 0.0F) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, f1);
         b0 = (byte)(b0 | 2);
      }

      if (f2 != 0.0F) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, f2);
         b0 = (byte)(b0 | 4);
      }

      if (sprekn != null) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprekn);
         b0 = (byte)(b0 | 8);
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2020_, b0);
   }

   public sprwvn spr_u258A__u2509_/* $VF was: spr▊┉ */() {
      return this.spr_u2031_;
   }

   public sprwvn spr_u2503__u2509_/* $VF was: spr┃┉ */() {
      return this.spr_u201D_;
   }

   public sprwvn spr_u2019__u250A_/* $VF was: spr’┊ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public com.spire.presentation.packages.sprakn spr_u2530__u2509_() {
      com.spire.presentation.packages.sprakn recoveredValue1 = new com.spire.presentation.packages.sprakn((com.spire.presentation.packages.sprdln)(this), (com.spire.presentation.packages.sprsjn)(null));
      return (com.spire.presentation.packages.sprakn)(recoveredValue1);
   }

   public sprwvn spr_u2247__u2509_/* $VF was: spr≇┉ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public void spr_u215D__u2509_/* $VF was: spr⅝┉ */(float f) {
      this.spr_u322B__u20E1__u2509_/* $VF was: spr㈫⃡┉ */(null, f, 0.0F, 0.0F);
   }

   public sprdln() {
      this.spr_u2020_ = new sprwvn();
      this.spr_u203C_ = new sprwvn();
      this.spr_u2031_ = new sprwvn();
   }

   public sprwvn spr_u232C__u2509_/* $VF was: spr⌬┉ */() {
      return this.spr_u2026_;
   }
}
