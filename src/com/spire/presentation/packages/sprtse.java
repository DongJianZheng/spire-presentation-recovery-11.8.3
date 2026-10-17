package com.spire.presentation.packages;

public class sprtse extends sprkra {
   public sprbne spr_u2031_;

   

   public static sprtse spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   

   

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public sprxte spr_u2446__u222B_/* $VF was: spr⑆∫ */(int i) {
      return (sprxte)this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i);
   }

   

   public static com.spire.presentation.packages.sprtse spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprtse);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprtse)(null);
         } else {
            com.spire.presentation.packages.sprtse recoveredValue3 = new com.spire.presentation.packages.sprtse((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprtse)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprtse recoveredValue4 = (com.spire.presentation.packages.sprtse)(arg0);
         return (com.spire.presentation.packages.sprtse)(recoveredValue4);
      }
   }


   private sprtse(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            this.spr_u2031_ = arg0;
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            boolean recoveredValue5 = ((java.lang.Object)(recoveredValue4) instanceof com.spire.presentation.packages.sprxte);
            if ((recoveredValue5 ? 1 : 0) != 0) {
               continue looprecoveredValue2;
            } else {
               java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(("\t}\u001cl\u0005y\u001c)\u001cfH`\u0006z\r{\u001c)\u0006f\u0006)=].1HZ<[!G/)\u0001g\u001cfHY#@.{\rl<l\u0010}"))))));
               throw recoveredValue9;
            }
         }
      }
   }

   public sprtse(java.lang.String arg0) {
      com.spire.presentation.packages.sprxte recoveredValue1 = new com.spire.presentation.packages.sprxte((java.lang.String)(arg0));
      this((com.spire.presentation.packages.sprxte)(recoveredValue1));
      return;
   }

   public sprtse(com.spire.presentation.packages.sprxte arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprtse(java.lang.String[] arg0) {
      super();
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = arg0.length;
         if (recoveredValue5 >= recoveredValue7) {
            com.spire.presentation.packages.sprpse recoveredValue9 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
            this.spr_u2031_ = recoveredValue9;
            return;
         } else {
            int recoveredValue11;
            java.lang.String recoveredValue12;
            com.spire.presentation.packages.sprxte recoveredValue13 = new com.spire.presentation.packages.sprxte((switch (0) { default -> {
               recoveredValue11 = recoveredValue4 + (1);
               recoveredValue12 = arg0[recoveredValue4];
               yield (java.lang.String)(recoveredValue12);
            } }));
            ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue13));
            int recoveredValue14 = (int)(recoveredValue11);
            int recoveredValue15 = (int)(recoveredValue11);
            recoveredValue4 = recoveredValue14;
            recoveredValue5 = recoveredValue15;
            continue looprecoveredValue6;
         }
      }
   }

   public sprtse(com.spire.presentation.packages.sprxte[] arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
