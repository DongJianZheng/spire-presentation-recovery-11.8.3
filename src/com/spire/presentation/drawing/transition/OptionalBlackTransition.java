package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import java.lang.reflect.InvocationTargetException;

public class OptionalBlackTransition extends Transition {
   private boolean spr_u2031_ = false;

   public OptionalBlackTransition(TransitionType transitiontype) {
      super(transitiontype);
   }

   public void setFromBlack(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("thruBlk", "", false);
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), sprnxy.spr_u201D_).spr_u258B__u253A_/* $VF was: spr▋┺ */("thruBlk", "", this.spr_u2031_, false);
   }

   public boolean getFromBlack() {
      return this.spr_u2031_;
   }
}
