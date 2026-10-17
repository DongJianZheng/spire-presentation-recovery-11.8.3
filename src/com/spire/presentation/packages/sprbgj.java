package com.spire.presentation.packages;

public class sprbgj extends sprwcj implements Cloneable {
   public sprbgj() {
      super(new sprcil());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprbgj sprbgj = (sprbgj)super.clone();
      sprbgj.spr_u2031_ = new sprcil((sprcil)this.spr_u2031_);
      return sprbgj;
   }
}
