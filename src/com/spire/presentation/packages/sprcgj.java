package com.spire.presentation.packages;

public class sprcgj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwcj sprwcj = (sprwcj)super.clone();
      sprwcj.spr_u2031_ = new spryhl((spryhl)this.spr_u2031_);
      return sprwcj;
   }

   public sprcgj(int i) {
      super(new spryhl(i));
   }
}
