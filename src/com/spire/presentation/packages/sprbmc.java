package com.spire.presentation.packages;

public class sprbmc extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprbmc sprbmc = (sprbmc)super.clone();
      sprbmc.spr_u2031_ = new sprcdd((sprcdd)this.spr_u2031_);
      return sprbmc;
   }

   public sprbmc() {
      super(new sprcdd());
   }
}
