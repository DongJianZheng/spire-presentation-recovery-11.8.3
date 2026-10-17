package com.spire.presentation.packages;

public class sprtjc extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprkac sprkac = (sprkac)super.clone();
      sprkac.spr_u2031_ = new spragd((spragd)this.spr_u2031_);
      return sprkac;
   }

   public sprtjc(int i) {
      super(new spragd(1024, i));
   }
}
