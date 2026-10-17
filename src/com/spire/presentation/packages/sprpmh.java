package com.spire.presentation.packages;

public class sprpmh extends sprqqe {
   private final sproug spr_u201D_;
   private final sproug spr_u2031_;

   public sproug spr_u2594__u232D_/* $VF was: spr▔⌭ */() {
      return this.spr_u2031_;
   }

   

   public sproug spr_u2476__u232E_/* $VF was: spr⑶⌮ */() {
      return this.spr_u201D_;
   }

   public static sprilh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprilh();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u201D_;
      return sprpch.spr_u253F__u2339_/* $VF was: spr┿⌹ */(asprco);
   }

   public static com.spire.presentation.packages.sprpmh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprpmh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprpmh)(null);
         } else {
            com.spire.presentation.packages.sprpmh recoveredValue3 = new com.spire.presentation.packages.sprpmh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprpmh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprpmh recoveredValue4 = (com.spire.presentation.packages.sprpmh)(arg0);
         return (com.spire.presentation.packages.sprpmh)(recoveredValue4);
      }
   }


   private sprpmh(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprmpd.spr_u2156__u201C_((java.lang.String)(("J\\_ALPJ@\u000fWJUZAAGJ\u0004\\MUA\u000fKI\u0004\u001d"))))));
         throw recoveredValue4;
      }
      java.util.Iterator recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue6)).next();
      com.spire.presentation.packages.sproug recoveredValue8 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u2031_ = recoveredValue8;
      java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
      com.spire.presentation.packages.sproug recoveredValue10 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
      this.spr_u201D_ = recoveredValue10;
      return;
   }

   public sprpmh(com.spire.presentation.packages.sproug arg0, com.spire.presentation.packages.sproug arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
