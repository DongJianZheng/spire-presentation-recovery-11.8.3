package com.spire.presentation.packages;

public class sprxij extends sprwcj implements Cloneable {
   public sprxij() {
      super(new sprtil(224));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprxij sprxij = (sprxij)super.clone();
      sprxij.spr_u2031_ = new sprtil((sprtil)this.spr_u2031_);
      return sprxij;
   }
}
