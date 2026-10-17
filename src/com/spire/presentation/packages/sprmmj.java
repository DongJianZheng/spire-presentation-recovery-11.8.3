package com.spire.presentation.packages;

public class sprmmj extends sprwcj implements Cloneable {
   public sprmmj() {
      super(new sprvml(256));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprmmj sprmmj = (sprmmj)super.clone();
      sprmmj.spr_u2031_ = new sprvml((sprvml)this.spr_u2031_);
      return sprmmj;
   }
}
