package com.spire.presentation.packages;

public abstract class sprlvq extends sprkgr {
   public sprlvq spr_u2031_;

   public boolean spr_u2103__u253A_/* $VF was: spr℃┺ */() {
      for (sprkgr sprkgrx = this.spr_u00A9__u253B_/* $VF was: spr©┻ */(); sprkgrx != null; sprkgrx = sprkgrx.spr_u00A9__u253B_/* $VF was: spr©┻ */()) {
         if (sprkgrx.spr_u2586__u2122_/* $VF was: spr▆™ */() == 9) {
            return true;
         }
      }

      return false;
   }

   public void spr_u2109__u253B_/* $VF was: spr℉┻ */(sprlvq sprlvq) {
      this.spr_u2031_ = sprlvq;
   }

   @Override
   public sprkgr spr_u2446__u2509_/* $VF was: spr⑆┉ */() {
      sprkgr sprkgr;
      if (this.spr_u00A9__u253B_/* $VF was: spr©┻ */() != null && (sprkgr = this.spr_u00A9__u253B_/* $VF was: spr©┻ */().spr_u2500__u253B_/* $VF was: spr─┻ */()) != this) {
         do {
            if (sprkgr.spr_u2122__u250A_/* $VF was: spr™┊ */() == this) {
               return sprkgr;
            }
         } while ((sprkgr = sprkgr.spr_u2122__u250A_/* $VF was: spr™┊ */()) != null);
      }

      return null;
   }

   public sprlvq spr_u224C__u253B_/* $VF was: spr≌┻ */() {
      return this.spr_u2031_;
   }

   public sprlvq(sprywq sprywq) {
      super(sprywq);
   }

   @Override
   public sprkgr spr_u2122__u250A_/* $VF was: spr™┊ */() {
      return this.spr_u00A9__u253B_/* $VF was: spr©┻ */() != null && this.spr_u00A9__u253B_/* $VF was: spr©┻ */().spr_u215D__u253A_/* $VF was: spr⅝┺ */() != this ? this.spr_u2031_ : null;
   }
}
