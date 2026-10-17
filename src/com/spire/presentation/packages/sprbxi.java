package com.spire.presentation.packages;

public class sprbxi extends sprwcj implements Cloneable {
   public sprbxi() {
      super(new sprmll());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprbxi sprbxi = (sprbxi)super.clone();
      sprbxi.spr_u2031_ = new sprmll((sprmll)this.spr_u2031_);
      return sprbxi;
   }
}
