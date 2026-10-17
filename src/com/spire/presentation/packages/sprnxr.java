package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public class sprnxr {
   private double spr_u201C_;
   private sprctr[] spr_u2018_;
   private sprmwr spr_u2020_;
   private double spr_u2026_;
   private double spr_u203C_;
   private sprwcs spr_u201D_;
   private sprbbs spr_u2031_;

   public double spr_u2508__u2543_/* $VF was: spr┈╃ */() {
      return this.spr_u201C_;
   }

   public static sprwvn spr_u2327__u2543_/* $VF was: spr⌧╃ */(Iterable iterable) {
      sprwvn sprwvn = new sprwvn();
      Iterator a;
      Iterator iterator1 = a = iterable.iterator();

      while (iterator1.hasNext()) {
         sprnxr ax = (sprnxr)a.next();
         iterator1 = a;
         sprwvn.spr_u233A__u2510_/* $VF was: spr⌺┐ */(ax.spr_u322E__u20DE__u2543_/* $VF was: spr㈮⃞╃ */());
      }

      return sprwvn;
   }

   public void spr_u2021__u2544_/* $VF was: spr‡╄ */(sprfcs sprfcs, double d0) {
      sprctr[] a = this.spr_u2018_;
      int i = this.spr_u2018_.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprctr sprctr = a[ax];
         ax++;
         sprctr.spr_u2021__u2544_/* $VF was: spr‡╄ */(sprfcs, d0);
      }

      this.spr_u2026_ *= d0;
      this.spr_u21C6__u2544_/* $VF was: spr⇆╄ */();
   }

   public sprwcs spr_u2156__u2543_/* $VF was: spr⅖╃ */() {
      return this.spr_u201D_;
   }

   public double spr_u2584__u2543_/* $VF was: spr▄╃ */() {
      return this.spr_u203C_;
   }

   public sprctr[] spr_u258C__u2543_/* $VF was: spr▌╃ */() {
      return this.spr_u2018_;
   }

   public static com.spire.presentation.packages.sprnxr spr_u25D0__u2543_(com.spire.presentation.packages.sproq<com.spire.presentation.packages.sprnxr> arg0) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprmwr recoveredValue3 = com.spire.presentation.packages.sprmwr.spr_u2026_;
      com.spire.presentation.packages.sprmwr recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmwr recoveredValue5 = recoveredValue3;
      double recoveredValue6 = 0.0D;
      int recoveredValue7 = 0;
      java.util.Iterator recoveredValue8 = ((com.spire.presentation.packages.sproq)(arg0)).iterator();
      java.util.Iterator recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprmwr recoveredValue10 = (com.spire.presentation.packages.sprmwr)(recoveredValue5);
      double recoveredValue11 = (double)(recoveredValue6);
      int recoveredValue12 = (int)(recoveredValue7);
      java.util.Iterator recoveredValue13 = (java.util.Iterator)(recoveredValue8);
      looprecoveredValue14: while (true) {
         boolean recoveredValue15 = ((java.util.Iterator)(recoveredValue13)).hasNext();
         if ((recoveredValue15 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprnxr recoveredValue21 = new com.spire.presentation.packages.sprnxr((com.spire.presentation.packages.sprmwr)(recoveredValue10), (com.spire.presentation.packages.sprctr[])(((com.spire.presentation.packages.sprctr[])((java.lang.Object)(((com.spire.presentation.packages.sprctr[])((java.lang.Object)((((java.util.ArrayList)(recoveredValue2)).toArray((java.lang.Object[])((new com.spire.presentation.packages.sprctr[0]))))))))))), (double)(recoveredValue11));
            return (com.spire.presentation.packages.sprnxr)(recoveredValue21);
         } else {
            java.lang.Object recoveredValue22 = ((java.util.Iterator)(recoveredValue9)).next();
            com.spire.presentation.packages.sprnxr recoveredValue23 = (com.spire.presentation.packages.sprnxr)((java.lang.Object)(recoveredValue22));
            com.spire.presentation.packages.sprnxr recoveredValue24 = recoveredValue23;
            int recoveredValue25 = 0;
            int recoveredValue26 = (int)(recoveredValue25);
            int recoveredValue27 = (int)(0);
            looprecoveredValue28: while (true) {
               com.spire.presentation.packages.sprctr[] recoveredValue29 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2018_;
               int recoveredValue30 = recoveredValue29.length;
               if (recoveredValue27 >= recoveredValue30) {
                  com.spire.presentation.packages.sprmwr recoveredValue31 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2020_;
                  if (((java.lang.Object)(recoveredValue10)) == ((java.lang.Object)(recoveredValue31))) {
                     double recoveredValue32 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2026_;
                     int recoveredValue33 = (recoveredValue11 < recoveredValue32 ? -1 : recoveredValue11 == recoveredValue32 ? 0 : 1);
                     if (recoveredValue33 >= 0) {
                        int recoveredValue34 = recoveredValue12 + (1);
                        com.spire.presentation.packages.sprmwr recoveredValue35 = (com.spire.presentation.packages.sprmwr)(recoveredValue10);
                        double recoveredValue36 = (double)(recoveredValue11);
                        int recoveredValue37 = (int)(recoveredValue34);
                        java.util.Iterator recoveredValue38 = (java.util.Iterator)(recoveredValue9);
                        recoveredValue10 = recoveredValue35;
                        recoveredValue11 = recoveredValue36;
                        recoveredValue12 = recoveredValue37;
                        recoveredValue13 = recoveredValue38;
                        continue looprecoveredValue14;
                     } else {
                        double recoveredValue39 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2026_;
                        double recoveredValue40 = recoveredValue39;
                        int recoveredValue41 = recoveredValue12 + (1);
                        com.spire.presentation.packages.sprmwr recoveredValue42 = (com.spire.presentation.packages.sprmwr)(recoveredValue10);
                        double recoveredValue43 = (double)(recoveredValue40);
                        int recoveredValue44 = (int)(recoveredValue41);
                        java.util.Iterator recoveredValue45 = (java.util.Iterator)(recoveredValue9);
                        recoveredValue10 = recoveredValue42;
                        recoveredValue11 = recoveredValue43;
                        recoveredValue12 = recoveredValue44;
                        recoveredValue13 = recoveredValue45;
                        continue looprecoveredValue14;
                     }
                  } else {
                     if (recoveredValue12 != 0) {
                        com.spire.presentation.packages.sprmwr recoveredValue46 = recoveredValue4;
                        double recoveredValue47 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2026_;
                        int recoveredValue48 = (recoveredValue11 < recoveredValue47 ? -1 : recoveredValue11 == recoveredValue47 ? 0 : 1);
                        if (recoveredValue48 >= 0) {
                           int recoveredValue49 = recoveredValue12 + (1);
                           com.spire.presentation.packages.sprmwr recoveredValue50 = (com.spire.presentation.packages.sprmwr)(recoveredValue46);
                           double recoveredValue51 = (double)(recoveredValue11);
                           int recoveredValue52 = (int)(recoveredValue49);
                           java.util.Iterator recoveredValue53 = (java.util.Iterator)(recoveredValue9);
                           recoveredValue10 = recoveredValue50;
                           recoveredValue11 = recoveredValue51;
                           recoveredValue12 = recoveredValue52;
                           recoveredValue13 = recoveredValue53;
                           continue looprecoveredValue14;
                        } else {
                           double recoveredValue54 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2026_;
                           double recoveredValue55 = recoveredValue54;
                           int recoveredValue56 = recoveredValue12 + (1);
                           com.spire.presentation.packages.sprmwr recoveredValue57 = (com.spire.presentation.packages.sprmwr)(recoveredValue46);
                           double recoveredValue58 = (double)(recoveredValue55);
                           int recoveredValue59 = (int)(recoveredValue56);
                           java.util.Iterator recoveredValue60 = (java.util.Iterator)(recoveredValue9);
                           recoveredValue10 = recoveredValue57;
                           recoveredValue11 = recoveredValue58;
                           recoveredValue12 = recoveredValue59;
                           recoveredValue13 = recoveredValue60;
                           continue looprecoveredValue14;
                        }
                     } else {
                        com.spire.presentation.packages.sprmwr recoveredValue61 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2020_;
                        com.spire.presentation.packages.sprmwr recoveredValue62 = recoveredValue61;
                        double recoveredValue63 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2026_;
                        int recoveredValue64 = (recoveredValue11 < recoveredValue63 ? -1 : recoveredValue11 == recoveredValue63 ? 0 : 1);
                        if (recoveredValue64 >= 0) {
                           int recoveredValue65 = recoveredValue12 + (1);
                           com.spire.presentation.packages.sprmwr recoveredValue66 = (com.spire.presentation.packages.sprmwr)(recoveredValue62);
                           double recoveredValue67 = (double)(recoveredValue11);
                           int recoveredValue68 = (int)(recoveredValue65);
                           java.util.Iterator recoveredValue69 = (java.util.Iterator)(recoveredValue9);
                           recoveredValue10 = recoveredValue66;
                           recoveredValue11 = recoveredValue67;
                           recoveredValue12 = recoveredValue68;
                           recoveredValue13 = recoveredValue69;
                           continue looprecoveredValue14;
                        } else {
                           double recoveredValue70 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2026_;
                           double recoveredValue71 = recoveredValue70;
                           int recoveredValue72 = recoveredValue12 + (1);
                           com.spire.presentation.packages.sprmwr recoveredValue73 = (com.spire.presentation.packages.sprmwr)(recoveredValue62);
                           double recoveredValue74 = (double)(recoveredValue71);
                           int recoveredValue75 = (int)(recoveredValue72);
                           java.util.Iterator recoveredValue76 = (java.util.Iterator)(recoveredValue9);
                           recoveredValue10 = recoveredValue73;
                           recoveredValue11 = recoveredValue74;
                           recoveredValue12 = recoveredValue75;
                           recoveredValue13 = recoveredValue76;
                           continue looprecoveredValue14;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprctr[] recoveredValue77 = ((com.spire.presentation.packages.sprnxr)(recoveredValue24)).spr_u2018_;
                  int recoveredValue78 = recoveredValue26 + (1);
                  com.spire.presentation.packages.sprctr recoveredValue79 = recoveredValue77[recoveredValue26];
                  boolean recoveredValue80 = ((java.util.ArrayList)(recoveredValue2)).add((java.lang.Object)(recoveredValue79));
                  int recoveredValue81 = (int)(recoveredValue78);
                  int recoveredValue82 = (int)(recoveredValue78);
                  recoveredValue26 = recoveredValue81;
                  recoveredValue27 = recoveredValue82;
                  continue looprecoveredValue28;
               }
            }
         }
      }
   }

   public sprwvn spr_u322E__u20DE__u2543_/* $VF was: spr㈮⃞╃ */() {
      sprwvn sprwvn = new sprwvn();
      if (this.spr_u2018_.length > 0) {
         sprwvn sprwvnx = new sprwvn();
         sprctr sprctr = this.spr_u2018_[0];
         sprwvnx.add(sprctr);
         int a = 1;

         for (int j = a; j < this.spr_u2018_.length; j = a) {
            sprctr ax;
            if ((ax = this.spr_u2018_[a]).spr_u2122__u2013_/* $VF was: spr™– */().spr_u2518__u250A_/* $VF was: spr┘┊ */()
               > sprctr.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2518__u250A_/* $VF was: spr┘┊ */() + ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0) {
               if (((sprctr)sprwvnx.get(sprwvnx.size() - 1)).spr_u244A__u2545_/* $VF was: spr⑊╅ */().spr_u2159__u2544_/* $VF was: spr⅙╄ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
                  sprwvnx.removeAt(sprwvnx.size() - 1);
               }

               sprwvn.add(new sprnxr(this.spr_u2020_, (sprctr[])sprwvnx.toArray(), this.spr_u2026_));
               sprwvnx = new sprwvn();
            }

            a++;
            sprwvnx.add(ax);
            sprctr = ax;
         }

         if (sprwvnx.size() > 0) {
            sprwvn.add(new sprnxr(this.spr_u2020_, (sprctr[])sprwvnx.toArray(), this.spr_u2026_));
         }
      }

      return sprwvn;
   }

   public sprmwr spr_u2526__u00AC_/* $VF was: spr┦¬ */() {
      return this.spr_u2020_;
   }

   public double spr_u253D__u2509_/* $VF was: spr┽┉ */() {
      return this.spr_u2026_;
   }

   public sprbbs spr_u2122__u2013_/* $VF was: spr™– */() {
      return this.spr_u2031_;
   }

   

   private void spr_u21C6__u2544_() {
      com.spire.presentation.packages.sprwcs recoveredValue2 = new com.spire.presentation.packages.sprwcs((com.spire.presentation.packages.sprctr[])((((com.spire.presentation.packages.sprnxr)(this)).spr_u2018_)));
      ((com.spire.presentation.packages.sprnxr)(this)).spr_u201D_ = recoveredValue2;
      ((com.spire.presentation.packages.sprnxr)(this)).spr_u201C_ = 0.0D;
      ((com.spire.presentation.packages.sprnxr)(this)).spr_u203C_ = 0.0D;
      com.spire.presentation.packages.sprctr[] recoveredValue3 = ((com.spire.presentation.packages.sprnxr)(this)).spr_u2018_;
      int recoveredValue4 = recoveredValue3.length;
      if (recoveredValue4 <= 0) {
         com.spire.presentation.packages.sprbbs recoveredValue6 = new com.spire.presentation.packages.sprbbs();
         ((com.spire.presentation.packages.sprnxr)(this)).spr_u2031_ = recoveredValue6;
         return;
      } else {
         double recoveredValue7 = 1.7976931348623157e+308D;
         double recoveredValue8 = -1.7976931348623157e+308D;
         double recoveredValue9 = 1.7976931348623157e+308D;
         double recoveredValue10 = -1.7976931348623157e+308D;
         com.spire.presentation.packages.sprctr[] recoveredValue11 = ((com.spire.presentation.packages.sprnxr)(this)).spr_u2018_;
         com.spire.presentation.packages.sprctr[] recoveredValue12 = recoveredValue11;
         int recoveredValue13 = recoveredValue11.length;
         int recoveredValue14 = recoveredValue13;
         int recoveredValue15 = 0;
         double recoveredValue16 = (double)(recoveredValue7);
         double recoveredValue17 = (double)(recoveredValue8);
         double recoveredValue18 = (double)(recoveredValue9);
         double recoveredValue19 = (double)(recoveredValue10);
         int recoveredValue20 = (int)(recoveredValue15);
         int recoveredValue21 = (int)(0);
         looprecoveredValue22: while (true) {
            if (recoveredValue21 >= recoveredValue14) {
               com.spire.presentation.packages.sprbbs recoveredValue24 = new com.spire.presentation.packages.sprbbs((double)(recoveredValue16), (double)(recoveredValue18), (double)(recoveredValue17), (double)(recoveredValue19));
               ((com.spire.presentation.packages.sprnxr)(this)).spr_u2031_ = recoveredValue24;
               return;
            } else {
               com.spire.presentation.packages.sprctr recoveredValue25 = recoveredValue12[recoveredValue20];
               com.spire.presentation.packages.sprbbs recoveredValue26 = ((com.spire.presentation.packages.sprctr)(recoveredValue25)).spr_u2122__u2013_();
               com.spire.presentation.packages.sprbbs recoveredValue27 = recoveredValue26;
               double recoveredValue28 = ((com.spire.presentation.packages.sprbbs)(recoveredValue27)).spr_u2580__u2509_();
               double recoveredValue29 = java.lang.Math.min((double)(recoveredValue16), (double)(recoveredValue28));
               double recoveredValue30 = recoveredValue29;
               double recoveredValue31 = ((com.spire.presentation.packages.sprbbs)(recoveredValue27)).spr_u2109__u2513_();
               double recoveredValue32 = java.lang.Math.max((double)(recoveredValue17), (double)(recoveredValue31));
               double recoveredValue33 = recoveredValue32;
               double recoveredValue34 = ((com.spire.presentation.packages.sprbbs)(recoveredValue27)).spr_u250E__u250A_();
               double recoveredValue35 = java.lang.Math.min((double)(recoveredValue18), (double)(recoveredValue34));
               double recoveredValue36 = recoveredValue35;
               double recoveredValue37 = ((com.spire.presentation.packages.sprbbs)(recoveredValue27)).spr_u2518__u250A_();
               double recoveredValue38 = java.lang.Math.max((double)(recoveredValue19), (double)(recoveredValue37));
               double recoveredValue39 = recoveredValue38;
               double recoveredValue40 = ((com.spire.presentation.packages.sprnxr)(this)).spr_u201C_;
               double recoveredValue41 = ((com.spire.presentation.packages.sprbbs)(recoveredValue27)).spr_u222B__u00AC_();
               double recoveredValue42 = (recoveredValue40 + recoveredValue41);
               ((com.spire.presentation.packages.sprnxr)(this)).spr_u201C_ = recoveredValue42;
               double recoveredValue43 = ((com.spire.presentation.packages.sprbbs)(recoveredValue27)).spr_u2525__uFEFF__u2014_();
               double recoveredValue44 = ((com.spire.presentation.packages.sprnxr)(this)).spr_u203C_;
               int recoveredValue45 = (recoveredValue43 > recoveredValue44 ? 1 : recoveredValue43 == recoveredValue44 ? 0 : -1);
               if (recoveredValue45 <= 0) {
                  int recoveredValue46 = recoveredValue20 + (1);
                  double recoveredValue47 = (double)(recoveredValue30);
                  double recoveredValue48 = (double)(recoveredValue33);
                  double recoveredValue49 = (double)(recoveredValue36);
                  double recoveredValue50 = (double)(recoveredValue39);
                  int recoveredValue51 = (int)(recoveredValue46);
                  int recoveredValue52 = (int)(recoveredValue46);
                  recoveredValue16 = recoveredValue47;
                  recoveredValue17 = recoveredValue48;
                  recoveredValue18 = recoveredValue49;
                  recoveredValue19 = recoveredValue50;
                  recoveredValue20 = recoveredValue51;
                  recoveredValue21 = recoveredValue52;
                  continue looprecoveredValue22;
               } else {
                  double recoveredValue53 = ((com.spire.presentation.packages.sprbbs)(recoveredValue27)).spr_u2525__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprnxr)(this)).spr_u203C_ = recoveredValue53;
                  int recoveredValue54 = recoveredValue20 + (1);
                  double recoveredValue55 = (double)(recoveredValue30);
                  double recoveredValue56 = (double)(recoveredValue33);
                  double recoveredValue57 = (double)(recoveredValue36);
                  double recoveredValue58 = (double)(recoveredValue39);
                  int recoveredValue59 = (int)(recoveredValue54);
                  int recoveredValue60 = (int)(recoveredValue54);
                  recoveredValue16 = recoveredValue55;
                  recoveredValue17 = recoveredValue56;
                  recoveredValue18 = recoveredValue57;
                  recoveredValue19 = recoveredValue58;
                  recoveredValue20 = recoveredValue59;
                  recoveredValue21 = recoveredValue60;
                  continue looprecoveredValue22;
               }
            }
         }
      }
   }


   public sprnxr(com.spire.presentation.packages.sprmwr arg0, com.spire.presentation.packages.sprctr[] arg1, double arg2) {
      super();
      this.spr_u2018_ = arg1;
      this.spr_u2020_ = arg0;
      this.spr_u2026_ = arg2;
      this.spr_u21C6__u2544_();
      return;
   }
}
