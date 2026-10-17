package com.spire.presentation.packages;

public class sprvic extends sprkac implements Cloneable {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprvic sprvic = (sprvic)super.clone();
      sprvic.spr_u2031_ = new sprjed((sprjed)this.spr_u2031_);
      return sprvic;
   }

   public sprvic() {
      super(new sprjed());
   }
}
