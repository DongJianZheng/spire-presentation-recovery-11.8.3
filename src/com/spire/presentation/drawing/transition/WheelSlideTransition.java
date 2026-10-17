package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import java.lang.reflect.InvocationTargetException;

public class WheelSlideTransition extends Transition {
   private int spr_u2031_;

   public void setSpokes(int i) {
      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("spokes", "", 4);
   }

   public WheelSlideTransition(TransitionType transitiontype) {
      super(transitiontype);
      this.spr_u201D_ = sprnxy.spr_u201D_;
   }

   public int getSpokes() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      try {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), this.spr_u201D_).spr_u2593__u253A_/* $VF was: spr▓┺ */("spokes", "", this.spr_u2031_, 4);
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
      }
   }
}
