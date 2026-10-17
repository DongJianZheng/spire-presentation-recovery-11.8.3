package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprhgm extends sprqqe {
   private Vector spr_u201D_;
   private Hashtable spr_u2031_ ;

   public sprrdm spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem sprlem) {
      return (sprrdm)this.spr_u2031_.get(sprlem);
   }

   public static com.spire.presentation.packages.sprhgm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprhgm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprhgm)(null);
         } else {
            com.spire.presentation.packages.sprhgm recoveredValue3 = new com.spire.presentation.packages.sprhgm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprhgm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprhgm recoveredValue4 = (com.spire.presentation.packages.sprhgm)(arg0);
         return (com.spire.presentation.packages.sprhgm)(recoveredValue4);
      }
   }

   

   public sprco spr_u257F__u2500_/* $VF was: spr╿─ */(sprlem sprlem) {
      sprrdm sprrdm;
      return (sprrdm = this.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem)) != null ? sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */() : null;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(this.spr_u201D_.size());
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u201D_.elements();

      while (enumeration1.hasMoreElements()) {
         sprlem sprlem = (sprlem)enumeration.nextElement();
         sprrdm sprrdm = (sprrdm)this.spr_u2031_.get(sprlem);
         enumeration1 = enumeration;
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprrdm);
      }

      return new sprcen(sprrvm);
   }

   public static sprhgm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public static sprrdm spr_u2018__u2501_/* $VF was: spr‘━ */(sprhgm sprhgm, sprlem sprlem) {
      return null == sprhgm ? null : sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem);
   }

   public sprlem[] spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   public sprlem[] spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return this.spr_u2522__u21AE_/* $VF was: spr┢↮ */(this.spr_u201D_);
   }

   public sprlem[] spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   public Enumeration spr_u201C__u21C7_/* $VF was: spr“⇇ */() {
      return this.spr_u201D_.elements();
   }

   

   public boolean spr_u322D__u20DF__u2500_/* $VF was: spr㈭⃟─ */(sprhgm sprhgm) {
      if (this.spr_u2031_.size() != sprhgm.spr_u2031_.size()) {
         return false;
      }

      Enumeration enumeration = this.spr_u2031_.keys();

      while (enumeration.hasMoreElements()) {
         Object object = enumeration.nextElement();
         if (!this.spr_u2031_.get(object).equals(sprhgm.spr_u2031_.get(object))) {
            return false;
         }
      }

      return true;
   }

   public static sprco spr_u2440__u2501_/* $VF was: spr⑀━ */(sprhgm sprhgm, sprlem sprlem) {
      return null == sprhgm ? null : sprhgm.spr_u257F__u2500_/* $VF was: spr╿─ */(sprlem);
   }

   private sprlem[] spr_u253D__u201C_(boolean arg0) {
      Vector var2 = new Vector();

      int var3;
      for(int var10000 = var3 = 0; var10000 != this.spr_u201D_.size(); var10000 = var3) {
         Object var4 = this.spr_u201D_.elementAt(var3);
         if (((sprrdm)this.spr_u2031_.get(var4)).spr_u2013__u21C7_() == arg0) {
            var2.addElement(var4);
         }

         ++var3;
      }

      return this.spr_u2522__u21AE_(var2);
   }

   private sprlem[] spr_u2522__u21AE_(Vector arg0) {
      sprlem[] var10000 = new sprlem[arg0.size()];
      boolean var10002 = true;
      sprlem[] var2 = var10000;

      int var3;
      for(int var4 = var3 = 0; var4 != var2.length; var4 = var3) {
         int var10001 = var3;
         sprlem var5 = (sprlem)arg0.elementAt(var3);
         ++var3;
         var2[var10001] = var5;
      }

      return var2;
   }


   private sprhgm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u2031_ = recoveredValue1;
      java.util.Vector recoveredValue3 = new java.util.Vector();
      this.spr_u201D_ = recoveredValue3;
      java.util.Enumeration recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue5 = recoveredValue4;
      java.util.Enumeration recoveredValue6 = (java.util.Enumeration)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Enumeration)(recoveredValue6)).hasMoreElements();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Enumeration)(recoveredValue5)).nextElement();
            com.spire.presentation.packages.sprrdm recoveredValue10 = com.spire.presentation.packages.sprrdm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.sprrdm recoveredValue11 = recoveredValue10;
            java.util.Hashtable recoveredValue12 = ((com.spire.presentation.packages.sprhgm)(this)).spr_u2031_;
            com.spire.presentation.packages.sprlem recoveredValue13 = ((com.spire.presentation.packages.sprrdm)(recoveredValue11)).spr_u2042__u21AE_();
            boolean recoveredValue14 = ((java.util.Hashtable)(recoveredValue12)).containsKey((java.lang.Object)(recoveredValue13));
            if (!((recoveredValue14 ? 1 : 0) == 0)) {
               java.lang.IllegalArgumentException recoveredValue24 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbwn.spr_u2156__u201C_((java.lang.String)(("ohmh|yxi=heyxcndrc=krxsi'-"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprrdm)(recoveredValue11)).spr_u2042__u21AE_())))))).toString())));
               throw recoveredValue24;
            }
            java.util.Hashtable recoveredValue25 = ((com.spire.presentation.packages.sprhgm)(this)).spr_u2031_;
            com.spire.presentation.packages.sprlem recoveredValue26 = ((com.spire.presentation.packages.sprrdm)(recoveredValue11)).spr_u2042__u21AE_();
            java.lang.Object recoveredValue27 = ((java.util.Hashtable)(recoveredValue25)).put((java.lang.Object)(recoveredValue26), (java.lang.Object)(recoveredValue11));
            java.util.Vector recoveredValue28 = ((com.spire.presentation.packages.sprhgm)(this)).spr_u201D_;
            com.spire.presentation.packages.sprlem recoveredValue29 = ((com.spire.presentation.packages.sprrdm)(recoveredValue11)).spr_u2042__u21AE_();
            ((java.util.Vector)(recoveredValue28)).addElement((java.lang.Object)(recoveredValue29));
            java.util.Enumeration recoveredValue30 = (java.util.Enumeration)(recoveredValue5);
            recoveredValue6 = recoveredValue30;
            continue looprecoveredValue7;
         }
      }
   }

   public sprhgm(com.spire.presentation.packages.sprrdm arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u2031_ = recoveredValue1;
      java.util.Vector recoveredValue3 = new java.util.Vector();
      this.spr_u201D_ = recoveredValue3;
      java.util.Vector recoveredValue4 = ((com.spire.presentation.packages.sprhgm)(this)).spr_u201D_;
      com.spire.presentation.packages.sprlem recoveredValue5 = ((com.spire.presentation.packages.sprrdm)(arg0)).spr_u2042__u21AE_();
      ((java.util.Vector)(recoveredValue4)).addElement((java.lang.Object)(recoveredValue5));
      java.util.Hashtable recoveredValue6 = ((com.spire.presentation.packages.sprhgm)(this)).spr_u2031_;
      com.spire.presentation.packages.sprlem recoveredValue7 = ((com.spire.presentation.packages.sprrdm)(arg0)).spr_u2042__u21AE_();
      java.lang.Object recoveredValue8 = ((java.util.Hashtable)(recoveredValue6)).put((java.lang.Object)(recoveredValue7), (java.lang.Object)(arg0));
      return;
   }

   public sprhgm(com.spire.presentation.packages.sprrdm[] arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u2031_ = recoveredValue1;
      java.util.Vector recoveredValue3 = new java.util.Vector();
      this.spr_u201D_ = recoveredValue3;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 == recoveredValue8) {
            return;
         } else {
            com.spire.presentation.packages.sprrdm recoveredValue9 = arg0[recoveredValue5];
            com.spire.presentation.packages.sprrdm recoveredValue10 = recoveredValue9;
            java.util.Vector recoveredValue11 = ((com.spire.presentation.packages.sprhgm)(this)).spr_u201D_;
            com.spire.presentation.packages.sprlem recoveredValue12 = ((com.spire.presentation.packages.sprrdm)(recoveredValue10)).spr_u2042__u21AE_();
            ((java.util.Vector)(recoveredValue11)).addElement((java.lang.Object)(recoveredValue12));
            java.util.Hashtable recoveredValue13 = ((com.spire.presentation.packages.sprhgm)(this)).spr_u2031_;
            int recoveredValue14 = recoveredValue5 + (1);
            com.spire.presentation.packages.sprlem recoveredValue15 = ((com.spire.presentation.packages.sprrdm)(recoveredValue10)).spr_u2042__u21AE_();
            java.lang.Object recoveredValue16 = ((java.util.Hashtable)(recoveredValue13)).put((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue10));
            int recoveredValue17 = (int)(recoveredValue14);
            int recoveredValue18 = (int)(recoveredValue14);
            recoveredValue5 = recoveredValue17;
            recoveredValue6 = recoveredValue18;
            continue looprecoveredValue7;
         }
      }
   }
}
