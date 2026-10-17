package com.spire.presentation.packages;

public class sprrmc extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprrmc sprrmc = (sprrmc)super.clone();
      sprrmc.spr_u2031_ = new sprtfd((sprtfd)this.spr_u2031_);
      return sprrmc;
   }

   public sprrmc() {
      super(new sprtfd());
   }
}
