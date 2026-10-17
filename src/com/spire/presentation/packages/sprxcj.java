package com.spire.presentation.packages;

public class sprxcj extends sprwcj implements Cloneable {
   public sprxcj() {
      super(new sprxdl());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprxcj sprxcj = (sprxcj)super.clone();
      sprxcj.spr_u2031_ = new sprxdl((sprxdl)this.spr_u2031_);
      return sprxcj;
   }
}
