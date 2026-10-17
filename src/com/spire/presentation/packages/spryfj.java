package com.spire.presentation.packages;

public class spryfj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      spryfj spryfj = (spryfj)super.clone();
      spryfj.spr_u2031_ = new sprwil((sprwil)this.spr_u2031_);
      return spryfj;
   }

   public spryfj() {
      super(new sprwil());
   }
}
