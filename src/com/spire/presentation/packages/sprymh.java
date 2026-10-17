package com.spire.presentation.packages;

import java.util.List;

public class sprymh extends sprqqe {
   private final List<sprofh> spr_u201D_;
   private final sprmkh spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = sprpch.spr_u2533__u232E_/* $VF was: spr┳⌮ */(this.spr_u201D_);
      return sprpch.spr_u253F__u2339_/* $VF was: spr┿⌹ */(asprco);
   }

   

   public static com.spire.presentation.packages.sprymh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprymh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprymh)(null);
         } else {
            com.spire.presentation.packages.sprymh recoveredValue3 = new com.spire.presentation.packages.sprymh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprymh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprymh recoveredValue4 = (com.spire.presentation.packages.sprymh)(arg0);
         return (com.spire.presentation.packages.sprymh)(recoveredValue4);
      }
   }

   public sprmkh spr_u244A__u232D_/* $VF was: spr⑊⌭ */() {
      return this.spr_u2031_;
   }

   public List<sprofh> spr_u2512__u2339_/* $VF was: spr┒⌹ */() {
      return this.spr_u201D_;
   }


   public sprymh(com.spire.presentation.packages.sprmkh arg0, java.util.List<com.spire.presentation.packages.sprofh> arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = (java.util.List<com.spire.presentation.packages.sprofh>)(arg1);
      return;
   }

   private sprymh(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpnn.spr_u2156__u201C_((java.lang.String)(("p}e`vqpa5vpt``{fp%flo`5js%'"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprmkh recoveredValue6 = com.spire.presentation.packages.sprmkh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprszm recoveredValue8 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      java.util.Iterator recoveredValue9 = ((com.spire.presentation.packages.sprszm)(recoveredValue8)).iterator();
      java.util.Iterator recoveredValue10 = recoveredValue9;
      java.util.ArrayList recoveredValue12 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue13 = recoveredValue12;
      java.util.Iterator recoveredValue14 = (java.util.Iterator)(recoveredValue10);
      looprecoveredValue15: while (true) {
         boolean recoveredValue16 = ((java.util.Iterator)(recoveredValue14)).hasNext();
         if ((recoveredValue16 ? 1 : 0) == 0) {
            java.util.List recoveredValue17 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue13));
            this.spr_u201D_ = (java.util.List<com.spire.presentation.packages.sprofh>)(recoveredValue17);
            return;
         } else {
            java.lang.Object recoveredValue18 = ((java.util.Iterator)(recoveredValue10)).next();
            com.spire.presentation.packages.sprofh recoveredValue19 = com.spire.presentation.packages.sprofh.spr_u2531__u201C_((java.lang.Object)(recoveredValue18));
            boolean recoveredValue20 = ((java.util.List)(recoveredValue13)).add((java.lang.Object)(recoveredValue19));
            java.util.Iterator recoveredValue21 = (java.util.Iterator)(recoveredValue10);
            recoveredValue14 = recoveredValue21;
            continue looprecoveredValue15;
         }
      }
   }
}
