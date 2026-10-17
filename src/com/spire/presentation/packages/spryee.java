package com.spire.presentation.packages;

public class spryee extends sprkra {
   private final sprmee[] spr_u2031_;

   

   

   public sprmee[] spr_u2542__u2019_/* $VF was: spr╂’ */() {
      sprmee[] asprmee1 = new sprmee[this.spr_u2031_.length];
      boolean flag = true;
      sprmee[] asprmee = asprmee1;
      System.arraycopy(this.spr_u2031_, 0, asprmee, 0, this.spr_u2031_.length);
      return asprmee;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprpse(this.spr_u2031_);
   }

   public static spryee spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprfto.spr_u2156__u201C_/* $VF was: spr⅖“ */("h8j4*\"a!e#e%k#"));
      stringbuffer.append(sprzok.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fpopstm[`xdf;"));
      stringbuffer.append(s);
      int i = 0;

      for (int j = i; j != this.spr_u2031_.length; j = i) {
         stringbuffer.append("    ");
         stringbuffer.append(this.spr_u2031_[i]);
         i++;
         stringbuffer.append(s);
      }

      return stringbuffer.toString();
   }

   public static com.spire.presentation.packages.spryee spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spryee);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spryee)(null);
         } else {
            com.spire.presentation.packages.spryee recoveredValue3 = new com.spire.presentation.packages.spryee((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spryee)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spryee recoveredValue4 = (com.spire.presentation.packages.spryee)(arg0);
         return (com.spire.presentation.packages.spryee)(recoveredValue4);
      }
   }

   public static spryee spr_u2328__u21AE_/* $VF was: spr⌨↮ */(sprszd sprszd, sprtzd sprtzd) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszd.spr_u2585__u21AE_/* $VF was: spr▅↮ */(sprtzd));
   }


   public spryee(com.spire.presentation.packages.sprmee[] arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public spryee(com.spire.presentation.packages.sprmee arg0) {
      super();
      com.spire.presentation.packages.sprmee[] recoveredValue0 = new com.spire.presentation.packages.sprmee[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg0;
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private spryee(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprmee[] recoveredValue1 = new com.spire.presentation.packages.sprmee[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue4 == recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.sprmee[] recoveredValue7 = ((com.spire.presentation.packages.spryee)(this)).spr_u2031_;
            com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
            com.spire.presentation.packages.sprmee recoveredValue9 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue7))[recoveredValue3] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue3 = recoveredValue11;
            recoveredValue4 = recoveredValue12;
            continue looprecoveredValue5;
         }
      }
   }
}
