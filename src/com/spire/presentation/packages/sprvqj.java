package com.spire.presentation.packages;

public class sprvqj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwcj sprwcj = (sprwcj)super.clone();
      sprwcj.spr_u2031_ = new sprtgl((sprtgl)this.spr_u2031_);
      return sprwcj;
   }

   public sprvqj(int i) {
      super(new sprtgl(i));
   }
}
