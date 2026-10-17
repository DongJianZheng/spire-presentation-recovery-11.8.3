package com.spire.presentation.packages;

public class sprjpc extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprjpc sprjpc = (sprjpc)super.clone();
      sprjpc.spr_u2031_ = new sprued((sprued)this.spr_u2031_);
      return sprjpc;
   }

   public sprjpc() {
      super(new sprued());
   }
}
