package com.spire.presentation.packages;

import com.spire.presentation.IShape;
import com.spire.presentation.drawing.animation.AnimationEffect;
import com.spire.presentation.drawing.animation.TextAnimation;
import java.util.Iterator;

public class sprybs {
   private TextAnimation spr_u2018_;
   private boolean spr_u2020_;
   private IShape spr_u2026_;
   private AnimationEffect spr_u203C_;
   private int spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2554__u2541_/* $VF was: spr╔╁ */(int i) {
      this.spr_u201D_ = i;
   }

   public void spr_u252A__u2542_/* $VF was: spr┪╂ */(sprwvn sprwvn) {
      if (this.spr_u2031_.size() <= 0) {
         Iterator a;
         Iterator iterator1 = a = this.spr_u2018_.spr_u201C_.iterator();

         while (iterator1.hasNext()) {
            AnimationEffect ax = (AnimationEffect)a.next();
            iterator1 = a;
            this.spr_u2031_.add(ax);
         }
      }

      this.spr_u2031_ = sprwvn;
   }

   public void spr_u25A9__u2541_/* $VF was: spr▩╁ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public sprwvn spr_u253D__u2542_/* $VF was: spr┽╂ */() {
      return this.spr_u2031_;
   }

   public void spr_u25A4__u2541_/* $VF was: spr▤╁ */(IShape ishape) {
      this.spr_u2026_ = ishape;
   }

   public void spr_u252B__u2542_/* $VF was: spr┫╂ */(AnimationEffect animationeffect) {
      this.spr_u203C_ = animationeffect;
   }

   public sprybs(TextAnimation textanimation) {
      this.spr_u201D_ = Integer.MIN_VALUE;
      this.spr_u2018_ = textanimation;
   }

   public boolean spr_u233A__u2542_/* $VF was: spr⌺╂ */() {
      return this.spr_u2020_;
   }

   public AnimationEffect spr_u2509__u2542_/* $VF was: spr┉╂ */() {
      return this.spr_u203C_;
   }

   public int spr_u2526__u2542_/* $VF was: spr┦╂ */() {
      return this.spr_u201D_;
   }

   public IShape spr_u2544__u253A_/* $VF was: spr╄┺ */() {
      return this.spr_u2026_;
   }
}
