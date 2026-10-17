package com.spire.presentation.packages;

public class sprxxi extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprxxi sprxxi = (sprxxi)super.clone();
      sprxxi.spr_u2031_ = new spruhl((spruhl)this.spr_u2031_);
      return sprxxi;
   }

   public sprxxi() {
      super(new spruhl());
   }
}
