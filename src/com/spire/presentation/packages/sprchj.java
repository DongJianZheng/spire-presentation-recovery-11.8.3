package com.spire.presentation.packages;

public class sprchj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprchj sprchj = (sprchj)super.clone();
      sprchj.spr_u2031_ = new sprudl((sprudl)this.spr_u2031_);
      return sprchj;
   }

   public sprchj() {
      super(new sprudl());
   }
}
