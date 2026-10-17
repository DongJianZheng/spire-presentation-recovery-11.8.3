package com.spire.presentation.packages;

public class sprhbj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprhbj sprhbj = (sprhbj)super.clone();
      sprhbj.spr_u2031_ = new sprthl((sprthl)this.spr_u2031_);
      return sprhbj;
   }

   public sprhbj() {
      super(new sprthl());
   }
}
