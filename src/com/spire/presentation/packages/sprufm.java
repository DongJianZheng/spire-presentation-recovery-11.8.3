package com.spire.presentation.packages;

public class sprufm extends sprqqe {
   public sprlem spr_u2026_ ;
   public sprigm spr_u203C_ ;
   public static final sprlem spr_u201D_ = new sprlem(spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017(\u0015(\u0010(\u0017(\u0013(\u0013(\u0011(\u0012>\b4"));
   public static final sprlem spr_u2031_ = new sprlem(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0004z\u0004\u007f\u0004x\u0004|\u0004|\u0004~\u0004}\u0012g\u001b"));

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2026_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      return new sprcen(sprrvm);
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("GEeCuUBCuEtOvRoIh\u001c&ioB."))
         .append(this.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */())
         .append(")")
         .toString();
   }

   public sprigm spr_u233B__u21C7_/* $VF was: spr⌻⇇ */() {
      return this.spr_u203C_;
   }

   public sprlem spr_u2506__u21C6_/* $VF was: spr┆⇆ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprufm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprufm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprufm)(null);
         } else {
            com.spire.presentation.packages.sprufm recoveredValue3 = new com.spire.presentation.packages.sprufm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprufm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprufm recoveredValue4 = (com.spire.presentation.packages.sprufm)(arg0);
         return (com.spire.presentation.packages.sprufm)(recoveredValue4);
      }
   }

   


   private sprufm(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u2026_ = null;
      this.spr_u203C_ = null;
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spridc.spr_u2156__u201C_((java.lang.String)((">X&D.\n'_$H,XiE/\n,F,G,D=YiC'\n:O8_,D*O"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue6 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprigm recoveredValue8 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u203C_ = recoveredValue8;
      return;
   }

   public sprufm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprigm arg1) {
      super();
      this.spr_u2026_ = null;
      this.spr_u203C_ = null;
      this.spr_u2026_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }
}
