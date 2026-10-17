package com.spire.presentation.packages;

public class sprtjj extends sprwcj implements Cloneable {
   public sprtjj() {
      super(new sprzil(160));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprtjj sprtjj = (sprtjj)super.clone();
      sprtjj.spr_u2031_ = new sprzil((sprzil)this.spr_u2031_);
      return sprtjj;
   }
}
