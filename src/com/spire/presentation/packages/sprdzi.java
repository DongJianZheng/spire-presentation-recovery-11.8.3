package com.spire.presentation.packages;

public class sprdzi extends sprwcj implements Cloneable {
   public sprdzi() {
      super(new sprmil());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprdzi sprdzi = (sprdzi)super.clone();
      sprdzi.spr_u2031_ = new sprmil((sprmil)this.spr_u2031_);
      return sprdzi;
   }
}
