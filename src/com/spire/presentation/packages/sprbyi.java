package com.spire.presentation.packages;

public class sprbyi extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwcj sprwcj = (sprwcj)super.clone();
      sprwcj.spr_u2031_ = new sproll((sproll)this.spr_u2031_);
      return sprwcj;
   }

   public sprbyi(int i, int j) {
      super(new sproll(i, null, j));
   }
}
