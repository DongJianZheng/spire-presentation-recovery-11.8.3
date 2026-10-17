package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprkme;
import com.spire.presentation.packages.sprkra;
import com.spire.presentation.packages.sprlaq;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.sprpse;
import com.spire.presentation.packages.sprtse;
import com.spire.presentation.packages.sprvva;
import java.util.Enumeration;
public class sprute extends sprkra {
   private sprooe spr_u203C_;
   private sprkme spr_u201D_;
   private sprtse spr_u2031_;

   public sprkme spr_u246B__u2021_/* $VF was: spr⑫‡ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprute spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprute);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprute)(null);
         } else {
            com.spire.presentation.packages.sprute recoveredValue3 = new com.spire.presentation.packages.sprute((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprute)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprute recoveredValue4 = (com.spire.presentation.packages.sprute)(arg0);
         return (com.spire.presentation.packages.sprute)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local23_14 = sprlrex = new sprlre();
      sprlrex__local23_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      this.spr_u2580__u222B_/* $VF was: spr▀∫ */(sprlrex__local23_14, this.spr_u203C_);
      this.spr_u2580__u222B_/* $VF was: spr▀∫ */(sprlrex__local23_14, this.spr_u2031_);
      return new sprpse(sprlrex__local23_14);
   }

   

   

   public sprooe spr_u224C__u222B_/* $VF was: spr≌∫ */() {
      return this.spr_u203C_;
   }

   public sprtse spr_u244A__u222B_/* $VF was: spr⑊∫ */() {
      return this.spr_u2031_;
   }

   private /* synthetic */ void spr_u2580__u222B_(sprlre arg0, spra arg1) {
        if (arg1 != null) {
            arg0.spr_u2557__u222B_(arg1);
        }
    }


   private sprute(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprkme recoveredValue3 = com.spire.presentation.packages.sprkme.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            java.lang.Object recoveredValue7 = recoveredValue6;
            boolean recoveredValue8 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue8 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprtse recoveredValue9 = com.spire.presentation.packages.sprtse.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
               this.spr_u2031_ = recoveredValue9;
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue10 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
               this.spr_u203C_ = recoveredValue10;
               continue looprecoveredValue4;
            }
         }
      }
   }

   public sprute(com.spire.presentation.packages.sprkme arg0, com.spire.presentation.packages.sprooe arg1, com.spire.presentation.packages.sprtse arg2) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlaq.spr_u2156__u201C_((java.lang.String)(("`;,\"\u0014?&?28\u000e%!$`k$*)%(?g)\"k)>+'"))))));
         throw recoveredValue3;
      }
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

   public sprute(com.spire.presentation.packages.sprkme arg0) {
      this((com.spire.presentation.packages.sprkme)(arg0), (com.spire.presentation.packages.sprooe)(null), (com.spire.presentation.packages.sprtse)(null));
      return;
   }
}
