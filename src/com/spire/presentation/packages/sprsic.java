package com.spire.presentation.packages;

public class sprsic extends sprkac implements Cloneable {
   public sprsic() {
      super(new sprjld());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      sprsic sprsic = (sprsic)super.clone();
      sprsic.spr_u2031_ = new sprjld((sprjld)this.spr_u2031_);
      return sprsic;
   }
}
