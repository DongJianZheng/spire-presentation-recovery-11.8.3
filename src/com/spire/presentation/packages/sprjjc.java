package com.spire.presentation.packages;

public class sprjjc extends sprkac implements Cloneable {
   public sprjjc() {
      super(new sproed());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprjjc sprjjc = (sprjjc)super.clone();
      sprjjc.spr_u2031_ = new sproed((sproed)this.spr_u2031_);
      return sprjjc;
   }
}
