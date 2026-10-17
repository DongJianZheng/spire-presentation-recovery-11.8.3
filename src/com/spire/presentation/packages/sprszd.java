package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprszd extends sprkra {
   private Hashtable spr_u201D_ ;
   private Vector spr_u2031_ ;

   

   public static sprszd spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprtzd[] spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return this.spr_u2522__u21AE_/* $VF was: spr┢↮ */(this.spr_u2031_);
   }

   public boolean spr_u25A8__u21AE_/* $VF was: spr▨↮ */(sprszd sprszd) {
      if (this.spr_u201D_.size() != sprszd.spr_u201D_.size()) {
         return false;
      }

      Enumeration enumeration = this.spr_u201D_.keys();

      while (enumeration.hasMoreElements()) {
         Object object = enumeration.nextElement();
         if (!this.spr_u201D_.get(object).equals(sprszd.spr_u201D_.get(object))) {
            return false;
         }
      }

      return true;
   }

   public sprtzd[] spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2031_.elements();

      while (enumeration1.hasMoreElements()) {
         sprtzd sprtzd = (sprtzd)enumeration.nextElement();
         sprtie sprtie = (sprtie)this.spr_u201D_.get(sprtzd);
         enumeration1 = enumeration;
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprtie);
      }

      return new sprpse(sprlre);
   }

   public sprtzd[] spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   

   public sprtie spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd sprtzd) {
      return (sprtie)this.spr_u201D_.get(sprtzd);
   }

   public spra spr_u2585__u21AE_/* $VF was: spr▅↮ */(sprtzd sprtzd) {
      sprtie sprtie;
      return (sprtie = this.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd)) != null ? sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */() : null;
   }

   public static com.spire.presentation.packages.sprszd spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprszd);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprszd)(null);
         } else {
            com.spire.presentation.packages.sprszd recoveredValue3 = new com.spire.presentation.packages.sprszd((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprszd)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprszd recoveredValue4 = (com.spire.presentation.packages.sprszd)(arg0);
         return (com.spire.presentation.packages.sprszd)(recoveredValue4);
      }
   }

   public Enumeration spr_u201C__u21C7_/* $VF was: spr“⇇ */() {
      return this.spr_u2031_.elements();
   }

   private sprtzd[] spr_u253D__u201C_(boolean arg0) {
      Vector var2 = new Vector();

      int var3;
      for(int var10000 = var3 = 0; var10000 != this.spr_u2031_.size(); var10000 = var3) {
         Object var4 = this.spr_u2031_.elementAt(var3);
         if (((sprtie)this.spr_u201D_.get(var4)).spr_u2013__u21C7_() == arg0) {
            var2.addElement(var4);
         }

         ++var3;
      }

      return this.spr_u2522__u21AE_(var2);
   }

   private sprtzd[] spr_u2522__u21AE_(Vector arg0) {
      sprtzd[] var10000 = new sprtzd[arg0.size()];
      boolean var10002 = true;
      sprtzd[] var2 = var10000;

      int var3;
      for(int var4 = var3 = 0; var4 != var2.length; var4 = var3) {
         int var10001 = var3;
         sprtzd var5 = (sprtzd)arg0.elementAt(var3);
         ++var3;
         var2[var10001] = var5;
      }

      return var2;
   }


   public sprszd(com.spire.presentation.packages.sprtie arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u201D_ = recoveredValue1;
      java.util.Vector recoveredValue3 = new java.util.Vector();
      this.spr_u2031_ = recoveredValue3;
      java.util.Vector recoveredValue4 = ((com.spire.presentation.packages.sprszd)(this)).spr_u2031_;
      com.spire.presentation.packages.sprtzd recoveredValue5 = ((com.spire.presentation.packages.sprtie)(arg0)).spr_u2042__u21AE_();
      ((java.util.Vector)(recoveredValue4)).addElement((java.lang.Object)(recoveredValue5));
      java.util.Hashtable recoveredValue6 = ((com.spire.presentation.packages.sprszd)(this)).spr_u201D_;
      com.spire.presentation.packages.sprtzd recoveredValue7 = ((com.spire.presentation.packages.sprtie)(arg0)).spr_u2042__u21AE_();
      java.lang.Object recoveredValue8 = ((java.util.Hashtable)(recoveredValue6)).put((java.lang.Object)(recoveredValue7), (java.lang.Object)(arg0));
      return;
   }

   public sprszd(com.spire.presentation.packages.sprtie[] arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u201D_ = recoveredValue1;
      java.util.Vector recoveredValue3 = new java.util.Vector();
      this.spr_u2031_ = recoveredValue3;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 == recoveredValue8) {
            return;
         } else {
            com.spire.presentation.packages.sprtie recoveredValue9 = arg0[recoveredValue5];
            com.spire.presentation.packages.sprtie recoveredValue10 = recoveredValue9;
            java.util.Vector recoveredValue11 = ((com.spire.presentation.packages.sprszd)(this)).spr_u2031_;
            com.spire.presentation.packages.sprtzd recoveredValue12 = ((com.spire.presentation.packages.sprtie)(recoveredValue10)).spr_u2042__u21AE_();
            ((java.util.Vector)(recoveredValue11)).addElement((java.lang.Object)(recoveredValue12));
            java.util.Hashtable recoveredValue13 = ((com.spire.presentation.packages.sprszd)(this)).spr_u201D_;
            int recoveredValue14 = recoveredValue5 + (1);
            com.spire.presentation.packages.sprtzd recoveredValue15 = ((com.spire.presentation.packages.sprtie)(recoveredValue10)).spr_u2042__u21AE_();
            java.lang.Object recoveredValue16 = ((java.util.Hashtable)(recoveredValue13)).put((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue10));
            int recoveredValue17 = (int)(recoveredValue14);
            int recoveredValue18 = (int)(recoveredValue14);
            recoveredValue5 = recoveredValue17;
            recoveredValue6 = recoveredValue18;
            continue looprecoveredValue7;
         }
      }
   }

   private sprszd(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u201D_ = recoveredValue1;
      java.util.Vector recoveredValue3 = new java.util.Vector();
      this.spr_u2031_ = recoveredValue3;
      java.util.Enumeration recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue5 = recoveredValue4;
      java.util.Enumeration recoveredValue6 = (java.util.Enumeration)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Enumeration)(recoveredValue6)).hasMoreElements();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Enumeration)(recoveredValue5)).nextElement();
            com.spire.presentation.packages.sprtie recoveredValue10 = com.spire.presentation.packages.sprtie.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.sprtie recoveredValue11 = recoveredValue10;
            java.util.Hashtable recoveredValue12 = ((com.spire.presentation.packages.sprszd)(this)).spr_u201D_;
            com.spire.presentation.packages.sprtzd recoveredValue13 = ((com.spire.presentation.packages.sprtie)(recoveredValue11)).spr_u2042__u21AE_();
            java.lang.Object recoveredValue14 = ((java.util.Hashtable)(recoveredValue12)).put((java.lang.Object)(recoveredValue13), (java.lang.Object)(recoveredValue11));
            java.util.Vector recoveredValue15 = ((com.spire.presentation.packages.sprszd)(this)).spr_u2031_;
            com.spire.presentation.packages.sprtzd recoveredValue16 = ((com.spire.presentation.packages.sprtie)(recoveredValue11)).spr_u2042__u21AE_();
            ((java.util.Vector)(recoveredValue15)).addElement((java.lang.Object)(recoveredValue16));
            java.util.Enumeration recoveredValue17 = (java.util.Enumeration)(recoveredValue5);
            recoveredValue6 = recoveredValue17;
            continue looprecoveredValue7;
         }
      }
   }
}
