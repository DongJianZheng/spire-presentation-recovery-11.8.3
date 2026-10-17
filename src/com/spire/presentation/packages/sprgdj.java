package com.spire.presentation.packages;

public class sprgdj extends sprwcj implements Cloneable {
   public sprgdj(int i) {
      super(new sprdll(256, i));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwcj sprwcj = (sprwcj)super.clone();
      sprwcj.spr_u2031_ = new sprdll((sprdll)this.spr_u2031_);
      return sprwcj;
   }
}
