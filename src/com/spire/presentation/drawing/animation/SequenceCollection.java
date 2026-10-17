package com.spire.presentation.drawing.animation;

import com.spire.presentation.IShape;
import com.spire.presentation.Shape;
import com.spire.presentation.collections.AnimationEffectCollection;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprtfr;
import com.spire.presentation.packages.sprwvn;

public class SequenceCollection implements sproq {
   private sprwvn spr_u201D_ = new sprwvn();
   public TimeLine spr_u2031_;

   public AnimationEffectCollection spr_u2542__u2539_/* $VF was: spr╂┹ */(int i, Shape shape) {
      AnimationEffectCollection a = new AnimationEffectCollection(this.spr_u2031_);
      a.setTriggerShape(shape);
      a.spr_u201D_ = sprtfr.spr_u00B6_;
      a.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2582__u2542_/* $VF was: spr▂╂ */(sprtfr.spr_u00B6_);
      this.spr_u201D_.add(i, a);
      return a;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.iterator();
   }

   public void removeAt(int i) {
      this.spr_u201D_.remove(i);
   }

   public void clear() {
      this.spr_u201D_.clear();
   }

   public SequenceCollection(TimeLine timeline) {
      this.spr_u2031_ = timeline;
   }

   public AnimationEffectCollection get(int i) {
      return (AnimationEffectCollection)this.spr_u201D_.get(i);
   }

   public void remove(AnimationEffectCollection animationeffectcollection) {
      this.spr_u201D_.remove(animationeffectcollection);
   }

   public int getCount() {
      return this.spr_u201D_.size();
   }

   public AnimationEffectCollection add(IShape ishape) {
      AnimationEffectCollection a;
      (a = new AnimationEffectCollection(this.spr_u2031_)).setTriggerShape(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ishape, Shape.class));
      a.spr_u201D_ = sprtfr.spr_u00B6_;
      a.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2582__u2542_/* $VF was: spr▂╂ */(sprtfr.spr_u00B6_);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, a);
      return a;
   }
}
