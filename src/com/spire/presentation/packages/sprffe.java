package com.spire.presentation.packages;

public class sprffe extends sprkra {
   private sprbne spr_u2031_;

   public static com.spire.presentation.packages.sprffe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprffe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprffe)(null);
         } else {
            com.spire.presentation.packages.sprffe recoveredValue3 = new com.spire.presentation.packages.sprffe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprffe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprffe recoveredValue4 = (com.spire.presentation.packages.sprffe)(arg0);
         return (com.spire.presentation.packages.sprffe)(recoveredValue4);
      }
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprpse(this.spr_u2031_);
   }

   public sprdie[] spr_u25A5__u21C7_/* $VF was: spr▥⇇ */() {
      sprdie[] asprdie1 = new sprdie[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprdie[] asprdie = asprdie1;

      int i;
      for (int j = i = 0; j < asprdie.length; j = i) {
         int k = i;
         sprdie sprdie = com.spire.presentation.packages.sprdie.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprdie[k] = sprdie;
      }

      return asprdie;
   }


   public sprffe(com.spire.presentation.packages.sprdie[] arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private sprffe(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 1)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxwy.spr_u2156__u201C_((java.lang.String)(("\bW.\u00169S;C/X)SjE#L/\fj"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprbne recoveredValue12 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue11));
      this.spr_u2031_ = recoveredValue12;
      com.spire.presentation.packages.sprbne recoveredValue13 = ((com.spire.presentation.packages.sprffe)(this)).spr_u2031_;
      java.util.Enumeration recoveredValue14 = ((com.spire.presentation.packages.sprbne)(recoveredValue13)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue15 = recoveredValue14;
      java.util.Enumeration recoveredValue16 = (java.util.Enumeration)(recoveredValue14);
      looprecoveredValue17: while (true) {
         boolean recoveredValue18 = ((java.util.Enumeration)(recoveredValue16)).hasMoreElements();
         if ((recoveredValue18 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue19 = ((java.util.Enumeration)(recoveredValue15)).nextElement();
            com.spire.presentation.packages.sprdie recoveredValue20 = com.spire.presentation.packages.sprdie.spr_u2531__u201C_((java.lang.Object)(recoveredValue19));
            java.util.Enumeration recoveredValue21 = (java.util.Enumeration)(recoveredValue15);
            recoveredValue16 = recoveredValue21;
            continue looprecoveredValue17;
         }
      }
   }
}
