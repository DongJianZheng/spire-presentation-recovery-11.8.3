package com.spire.presentation.packages;

public class sprxaj extends sprwcj implements Cloneable {
   public sprxaj() {
      super(new sprsel());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprxaj sprxaj = (sprxaj)super.clone();
      sprxaj.spr_u2031_ = new sprsel((sprsel)this.spr_u2031_);
      return sprxaj;
   }
}
