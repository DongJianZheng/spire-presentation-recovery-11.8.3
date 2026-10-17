package com.spire.presentation.packages;

public class spreqe extends sprkra {
   private sprdwe[] spr_u2031_;

   public sprdwe[] spr_u2588__u222B_/* $VF was: spr█∫ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.spreqe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spreqe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spreqe)(null);
         } else {
            com.spire.presentation.packages.spreqe recoveredValue3 = new com.spire.presentation.packages.spreqe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spreqe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spreqe recoveredValue4 = (com.spire.presentation.packages.spreqe)(arg0);
         return (com.spire.presentation.packages.spreqe)(recoveredValue4);
      }
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = i) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_[i++]);
      }

      return new sprpse(sprlre);
   }

   

   public static spreqe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }


   private spreqe(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprdwe[] recoveredValue1 = new com.spire.presentation.packages.sprdwe[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      java.util.Enumeration recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue2);
      java.util.Enumeration recoveredValue6 = (java.util.Enumeration)(recoveredValue3);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Enumeration)(recoveredValue6)).hasMoreElements();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprdwe[] recoveredValue9 = ((com.spire.presentation.packages.spreqe)(this)).spr_u2031_;
            java.lang.Object recoveredValue10 = ((java.util.Enumeration)(recoveredValue4)).nextElement();
            int recoveredValue11 = recoveredValue5 + (1);
            com.spire.presentation.packages.sprdwe recoveredValue12 = com.spire.presentation.packages.sprdwe.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
            ((java.lang.Object[])(recoveredValue9))[recoveredValue5] = recoveredValue12;
            int recoveredValue13 = (int)(recoveredValue11);
            java.util.Enumeration recoveredValue14 = (java.util.Enumeration)(recoveredValue4);
            recoveredValue5 = recoveredValue13;
            recoveredValue6 = recoveredValue14;
            continue looprecoveredValue7;
         }
      }
   }

   public spreqe(com.spire.presentation.packages.sprdwe arg0) {
      super();
      com.spire.presentation.packages.sprdwe[] recoveredValue0 = new com.spire.presentation.packages.sprdwe[1];
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprdwe[] recoveredValue1 = ((com.spire.presentation.packages.spreqe)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue1))[0] = arg0;
      return;
   }

   public spreqe(com.spire.presentation.packages.sprdwe[] arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
