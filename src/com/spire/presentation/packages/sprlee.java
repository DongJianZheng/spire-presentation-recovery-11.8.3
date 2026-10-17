package com.spire.presentation.packages;

public class sprlee extends sprkra {
   private sprxue spr_u201D_;
   private sprnhe spr_u2031_;

   

   public static com.spire.presentation.packages.sprlee spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprlee);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprlee)(null);
         } else {
            com.spire.presentation.packages.sprlee recoveredValue3 = new com.spire.presentation.packages.sprlee((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprlee)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprlee recoveredValue4 = (com.spire.presentation.packages.sprlee)(arg0);
         return (com.spire.presentation.packages.sprlee)(recoveredValue4);
      }
   }

   public byte[] spr_u2122__u2021_/* $VF was: spr™‡ */() {
      return this.spr_u201D_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public sprnhe spr_u2511__u2021_/* $VF was: spr┑‡ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlre);
   }


   private sprlee(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjvg.spr_u2156__u201C_((java.lang.String)(("2Y\u0014\u0018\u0003]\u0001M\u0015V\u0013]PK\u0019B\u0015\u0002P"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjvg.spr_u2156__u201C_((java.lang.String)(("2Y\u0014\u0018\u0003]\u0001M\u0015V\u0013]PK\u0019B\u0015\u0002P"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.spra recoveredValue22 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprxue recoveredValue23 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u201D_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue25 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprnhe recoveredValue26 = com.spire.presentation.packages.sprnhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u2031_ = recoveredValue26;
            return;
         }
      }
   }

   public sprlee(byte[] arg0) {
      super();
      com.spire.presentation.packages.sprlqe recoveredValue1 = new com.spire.presentation.packages.sprlqe((byte[])(arg0));
      this.spr_u201D_ = recoveredValue1;
      return;
   }

   public sprlee(byte[] arg0, com.spire.presentation.packages.sprnhe arg1) {
      super();
      com.spire.presentation.packages.sprlqe recoveredValue1 = new com.spire.presentation.packages.sprlqe((byte[])(arg0));
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2031_ = arg1;
      return;
   }
}
