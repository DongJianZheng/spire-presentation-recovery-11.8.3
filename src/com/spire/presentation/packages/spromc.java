package com.spire.presentation.packages;

public class spromc extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      spromc var1 = (spromc)super.clone();
      var1.spr_u2031_ = new sprkmd((sprkmd)this.spr_u2031_);
      return var1;
   }

   public spromc() {
      super(new sprkmd());
   }
}
