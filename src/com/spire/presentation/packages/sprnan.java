package com.spire.presentation.packages;

public class sprnan extends sprqqe {
   private final sprco spr_u201D_;
   private final sprsym spr_u2031_;

   public sprco spr_u2553__u2502_/* $VF was: spr╓│ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   

   

   public static com.spire.presentation.packages.sprnan spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprnan);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprnan)(null);
         } else {
            com.spire.presentation.packages.sprnan recoveredValue3 = new com.spire.presentation.packages.sprnan((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprnan)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprnan recoveredValue4 = (com.spire.presentation.packages.sprnan)(arg0);
         return (com.spire.presentation.packages.sprnan)(recoveredValue4);
      }
   }

   public sprsym spr_u253F__u2502_/* $VF was: spr┿│ */() {
      return this.spr_u2031_;
   }


   private sprnan(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwjaa.spr_u2156__u201C_((java.lang.String)(("\u000ef\u000fa\fu\u000eb\u0007'\u0010b\u0012r\u0006i\u0000b"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprco recoveredValue6 = recoveredValue5;
      boolean recoveredValue7 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprzcn);
      if ((recoveredValue7 ? 1 : 0) == 0) {
         boolean recoveredValue8 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.spraym);
         if ((recoveredValue8 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprszm recoveredValue9 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprszm recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(recoveredValue9)).spr_u2339_();
            if (recoveredValue11 != 2) {
               com.spire.presentation.packages.spraym recoveredValue12 = com.spire.presentation.packages.spraym.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
               this.spr_u201D_ = recoveredValue12;
               com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
               com.spire.presentation.packages.sprsym recoveredValue14 = com.spire.presentation.packages.sprsym.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
               this.spr_u2031_ = recoveredValue14;
               return;
            } else {
               com.spire.presentation.packages.sprzcn recoveredValue15 = com.spire.presentation.packages.sprzcn.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
               this.spr_u201D_ = recoveredValue15;
               com.spire.presentation.packages.sprco recoveredValue16 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
               com.spire.presentation.packages.sprsym recoveredValue17 = com.spire.presentation.packages.sprsym.spr_u2531__u201C_((java.lang.Object)(recoveredValue16));
               this.spr_u2031_ = recoveredValue17;
               return;
            }
         } else {
            this.spr_u201D_ = recoveredValue6;
            com.spire.presentation.packages.sprco recoveredValue18 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprsym recoveredValue19 = com.spire.presentation.packages.sprsym.spr_u2531__u201C_((java.lang.Object)(recoveredValue18));
            this.spr_u2031_ = recoveredValue19;
            return;
         }
      } else {
         this.spr_u201D_ = recoveredValue6;
         com.spire.presentation.packages.sprco recoveredValue20 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprsym recoveredValue21 = com.spire.presentation.packages.sprsym.spr_u2531__u201C_((java.lang.Object)(recoveredValue20));
         this.spr_u2031_ = recoveredValue21;
         return;
      }
   }

   public sprnan(com.spire.presentation.packages.sprzcn arg0, com.spire.presentation.packages.sprsym arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   public sprnan(com.spire.presentation.packages.spraym arg0, com.spire.presentation.packages.sprsym arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
