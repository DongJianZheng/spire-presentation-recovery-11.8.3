package com.spire.presentation.packages;

public class sprbbj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwcj sprwcj = (sprwcj)super.clone();
      sprwcj.spr_u2031_ = new sprcjl((sprcjl)this.spr_u2031_);
      return sprwcj;
   }

   public sprbbj(int i, int j) {
      super(new sprcjl(i, null, 128, j));
   }
}
