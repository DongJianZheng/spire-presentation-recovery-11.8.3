package com.spire.presentation.packages;

public class sprvdj extends sprwcj implements Cloneable {
   public sprvdj() {
      super(new sprhfl());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprvdj sprvdj = (sprvdj)super.clone();
      sprvdj.spr_u2031_ = new sprhfl((sprhfl)this.spr_u2031_);
      return sprvdj;
   }
}
