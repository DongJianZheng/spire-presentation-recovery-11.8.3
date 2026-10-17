package com.spire.presentation.packages;

public class sprsae extends sprkra {
   private sprrce spr_u203C_;
   private sprbne spr_u201D_;
   private sprbne spr_u2031_;

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (null != this.spr_u201D_) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u201D_));
      }

      if (null != this.spr_u2031_) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, this.spr_u2031_));
      }

      if (null != this.spr_u203C_) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 2, this.spr_u203C_.spr_u201C_/* $VF was: spr“ */()));
      }

      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprsae spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsae);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsae)(null);
         } else {
            com.spire.presentation.packages.sprsae recoveredValue3 = new com.spire.presentation.packages.sprsae((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsae)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsae recoveredValue4 = (com.spire.presentation.packages.sprsae)(arg0);
         return (com.spire.presentation.packages.sprsae)(recoveredValue4);
      }
   }

   public sproje[] spr_u2557__u21C7_/* $VF was: spr╗⇇ */() {
      if (null == this.spr_u201D_) {
         sproje[] asproje1 = new sproje[0];
         boolean flag = true;
         return asproje1;
      }

      sproje[] asproje2 = new sproje[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag1 = true;
      sproje[] asproje = asproje2;

      int i;
      for (int j = i = 0; j < asproje.length; j = i) {
         int k = i;
         sproje sproje = com.spire.presentation.packages.sproje.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asproje[k] = sproje;
      }

      return asproje;
   }

   public sprsce[] spr_u2019__u21C6_/* $VF was: spr’⇆ */() {
      if (null == this.spr_u2031_) {
         sprsce[] asprsce1 = new sprsce[0];
         boolean flag = true;
         return asprsce1;
      }

      sprsce[] asprsce2 = new sprsce[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag1 = true;
      sprsce[] asprsce = asprsce2;

      int i;
      for (int j = i = 0; j < asprsce.length; j = i) {
         int k = i;
         sprsce sprsce = com.spire.presentation.packages.sprsce.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprsce[k] = sprsce;
      }

      return asprsce;
   }

   public sprrce spr_u201D__u21C6_/* $VF was: spr”⇆ */() {
      return this.spr_u203C_;
   }


   public sprsae(com.spire.presentation.packages.sproje[] arg0, com.spire.presentation.packages.sprsce[] arg1, com.spire.presentation.packages.sprrce arg2) {
      super();
      if (((java.lang.Object)(null)) == ((java.lang.Object)(arg0))) {
         if (((java.lang.Object)(null)) == ((java.lang.Object)(arg1))) {
            this.spr_u203C_ = arg2;
            return;
         } else {
            com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg1));
            this.spr_u2031_ = recoveredValue1;
            this.spr_u203C_ = arg2;
            return;
         }
      } else {
         com.spire.presentation.packages.sprpse recoveredValue3 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg0));
         this.spr_u201D_ = recoveredValue3;
         if (((java.lang.Object)(null)) == ((java.lang.Object)(arg1))) {
            this.spr_u203C_ = arg2;
            return;
         } else {
            com.spire.presentation.packages.sprpse recoveredValue5 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg1));
            this.spr_u2031_ = recoveredValue5;
            this.spr_u203C_ = arg2;
            return;
         }
      }
   }

   private sprsae(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 <= 3)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbva.spr_u2156__u201C_((java.lang.String)(("QCw\u0002`GbWvLpG3QzXv\u00183"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      looprecoveredValue13: while (true) {
         boolean recoveredValue14 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
         if ((recoveredValue14 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
            com.spire.presentation.packages.sprhse recoveredValue16 = (com.spire.presentation.packages.sprhse)((java.lang.Object)(recoveredValue15));
            com.spire.presentation.packages.sprhse recoveredValue17 = recoveredValue16;
            int recoveredValue18 = ((com.spire.presentation.packages.sprhse)(recoveredValue16)).spr_u2502__uFEFF__u2014_();
            switch (recoveredValue18) {
               case 0: {
               com.spire.presentation.packages.sprhse recoveredValue19 = (com.spire.presentation.packages.sprhse)(recoveredValue17);
               looprecoveredValue20: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprhse recoveredValue21 = (com.spire.presentation.packages.sprhse)(recoveredValue19);
                     recoveredValue19 = recoveredValue21;
                     continue looprecoveredValue20;
                  } else {
                     com.spire.presentation.packages.sprvva recoveredValue22 = ((com.spire.presentation.packages.sprhse)(recoveredValue19)).spr_u2514__u2022_();
                     com.spire.presentation.packages.sprbne recoveredValue23 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue22));
                     com.spire.presentation.packages.sprbne recoveredValue24 = recoveredValue23;
                     java.util.Enumeration recoveredValue25 = ((com.spire.presentation.packages.sprbne)(recoveredValue23)).spr_u2532__u222B_();
                     java.util.Enumeration recoveredValue26 = recoveredValue25;
                     java.util.Enumeration recoveredValue27 = (java.util.Enumeration)(recoveredValue25);
                     looprecoveredValue28: while (true) {
                        boolean recoveredValue29 = ((java.util.Enumeration)(recoveredValue27)).hasMoreElements();
                        if ((recoveredValue29 ? 1 : 0) == 0) {
                           this.spr_u201D_ = recoveredValue24;
                           continue looprecoveredValue13;
                        } else {
                           java.lang.Object recoveredValue30 = ((java.util.Enumeration)(recoveredValue26)).nextElement();
                           com.spire.presentation.packages.sproje recoveredValue31 = com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue30));
                           java.util.Enumeration recoveredValue32 = (java.util.Enumeration)(recoveredValue26);
                           recoveredValue27 = recoveredValue32;
                           continue looprecoveredValue28;
                        }
                     }
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprvva recoveredValue33 = ((com.spire.presentation.packages.sprhse)(recoveredValue17)).spr_u2514__u2022_();
               com.spire.presentation.packages.sprbne recoveredValue34 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue33));
               com.spire.presentation.packages.sprbne recoveredValue35 = recoveredValue34;
               java.util.Enumeration recoveredValue36 = ((com.spire.presentation.packages.sprbne)(recoveredValue34)).spr_u2532__u222B_();
               java.util.Enumeration recoveredValue37 = recoveredValue36;
               java.util.Enumeration recoveredValue38 = (java.util.Enumeration)(recoveredValue36);
               looprecoveredValue39: while (true) {
                  boolean recoveredValue40 = ((java.util.Enumeration)(recoveredValue38)).hasMoreElements();
                  if ((recoveredValue40 ? 1 : 0) == 0) {
                     this.spr_u2031_ = recoveredValue35;
                     continue looprecoveredValue13;
                  } else {
                     java.lang.Object recoveredValue41 = ((java.util.Enumeration)(recoveredValue37)).nextElement();
                     com.spire.presentation.packages.sprsce recoveredValue42 = com.spire.presentation.packages.sprsce.spr_u2531__u201C_((java.lang.Object)(recoveredValue41));
                     java.util.Enumeration recoveredValue43 = (java.util.Enumeration)(recoveredValue37);
                     recoveredValue38 = recoveredValue43;
                     continue looprecoveredValue39;
                  }
               }
               }
               case 2: {
               com.spire.presentation.packages.sprvva recoveredValue44 = ((com.spire.presentation.packages.sprhse)(recoveredValue17)).spr_u2514__u2022_();
               com.spire.presentation.packages.sprrce recoveredValue45 = com.spire.presentation.packages.sprrce.spr_u2531__u201C_((java.lang.Object)(recoveredValue44));
               this.spr_u203C_ = recoveredValue45;
               continue looprecoveredValue13;
               }
               default: {
               java.lang.IllegalArgumentException recoveredValue55 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnvc.spr_u2156__u201C_((java.lang.String)(("7L(C2K:\u0002*C9\u0018~"))))))))).append((int)((((com.spire.presentation.packages.sprhse)(recoveredValue17)).spr_u2502__uFEFF__u2014_())))))).toString())));
               throw recoveredValue55;
               }
            }
         }
      }
   }
}
