package com.spire.presentation.packages;

public class sprefj extends sprwcj implements Cloneable {
   public sprefj() {
      super(new sprmdl());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprefj sprefj = (sprefj)super.clone();
      sprefj.spr_u2031_ = new sprmdl((sprmdl)this.spr_u2031_);
      return sprefj;
   }
}
