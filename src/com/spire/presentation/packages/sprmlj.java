package com.spire.presentation.packages;

public class sprmlj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprmlj sprmlj = (sprmlj)super.clone();
      sprmlj.spr_u2031_ = new sprtil((sprtil)this.spr_u2031_);
      return sprmlj;
   }

   public sprmlj() {
      super(new sprtil(160));
   }
}
