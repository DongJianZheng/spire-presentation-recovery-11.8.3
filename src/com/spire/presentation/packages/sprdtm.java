package com.spire.presentation.packages;

public class sprdtm extends sprqqe implements sprlm {
   private sprhkm spr_u201D_;
   private sprjtm spr_u2031_;

   public sprdtm(sprjtm sprjtm) {
      this.spr_u2031_ = sprjtm;
   }

   public static sprdtm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprdtm) {
         return (sprdtm)object;
      } else {
         return object instanceof sprnvm
            ? new sprdtm(sprjtm.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)object, false))
            : new sprdtm(sprhkm.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      }
   }

   public sprco spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_ != null ? this.spr_u201D_ : this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ != null ? this.spr_u201D_.spr_u201C_/* $VF was: spr“ */() : new sprycn(false, 0, this.spr_u2031_);
   }

   public sprdtm(sprhkm sprhkm) {
      this.spr_u201D_ = sprhkm;
   }

   public boolean spr_u2543__u222B_/* $VF was: spr╃∫ */() {
      return this.spr_u201D_ != null;
   }
}
