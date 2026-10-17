package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprmje extends sprkra {
   public sprbne spr_u201D_;
   public Hashtable spr_u2031_ ;

   public static com.spire.presentation.packages.sprmje spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmje);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmje)(null);
         } else {
            com.spire.presentation.packages.sprmje recoveredValue3 = new com.spire.presentation.packages.sprmje((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmje)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmje recoveredValue4 = (com.spire.presentation.packages.sprmje)(arg0);
         return (com.spire.presentation.packages.sprmje)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_;
   }

   

   /** @deprecated */
   

   public boolean spr_u00AC__u21C7_/* $VF was: spr¬⇇ */(sprqie sprqie) {
      return this.spr_u2031_.get(sprqie) != null;
   }

   

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public sprqie[] spr_u252E__u21AE_/* $VF was: spr┮↮ */() {
      sprqie[] asprqie1 = new sprqie[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      sprqie[] asprqie = asprqie1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u201D_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         asprqie[j] = sprqie.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return asprqie;
   }

   public static sprmje spr_u2521__u201C_/* $VF was: spr┡“ */(sprszd sprszd) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszd.spr_u2585__u21AE_/* $VF was: spr▅↮ */(sprtie.spr_uFEFF__u2014_));
   }

   public static sprmje spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }


   public sprmje(com.spire.presentation.packages.sprqie arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprpse recoveredValue3 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u201D_ = recoveredValue3;
      java.util.Hashtable recoveredValue4 = ((com.spire.presentation.packages.sprmje)(this)).spr_u2031_;
      java.lang.Object recoveredValue5 = ((java.util.Hashtable)(recoveredValue4)).put((java.lang.Object)(arg0), (java.lang.Object)(arg0));
      return;
   }

   public sprmje(java.util.Vector arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprlre recoveredValue3 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue4 = recoveredValue3;
      java.util.Enumeration recoveredValue5 = ((java.util.Vector)(arg0)).elements();
      java.util.Enumeration recoveredValue6 = recoveredValue5;
      java.util.Enumeration recoveredValue7 = (java.util.Enumeration)(recoveredValue5);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Enumeration)(recoveredValue7)).hasMoreElements();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprpse recoveredValue11 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue4));
            this.spr_u201D_ = recoveredValue11;
            return;
         } else {
            java.lang.Object recoveredValue12 = ((java.util.Enumeration)(recoveredValue6)).nextElement();
            com.spire.presentation.packages.sprqie recoveredValue13 = com.spire.presentation.packages.sprqie.spr_u2531__u201C_((java.lang.Object)(recoveredValue12));
            com.spire.presentation.packages.sprqie recoveredValue14 = recoveredValue13;
            ((com.spire.presentation.packages.sprlre)(recoveredValue4)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue14));
            java.util.Hashtable recoveredValue15 = ((com.spire.presentation.packages.sprmje)(this)).spr_u2031_;
            java.lang.Object recoveredValue16 = ((java.util.Hashtable)(recoveredValue15)).put((java.lang.Object)(recoveredValue14), (java.lang.Object)(recoveredValue14));
            java.util.Enumeration recoveredValue17 = (java.util.Enumeration)(recoveredValue6);
            recoveredValue7 = recoveredValue17;
            continue looprecoveredValue8;
         }
      }
   }

   public sprmje(com.spire.presentation.packages.sprqie[] arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprlre recoveredValue3 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = arg0.length;
         if (recoveredValue7 == recoveredValue9) {
            com.spire.presentation.packages.sprpse recoveredValue11 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue4));
            this.spr_u201D_ = recoveredValue11;
            return;
         } else {
            com.spire.presentation.packages.sprqie recoveredValue12 = arg0[recoveredValue6];
            ((com.spire.presentation.packages.sprlre)(recoveredValue4)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue12));
            java.util.Hashtable recoveredValue13 = ((com.spire.presentation.packages.sprmje)(this)).spr_u2031_;
            com.spire.presentation.packages.sprqie recoveredValue14 = arg0[recoveredValue6];
            int recoveredValue15 = recoveredValue6 + (1);
            com.spire.presentation.packages.sprqie recoveredValue16 = arg0[recoveredValue6];
            java.lang.Object recoveredValue17 = ((java.util.Hashtable)(recoveredValue13)).put((java.lang.Object)(recoveredValue14), (java.lang.Object)(recoveredValue16));
            int recoveredValue18 = (int)(recoveredValue15);
            int recoveredValue19 = (int)(recoveredValue15);
            recoveredValue6 = recoveredValue18;
            recoveredValue7 = recoveredValue19;
            continue looprecoveredValue8;
         }
      }
   }

   private sprmje(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u201D_ = arg0;
      java.util.Enumeration recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue3 = recoveredValue2;
      java.util.Enumeration recoveredValue4 = (java.util.Enumeration)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Enumeration)(recoveredValue4)).hasMoreElements();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Enumeration)(recoveredValue3)).nextElement();
            com.spire.presentation.packages.spra recoveredValue8 = (com.spire.presentation.packages.spra)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.spra recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprvva recoveredValue10 = ((com.spire.presentation.packages.spra)(recoveredValue8)).spr_u201C_();
            boolean recoveredValue11 = ((java.lang.Object)(recoveredValue10) instanceof com.spire.presentation.packages.sprtzd);
            if (!((recoveredValue11 ? 1 : 0) != 0)) {
               java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcma.spr_u2156__u201C_((java.lang.String)(("\b\u0014+\u0003g;\u00144v5%\u0010\"\u001933#\u001f)\u000e.\u001c.\u001f5\tg\u001b+\u0016(\r\"\u001eg\u0013)Z\u0002\u00023\u001f)\u001e\"\u001e\f\u001f>/4\u001b \u001fi"))))));
               throw recoveredValue15;
            }
            java.util.Hashtable recoveredValue16 = ((com.spire.presentation.packages.sprmje)(this)).spr_u2031_;
            java.lang.Object recoveredValue17 = ((java.util.Hashtable)(recoveredValue16)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue9));
            java.util.Enumeration recoveredValue18 = (java.util.Enumeration)(recoveredValue3);
            recoveredValue4 = recoveredValue18;
            continue looprecoveredValue5;
         }
      }
   }
}
