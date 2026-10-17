package com.spire.presentation.packages;

public class sprqhj extends sprwcj implements Cloneable {
   public sprqhj() {
      super(new sprtil(128));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprqhj sprqhj = (sprqhj)super.clone();
      sprqhj.spr_u2031_ = new sprtil((sprtil)this.spr_u2031_);
      return sprqhj;
   }
}
