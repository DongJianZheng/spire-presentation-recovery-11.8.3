package com.spire.presentation.packages;

public class sprylm extends sprqqe {
   private boolean spr_u201D_;
   private sprjom spr_u2031_;

   public sprylm() {
      this.spr_u201D_ = true;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ ? sprpen.spr_u2031_ : this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprylm(sprjom sprjom) {
      this.spr_u2031_ = sprjom;
      this.spr_u201D_ = false;
   }

   public sprjom spr_u203B__u21C6_/* $VF was: spr※⇆ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2583__u21C7_/* $VF was: spr▃⇇ */() {
      return this.spr_u201D_;
   }

   public static sprylm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprylm) {
         return (sprylm)object;
      } else if (object instanceof sprfan || spr_u257C__u2019_/* $VF was: spr╼’ */(object, 5)) {
         return new sprylm();
      } else {
         return object != null ? new sprylm(sprjom.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
