package com.spire.presentation.packages;

public class sprfkj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprfkj sprfkj = (sprfkj)super.clone();
      sprfkj.spr_u2031_ = new sprzil((sprzil)this.spr_u2031_);
      return sprfkj;
   }

   public sprfkj() {
      super(new sprzil(512));
   }
}
