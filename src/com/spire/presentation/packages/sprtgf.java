package com.spire.presentation.packages;

public class sprtgf {
   public final byte[] spr_u201D_;
   public final sprddm spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprtgf)) {
         return false;
      }

      sprtgf sprtgf = (sprtgf)object;
      return this.spr_u2031_.equals(sprtgf.spr_u2031_) && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprtgf.spr_u201D_);
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2031_.hashCode();
      return 31 * i + sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
   }

   private sprtgf(com.spire.presentation.packages.sprddm arg0, byte[] arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
   }

   public sprtgf(com.spire.presentation.packages.sprddm arg0, byte[] arg1, com.spire.presentation.packages.sprecf arg2) {
      this((com.spire.presentation.packages.sprddm)(arg0), (byte[])(arg1));
   }
}
