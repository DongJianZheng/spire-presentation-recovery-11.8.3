package com.spire.presentation.packages;

public class sprxbj extends sprwcj implements Cloneable {
   public sprxbj() {
      super(new sprtfl());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprxbj sprxbj = (sprxbj)super.clone();
      sprxbj.spr_u2031_ = new sprtfl((sprtfl)this.spr_u2031_);
      return sprxbj;
   }
}
