package com.spire.presentation.packages;

public class sprrfc extends sprkac implements Cloneable {
   public sprrfc(int i) {
      super(new sprumd(i));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprrfc sprrfc = (sprrfc)super.clone();
      sprrfc.spr_u2031_ = new sprumd((sprumd)this.spr_u2031_);
      return sprrfc;
   }
}
