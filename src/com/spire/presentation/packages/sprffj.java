package com.spire.presentation.packages;

public class sprffj extends sprwcj implements Cloneable {
   public sprffj() {
      super(new sprkll());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprffj sprffj = (sprffj)super.clone();
      sprffj.spr_u2031_ = new sprkll((sprkll)this.spr_u2031_);
      return sprffj;
   }
}
