package com.spire.presentation.packages;

public class sprefe extends sprkra {
   public sprbne spr_u2031_ ;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("_K]G\u001dQVRRPRV\\P"));
      stringbuffer.append(sprxaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u007f:i\u001f^\u0002}\u0019D\u0018YL"));
      stringbuffer.append(s);
      spryke[] aspryke = this.spr_u25A2__u21C7_/* $VF was: spr▢⇇ */();
      int i = 0;

      for (int j = i; j != aspryke.length; j = i) {
         stringbuffer.append("    ");
         stringbuffer.append(aspryke[i]);
         i++;
         stringbuffer.append(s);
      }

      return stringbuffer.toString();
   }

   public spryke[] spr_u25A2__u21C7_/* $VF was: spr▢⇇ */() {
      spryke[] aspryke1 = new spryke[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      spryke[] aspryke = aspryke1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         spryke spryke = com.spire.presentation.packages.spryke.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         aspryke[k] = spryke;
      }

      return aspryke;
   }

   public static com.spire.presentation.packages.sprefe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprefe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprefe)(null);
         } else {
            com.spire.presentation.packages.sprefe recoveredValue3 = new com.spire.presentation.packages.sprefe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprefe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprefe recoveredValue4 = (com.spire.presentation.packages.sprefe)(arg0);
         return (com.spire.presentation.packages.sprefe)(recoveredValue4);
      }
   }

   public static sprefe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   


   private sprefe(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = null;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprefe(com.spire.presentation.packages.spryke[] arg0) {
      super();
      this.spr_u2031_ = null;
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = arg0.length;
         if (recoveredValue5 == recoveredValue7) {
            com.spire.presentation.packages.sprpse recoveredValue9 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
            this.spr_u2031_ = recoveredValue9;
            return;
         } else {
            int recoveredValue10 = recoveredValue4 + (1);
            com.spire.presentation.packages.spryke recoveredValue11 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue11));
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue12;
            recoveredValue5 = recoveredValue13;
            continue looprecoveredValue6;
         }
      }
   }
}
