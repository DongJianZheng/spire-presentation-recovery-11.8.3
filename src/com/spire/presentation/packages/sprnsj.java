package com.spire.presentation.packages;

public class sprnsj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprnsj sprnsj = (sprnsj)super.clone();
      sprnsj.spr_u2031_ = new sprzil((sprzil)this.spr_u2031_);
      return sprnsj;
   }

   public sprnsj() {
      super(new sprzil(384));
   }
}
