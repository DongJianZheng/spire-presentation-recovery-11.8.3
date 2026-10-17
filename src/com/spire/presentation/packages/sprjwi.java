package com.spire.presentation.packages;

public class sprjwi extends sprwcj implements Cloneable {
   public sprjwi() {
      super(new sprocl());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprjwi sprjwi = (sprjwi)super.clone();
      sprjwi.spr_u2031_ = new sprocl((sprocl)this.spr_u2031_);
      return sprjwi;
   }
}
