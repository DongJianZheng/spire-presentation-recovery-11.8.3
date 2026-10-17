package com.spire.presentation.packages;

public class sprkaj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprkaj sprkaj = (sprkaj)super.clone();
      sprkaj.spr_u2031_ = new sprsbl((sprsbl)this.spr_u2031_);
      return sprkaj;
   }

   public sprkaj() {
      super(new sprsbl());
   }
}
