package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.sprqcr;
import java.lang.reflect.InvocationTargetException;

public class AnimationRotation extends CommonBehavior {
   public float spr_u203C_ = Float.NaN;
   public float spr_u201D_;
   public float spr_u2031_ = Float.NaN;

   public float getTo() {
      return this.spr_u2031_;
   }

   public void setBy(float f) {
      this.spr_u201D_ = f;
   }

   public float getFrom() {
      return this.spr_u203C_;
   }

   public AnimationRotation() {
      this.spr_u201D_ = Float.NaN;
   }

   public void setFrom(float f) {
      this.spr_u203C_ = f;
   }

   public void setTo(float f) {
      this.spr_u2031_ = f;
   }

   public float getBy() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u253E__u253A_/* $VF was: spr┾┺ */(spragr[] aspragr) throws IllegalAccessException, InstantiationException, InvocationTargetException, AppException {
      boolean flag = false;
      aspragr[0] = new sprqcr();
      sprqcr a = (sprqcr)aspragr[0];
      a.spr_u2031_ = this.spr_u203C_;
      a.spr_u201D_ = this.spr_u2031_;
      a.spr_u203C_ = this.spr_u201D_;
      super.spr_u253E__u253A_/* $VF was: spr┾┺ */(aspragr);
   }

   @Override
   public void spr_u2022__u253A_/* $VF was: spr•┺ */(spragr spragr) throws AppException {
      sprqcr a = (sprqcr)spragr;
      this.spr_u203C_ = a.spr_u2031_;
      this.spr_u2031_ = a.spr_u201D_;
      this.spr_u201D_ = a.spr_u203C_;
      super.spr_u2022__u253A_/* $VF was: spr•┺ */(spragr);
   }
}
