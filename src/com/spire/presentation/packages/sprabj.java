package com.spire.presentation.packages;

public class sprabj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprabj sprabj = (sprabj)super.clone();
      sprabj.spr_u2031_ = new sprpbl((sprpbl)this.spr_u2031_);
      return sprabj;
   }

   public sprabj() {
      super(new sprpbl());
   }
}
