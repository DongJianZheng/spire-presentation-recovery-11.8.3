package com.spire.presentation.packages;

public class sprdlc extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprkac sprkac = (sprkac)super.clone();
      sprkac.spr_u2031_ = new spragd((spragd)this.spr_u2031_);
      return sprkac;
   }

   public sprdlc(int i) {
      super(new spragd(512, i));
   }
}
