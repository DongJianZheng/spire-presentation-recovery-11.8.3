package com.spire.presentation.packages;

public class sprkdj extends sprwcj implements Cloneable {
   public sprkdj(int i) {
      super(new sprdll(512, i));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwcj sprwcj = (sprwcj)super.clone();
      sprwcj.spr_u2031_ = new sprdll((sprdll)this.spr_u2031_);
      return sprwcj;
   }
}
