package com.spire.presentation.packages;

public class sprsyi extends sprwcj implements Cloneable {
   public sprsyi() {
      super(new sprgel());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprsyi sprsyi = (sprsyi)super.clone();
      sprsyi.spr_u2031_ = new sprgel((sprgel)this.spr_u2031_);
      return sprsyi;
   }
}
