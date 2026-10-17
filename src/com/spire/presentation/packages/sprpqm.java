package com.spire.presentation.packages;

public class sprpqm extends sprqqe {
   private sprszm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprcen(this.spr_u2031_);
   }

   public static com.spire.presentation.packages.sprpqm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprpqm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprpqm)(null);
         } else {
            com.spire.presentation.packages.sprpqm recoveredValue3 = new com.spire.presentation.packages.sprpqm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprpqm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprpqm recoveredValue4 = (com.spire.presentation.packages.sprpqm)(arg0);
         return (com.spire.presentation.packages.sprpqm)(recoveredValue4);
      }
   }

   

   public sprmkm[] spr_u25A5__u21C7_/* $VF was: spr▥⇇ */() {
      sprmkm[] asprmkm1 = new sprmkm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprmkm[] asprmkm = asprmkm1;

      int i;
      for (int j = i = 0; j < asprmkm.length; j = i) {
         int k = i;
         sprmkm sprmkm = com.spire.presentation.packages.sprmkm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprmkm[k] = sprmkm;
      }

      return asprmkm;
   }


   private sprpqm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 1)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhcea.spr_u2156__u201C_((java.lang.String)(("C<e}r8p(d3b8!.h'dg!"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprszm recoveredValue12 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue11));
      this.spr_u2031_ = recoveredValue12;
      com.spire.presentation.packages.sprszm recoveredValue13 = ((com.spire.presentation.packages.sprpqm)(this)).spr_u2031_;
      java.util.Enumeration recoveredValue14 = ((com.spire.presentation.packages.sprszm)(recoveredValue13)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue15 = recoveredValue14;
      java.util.Enumeration recoveredValue16 = (java.util.Enumeration)(recoveredValue14);
      looprecoveredValue17: while (true) {
         boolean recoveredValue18 = ((java.util.Enumeration)(recoveredValue16)).hasMoreElements();
         if ((recoveredValue18 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue19 = ((java.util.Enumeration)(recoveredValue15)).nextElement();
            com.spire.presentation.packages.sprmkm recoveredValue20 = com.spire.presentation.packages.sprmkm.spr_u2531__u201C_((java.lang.Object)(recoveredValue19));
            java.util.Enumeration recoveredValue21 = (java.util.Enumeration)(recoveredValue15);
            recoveredValue16 = recoveredValue21;
            continue looprecoveredValue17;
         }
      }
   }

   public sprpqm(com.spire.presentation.packages.sprmkm[] arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
