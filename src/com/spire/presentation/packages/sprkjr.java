package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprkjr extends sprbgr implements sproq {
   public String spr_u203C_;
   private sprwvn spr_u2031_ = new sprwvn();

   public sprmdr spr_u203B__u253D_/* $VF was: spr※┽ */() {
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         Object a;
         if ((a = iterator.next()) instanceof sprmdr) {
            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprmdr.class);
         }
      }

      return null;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public int spr_u2013__u253D_/* $VF was: spr–┽ */(sprbgr sprbgr) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprbgr);
   }

   public Object[] spr_u2550__u253A_/* $VF was: spr═┺ */() {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         Object a;
         if ((a = iterator.next()) instanceof sprlgr) {
            sprwvn.add(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprlgr.class));
         }
      }

      return sprwvn.toArray();
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("name", "", this.spr_u203C_, "");

      Iterator a;
      for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
         sprbgr ax;
         sprhfr sprhfrx;
         sprbgr sprbgrx;
         if ((ax = (sprbgr)a.next()) instanceof sprlgr) {
            sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("if", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
            sprbgrx = ax;
         } else {
            sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("else", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
            sprbgrx = ax;
         }

         sprbgrx.spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfrx);
      }
   }

   public sprkjr() {
      this.spr_u203C_ = "";
   }

   @Override
   public void spr_u250C__u253A_(com.spire.presentation.packages.sprhfr arg0) {
      java.lang.String recoveredValue0 = "name";
      java.lang.String recoveredValue1 = "";
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue1));
      ((com.spire.presentation.packages.sprkjr)(this)).spr_u203C_ = recoveredValue2;
      try {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         looprecoveredValue5: while (true) {
            com.spire.presentation.packages.sprnxga recoveredValue6 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25CF__u253A_();
            int recoveredValue7 = ((com.spire.presentation.packages.sprnxga)(recoveredValue6)).spr_u2593__u00AC_();
            if (recoveredValue4 >= recoveredValue7) {
               return;
            } else {
               com.spire.presentation.packages.sprnxga recoveredValue8 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25CF__u253A_();
               com.spire.presentation.packages.sprkgr recoveredValue9 = ((com.spire.presentation.packages.sprnxga)(recoveredValue8)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(recoveredValue4));
               boolean recoveredValue10 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprhfr);
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  int recoveredValue11 = recoveredValue4 + (1);
                  int recoveredValue12 = (int)(recoveredValue11);
                  recoveredValue4 = recoveredValue12;
                  continue looprecoveredValue5;
               } else {
                  com.spire.presentation.packages.sprnxga recoveredValue13 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25CF__u253A_();
                  com.spire.presentation.packages.sprkgr recoveredValue14 = ((com.spire.presentation.packages.sprnxga)(recoveredValue13)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(recoveredValue4));
                  java.lang.Class recoveredValue15 = com.spire.presentation.packages.sprhfr.class;
                  java.lang.Object recoveredValue16 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue14), (java.lang.Class)(recoveredValue15));
                  com.spire.presentation.packages.sprhfr recoveredValue17 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue16));
                  com.spire.presentation.packages.sprhfr recoveredValue18 = recoveredValue17;
                  java.lang.String recoveredValue19 = "if";
                  java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprhfr)(recoveredValue18)).spr_u25A7__u253B_();
                  boolean recoveredValue21 = ((java.lang.String)(recoveredValue19)).equals((java.lang.Object)(recoveredValue20));
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprwvn recoveredValue22 = ((com.spire.presentation.packages.sprkjr)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprmdr recoveredValue24 = new com.spire.presentation.packages.sprmdr((com.spire.presentation.packages.sprhfr)(recoveredValue18));
                     int recoveredValue25 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue22), (java.lang.Object)(recoveredValue24));
                     com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.packages.sprkjr)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprwvn recoveredValue27 = ((com.spire.presentation.packages.sprkjr)(this)).spr_u2031_;
                     int recoveredValue28 = ((com.spire.presentation.packages.sprwvn)(recoveredValue27)).size();
                     int recoveredValue29 = (recoveredValue28 - 1);
                     java.lang.Object recoveredValue30 = ((com.spire.presentation.packages.sprwvn)(recoveredValue26)).get((int)(recoveredValue29));
                     com.spire.presentation.packages.sprbgr recoveredValue31 = (com.spire.presentation.packages.sprbgr)((java.lang.Object)(recoveredValue30));
                     com.spire.presentation.packages.sprpjr recoveredValue32 = ((com.spire.presentation.packages.sprbgr)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprbgr)(recoveredValue31)).spr_u2031_ = recoveredValue32;
                     int recoveredValue33 = recoveredValue4 + (1);
                     int recoveredValue34 = (int)(recoveredValue33);
                     recoveredValue4 = recoveredValue34;
                     continue looprecoveredValue5;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue35 = ((com.spire.presentation.packages.sprkjr)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprlgr recoveredValue37 = new com.spire.presentation.packages.sprlgr((com.spire.presentation.packages.sprhfr)(recoveredValue18));
                     int recoveredValue38 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue35), (java.lang.Object)(recoveredValue37));
                     com.spire.presentation.packages.sprwvn recoveredValue39 = ((com.spire.presentation.packages.sprkjr)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprwvn recoveredValue40 = ((com.spire.presentation.packages.sprkjr)(this)).spr_u2031_;
                     int recoveredValue41 = ((com.spire.presentation.packages.sprwvn)(recoveredValue40)).size();
                     int recoveredValue42 = (recoveredValue41 - 1);
                     java.lang.Object recoveredValue43 = ((com.spire.presentation.packages.sprwvn)(recoveredValue39)).get((int)(recoveredValue42));
                     com.spire.presentation.packages.sprbgr recoveredValue44 = (com.spire.presentation.packages.sprbgr)((java.lang.Object)(recoveredValue43));
                     com.spire.presentation.packages.sprpjr recoveredValue45 = ((com.spire.presentation.packages.sprbgr)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprbgr)(recoveredValue44)).spr_u2031_ = recoveredValue45;
                     int recoveredValue46 = recoveredValue4 + (1);
                     int recoveredValue47 = (int)(recoveredValue46);
                     recoveredValue4 = recoveredValue47;
                     continue looprecoveredValue5;
                  }
               }
            }
         }
      } catch (com.spire.presentation.packages.sprpvaa recoveredValue48) {
         ((com.spire.presentation.packages.sprpvaa)(recoveredValue48)).printStackTrace();
         return;
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprbgr spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprbgr)this.spr_u2031_.get(i);
   }
}
