package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.PptObject;
import com.spire.presentation.Shape;
import com.spire.presentation.collections.AnimationEffectCollection;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprybs;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class TextAnimation extends PptObject {
   public AnimationEffectCollection spr_u00AE_;
   private sprybs spr_u00A9_;
   public int spr_u2019_;
   public AnimationEffect spr_u00B6_;
   public sprwvn spr_u201C_ = new sprwvn();
   public ParagraphBuildType spr_u2018_ = ParagraphBuildType.WHOLE;
   public boolean spr_u2020_;
   public boolean spr_u2026_;
   public int spr_u201D_;
   public Shape spr_u2031_;

   public void spr_u2511__u253A_/* $VF was: spr┑┺ */() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201C_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((AnimationEffect)a.next()).spr_u203B_ = this;
      }
   }

   public AnimationEffect spr_u2500__u2539_/* $VF was: spr─┹ */(
      AnimationEffectType animationeffecttype, AnimationEffectSubtype animationeffectsubtype, AnimationTriggerType animationtriggertype
   ) throws AppException, IllegalAccessException, InvocationTargetException, InstantiationException {
      TimeNodePresetClassType timenodepresetclasstype = AnimationEffect.spr_u21AE__u253A_/* $VF was: spr↮┺ */(animationeffecttype, animationeffectsubtype);
      AnimationEffect animationeffect = null;

      TextAnimation textanimation1;
      label14: {
         try {
            animationeffect = this.spr_u00AE_
               .spr_u2534__u3020_/* $VF was: spr┴〠 */(this.spr_u2031_, animationeffecttype, animationeffectsubtype, timenodepresetclasstype, animationtriggertype);
         } catch (Exception exception) {
            textanimation1 = this;
            exception.printStackTrace();
            break label14;
         }

         textanimation1 = this;
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(textanimation1.spr_u201C_, animationeffect);
      this.spr_u2511__u253A_/* $VF was: spr┑┺ */();
      return animationeffect;
   }

   public void setBackground(AnimationEffect animationeffect) {
      if (this.spr_u00B6_ != null) {
         this.spr_u00AE_.spr_uFE3B_.remove(this.spr_u00B6_);
         this.spr_u201C_.remove(this.spr_u00B6_);
         this.spr_u00B6_ = null;
      }

      if (animationeffect != null) {
         this.spr_u00B6_ = animationeffect;
         this.spr_u00AE_.spr_uFE3B_.add(0, animationeffect);
         this.spr_u201C_.add(0, animationeffect);
      }

      this.spr_u2511__u253A_/* $VF was: spr┑┺ */();
   }

   public TextAnimation() {
      this.spr_u2019_ = -1;
      this.spr_u201D_ = Integer.MIN_VALUE;
      this.spr_u00A9_ = new sprybs(this);
   }

   public void spr_u2518__u253A_/* $VF was: spr┘┺ */(AnimationEffectCollection animationeffectcollection) {
      this.spr_u00AE_ = animationeffectcollection;
   }

   public AnimationEffect getBackground() {
      return this.spr_u00B6_;
   }

   public sprybs spr_u00A7__u253A_/* $VF was: spr§┺ */() {
      return this.spr_u00A9_;
   }

   public Shape getShapeRef() {
      return this.spr_u2031_;
   }

   public void setParagraphBuildType(ParagraphBuildType paragraphbuildtype) {
      this.spr_u2018_ = paragraphbuildtype;
   }

   public AnimationEffectCollection spr_u2506__u2539_/* $VF was: spr┆┹ */() {
      return this.spr_u00AE_;
   }

   public ParagraphBuildType getParagraphBuildType() {
      return this.spr_u2018_;
   }

   public void spr_u2513__u253A_/* $VF was: spr┓┺ */(AnimationEffect animationeffect) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201C_, animationeffect);
   }
}
