package com.spire.presentation.packages;

public class spridj extends sprwcj implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      spridj spridj = (spridj)super.clone();
      spridj.spr_u2031_ = new sprpml((sprpml)this.spr_u2031_);
      return spridj;
   }

   public spridj() {
      super(new sprpml());
   }
}
