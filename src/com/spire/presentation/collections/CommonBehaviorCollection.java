package com.spire.presentation.collections;

import com.spire.presentation.drawing.animation.AnimationEffect;
import com.spire.presentation.drawing.animation.CommonBehavior;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;

public class CommonBehaviorCollection implements sproq {
   public AnimationEffect spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   public CommonBehavior get(int i) {
      return (CommonBehavior)this.spr_u2031_.get(i);
   }

   public void remove(CommonBehavior commonbehavior) {
      this.spr_u2031_.remove(commonbehavior);
   }

   public int append(CommonBehavior commonbehavior) {
      commonbehavior.spr_u2022_ = this.spr_u201D_;
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, commonbehavior);
   }

   public void clear() {
      this.spr_u2031_.clear();
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public void removeAt(int i) {
      this.spr_u2031_.remove(i);
   }

   public void insert(int i, CommonBehavior commonbehavior) {
      commonbehavior.spr_u2022_ = this.spr_u201D_;
      this.spr_u2031_.add(i, commonbehavior);
   }
}
