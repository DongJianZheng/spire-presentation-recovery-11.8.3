package com.spire.presentation.packages;

public class sprwvb extends sprkac implements Cloneable {
   public sprwvb() {
      super(new sprted());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwvb sprwvb = (sprwvb)super.clone();
      sprwvb.spr_u2031_ = new sprted((sprted)this.spr_u2031_);
      return sprwvb;
   }
}
