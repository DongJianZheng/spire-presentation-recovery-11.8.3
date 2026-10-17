package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.IShape;
import com.spire.presentation.Shape;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.sprdvq;
import com.spire.presentation.packages.sprler;
import com.spire.presentation.packages.sprowq;
import com.spire.presentation.packages.sprrur;
import java.lang.reflect.InvocationTargetException;

public class AnimationCommandBehavior extends CommonBehavior {
   public String spr_u2020_;
   public Shape spr_u2026_;
   public AnimationCommandType spr_u203C_;
   public float spr_u201D_;
   public sprler spr_u2031_;

   public void setType(AnimationCommandType animationcommandtype) {
      this.spr_u203C_ = animationcommandtype;
   }

   public void spr_u2595__u2539_/* $VF was: spr▕┹ */(IShape ishape) {
      this.spr_u2026_ = (Shape)ishape;
   }

   public sprrur spr_u252A__u253A_/* $VF was: spr┪┺ */() {
      return (sprrur)super.spr_u252A__u253A_/* $VF was: spr┪┺ */();
   }

   @Override
   public void spr_u2022__u253A_/* $VF was: spr•┺ */(spragr spragr) throws AppException {
      sprdvq a = (sprdvq)spragr;
      this.spr_u2020_ = a.spr_u2031_;
      this.spr_u203C_ = AnimationCommandType.getAnimationCommandTypeFromValue(a.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
      this.spr_u201D_ = a.spr_u222C_;
      this.spr_u2031_ = a.spr_u232C_;
      this.spr_u2026_ = this.spr_u2022_.spr_uFE3B_.spr_u2508__u3027_/* $VF was: spr┈〧 */(Integer.parseInt(a.spr_u2026_.spr_u2013_));
      super.spr_u2022__u253A_/* $VF was: spr•┺ */(spragr);
   }

   public String getValue() {
      return this.spr_u2020_;
   }

   public void setValue(String s) {
      this.spr_u2020_ = s;
   }

   public AnimationCommandBehavior() {
      super(new sprrur());
   }

   public AnimationCommandType getType() {
      return this.spr_u203C_;
   }

   public IShape getTarget() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u253E__u253A_/* $VF was: spr┾┺ */(spragr[] aspragr) throws IllegalAccessException, InstantiationException, InvocationTargetException, AppException {
      boolean flag = false;
      aspragr[0] = new sprdvq();
      sprdvq a = (sprdvq)aspragr[0];
      a.spr_u201D_ = sprowq.spr_u215F__u2539_/* $VF was: spr⅟┹ */(this.spr_u203C_.getValue());
      a.spr_u2031_ = this.spr_u2020_;
      a.spr_u222C_ = this.spr_u201D_;
      a.spr_u232C_ = this.spr_u2031_;
      a.spr_u2026_.spr_u2013_ = Long.toString(this.spr_u2026_.spr_u2120__u253E_/* $VF was: spr℠┾ */());
      super.spr_u253E__u253A_/* $VF was: spr┾┺ */(aspragr);
   }
}
