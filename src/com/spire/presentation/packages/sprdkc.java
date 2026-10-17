package com.spire.presentation.packages;

public class sprdkc extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprdkc sprdkc = (sprdkc)super.clone();
      sprdkc.spr_u2031_ = new sprlid((sprlid)this.spr_u2031_);
      return sprdkc;
   }

   public sprdkc() {
      super(new sprlid());
   }
}
