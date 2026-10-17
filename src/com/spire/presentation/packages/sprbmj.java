package com.spire.presentation.packages;

public class sprbmj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprbmj sprbmj = (sprbmj)super.clone();
      sprbmj.spr_u2031_ = new sprzil((sprzil)this.spr_u2031_);
      return sprbmj;
   }

   public sprbmj() {
      super(new sprzil(256));
   }
}
