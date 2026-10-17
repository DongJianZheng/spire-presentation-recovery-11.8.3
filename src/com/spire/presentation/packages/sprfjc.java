package com.spire.presentation.packages;

public class sprfjc extends sprkac implements Cloneable {
   public sprfjc() {
      super(new sprzld());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprfjc sprfjc = (sprfjc)super.clone();
      sprfjc.spr_u2031_ = new sprzld((sprzld)this.spr_u2031_);
      return sprfjc;
   }
}
