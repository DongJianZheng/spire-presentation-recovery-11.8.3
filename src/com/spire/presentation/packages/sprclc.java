package com.spire.presentation.packages;

public class sprclc extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprclc sprclc = (sprclc)super.clone();
      sprclc.spr_u2031_ = new sprlgd((sprlgd)this.spr_u2031_);
      return sprclc;
   }

   public sprclc() {
      super(new sprlgd());
   }
}
