package com.spire.presentation.packages;

public class sprpwi extends sprwcj implements Cloneable {
   public sprpwi(int i) {
      super(new sprnml(i));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprpwi sprpwi = (sprpwi)super.clone();
      sprpwi.spr_u2031_ = new sprnml((sprnml)this.spr_u2031_);
      return sprpwi;
   }
}
