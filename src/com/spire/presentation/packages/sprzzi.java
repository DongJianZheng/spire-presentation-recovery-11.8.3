package com.spire.presentation.packages;

public class sprzzi extends sprwcj implements Cloneable {
   public sprzzi(int i) {
      super(new sprzfl(i));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwcj sprwcj = (sprwcj)super.clone();
      sprwcj.spr_u2031_ = new sprzfl((sprzfl)this.spr_u2031_);
      return sprwcj;
   }
}
