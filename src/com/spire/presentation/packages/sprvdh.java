package com.spire.presentation.packages;

public class sprvdh extends sprqqe implements spryd {
   private final spribh spr_u201D_;
   private final sprkch spr_u2031_;

   public static sprngh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprngh();
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u201D_;
      return sprpch.spr_u253F__u2339_/* $VF was: spr┿⌹ */(asprco);
   }

   public static com.spire.presentation.packages.sprvdh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvdh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvdh)(null);
         } else {
            com.spire.presentation.packages.sprvdh recoveredValue3 = new com.spire.presentation.packages.sprvdh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvdh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvdh recoveredValue4 = (com.spire.presentation.packages.sprvdh)(arg0);
         return (com.spire.presentation.packages.sprvdh)(recoveredValue4);
      }
   }

   public sprkch spr_u258E__u232D_/* $VF was: spr▎⌭ */() {
      return this.spr_u2031_;
   }

   public spribh spr_u2581__u232D_/* $VF was: spr▁⌭ */() {
      return this.spr_u201D_;
   }


   public sprvdh(com.spire.presentation.packages.sprkch arg0, com.spire.presentation.packages.spribh arg1) {
      super();
      this.spr_u2031_ = arg0;
      com.spire.presentation.packages.spribh recoveredValue0 = com.spire.presentation.packages.spribh.spr_u2531__u201C_((java.lang.Object)(arg1));
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private sprvdh(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spralo.spr_u2156__u201C_((java.lang.String)(("\fK\u0019V\nG\fWI@\fB\u001cV\u0007P\f\u0013\u001aZ\u0013VI\\\u000f\u0013["))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprkch recoveredValue6 = com.spire.presentation.packages.sprkch.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.spribh recoveredValue8 = com.spire.presentation.packages.spribh.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      return;
   }
}
