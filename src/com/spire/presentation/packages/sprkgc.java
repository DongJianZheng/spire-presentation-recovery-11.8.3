package com.spire.presentation.packages;

public class sprkgc extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprkgc sprkgc = (sprkgc)super.clone();
      sprkgc.spr_u2031_ = new sprvhd((sprvhd)this.spr_u2031_);
      return sprkgc;
   }

   public sprkgc() {
      super(new sprvhd());
   }
}
