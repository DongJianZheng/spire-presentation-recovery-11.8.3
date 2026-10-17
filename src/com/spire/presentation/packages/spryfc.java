package com.spire.presentation.packages;

public class spryfc extends sprkac implements Cloneable {
   public spryfc() {
      super(new sprgid());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      spryfc spryfc = (spryfc)super.clone();
      spryfc.spr_u2031_ = new sprgid((sprgid)this.spr_u2031_);
      return spryfc;
   }
}
