package com.spire.presentation.packages;

public class sprxve extends sprkra {
   private sprxue spr_u203C_;
   private sprije spr_u201D_;
   private sprxue spr_u2031_;

   public byte[] spr_u2525__u2031_/* $VF was: spr┥‱ */() {
      return this.spr_u203C_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public static com.spire.presentation.packages.sprxve spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxve);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxve)(null);
         } else {
            com.spire.presentation.packages.sprxve recoveredValue3 = new com.spire.presentation.packages.sprxve((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxve)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxve recoveredValue4 = (com.spire.presentation.packages.sprxve)(arg0);
         return (com.spire.presentation.packages.sprxve)(recoveredValue4);
      }
   }

   

   public byte[] spr_u2538__u222B_/* $VF was: spr┸∫ */() {
      return this.spr_u2031_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      this.spr_u2580__u222B_/* $VF was: spr▀∫ */(sprlre, this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      return new sprpse(sprlre);
   }

   public sprije spr_u246B__u222B_/* $VF was: spr⑫∫ */() {
      return this.spr_u201D_;
   }

   

   private void spr_u2580__u222B_(com.spire.presentation.packages.sprlre arg0, com.spire.presentation.packages.spra arg1) {
      if (arg1 == null) {
         return;
      } else {
         ((com.spire.presentation.packages.sprlre)(arg0)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(arg1));
         return;
      }
   }


   private sprxve(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = 0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue1 != 3) {
         com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
         com.spire.presentation.packages.sprxue recoveredValue3 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
         this.spr_u2031_ = recoveredValue3;
         int recoveredValue4 = recoveredValue0 + (1);
         com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue4));
         com.spire.presentation.packages.sprxue recoveredValue6 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u203C_ = recoveredValue6;
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
         com.spire.presentation.packages.sprije recoveredValue8 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u201D_ = recoveredValue8;
         int recoveredValue9 = recoveredValue0 + (1);
         com.spire.presentation.packages.spra recoveredValue10 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue9));
         com.spire.presentation.packages.sprxue recoveredValue11 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
         this.spr_u2031_ = recoveredValue11;
         int recoveredValue12 = recoveredValue9 + (1);
         com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue12));
         com.spire.presentation.packages.sprxue recoveredValue14 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
         this.spr_u203C_ = recoveredValue14;
         return;
      }
   }

   public sprxve(com.spire.presentation.packages.sprije arg0, byte[] arg1, byte[] arg2) {
      super();
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.sprlqe recoveredValue1 = new com.spire.presentation.packages.sprlqe((byte[])(arg1));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprlqe recoveredValue3 = new com.spire.presentation.packages.sprlqe((byte[])(arg2));
      this.spr_u203C_ = recoveredValue3;
      return;
   }

   public sprxve(byte[] arg0, byte[] arg1) {
      this((com.spire.presentation.packages.sprije)(null), (byte[])(arg0), (byte[])(arg1));
      return;
   }
}
