package com.spire.presentation.packages;

public class sprozi extends sprwcj implements Cloneable {
   public sprozi() {
      super(new sprncl());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprozi sprozi = (sprozi)super.clone();
      sprozi.spr_u2031_ = new sprncl((sprncl)this.spr_u2031_);
      return sprozi;
   }
}
