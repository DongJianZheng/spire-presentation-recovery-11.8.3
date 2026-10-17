package com.spire.presentation.packages;

public class sprfom extends sprqqe {
   private sprupm spr_u203C_;
   private sprszm spr_u201D_;
   private sprvhm spr_u2031_;

   public sprvhm spr_u2503__u203B_/* $VF was: spr┃※ */() {
      return this.spr_u2031_;
   }

   /** @deprecated */
   public sprnrm spr_u2525__u2031_/* $VF was: spr┥‱ */() {
      return null != this.spr_u203C_ && !(this.spr_u203C_ instanceof sprnrm) ? new sprnrm(this.spr_u203C_.spr_u2327_/* $VF was: spr⌧ */(), false) : (sprnrm)this.spr_u203C_;
   }

   public sprupm spr_u00A7__u2501_/* $VF was: spr§━ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_;
   }

   public static sprfom spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprfom) {
         return (sprfom)object;
      } else {
         return object != null ? new sprfom(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   private sprfom(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.sprco recoveredValue0 = arg0.spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprvhm recoveredValue1 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = arg0.spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprupm recoveredValue3 = com.spire.presentation.packages.sprupm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u203C_ = recoveredValue3;
   }
}
