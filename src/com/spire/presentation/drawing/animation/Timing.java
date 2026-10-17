package com.spire.presentation.drawing.animation;

import com.spire.presentation.AnimationRepeatType;
import com.spire.presentation.PptObject;

public class Timing extends PptObject {
   public float spr_u2022_;
   public float spr_u00AE_;
   public float spr_u00A9_;
   public float spr_u2019_;
   public boolean spr_u00B6_;
   public float spr_u201C_;
   public EffectFillType spr_u2018_;
   public float spr_u2020_ = 0.0F;
   public AnimationTriggerType spr_u2026_;
   public AnimationRepeatType spr_u203C_;
   public float spr_u201D_;
   public AnimationRestartType spr_u2031_;

   public void setRestart(AnimationRestartType animationrestarttype) {
      this.spr_u2031_ = animationrestarttype;
   }

   public AnimationRestartType getRestart() {
      return this.spr_u2031_;
   }

   public AnimationTriggerType getTriggerType() {
      return this.spr_u2026_;
   }

   public float getAccelerate() {
      return this.spr_u2020_;
   }

   public Timing() {
      this.spr_u00AE_ = 0.0F;
      this.spr_u00B6_ = false;
      this.spr_u201D_ = Float.NaN;
      this.spr_u201C_ = 1.0F;
      this.spr_u2022_ = Float.NaN;
      this.spr_u2031_ = AnimationRestartType.NONE;
      this.spr_u2018_ = EffectFillType.NONE;
      this.spr_u2019_ = 1.0F;
      this.spr_u00A9_ = Float.NaN;
      this.spr_u203C_ = AnimationRepeatType.Number;
   }

   public void setDecelerate(float f) {
      this.spr_u00AE_ = f;
   }

   public void setTriggerType(AnimationTriggerType animationtriggertype) {
      this.spr_u2026_ = animationtriggertype;
   }

   public void setTriggerDelayTime(float f) {
      this.spr_u00A9_ = f;
   }

   public void setAnimationRepeatType(AnimationRepeatType animationrepeattype) {
      this.spr_u203C_ = animationrepeattype;
   }

   public AnimationRepeatType getAnimationRepeatType() {
      return this.spr_u203C_;
   }

   public boolean getAutoReverse() {
      return this.spr_u00B6_;
   }

   public void setSpeed(float f) {
      this.spr_u2019_ = f;
   }

   public float getRepeatCount() {
      return this.spr_u201C_;
   }

   public float getSpeed() {
      return this.spr_u2019_;
   }

   public void setRepeatCount(float f) {
      this.spr_u201C_ = f;
   }

   public float getDecelerate() {
      return this.spr_u00AE_;
   }

   public float getTriggerDelayTime() {
      return this.spr_u00A9_;
   }

   public float getDuration() {
      return this.spr_u201D_;
   }

   public void setAccelerate(float f) {
      this.spr_u2020_ = f;
   }

   public float getRepeatDuration() {
      return this.spr_u2022_;
   }

   public void setRepeatDuration(float f) {
      this.spr_u2022_ = f;
   }

   public void setAutoReverse(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public void setDuration(float f) {
      this.spr_u201D_ = f;
   }
}
