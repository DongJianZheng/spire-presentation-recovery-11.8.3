package com.spire.presentation.packages;

public class sprwoc extends sprkac implements Cloneable {
   public sprwoc() {
      super(new sprfmd());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwoc sprwoc = (sprwoc)super.clone();
      sprwoc.spr_u2031_ = new sprfmd((sprfmd)this.spr_u2031_);
      return sprwoc;
   }
}
