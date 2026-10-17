package com.spire.presentation.packages;

public class spregc extends sprkac implements Cloneable {
   public spregc(int i) {
      super(new sprymd(i));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprkac sprkac = (sprkac)super.clone();
      sprkac.spr_u2031_ = new sprymd((sprymd)this.spr_u2031_);
      return sprkac;
   }
}
