package com.spire.presentation.drawing.animation;

import com.spire.presentation.Shape;
import com.spire.presentation.collections.AnimationEffectCollection;
import com.spire.presentation.packages.sprwvn;
import java.util.Iterator;

public class GraphicAnimation {
   public AnimationEffectCollection spr_u2020_;
   public Shape spr_u2026_;
   public int spr_u203C_;
   public GraphicBuildType spr_u201D_;
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2511__u253A_/* $VF was: spr┑┺ */() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((AnimationEffect)a.next()).spr_u233B_ = this;
      }
   }

   public GraphicBuildType getBuildType() {
      return this.spr_u201D_;
   }

   public GraphicAnimation() {
      this.spr_u203C_ = -1;
      this.spr_u201D_ = GraphicBuildType.BUILD_AS_ONE;
   }

   public void spr_u2518__u253A_/* $VF was: spr┘┺ */(AnimationEffectCollection animationeffectcollection) {
      this.spr_u2020_ = animationeffectcollection;
   }

   public AnimationEffect addEffect(
      AnimationEffectType animationeffecttype, AnimationEffectSubtype animationeffectsubtype, AnimationTriggerType animationtriggertype
   ) throws Exception {
      TimeNodePresetClassType a = AnimationEffect.spr_u21AE__u253A_/* $VF was: spr↮┺ */(animationeffecttype, animationeffectsubtype);
      AnimationEffect ax = this.spr_u2020_.spr_u2534__u3020_/* $VF was: spr┴〠 */(this.spr_u2026_, animationeffecttype, animationeffectsubtype, a, animationtriggertype);
      this.spr_u2031_.add(ax);
      this.spr_u2511__u253A_/* $VF was: spr┑┺ */();
      return ax;
   }

   public AnimationEffectCollection spr_u2506__u2539_/* $VF was: spr┆┹ */() {
      return this.spr_u2020_;
   }

   public void spr_u2513__u253A_/* $VF was: spr┓┺ */(AnimationEffect animationeffect) {
      this.spr_u2031_.add(animationeffect);
   }

   public Shape spr_u2544__u253A_/* $VF was: spr╄┺ */() {
      return this.spr_u2026_;
   }

   public void setBuildType(GraphicBuildType graphicbuildtype) {
      this.spr_u201D_ = graphicbuildtype;
   }
}
