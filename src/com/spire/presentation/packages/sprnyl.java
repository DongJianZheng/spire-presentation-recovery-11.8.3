package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprnyl extends sprqqe {
   public Hashtable spr_u201D_ ;
   public sprszm spr_u2031_;

   public static sprnyl spr_u2122__u222C_/* $VF was: spr™∬ */(sprhgm sprhgm) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprhgm.spr_u2440__u2501_/* $VF was: spr⑀━ */(sprhgm, sprrdm.spr_u00AC_));
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.size();
   }

   public static sprnyl spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public boolean spr_u251C__u2500_/* $VF was: spr├─ */(sprpdm sprpdm) {
      return this.spr_u201D_.get(sprpdm) != null;
   }

   /** @deprecated */
   

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprnyl spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprnyl);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprnyl)(null);
         } else {
            com.spire.presentation.packages.sprnyl recoveredValue3 = new com.spire.presentation.packages.sprnyl((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprnyl)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprnyl recoveredValue4 = (com.spire.presentation.packages.sprnyl)(arg0);
         return (com.spire.presentation.packages.sprnyl)(recoveredValue4);
      }
   }

   

   public sprpdm[] spr_u252E__u21AE_/* $VF was: spr┮↮ */() {
      sprpdm[] asprpdm1 = new sprpdm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      sprpdm[] asprpdm = asprpdm1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2031_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         asprpdm[j] = sprpdm.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return asprpdm;
   }


   private sprnyl(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2031_ = arg0;
      java.util.Enumeration recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue3 = recoveredValue2;
      java.util.Enumeration recoveredValue4 = (java.util.Enumeration)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Enumeration)(recoveredValue4)).hasMoreElements();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Enumeration)(recoveredValue3)).nextElement();
            com.spire.presentation.packages.sprco recoveredValue8 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprco recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprxgf recoveredValue10 = ((com.spire.presentation.packages.sprco)(recoveredValue8)).spr_u201C_();
            boolean recoveredValue11 = ((java.lang.Object)(recoveredValue10) instanceof com.spire.presentation.packages.sprlem);
            if (!((recoveredValue11 ? 1 : 0) != 0)) {
               java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprory.spr_u2156__u201C_((java.lang.String)(("bNAY\ra~n\u001coOJHCYiIECTDFDE_S\rAALBWHD\rIC\u0000hXYECDHDfETu^AJE\u0003"))))));
               throw recoveredValue15;
            }
            java.util.Hashtable recoveredValue16 = ((com.spire.presentation.packages.sprnyl)(this)).spr_u201D_;
            java.lang.Object recoveredValue17 = ((java.util.Hashtable)(recoveredValue16)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue9));
            java.util.Enumeration recoveredValue18 = (java.util.Enumeration)(recoveredValue3);
            recoveredValue4 = recoveredValue18;
            continue looprecoveredValue5;
         }
      }
   }

   public sprnyl(java.util.Vector arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprrvm recoveredValue4 = new com.spire.presentation.packages.sprrvm((int)((((java.util.Vector)(arg0)).size())));
      com.spire.presentation.packages.sprrvm recoveredValue5 = recoveredValue4;
      java.util.Enumeration recoveredValue6 = ((java.util.Vector)(arg0)).elements();
      java.util.Enumeration recoveredValue7 = recoveredValue6;
      java.util.Enumeration recoveredValue8 = (java.util.Enumeration)(recoveredValue6);
      looprecoveredValue9: while (true) {
         boolean recoveredValue10 = ((java.util.Enumeration)(recoveredValue8)).hasMoreElements();
         if ((recoveredValue10 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprcen recoveredValue12 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue5));
            this.spr_u2031_ = recoveredValue12;
            return;
         } else {
            java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue7)).nextElement();
            com.spire.presentation.packages.sprpdm recoveredValue14 = com.spire.presentation.packages.sprpdm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
            com.spire.presentation.packages.sprpdm recoveredValue15 = recoveredValue14;
            ((com.spire.presentation.packages.sprrvm)(recoveredValue5)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue15));
            java.util.Hashtable recoveredValue16 = ((com.spire.presentation.packages.sprnyl)(this)).spr_u201D_;
            java.lang.Object recoveredValue17 = ((java.util.Hashtable)(recoveredValue16)).put((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue15));
            java.util.Enumeration recoveredValue18 = (java.util.Enumeration)(recoveredValue7);
            recoveredValue8 = recoveredValue18;
            continue looprecoveredValue9;
         }
      }
   }

   public sprnyl(com.spire.presentation.packages.sprpdm[] arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprrvm recoveredValue4 = new com.spire.presentation.packages.sprrvm((int)((arg0.length)));
      com.spire.presentation.packages.sprrvm recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = arg0.length;
         if (recoveredValue8 == recoveredValue10) {
            com.spire.presentation.packages.sprcen recoveredValue12 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue5));
            this.spr_u2031_ = recoveredValue12;
            return;
         } else {
            com.spire.presentation.packages.sprpdm recoveredValue13 = arg0[recoveredValue7];
            ((com.spire.presentation.packages.sprrvm)(recoveredValue5)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue13));
            java.util.Hashtable recoveredValue14 = ((com.spire.presentation.packages.sprnyl)(this)).spr_u201D_;
            com.spire.presentation.packages.sprpdm recoveredValue15 = arg0[recoveredValue7];
            int recoveredValue16 = recoveredValue7 + (1);
            com.spire.presentation.packages.sprpdm recoveredValue17 = arg0[recoveredValue7];
            java.lang.Object recoveredValue18 = ((java.util.Hashtable)(recoveredValue14)).put((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue17));
            int recoveredValue19 = (int)(recoveredValue16);
            int recoveredValue20 = (int)(recoveredValue16);
            recoveredValue7 = recoveredValue19;
            recoveredValue8 = recoveredValue20;
            continue looprecoveredValue9;
         }
      }
   }

   public sprnyl(com.spire.presentation.packages.sprpdm arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprcen recoveredValue3 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco)(arg0));
      this.spr_u2031_ = recoveredValue3;
      java.util.Hashtable recoveredValue4 = ((com.spire.presentation.packages.sprnyl)(this)).spr_u201D_;
      java.lang.Object recoveredValue5 = ((java.util.Hashtable)(recoveredValue4)).put((java.lang.Object)(arg0), (java.lang.Object)(arg0));
      return;
   }
}
