package com.spire.presentation.packages;

public class sprzxb extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprzxb sprzxb = (sprzxb)super.clone();
      sprzxb.spr_u2031_ = new sprxgd((sprxgd)this.spr_u2031_);
      return sprzxb;
   }

   public sprzxb() {
      super(new sprxgd());
   }
}
