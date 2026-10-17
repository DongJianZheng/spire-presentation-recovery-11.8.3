package com.spire.presentation.packages;

public class sprwyi extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprwcj sprwcj = (sprwcj)super.clone();
      sprwcj.spr_u2031_ = new sprdll((sprdll)this.spr_u2031_);
      return sprwcj;
   }

   public sprwyi(int i) {
      super(new sprdll(1024, i));
   }
}
