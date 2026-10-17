package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprzap implements sprdw {
   private sprwvn spr_u2018_ = new sprwvn();
   private double spr_u2020_;
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   @Override
   public double spr_u232E__u2013_/* $VF was: spr⌮– */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2516__u00AC_/* $VF was: spr┖¬ */(double d0) {
      this.spr_u2020_ = d0;
   }

   public void spr_u322F__u20E0__u2513_/* $VF was: spr㈯⃠┓ */(sprgeja sprgeja) {
      this.spr_u233A__u00A9_/* $VF was: spr⌺© */(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      this.spr_u2502__u00A9_/* $VF was: spr│© */(sprgeja.spr_u3181_());
      this.spr_u2516__u00AC_/* $VF was: spr┖¬ */(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      this.spr_u203C__u00A9_/* $VF was: spr‼© */(sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   @Override
   public void spr_u2327__u00A9_/* $VF was: spr⌧© */(double d0) {
      this.spr_u203C_ += d0;
   }

   public sprgeja spr_u2122__u2013_/* $VF was: spr™– */() {
      return new sprgeja(
         (float)this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), (float)this.spr_u3181_(), (float)this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (float)this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   @Override
   public double spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2502__u00A9_/* $VF was: spr│© */(double d0) {
      this.spr_u201D_ = d0;
   }

   public void spr_u2031__u2519_/* $VF was: spr‱┙ */(double d0) {
      double d1 = d0 - this.spr_u3181_();
      this.spr_u2502__u00A9_/* $VF was: spr│© */(d0);
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2018_.iterator();

      while (iterator1.hasNext()) {
         sprpq sprpq = (sprpq)iterator.next();
         iterator1 = iterator;
         sprpq.spr_u2502__u00A9_/* $VF was: spr│© */(sprpq.spr_u3181_() + d1);
      }
   }

   public double spr_u3181_() {
      return this.spr_u201D_;
   }

   @Override
   public boolean spr_u2013__u00A9_/* $VF was: spr–© */(sprpq sprpq, spreu spreu) {
      return this.spr_u2018_.size() == 0
         ? true
         : spreu.spr_u00AE__u00A9_/* $VF was: spr®© */(sprpq.spr_u00AC__u00A9_/* $VF was: spr¬© */()).spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + this.spr_u203C_ <= this.spr_u2031_;
   }

   @Override
   public void spr_u203C__u00A9_/* $VF was: spr‼© */(double d0) {
      this.spr_u2031_ = d0;
   }

   @Override
   public double spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u250D__u00AC_/* $VF was: spr┍¬ */(double d0) {
      this.spr_u203C_ += d0;
   }

   @Override
   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2513__u00AC_/* $VF was: spr┓¬ */(sprpq sprpq, spreu spreu) {
      sprrv sprrv = spreu.spr_u00AE__u00A9_/* $VF was: spr®© */(sprpq.spr_u00AC__u00A9_/* $VF was: spr¬© */());
      sprpq.spr_u2502__u00A9_/* $VF was: spr│© */(this.spr_u201D_ + this.spr_u203C_ + sprrv.spr_u252F__u00AC_/* $VF was: spr┯¬ */());
      this.spr_u203C_ = this.spr_u203C_ + sprrv.spr_u2542__u00AC_/* $VF was: spr╂¬ */();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2018_, sprpq);
   }

   @Override
   public void spr_u233A__u00A9_/* $VF was: spr⌺© */(double d0) {
      this.spr_u2026_ = d0;
   }
}
