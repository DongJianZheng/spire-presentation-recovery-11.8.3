package com.spire.presentation.packages;

public class sprldj extends sprwcj implements Cloneable {
   public sprldj(int i, int j) {
      super(new sprnil(i));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwcj sprwcj = (sprwcj)super.clone();
      sprwcj.spr_u2031_ = new sprnil((sprnil)this.spr_u2031_);
      return sprwcj;
   }
}
