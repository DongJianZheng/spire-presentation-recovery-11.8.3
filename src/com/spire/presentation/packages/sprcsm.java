package com.spire.presentation.packages;

public class sprcsm extends sprqqe {
   private final sprddm spr_u201D_;
   private final sprddm spr_u2031_;

   public sprddm spr_u246B__u222B_/* $VF was: spr⑫∫ */() {
      return this.spr_u2031_;
   }

   

   public static com.spire.presentation.packages.sprcsm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprcsm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprcsm)(null);
         } else {
            com.spire.presentation.packages.sprcsm recoveredValue3 = new com.spire.presentation.packages.sprcsm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprcsm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprcsm recoveredValue4 = (com.spire.presentation.packages.sprcsm)(arg0);
         return (com.spire.presentation.packages.sprcsm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u201D_;
      return new sprcen(asprco);
   }

   public sprddm spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u201D_;
   }


   public sprcsm(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprcsm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdtr.spr_u2156__u201C_((java.lang.String)(("S\u0016F\u000bU\u001a_\u0000QNE\u000bG\u001bS\u0000U\u000b\u0016\u001d_\u0014SNY\b\u0016\\"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprddm recoveredValue6 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprddm recoveredValue8 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      return;
   }
}
