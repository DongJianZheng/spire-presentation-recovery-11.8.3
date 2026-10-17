package com.spire.presentation.packages;

public class sprzke extends sprkra {
   private sprrje spr_u2026_;
   private sprije spr_u203C_;
   private sprcae spr_u201D_;
   private sprxue spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local12_14 = sprlrex = new sprlre();
      sprlrex__local12_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      sprlrex__local12_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlrex__local12_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprlrex__local12_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      return new sprpse(sprlrex__local12_14);
   }

   

   public sprije spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u203C_;
   }

   public sprcae spr_u3020__u21AE_/* $VF was: spr〠↮ */() {
      return this.spr_u201D_;
   }

   public sprrje spr_u2595__u21AE_/* $VF was: spr▕↮ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprzke spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzke);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzke)(null);
         } else {
            com.spire.presentation.packages.sprzke recoveredValue3 = new com.spire.presentation.packages.sprzke((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzke)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzke recoveredValue4 = (com.spire.presentation.packages.sprzke)(arg0);
         return (com.spire.presentation.packages.sprzke)(recoveredValue4);
      }
   }

   public sprxue spr_u2523__u21AE_/* $VF was: spr┣↮ */() {
      return this.spr_u2031_;
   }

   


   private sprzke(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprrje recoveredValue3 = com.spire.presentation.packages.sprrje.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2026_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprije recoveredValue5 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u203C_ = recoveredValue5;
      java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprxue recoveredValue7 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      this.spr_u2031_ = recoveredValue7;
      boolean recoveredValue8 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue8 ? 1 : 0) == 0) {
         return;
      } else {
         java.lang.Object recoveredValue9 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprcae recoveredValue10 = com.spire.presentation.packages.sprcae.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         this.spr_u201D_ = recoveredValue10;
         return;
      }
   }

   public sprzke(com.spire.presentation.packages.sprrje arg0, com.spire.presentation.packages.sprije arg1, com.spire.presentation.packages.sprxue arg2, com.spire.presentation.packages.sprcae arg3) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      this.spr_u201D_ = arg3;
      return;
   }

   public sprzke(com.spire.presentation.packages.sprrje arg0, com.spire.presentation.packages.sprije arg1, com.spire.presentation.packages.sprxue arg2) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      this.spr_u201D_ = null;
      return;
   }
}
