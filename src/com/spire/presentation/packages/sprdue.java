package com.spire.presentation.packages;

public class sprdue extends sprkra {
   private sprmee spr_u201D_;
   private sprkme spr_u2031_;

   public static com.spire.presentation.packages.sprdue spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdue);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdue)(null);
         } else {
            com.spire.presentation.packages.sprdue recoveredValue3 = new com.spire.presentation.packages.sprdue((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdue)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdue recoveredValue4 = (com.spire.presentation.packages.sprdue)(arg0);
         return (com.spire.presentation.packages.sprdue)(recoveredValue4);
      }
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(
            0,
            sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*3-6+\u0017\u001c\n\u001c+\u0001\u0011\u0007\u0006\u000bE\u0015o\u001a\u0017\u000f\u000b\u001d\u0004\r\u0011\u0007\n\u00006\u001a\u0004\u001a\u0010\u001d_N"
            )
         )
         .append(this.spr_u2031_)
         .append("\n")
         .append(
            this.spr_u201D_ != null
               ? new StringBuilder().insert(0, sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("n3{/i y5s.t\b~$t5s's$h{:")).append(this.spr_u201D_).append("\n").toString()
               : ""
         )
         .append(sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018d"))
         .toString();
   }

   public static sprdue spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprkme spr_u2523__u21C7_/* $VF was: spr┣⇇ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      return new sprpse(sprlre);
   }

   

   public sprmee spr_u2512__u2022_/* $VF was: spr┒• */() {
      return this.spr_u201D_;
   }


   private sprdue(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprkme recoveredValue1 = com.spire.presentation.packages.sprkme.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprmee recoveredValue4 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         this.spr_u201D_ = recoveredValue4;
         return;
      }
   }

   public sprdue(com.spire.presentation.packages.sprkme arg0) {
      this((com.spire.presentation.packages.sprkme)(arg0), (com.spire.presentation.packages.sprmee)(null));
      return;
   }

   public sprdue(com.spire.presentation.packages.sprkme arg0, com.spire.presentation.packages.sprmee arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
