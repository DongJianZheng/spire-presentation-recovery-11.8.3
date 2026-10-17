package com.spire.presentation.packages;

public class sprjnj extends sprwcj implements Cloneable {
   public sprjnj() {
      super(new sprtil(256));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprjnj sprjnj = (sprjnj)super.clone();
      sprjnj.spr_u2031_ = new sprtil((sprtil)this.spr_u2031_);
      return sprjnj;
   }
}
