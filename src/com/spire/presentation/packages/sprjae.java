package com.spire.presentation.packages;

public class sprjae extends sprkra {
   private sprmce[] spr_u2031_;

   

   public sprmce[] spr_u222F__u21C6_/* $VF was: spr∯⇆ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprjae spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjae);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprjae)(null);
         } else {
            com.spire.presentation.packages.sprjae recoveredValue3 = new com.spire.presentation.packages.sprjae((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprjae)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprjae recoveredValue4 = (com.spire.presentation.packages.sprjae)(arg0);
         return (com.spire.presentation.packages.sprjae)(recoveredValue4);
      }
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u00110\f+\u0016-\u0010=-*\u0002+\u0016)\u00050\r+\n\u0005\u0007'\u00017\u0017~D\u000b\r L"))
         .append(this.spr_u2031_[0].spr_u2506__u21C6_/* $VF was: spr┆⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */())
         .append(")")
         .toString();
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


   public sprjae(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprmee arg1) {
      com.spire.presentation.packages.sprmce recoveredValue1 = new com.spire.presentation.packages.sprmce((com.spire.presentation.packages.sprtzd)(arg0), (com.spire.presentation.packages.sprmee)(arg1));
      this((com.spire.presentation.packages.sprmce)(recoveredValue1));
      return;
   }

   public sprjae(com.spire.presentation.packages.sprmce arg0) {
      super();
      com.spire.presentation.packages.sprmce[] recoveredValue0 = new com.spire.presentation.packages.sprmce[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg0;
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private sprjae(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 >= 1)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprhdca.spr_u2156__u201C_((java.lang.String)(("O\u0011M\u0001Y\u001a_\u0011\u001c\u0019]\r\u001c\u001aS\u0000\u001c\u0016YTY\u0019L\u0000E"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprmce[] recoveredValue6 = new com.spire.presentation.packages.sprmce[recoveredValue5];
      this.spr_u2031_ = recoveredValue6;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue9 == recoveredValue11) {
            return;
         } else {
            com.spire.presentation.packages.sprmce[] recoveredValue12 = ((com.spire.presentation.packages.sprjae)(this)).spr_u2031_;
            com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue8));
            com.spire.presentation.packages.sprmce recoveredValue14 = com.spire.presentation.packages.sprmce.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
            int recoveredValue15 = recoveredValue8 + (1);
            ((java.lang.Object[])(recoveredValue12))[recoveredValue8] = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(recoveredValue15);
            recoveredValue8 = recoveredValue16;
            recoveredValue9 = recoveredValue17;
            continue looprecoveredValue10;
         }
      }
   }
}
