package com.spire.presentation.packages;

public class sprggc extends sprkac implements Cloneable {
   public sprggc(int i) {
      super(new spragd(256, i));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprkac sprkac = (sprkac)super.clone();
      sprkac.spr_u2031_ = new spragd((spragd)this.spr_u2031_);
      return sprkac;
   }
}
