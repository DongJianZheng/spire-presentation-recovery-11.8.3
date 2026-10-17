package com.spire.presentation.packages;

public class sprkjc extends sprkac implements Cloneable {
   public sprkjc() {
      super(new sprand());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprkjc sprkjc = (sprkjc)super.clone();
      sprkjc.spr_u2031_ = new sprand((sprand)this.spr_u2031_);
      return sprkjc;
   }
}
