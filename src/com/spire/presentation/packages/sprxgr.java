package com.spire.presentation.packages;

import java.util.Iterator;

public class sprxgr extends sprwnr {
   @Override
   public void spr_u2550__u253C_/* $VF was: spr═┼ */(sprhor sprhor, double d0) {
      sprhor.spr_u25A8__u253D_/* $VF was: spr▨┽ */(d0, sprrjr.spr_u250B_);
   }

   @Override
   public boolean spr_u2542__u253C_/* $VF was: spr╂┼ */(sprhor sprhor) {
      int i = 1;
      if (sprhor.spr_u2541__u253E_/* $VF was: spr╁┾ */() != null) {
         spryjr[] a;
         int j = (a = sprhor.spr_u2541__u253E_/* $VF was: spr╁┾ */().spr_u2550__u253D_/* $VF was: spr═┽ */()).length;

         int ax;
         for (int l = ax = 0; l < j; l = ++ax) {
            spryjr axx;
            sprhor axxx;
            if ((axxx = (axx = a[ax]).spr_u250A__u253E_/* $VF was: spr┊┾ */(sprhor)) != null && spr_u322E__u20DE__u253C_/* $VF was: spr㈮⃞┼ */(axxx)) {
               double axxxx = sprhor.spr_u2579__u253E_/* $VF was: spr╹┾ */(axx);
               double axxxxx = axxx.spr_u222D__u253E_/* $VF was: spr∭┾ */(axx.spr_u250B__u253E_/* $VF was: spr┋┾ */()) * axxxx;
               if (sprdqr.spr_u2528__u253E_/* $VF was: spr┨┾ */(axx.spr_u250B__u253E_/* $VF was: spr┋┾ */()) && axxxx < 0.0) {
                  sprqrr sprqrr = axx.spr_u2583_/* $VF was: spr▃ */() == sprrjr.spr_u2031_ ? com.spire.presentation.packages.sprqrr.spr_u2026_ : com.spire.presentation.packages.sprqrr.spr_u2122_;
                  double axxxxxx;
                  if ((axxxxxx = axxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u322E__u20DE__u253E_/* $VF was: spr㈮⃞┾ */(sprqrr)) != 0.0) {
                     axxxxx = axxxxxx * axxxx;
                  }
               }

               double d4 = axxx.spr_u2242__u253E_/* $VF was: spr≂┾ */(axx.spr_u250B__u253E_/* $VF was: spr┋┾ */()) * axxxx;
               if (spr_u222F__u253C_/* $VF was: spr∯┼ */(axxxxx, d4)) {
                  double axxxxxx = sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(axx.spr_u2583_/* $VF was: spr▃ */());
                  if (axx.spr_u2328__u2513_/* $VF was: spr⌨┓ */() == sprhnr.spr_u203C_
                     && spr_u222F__u253C_/* $VF was: spr∯┼ */(axxxxx, axxxxxx)
                     && this.spr_u2501__u253C_/* $VF was: spr━┼ */(axx.spr_u2583_/* $VF was: spr▃ */())) {
                     sprhor.spr_u232E__u253E_/* $VF was: spr⌮┾ */(axx.spr_u2583_/* $VF was: spr▃ */(), axxxxx);
                     i &= sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(axx.spr_u2583_/* $VF was: spr▃ */()) != axxxxx ? 1 : 0;
                  }
               }
            }
         }
      }

      return i != 0;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean spr_u2554__u253C_(com.spire.presentation.packages.sprhor arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sproor recoveredValue3 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
      java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(recoveredValue3)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            int recoveredValue8 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).size();
            if (recoveredValue8 == 0) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprrjr recoveredValue9 = com.spire.presentation.packages.sprrjr.spr_u250B_;
               double recoveredValue10 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue9));
               double recoveredValue11 = recoveredValue10;
               com.spire.presentation.packages.sprzlr recoveredValue17 = new com.spire.presentation.packages.sprzlr((double)((((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)((com.spire.presentation.packages.sprrjr.spr_u2031_))))), (double)((((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)((com.spire.presentation.packages.sprrjr.spr_u222F_))))));
               com.spire.presentation.packages.sprzlr recoveredValue18 = recoveredValue17;
               com.spire.presentation.packages.sprdjr recoveredValue19 = this.spr_u2506__u253C_();
               boolean recoveredValue20 = ((com.spire.presentation.packages.sprdjr)(recoveredValue19)).spr_u233B__u253C_();
               joinrecoveredValue21: {
         if ((recoveredValue20 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprrjr recoveredValue22 = com.spire.presentation.packages.sprrjr.spr_u222F_;
                  double recoveredValue23 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue22));
                  com.spire.presentation.packages.sprrjr recoveredValue24 = com.spire.presentation.packages.sprrjr.spr_u21C6_;
                  double recoveredValue25 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue24));
                  double recoveredValue26 = (recoveredValue23 - recoveredValue25);
                  com.spire.presentation.packages.sprrjr recoveredValue27 = com.spire.presentation.packages.sprrjr.spr_u224B_;
                  double recoveredValue28 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue27));
                  double recoveredValue29 = (recoveredValue26 - recoveredValue28);
                  double recoveredValue30 = java.lang.Math.max((double)(1.0D), (double)(recoveredValue29));
                  ((com.spire.presentation.packages.sprzlr)(recoveredValue18)).spr_u203C__u00A9_((double)(recoveredValue30));
                  
                  break joinrecoveredValue21;
               } else {
                  com.spire.presentation.packages.sprrjr recoveredValue32 = com.spire.presentation.packages.sprrjr.spr_u2031_;
                  double recoveredValue33 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue32));
                  com.spire.presentation.packages.sprrjr recoveredValue34 = com.spire.presentation.packages.sprrjr.spr_u21C6_;
                  double recoveredValue35 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue34));
                  double recoveredValue36 = (recoveredValue33 - recoveredValue35);
                  com.spire.presentation.packages.sprrjr recoveredValue37 = com.spire.presentation.packages.sprrjr.spr_u224B_;
                  double recoveredValue38 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue37));
                  double recoveredValue39 = (recoveredValue36 - recoveredValue38);
                  double recoveredValue40 = java.lang.Math.max((double)(1.0D), (double)(recoveredValue39));
                  ((com.spire.presentation.packages.sprzlr)(recoveredValue18)).spr_u2516__u00AC_((double)(recoveredValue40));
                  
                  break joinrecoveredValue21;
               }
               }
               int[] recoveredValue42 = com.spire.presentation.packages.sprdor.spr_u2031_;
               com.spire.presentation.packages.sprdjr recoveredValue43 = this.spr_u2506__u253C_();
               com.spire.presentation.packages.spryrr recoveredValue44 = ((com.spire.presentation.packages.sprdjr)(recoveredValue43)).spr_u233A__u253C_();
               int recoveredValue45 = ((com.spire.presentation.packages.spryrr)(recoveredValue44)).ordinal();
               int recoveredValue46 = recoveredValue42[recoveredValue45];
               switch (recoveredValue46) {
                  case 1: {
                  com.spire.presentation.packages.sprxgr recoveredValue47 = (com.spire.presentation.packages.sprxgr)(this);
                  looprecoveredValue48: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprxgr recoveredValue49 = (com.spire.presentation.packages.sprxgr)(recoveredValue47);
                        recoveredValue47 = recoveredValue49;
                        continue looprecoveredValue48;
                     } else {
                        com.spire.presentation.packages.sprrjr recoveredValue50 = com.spire.presentation.packages.sprrjr.spr_u222E_;
                        double recoveredValue51 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue50));
                        com.spire.presentation.packages.sprtkr recoveredValue52 = recoveredValue47.spr_u2440__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(recoveredValue2), (com.spire.presentation.packages.sprzlr)(recoveredValue18), (double)(recoveredValue11), (double)(recoveredValue51));
                        com.spire.presentation.packages.sprtkr recoveredValue53 = recoveredValue52;
                        com.spire.presentation.packages.sprglr recoveredValue54 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue55 = ((com.spire.presentation.packages.sprtkr)(recoveredValue53)).spr_u222B__u00AC_();
                        ((com.spire.presentation.packages.sprglr)(recoveredValue54)).spr_uFE3C__u2540_((double)(recoveredValue55));
                        com.spire.presentation.packages.sprglr recoveredValue56 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue57 = ((com.spire.presentation.packages.sprtkr)(recoveredValue53)).spr_u2525__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprglr)(recoveredValue56)).spr_u2580__u253F_((double)(recoveredValue57));
                        com.spire.presentation.packages.sprdjr recoveredValue58 = this.spr_u2506__u253C_();
                        boolean recoveredValue59 = ((com.spire.presentation.packages.sprdjr)(recoveredValue58)).spr_u233B__u253C_();
                        joinrecoveredValue60: {
                  if ((recoveredValue59 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprglr recoveredValue61 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           com.spire.presentation.packages.sprrjr recoveredValue62 = com.spire.presentation.packages.sprrjr.spr_u2031_;
                           double recoveredValue63 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue62));
                           ((com.spire.presentation.packages.sprglr)(recoveredValue61)).spr_u21AE__u253E_((double)(recoveredValue63));
                           com.spire.presentation.packages.sprglr recoveredValue64 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           com.spire.presentation.packages.sprrjr recoveredValue65 = com.spire.presentation.packages.sprrjr.spr_u222F_;
                           double recoveredValue66 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue65));
                           com.spire.presentation.packages.sprrjr recoveredValue67 = com.spire.presentation.packages.sprrjr.spr_u21C6_;
                           double recoveredValue68 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue67));
                           double recoveredValue69 = (recoveredValue66 - recoveredValue68);
                           com.spire.presentation.packages.sprrjr recoveredValue70 = com.spire.presentation.packages.sprrjr.spr_u224B_;
                           double recoveredValue71 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue70));
                           double recoveredValue72 = (recoveredValue69 - recoveredValue71);
                           double recoveredValue73 = java.lang.Math.max((double)(1.0D), (double)(recoveredValue72));
                           ((com.spire.presentation.packages.sprglr)(recoveredValue64)).spr_u222D__u253F_((double)(recoveredValue73));
                           
                           break joinrecoveredValue60;
                        } else {
                           com.spire.presentation.packages.sprglr recoveredValue75 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           com.spire.presentation.packages.sprrjr recoveredValue76 = com.spire.presentation.packages.sprrjr.spr_u2031_;
                           double recoveredValue77 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue76));
                           com.spire.presentation.packages.sprrjr recoveredValue78 = com.spire.presentation.packages.sprrjr.spr_u21C6_;
                           double recoveredValue79 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue78));
                           double recoveredValue80 = (recoveredValue77 - recoveredValue79);
                           com.spire.presentation.packages.sprrjr recoveredValue81 = com.spire.presentation.packages.sprrjr.spr_u224B_;
                           double recoveredValue82 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue81));
                           double recoveredValue83 = (recoveredValue80 - recoveredValue82);
                           double recoveredValue84 = java.lang.Math.max((double)(1.0D), (double)(recoveredValue83));
                           ((com.spire.presentation.packages.sprglr)(recoveredValue75)).spr_u21AE__u253E_((double)(recoveredValue84));
                           com.spire.presentation.packages.sprglr recoveredValue85 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           com.spire.presentation.packages.sprrjr recoveredValue86 = com.spire.presentation.packages.sprrjr.spr_u222F_;
                           double recoveredValue87 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue86));
                           ((com.spire.presentation.packages.sprglr)(recoveredValue85)).spr_u222D__u253F_((double)(recoveredValue87));
                           
                           break joinrecoveredValue60;
                        }
                        }
                        com.spire.presentation.packages.sprdjr recoveredValue89 = this.spr_u2506__u253C_();
                        com.spire.presentation.packages.sprwir recoveredValue90 = ((com.spire.presentation.packages.sprdjr)(recoveredValue89)).spr_u215E__u253C_();
                        com.spire.presentation.packages.sprdjr recoveredValue91 = this.spr_u2506__u253C_();
                        com.spire.presentation.packages.sprior recoveredValue92 = ((com.spire.presentation.packages.sprdjr)(recoveredValue91)).spr_u250D__u253D_();
                        com.spire.presentation.packages.sprxgr.spr_u2517__u253C_((com.spire.presentation.packages.sprhor)(arg0), (com.spire.presentation.packages.sprwir)(recoveredValue90), (com.spire.presentation.packages.sprior)(recoveredValue92));
                        java.util.Iterator recoveredValue93 = ((java.lang.Iterable)(recoveredValue2)).iterator();
                        java.util.Iterator recoveredValue94 = recoveredValue93;
                        java.util.Iterator recoveredValue95 = (java.util.Iterator)(recoveredValue93);
                        looprecoveredValue96: while (true) {
                           boolean recoveredValue97 = ((java.util.Iterator)(recoveredValue95)).hasNext();
                           if ((recoveredValue97 ? 1 : 0) == 0) {
                              double recoveredValue98 = ((com.spire.presentation.packages.sprtkr)(recoveredValue53)).spr_u2505__u253D_();
                              boolean recoveredValue99 = com.spire.presentation.packages.sprxgr.spr_u222E__u253D_((double)(recoveredValue98));
                              if ((recoveredValue99 ? 1 : 0) == 0) {
                                 return ((1 & 1) != 0);
                              } else {
                                 double recoveredValue100 = ((com.spire.presentation.packages.sprtkr)(recoveredValue53)).spr_u2505__u253D_();
                                 com.spire.presentation.packages.sprrjr recoveredValue101 = com.spire.presentation.packages.sprrjr.spr_u250B_;
                                 ((com.spire.presentation.packages.sprhor)(arg0)).spr_u25A8__u253D_((double)(recoveredValue100), (com.spire.presentation.packages.sprrjr)(recoveredValue101));
                                 java.util.Iterator recoveredValue102 = ((java.lang.Iterable)(recoveredValue2)).iterator();
                                 java.util.Iterator recoveredValue103 = recoveredValue102;
                                 java.util.Iterator recoveredValue104 = (java.util.Iterator)(recoveredValue102);
                                 looprecoveredValue105: while (true) {
                                    boolean recoveredValue106 = ((java.util.Iterator)(recoveredValue104)).hasNext();
                                    if ((recoveredValue106 ? 1 : 0) == 0) {
                                       ((com.spire.presentation.packages.sprhor)(arg0)).spr_u253A__u253D_();
                                       return ((0 & 1) != 0);
                                    } else {
                                       java.lang.Object recoveredValue107 = ((java.util.Iterator)(recoveredValue103)).next();
                                       com.spire.presentation.packages.sprypr recoveredValue108 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue107));
                                       com.spire.presentation.packages.sprypr recoveredValue109 = recoveredValue108;
                                       double recoveredValue110 = ((com.spire.presentation.packages.sprtkr)(recoveredValue53)).spr_u2505__u253D_();
                                       ((com.spire.presentation.packages.sprypr)(recoveredValue109)).spr_u25A8__u00A9_((double)(recoveredValue110));
                                       ((com.spire.presentation.packages.sprypr)(recoveredValue109)).spr_u3004__u253C_();
                                       java.util.Iterator recoveredValue111 = (java.util.Iterator)(recoveredValue103);
                                       recoveredValue104 = recoveredValue111;
                                       continue looprecoveredValue105;
                                    }
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue112 = ((java.util.Iterator)(recoveredValue94)).next();
                              com.spire.presentation.packages.sprypr recoveredValue113 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue112));
                              com.spire.presentation.packages.sprypr recoveredValue114 = recoveredValue113;
                              com.spire.presentation.packages.sprhor recoveredValue115 = ((com.spire.presentation.packages.sprypr)(recoveredValue114)).spr_u2535__u2018_();
                              com.spire.presentation.packages.sprglr recoveredValue116 = ((com.spire.presentation.packages.sprhor)(recoveredValue115)).spr_u2593__u253E_();
                              com.spire.presentation.packages.sprgpr recoveredValue120 = new com.spire.presentation.packages.sprgpr((double)((((com.spire.presentation.packages.sprypr)(recoveredValue114)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprypr)(recoveredValue114)).spr_u3181_())));
                              ((com.spire.presentation.packages.sprglr)(recoveredValue116)).spr_u2103__u253F_((com.spire.presentation.packages.sprgpr)(recoveredValue120));
                              java.util.Iterator recoveredValue121 = (java.util.Iterator)(recoveredValue94);
                              recoveredValue95 = recoveredValue121;
                              continue looprecoveredValue96;
                           }
                        }
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.packages.sprrjr recoveredValue122 = com.spire.presentation.packages.sprrjr.spr_u222E_;
                  double recoveredValue123 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue122));
                  com.spire.presentation.packages.sprdjr recoveredValue124 = this.spr_u2506__u253C_();
                  int recoveredValue125 = ((com.spire.presentation.packages.sprdjr)(recoveredValue124)).spr_u257D__u253C_();
                  int recoveredValue126 = java.lang.Math.max((int)(1), (int)(recoveredValue125));
                  com.spire.presentation.packages.sprtkr recoveredValue127 = this.spr_u21A1__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(recoveredValue2), (com.spire.presentation.packages.sprzlr)(recoveredValue18), (double)(recoveredValue11), (double)(recoveredValue123), (int)(recoveredValue126));
                  com.spire.presentation.packages.sprtkr recoveredValue128 = recoveredValue127;
                  com.spire.presentation.packages.sprglr recoveredValue129 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                  double recoveredValue130 = ((com.spire.presentation.packages.sprtkr)(recoveredValue128)).spr_u222B__u00AC_();
                  ((com.spire.presentation.packages.sprglr)(recoveredValue129)).spr_uFE3C__u2540_((double)(recoveredValue130));
                  com.spire.presentation.packages.sprglr recoveredValue131 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                  double recoveredValue132 = ((com.spire.presentation.packages.sprtkr)(recoveredValue128)).spr_u2525__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprglr)(recoveredValue131)).spr_u2580__u253F_((double)(recoveredValue132));
                  com.spire.presentation.packages.sprdjr recoveredValue133 = this.spr_u2506__u253C_();
                  boolean recoveredValue134 = ((com.spire.presentation.packages.sprdjr)(recoveredValue133)).spr_u233B__u253C_();
                  joinrecoveredValue135: {
            if ((recoveredValue134 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprglr recoveredValue136 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprrjr recoveredValue137 = com.spire.presentation.packages.sprrjr.spr_u2031_;
                     double recoveredValue138 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue137));
                     ((com.spire.presentation.packages.sprglr)(recoveredValue136)).spr_u21AE__u253E_((double)(recoveredValue138));
                     com.spire.presentation.packages.sprglr recoveredValue139 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprrjr recoveredValue140 = com.spire.presentation.packages.sprrjr.spr_u222F_;
                     double recoveredValue141 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue140));
                     com.spire.presentation.packages.sprrjr recoveredValue142 = com.spire.presentation.packages.sprrjr.spr_u21C6_;
                     double recoveredValue143 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue142));
                     double recoveredValue144 = (recoveredValue141 - recoveredValue143);
                     com.spire.presentation.packages.sprrjr recoveredValue145 = com.spire.presentation.packages.sprrjr.spr_u224B_;
                     double recoveredValue146 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue145));
                     double recoveredValue147 = (recoveredValue144 - recoveredValue146);
                     double recoveredValue148 = java.lang.Math.max((double)(1.0D), (double)(recoveredValue147));
                     ((com.spire.presentation.packages.sprglr)(recoveredValue139)).spr_u222D__u253F_((double)(recoveredValue148));
                     
                     break joinrecoveredValue135;
                  } else {
                     com.spire.presentation.packages.sprglr recoveredValue150 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprrjr recoveredValue151 = com.spire.presentation.packages.sprrjr.spr_u2031_;
                     double recoveredValue152 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue151));
                     com.spire.presentation.packages.sprrjr recoveredValue153 = com.spire.presentation.packages.sprrjr.spr_u21C6_;
                     double recoveredValue154 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue153));
                     double recoveredValue155 = (recoveredValue152 - recoveredValue154);
                     com.spire.presentation.packages.sprrjr recoveredValue156 = com.spire.presentation.packages.sprrjr.spr_u224B_;
                     double recoveredValue157 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue156));
                     double recoveredValue158 = (recoveredValue155 - recoveredValue157);
                     double recoveredValue159 = java.lang.Math.max((double)(1.0D), (double)(recoveredValue158));
                     ((com.spire.presentation.packages.sprglr)(recoveredValue150)).spr_u21AE__u253E_((double)(recoveredValue159));
                     com.spire.presentation.packages.sprglr recoveredValue160 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprrjr recoveredValue161 = com.spire.presentation.packages.sprrjr.spr_u222F_;
                     double recoveredValue162 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue161));
                     ((com.spire.presentation.packages.sprglr)(recoveredValue160)).spr_u222D__u253F_((double)(recoveredValue162));
                     
                     break joinrecoveredValue135;
                  }
                  }
                  com.spire.presentation.packages.sprdjr recoveredValue164 = this.spr_u2506__u253C_();
                  com.spire.presentation.packages.sprwir recoveredValue165 = ((com.spire.presentation.packages.sprdjr)(recoveredValue164)).spr_u215E__u253C_();
                  com.spire.presentation.packages.sprdjr recoveredValue166 = this.spr_u2506__u253C_();
                  com.spire.presentation.packages.sprior recoveredValue167 = ((com.spire.presentation.packages.sprdjr)(recoveredValue166)).spr_u250D__u253D_();
                  com.spire.presentation.packages.sprxgr.spr_u2517__u253C_((com.spire.presentation.packages.sprhor)(arg0), (com.spire.presentation.packages.sprwir)(recoveredValue165), (com.spire.presentation.packages.sprior)(recoveredValue167));
                  java.util.Iterator recoveredValue168 = ((java.lang.Iterable)(recoveredValue2)).iterator();
                  java.util.Iterator recoveredValue169 = recoveredValue168;
                  java.util.Iterator recoveredValue170 = (java.util.Iterator)(recoveredValue168);
                  looprecoveredValue171: while (true) {
                     boolean recoveredValue172 = ((java.util.Iterator)(recoveredValue170)).hasNext();
                     if ((recoveredValue172 ? 1 : 0) == 0) {
                        double recoveredValue173 = ((com.spire.presentation.packages.sprtkr)(recoveredValue128)).spr_u2505__u253D_();
                        boolean recoveredValue174 = com.spire.presentation.packages.sprxgr.spr_u222E__u253D_((double)(recoveredValue173));
                        if ((recoveredValue174 ? 1 : 0) == 0) {
                           return ((1 & 1) != 0);
                        } else {
                           double recoveredValue175 = ((com.spire.presentation.packages.sprtkr)(recoveredValue128)).spr_u2505__u253D_();
                           com.spire.presentation.packages.sprrjr recoveredValue176 = com.spire.presentation.packages.sprrjr.spr_u250B_;
                           ((com.spire.presentation.packages.sprhor)(arg0)).spr_u25A8__u253D_((double)(recoveredValue175), (com.spire.presentation.packages.sprrjr)(recoveredValue176));
                           java.util.Iterator recoveredValue177 = ((java.lang.Iterable)(recoveredValue2)).iterator();
                           java.util.Iterator recoveredValue178 = recoveredValue177;
                           java.util.Iterator recoveredValue179 = (java.util.Iterator)(recoveredValue177);
                           looprecoveredValue180: while (true) {
                              boolean recoveredValue181 = ((java.util.Iterator)(recoveredValue179)).hasNext();
                              if ((recoveredValue181 ? 1 : 0) == 0) {
                                 ((com.spire.presentation.packages.sprhor)(arg0)).spr_u253A__u253D_();
                                 return ((0 & 1) != 0);
                              } else {
                                 java.lang.Object recoveredValue182 = ((java.util.Iterator)(recoveredValue178)).next();
                                 com.spire.presentation.packages.sprypr recoveredValue183 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue182));
                                 com.spire.presentation.packages.sprypr recoveredValue184 = recoveredValue183;
                                 double recoveredValue185 = ((com.spire.presentation.packages.sprtkr)(recoveredValue128)).spr_u2505__u253D_();
                                 ((com.spire.presentation.packages.sprypr)(recoveredValue184)).spr_u25A8__u00A9_((double)(recoveredValue185));
                                 ((com.spire.presentation.packages.sprypr)(recoveredValue184)).spr_u3004__u253C_();
                                 java.util.Iterator recoveredValue186 = (java.util.Iterator)(recoveredValue178);
                                 recoveredValue179 = recoveredValue186;
                                 continue looprecoveredValue180;
                              }
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue187 = ((java.util.Iterator)(recoveredValue169)).next();
                        com.spire.presentation.packages.sprypr recoveredValue188 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue187));
                        com.spire.presentation.packages.sprypr recoveredValue189 = recoveredValue188;
                        com.spire.presentation.packages.sprhor recoveredValue190 = ((com.spire.presentation.packages.sprypr)(recoveredValue189)).spr_u2535__u2018_();
                        com.spire.presentation.packages.sprglr recoveredValue191 = ((com.spire.presentation.packages.sprhor)(recoveredValue190)).spr_u2593__u253E_();
                        com.spire.presentation.packages.sprgpr recoveredValue195 = new com.spire.presentation.packages.sprgpr((double)((((com.spire.presentation.packages.sprypr)(recoveredValue189)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprypr)(recoveredValue189)).spr_u3181_())));
                        ((com.spire.presentation.packages.sprglr)(recoveredValue191)).spr_u2103__u253F_((com.spire.presentation.packages.sprgpr)(recoveredValue195));
                        java.util.Iterator recoveredValue196 = (java.util.Iterator)(recoveredValue169);
                        recoveredValue170 = recoveredValue196;
                        continue looprecoveredValue171;
                     }
                  }
                  }
                  case 3: default: {
                  com.spire.presentation.packages.sprrjr recoveredValue197 = com.spire.presentation.packages.sprrjr.spr_u222E_;
                  double recoveredValue198 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue197));
                  com.spire.presentation.packages.sprtkr recoveredValue199 = this.spr_u21AE__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(recoveredValue2), (com.spire.presentation.packages.sprzlr)(recoveredValue18), (double)(recoveredValue11), (double)(recoveredValue198));
                  com.spire.presentation.packages.sprtkr recoveredValue200 = recoveredValue199;
                  com.spire.presentation.packages.sprglr recoveredValue201 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                  double recoveredValue202 = ((com.spire.presentation.packages.sprtkr)(recoveredValue200)).spr_u222B__u00AC_();
                  ((com.spire.presentation.packages.sprglr)(recoveredValue201)).spr_uFE3C__u2540_((double)(recoveredValue202));
                  com.spire.presentation.packages.sprglr recoveredValue203 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                  double recoveredValue204 = ((com.spire.presentation.packages.sprtkr)(recoveredValue200)).spr_u2525__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprglr)(recoveredValue203)).spr_u2580__u253F_((double)(recoveredValue204));
                  com.spire.presentation.packages.sprdjr recoveredValue205 = this.spr_u2506__u253C_();
                  boolean recoveredValue206 = ((com.spire.presentation.packages.sprdjr)(recoveredValue205)).spr_u233B__u253C_();
                  joinrecoveredValue207: {
            if ((recoveredValue206 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprglr recoveredValue208 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprrjr recoveredValue209 = com.spire.presentation.packages.sprrjr.spr_u2031_;
                     double recoveredValue210 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue209));
                     ((com.spire.presentation.packages.sprglr)(recoveredValue208)).spr_u21AE__u253E_((double)(recoveredValue210));
                     com.spire.presentation.packages.sprglr recoveredValue211 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprrjr recoveredValue212 = com.spire.presentation.packages.sprrjr.spr_u222F_;
                     double recoveredValue213 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue212));
                     com.spire.presentation.packages.sprrjr recoveredValue214 = com.spire.presentation.packages.sprrjr.spr_u21C6_;
                     double recoveredValue215 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue214));
                     double recoveredValue216 = (recoveredValue213 - recoveredValue215);
                     com.spire.presentation.packages.sprrjr recoveredValue217 = com.spire.presentation.packages.sprrjr.spr_u224B_;
                     double recoveredValue218 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue217));
                     double recoveredValue219 = (recoveredValue216 - recoveredValue218);
                     double recoveredValue220 = java.lang.Math.max((double)(1.0D), (double)(recoveredValue219));
                     ((com.spire.presentation.packages.sprglr)(recoveredValue211)).spr_u222D__u253F_((double)(recoveredValue220));
                     
                     break joinrecoveredValue207;
                  } else {
                     com.spire.presentation.packages.sprglr recoveredValue222 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprrjr recoveredValue223 = com.spire.presentation.packages.sprrjr.spr_u2031_;
                     double recoveredValue224 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue223));
                     com.spire.presentation.packages.sprrjr recoveredValue225 = com.spire.presentation.packages.sprrjr.spr_u21C6_;
                     double recoveredValue226 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue225));
                     double recoveredValue227 = (recoveredValue224 - recoveredValue226);
                     com.spire.presentation.packages.sprrjr recoveredValue228 = com.spire.presentation.packages.sprrjr.spr_u224B_;
                     double recoveredValue229 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue228));
                     double recoveredValue230 = (recoveredValue227 - recoveredValue229);
                     double recoveredValue231 = java.lang.Math.max((double)(1.0D), (double)(recoveredValue230));
                     ((com.spire.presentation.packages.sprglr)(recoveredValue222)).spr_u21AE__u253E_((double)(recoveredValue231));
                     com.spire.presentation.packages.sprglr recoveredValue232 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprrjr recoveredValue233 = com.spire.presentation.packages.sprrjr.spr_u222F_;
                     double recoveredValue234 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue233));
                     ((com.spire.presentation.packages.sprglr)(recoveredValue232)).spr_u222D__u253F_((double)(recoveredValue234));
                     
                     break joinrecoveredValue207;
                  }
                  }
                  com.spire.presentation.packages.sprdjr recoveredValue236 = this.spr_u2506__u253C_();
                  com.spire.presentation.packages.sprwir recoveredValue237 = ((com.spire.presentation.packages.sprdjr)(recoveredValue236)).spr_u215E__u253C_();
                  com.spire.presentation.packages.sprdjr recoveredValue238 = this.spr_u2506__u253C_();
                  com.spire.presentation.packages.sprior recoveredValue239 = ((com.spire.presentation.packages.sprdjr)(recoveredValue238)).spr_u250D__u253D_();
                  com.spire.presentation.packages.sprxgr.spr_u2517__u253C_((com.spire.presentation.packages.sprhor)(arg0), (com.spire.presentation.packages.sprwir)(recoveredValue237), (com.spire.presentation.packages.sprior)(recoveredValue239));
                  java.util.Iterator recoveredValue240 = ((java.lang.Iterable)(recoveredValue2)).iterator();
                  java.util.Iterator recoveredValue241 = recoveredValue240;
                  java.util.Iterator recoveredValue242 = (java.util.Iterator)(recoveredValue240);
                  looprecoveredValue243: while (true) {
                     boolean recoveredValue244 = ((java.util.Iterator)(recoveredValue242)).hasNext();
                     if ((recoveredValue244 ? 1 : 0) == 0) {
                        double recoveredValue245 = ((com.spire.presentation.packages.sprtkr)(recoveredValue200)).spr_u2505__u253D_();
                        boolean recoveredValue246 = com.spire.presentation.packages.sprxgr.spr_u222E__u253D_((double)(recoveredValue245));
                        if ((recoveredValue246 ? 1 : 0) == 0) {
                           return ((1 & 1) != 0);
                        } else {
                           double recoveredValue247 = ((com.spire.presentation.packages.sprtkr)(recoveredValue200)).spr_u2505__u253D_();
                           com.spire.presentation.packages.sprrjr recoveredValue248 = com.spire.presentation.packages.sprrjr.spr_u250B_;
                           ((com.spire.presentation.packages.sprhor)(arg0)).spr_u25A8__u253D_((double)(recoveredValue247), (com.spire.presentation.packages.sprrjr)(recoveredValue248));
                           java.util.Iterator recoveredValue249 = ((java.lang.Iterable)(recoveredValue2)).iterator();
                           java.util.Iterator recoveredValue250 = recoveredValue249;
                           java.util.Iterator recoveredValue251 = (java.util.Iterator)(recoveredValue249);
                           looprecoveredValue252: while (true) {
                              boolean recoveredValue253 = ((java.util.Iterator)(recoveredValue251)).hasNext();
                              if ((recoveredValue253 ? 1 : 0) == 0) {
                                 ((com.spire.presentation.packages.sprhor)(arg0)).spr_u253A__u253D_();
                                 return ((0 & 1) != 0);
                              } else {
                                 java.lang.Object recoveredValue254 = ((java.util.Iterator)(recoveredValue250)).next();
                                 com.spire.presentation.packages.sprypr recoveredValue255 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue254));
                                 com.spire.presentation.packages.sprypr recoveredValue256 = recoveredValue255;
                                 double recoveredValue257 = ((com.spire.presentation.packages.sprtkr)(recoveredValue200)).spr_u2505__u253D_();
                                 ((com.spire.presentation.packages.sprypr)(recoveredValue256)).spr_u25A8__u00A9_((double)(recoveredValue257));
                                 ((com.spire.presentation.packages.sprypr)(recoveredValue256)).spr_u3004__u253C_();
                                 java.util.Iterator recoveredValue258 = (java.util.Iterator)(recoveredValue250);
                                 recoveredValue251 = recoveredValue258;
                                 continue looprecoveredValue252;
                              }
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue259 = ((java.util.Iterator)(recoveredValue241)).next();
                        com.spire.presentation.packages.sprypr recoveredValue260 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue259));
                        com.spire.presentation.packages.sprypr recoveredValue261 = recoveredValue260;
                        com.spire.presentation.packages.sprhor recoveredValue262 = ((com.spire.presentation.packages.sprypr)(recoveredValue261)).spr_u2535__u2018_();
                        com.spire.presentation.packages.sprglr recoveredValue263 = ((com.spire.presentation.packages.sprhor)(recoveredValue262)).spr_u2593__u253E_();
                        com.spire.presentation.packages.sprgpr recoveredValue267 = new com.spire.presentation.packages.sprgpr((double)((((com.spire.presentation.packages.sprypr)(recoveredValue261)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprypr)(recoveredValue261)).spr_u3181_())));
                        ((com.spire.presentation.packages.sprglr)(recoveredValue263)).spr_u2103__u253F_((com.spire.presentation.packages.sprgpr)(recoveredValue267));
                        java.util.Iterator recoveredValue268 = (java.util.Iterator)(recoveredValue241);
                        recoveredValue242 = recoveredValue268;
                        continue looprecoveredValue243;
                     }
                  }
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue269 = ((java.util.Iterator)(recoveredValue5)).next();
            com.spire.presentation.packages.sprhor recoveredValue270 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue269));
            com.spire.presentation.packages.sprhor recoveredValue271 = recoveredValue270;
            com.spire.presentation.packages.sprmpr recoveredValue272 = ((com.spire.presentation.packages.sprhor)(recoveredValue270)).spr_u2519__u253E_();
            com.spire.presentation.packages.sprclr recoveredValue273 = ((com.spire.presentation.packages.sprmpr)(recoveredValue272)).spr_u2583_();
            com.spire.presentation.packages.sprclr recoveredValue274 = com.spire.presentation.packages.sprclr.spr_u2020_;
            if (((java.lang.Object)(recoveredValue273)) != ((java.lang.Object)(recoveredValue274))) {
               continue looprecoveredValue6;
            } else {
               com.spire.presentation.packages.sprypr recoveredValue278 = new com.spire.presentation.packages.sprypr((com.spire.presentation.packages.sprhor)((this.spr_u25A2__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue271), (com.spire.presentation.packages.sproor)((((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_()))))), (com.spire.presentation.packages.sprhor)(recoveredValue271));
               boolean recoveredValue279 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).add((java.lang.Object)(recoveredValue278));
               continue looprecoveredValue6;
            }
         }
      }
   }

   @Override
   public boolean spr_u2501__u253C_/* $VF was: spr━┼ */(sprrjr sprrjr) {
      return sprrjr == sprrjr.spr_u250B_;
   }

   private sprdjr spr_u2506__u253C_() {
      return (sprdjr)this.spr_u322D__u20DF__u224B_();
   }

   private com.spire.presentation.packages.sprtkr spr_u21A1__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, com.spire.presentation.packages.sprzlr arg1, double arg2, double arg3, int arg4) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
      int recoveredValue1 = java.lang.Math.min((int)(arg4), (int)(recoveredValue0));
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
      double recoveredValue4 = (double)(recoveredValue3);
      double recoveredValue5 = (double)(arg4);
      double recoveredValue6 = (recoveredValue4 / recoveredValue5);
      double recoveredValue7 = java.lang.Math.ceil((double)(recoveredValue6));
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprdjr recoveredValue10 = this.spr_u2506__u253C_();
      boolean recoveredValue11 = ((com.spire.presentation.packages.sprdjr)(recoveredValue10)).spr_u233B__u253C_();
      if ((recoveredValue11 ? 1 : 0) == 0) {
         int recoveredValue12 = recoveredValue2;
         com.spire.presentation.packages.sprdjr recoveredValue13 = this.spr_u2506__u253C_();
         boolean recoveredValue14 = ((com.spire.presentation.packages.sprdjr)(recoveredValue13)).spr_u233B__u253C_();
         if ((recoveredValue14 ? 1 : 0) == 0) {
            int recoveredValue15 = recoveredValue9;
            com.spire.presentation.packages.sprtkr recoveredValue16 = this.spr_u2553__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue12), (int)(recoveredValue15), (double)(arg2), (double)(arg3), (com.spire.presentation.packages.sprzlr)(arg1));
            return (com.spire.presentation.packages.sprtkr)(recoveredValue16);
         } else {
            int recoveredValue17 = recoveredValue2;
            com.spire.presentation.packages.sprtkr recoveredValue18 = this.spr_u2553__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue12), (int)(recoveredValue17), (double)(arg2), (double)(arg3), (com.spire.presentation.packages.sprzlr)(arg1));
            return (com.spire.presentation.packages.sprtkr)(recoveredValue18);
         }
      } else {
         int recoveredValue19 = recoveredValue9;
         com.spire.presentation.packages.sprdjr recoveredValue20 = this.spr_u2506__u253C_();
         boolean recoveredValue21 = ((com.spire.presentation.packages.sprdjr)(recoveredValue20)).spr_u233B__u253C_();
         if ((recoveredValue21 ? 1 : 0) == 0) {
            int recoveredValue22 = recoveredValue9;
            com.spire.presentation.packages.sprtkr recoveredValue23 = this.spr_u2553__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue19), (int)(recoveredValue22), (double)(arg2), (double)(arg3), (com.spire.presentation.packages.sprzlr)(arg1));
            return (com.spire.presentation.packages.sprtkr)(recoveredValue23);
         } else {
            int recoveredValue24 = recoveredValue2;
            com.spire.presentation.packages.sprtkr recoveredValue25 = this.spr_u2553__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue19), (int)(recoveredValue24), (double)(arg2), (double)(arg3), (com.spire.presentation.packages.sprzlr)(arg1));
            return (com.spire.presentation.packages.sprtkr)(recoveredValue25);
         }
      }
   }

   private com.spire.presentation.packages.sprtkr spr_u2553__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2, double arg3, double arg4, com.spire.presentation.packages.sprzlr arg5) {
      com.spire.presentation.packages.sprzlr recoveredValue0 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(arg1), (int)(arg2), (double)(arg3), (double)(arg4));
      com.spire.presentation.packages.sprzlr recoveredValue1 = recoveredValue0;
      double recoveredValue2 = ((com.spire.presentation.packages.sprzlr)(arg5)).spr_u2525__uFEFF__u2014_();
      double recoveredValue3 = ((com.spire.presentation.packages.sprzlr)(recoveredValue1)).spr_u2525__uFEFF__u2014_();
      double recoveredValue4 = (recoveredValue2 / recoveredValue3);
      double recoveredValue5 = ((com.spire.presentation.packages.sprzlr)(arg5)).spr_u222B__u00AC_();
      double recoveredValue6 = ((com.spire.presentation.packages.sprzlr)(recoveredValue1)).spr_u222B__u00AC_();
      double recoveredValue7 = (recoveredValue5 / recoveredValue6);
      double recoveredValue8 = java.lang.Math.min((double)(recoveredValue4), (double)(recoveredValue7));
      double recoveredValue9 = java.lang.Math.min((double)(1.0D), (double)(recoveredValue8));
      double recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprtkr recoveredValue12 = new com.spire.presentation.packages.sprtkr((com.spire.presentation.packages.sprxgr)(this), (int)(arg2), (int)(arg1), (double)(recoveredValue10), (com.spire.presentation.packages.sprzlr)(recoveredValue1));
      return (com.spire.presentation.packages.sprtkr)(recoveredValue12);
   }

   private com.spire.presentation.packages.sprzlr spr_u250E__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2, double arg3, double arg4) {
      com.spire.presentation.packages.sprdjr recoveredValue0 = this.spr_u2506__u253C_();
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprdjr)(recoveredValue0)).spr_u257B__u253C_();
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprdjr recoveredValue2 = this.spr_u2506__u253C_();
         boolean recoveredValue3 = ((com.spire.presentation.packages.sprdjr)(recoveredValue2)).spr_u233B__u253C_();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(0));
            com.spire.presentation.packages.sprypr recoveredValue5 = (com.spire.presentation.packages.sprypr)(recoveredValue4);
            double recoveredValue6 = ((com.spire.presentation.packages.sprypr)(recoveredValue5)).spr_u2525__uFEFF__u2014_();
            java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(0));
            com.spire.presentation.packages.sprypr recoveredValue8 = (com.spire.presentation.packages.sprypr)(recoveredValue7);
            double recoveredValue9 = ((com.spire.presentation.packages.sprypr)(recoveredValue8)).spr_u246B__u253D_();
            double recoveredValue10 = (recoveredValue6 + recoveredValue9);
            double recoveredValue11 = (arg4 * recoveredValue10);
            com.spire.presentation.packages.sprzlr recoveredValue12 = this.spr_u2506__u253D_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue11));
            return (com.spire.presentation.packages.sprzlr)(recoveredValue12);
         } else {
            java.lang.Object recoveredValue13 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(0));
            com.spire.presentation.packages.sprypr recoveredValue14 = (com.spire.presentation.packages.sprypr)(recoveredValue13);
            double recoveredValue15 = ((com.spire.presentation.packages.sprypr)(recoveredValue14)).spr_u222B__u00AC_();
            java.lang.Object recoveredValue16 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(0));
            com.spire.presentation.packages.sprypr recoveredValue17 = (com.spire.presentation.packages.sprypr)(recoveredValue16);
            double recoveredValue18 = ((com.spire.presentation.packages.sprypr)(recoveredValue17)).spr_u232C__u253D_();
            double recoveredValue19 = (recoveredValue15 + recoveredValue18);
            double recoveredValue20 = (arg4 * recoveredValue19);
            com.spire.presentation.packages.sprzlr recoveredValue21 = this.spr_u06E9__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue20));
            return (com.spire.presentation.packages.sprzlr)(recoveredValue21);
         }
      } else {
         double recoveredValue22 = 0.0D;
         com.spire.presentation.packages.sprdjr recoveredValue23 = this.spr_u2506__u253C_();
         boolean recoveredValue24 = ((com.spire.presentation.packages.sprdjr)(recoveredValue23)).spr_u233B__u253C_();
         if ((recoveredValue24 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(0));
            com.spire.presentation.packages.sprypr recoveredValue26 = (com.spire.presentation.packages.sprypr)(recoveredValue25);
            double recoveredValue27 = ((com.spire.presentation.packages.sprypr)(recoveredValue26)).spr_u2525__uFEFF__u2014_();
            java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(0));
            com.spire.presentation.packages.sprypr recoveredValue29 = (com.spire.presentation.packages.sprypr)(recoveredValue28);
            double recoveredValue30 = ((com.spire.presentation.packages.sprypr)(recoveredValue29)).spr_u246B__u253D_();
            double recoveredValue31 = (recoveredValue27 + recoveredValue30);
            double recoveredValue32 = (recoveredValue22 * recoveredValue31);
            com.spire.presentation.packages.sprzlr recoveredValue33 = this.spr_u2506__u253D_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue32));
            return (com.spire.presentation.packages.sprzlr)(recoveredValue33);
         } else {
            java.lang.Object recoveredValue34 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(0));
            com.spire.presentation.packages.sprypr recoveredValue35 = (com.spire.presentation.packages.sprypr)(recoveredValue34);
            double recoveredValue36 = ((com.spire.presentation.packages.sprypr)(recoveredValue35)).spr_u222B__u00AC_();
            java.lang.Object recoveredValue37 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(0));
            com.spire.presentation.packages.sprypr recoveredValue38 = (com.spire.presentation.packages.sprypr)(recoveredValue37);
            double recoveredValue39 = ((com.spire.presentation.packages.sprypr)(recoveredValue38)).spr_u232C__u253D_();
            double recoveredValue40 = (recoveredValue36 + recoveredValue39);
            double recoveredValue41 = (recoveredValue22 * recoveredValue40);
            com.spire.presentation.packages.sprzlr recoveredValue42 = this.spr_u06E9__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(arg1), (int)(arg2), (double)(arg3), (double)(recoveredValue41));
            return (com.spire.presentation.packages.sprzlr)(recoveredValue42);
         }
      }
   }

   private com.spire.presentation.packages.sprtkr spr_u2440__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, com.spire.presentation.packages.sprzlr arg1, double arg2, double arg3) {
      int recoveredValue0 = 1;
      int recoveredValue1 = 1;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = (recoveredValue4 * recoveredValue3);
         int recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
         if (recoveredValue6 >= recoveredValue7) {
            com.spire.presentation.packages.sprtkr recoveredValue8 = this.spr_u2553__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue2), (int)(recoveredValue3), (double)(arg2), (double)(arg3), (com.spire.presentation.packages.sprzlr)(arg1));
            return (com.spire.presentation.packages.sprtkr)(recoveredValue8);
         } else {
            com.spire.presentation.packages.sprdjr recoveredValue9 = this.spr_u2506__u253C_();
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprdjr)(recoveredValue9)).spr_u233B__u253C_();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               if (recoveredValue2 <= recoveredValue3) {
                  int recoveredValue11 = recoveredValue2 + (1);
                  int recoveredValue12 = (int)(recoveredValue11);
                  int recoveredValue13 = (int)(recoveredValue3);
                  int recoveredValue14 = (int)(recoveredValue11);
                  recoveredValue2 = recoveredValue12;
                  recoveredValue3 = recoveredValue13;
                  recoveredValue4 = recoveredValue14;
                  continue looprecoveredValue5;
               } else {
                  int recoveredValue15 = recoveredValue3 + (1);
                  int recoveredValue16 = (int)(recoveredValue2);
                  int recoveredValue17 = (int)(recoveredValue15);
                  int recoveredValue18 = (int)(recoveredValue2);
                  recoveredValue2 = recoveredValue16;
                  recoveredValue3 = recoveredValue17;
                  recoveredValue4 = recoveredValue18;
                  continue looprecoveredValue5;
               }
            } else {
               if (recoveredValue3 <= recoveredValue2) {
                  int recoveredValue19 = recoveredValue3 + (1);
                  int recoveredValue20 = (int)(recoveredValue2);
                  int recoveredValue21 = (int)(recoveredValue19);
                  int recoveredValue22 = (int)(recoveredValue2);
                  recoveredValue2 = recoveredValue20;
                  recoveredValue3 = recoveredValue21;
                  recoveredValue4 = recoveredValue22;
                  continue looprecoveredValue5;
               } else {
                  int recoveredValue23 = recoveredValue2 + (1);
                  int recoveredValue24 = (int)(recoveredValue23);
                  int recoveredValue25 = (int)(recoveredValue3);
                  int recoveredValue26 = (int)(recoveredValue23);
                  recoveredValue2 = recoveredValue24;
                  recoveredValue3 = recoveredValue25;
                  recoveredValue4 = recoveredValue26;
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprhor spr_u25A2__u253C_(com.spire.presentation.packages.sprhor arg0, com.spire.presentation.packages.sproor arg1) {
      com.spire.presentation.packages.sprmpr recoveredValue0 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2519__u253E_();
      com.spire.presentation.packages.sprclr recoveredValue1 = ((com.spire.presentation.packages.sprmpr)(recoveredValue0)).spr_u2583_();
      com.spire.presentation.packages.sprclr recoveredValue2 = com.spire.presentation.packages.sprclr.spr_u2020_;
      if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue2))) {
         return (com.spire.presentation.packages.sprhor)(null);
      } else {
         com.spire.presentation.packages.sprmpr recoveredValue3 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2519__u253E_();
         com.spire.presentation.packages.sprmpr recoveredValue4 = ((com.spire.presentation.packages.sprmpr)(recoveredValue3)).spr_u215A__u2506_();
         com.spire.presentation.packages.sprmpr recoveredValue5 = recoveredValue4;
         if (recoveredValue4 == null) {
            return (com.spire.presentation.packages.sprhor)(null);
         } else {
            java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(arg1)).iterator();
            java.util.Iterator recoveredValue7 = recoveredValue6;
            looprecoveredValue8: while (true) {
               boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  return (com.spire.presentation.packages.sprhor)(null);
               } else {
                  java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue7)).next();
                  com.spire.presentation.packages.sprhor recoveredValue11 = (com.spire.presentation.packages.sprhor)(recoveredValue10);
                  com.spire.presentation.packages.sprhor recoveredValue12 = recoveredValue11;
                  com.spire.presentation.packages.sprmpr recoveredValue13 = ((com.spire.presentation.packages.sprhor)(recoveredValue11)).spr_u2519__u253E_();
                  if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue5))) {
                     continue looprecoveredValue8;
                  } else {
                     return (com.spire.presentation.packages.sprhor)(recoveredValue12);
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprzlr spr_u2506__u253D_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2, double arg3, double arg4) {
      com.spire.presentation.packages.sprdjr recoveredValue0 = this.spr_u2506__u253C_();
      com.spire.presentation.packages.sprhhr recoveredValue1 = ((com.spire.presentation.packages.sprdjr)(recoveredValue0)).spr_u3181__u2506_();
      com.spire.presentation.packages.sprhhr recoveredValue2 = com.spire.presentation.packages.sprhhr.spr_u203C_;
      int recoveredValue10;
      joinrecoveredValue3: {
if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(recoveredValue2))) {
         recoveredValue10 = (int)(1);
         break joinrecoveredValue3;
      } else {
         com.spire.presentation.packages.sprdjr recoveredValue5 = this.spr_u2506__u253C_();
         com.spire.presentation.packages.sprhhr recoveredValue6 = ((com.spire.presentation.packages.sprdjr)(recoveredValue5)).spr_u3181__u2506_();
         com.spire.presentation.packages.sprhhr recoveredValue7 = com.spire.presentation.packages.sprhhr.spr_u201C_;
         if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(recoveredValue7))) {
            recoveredValue10 = (int)(0);
            break joinrecoveredValue3;
         } else {
            recoveredValue10 = (int)(1);
            break joinrecoveredValue3;
         }
      }
      }
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprdjr recoveredValue12 = this.spr_u2506__u253C_();
      com.spire.presentation.packages.sprhhr recoveredValue13 = ((com.spire.presentation.packages.sprdjr)(recoveredValue12)).spr_u3181__u2506_();
      com.spire.presentation.packages.sprhhr recoveredValue14 = com.spire.presentation.packages.sprhhr.spr_u203C_;
      int recoveredValue22;
      joinrecoveredValue15: {
if (((java.lang.Object)(recoveredValue13)) == ((java.lang.Object)(recoveredValue14))) {
         recoveredValue22 = (int)(1);
         break joinrecoveredValue15;
      } else {
         com.spire.presentation.packages.sprdjr recoveredValue17 = this.spr_u2506__u253C_();
         com.spire.presentation.packages.sprhhr recoveredValue18 = ((com.spire.presentation.packages.sprdjr)(recoveredValue17)).spr_u3181__u2506_();
         com.spire.presentation.packages.sprhhr recoveredValue19 = com.spire.presentation.packages.sprhhr.spr_u2020_;
         if (((java.lang.Object)(recoveredValue18)) != ((java.lang.Object)(recoveredValue19))) {
            recoveredValue22 = (int)(0);
            break joinrecoveredValue15;
         } else {
            recoveredValue22 = (int)(1);
            break joinrecoveredValue15;
         }
      }
      }
      int recoveredValue23 = recoveredValue22;
      double recoveredValue24 = 0.0D;
      double recoveredValue25 = 0.0D;
      double recoveredValue26 = 0.0D;
      double recoveredValue27 = 0.0D;
      double recoveredValue28 = 0.0D;
      double recoveredValue29 = 1.7976931348623157e+308D;
      double recoveredValue30 = 1.7976931348623157e+308D;
      int recoveredValue31 = 0;
      int recoveredValue32 = 0;
      double recoveredValue33 = (double)(recoveredValue24);
      double recoveredValue34 = (double)(recoveredValue25);
      double recoveredValue35 = (double)(recoveredValue26);
      double recoveredValue36 = (double)(recoveredValue27);
      double recoveredValue37 = (double)(recoveredValue28);
      double recoveredValue38 = (double)(recoveredValue29);
      double recoveredValue39 = (double)(recoveredValue30);
      int recoveredValue40 = (int)(recoveredValue31);
      int recoveredValue41 = (int)(recoveredValue32);
      int recoveredValue42 = (int)(0);
      looprecoveredValue43: while (true) {
         if (recoveredValue42 >= arg2) {
            java.util.Iterator recoveredValue44 = ((com.spire.presentation.packages.sprvrx)(arg0)).iterator();
            java.util.Iterator recoveredValue45 = recoveredValue44;
            java.util.Iterator recoveredValue46 = (java.util.Iterator)(recoveredValue44);
            looprecoveredValue47: while (true) {
               boolean recoveredValue48 = ((java.util.Iterator)(recoveredValue46)).hasNext();
               if ((recoveredValue48 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzlr recoveredValue50 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue33), (double)(recoveredValue34));
                  return (com.spire.presentation.packages.sprzlr)(recoveredValue50);
               } else {
                  java.lang.Object recoveredValue51 = ((java.util.Iterator)(recoveredValue45)).next();
                  com.spire.presentation.packages.sprypr recoveredValue52 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue51));
                  com.spire.presentation.packages.sprypr recoveredValue53 = recoveredValue52;
                  double recoveredValue54 = ((com.spire.presentation.packages.sprypr)(recoveredValue53)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue55 = (recoveredValue54 - recoveredValue38);
                  ((com.spire.presentation.packages.sprypr)(recoveredValue53)).spr_u233A__u00A9_((double)(recoveredValue55));
                  double recoveredValue56 = ((com.spire.presentation.packages.sprypr)(recoveredValue53)).spr_u3181_();
                  double recoveredValue57 = (recoveredValue56 - recoveredValue39);
                  ((com.spire.presentation.packages.sprypr)(recoveredValue53)).spr_u2502__u00A9_((double)(recoveredValue57));
                  java.util.Iterator recoveredValue58 = (java.util.Iterator)(recoveredValue45);
                  recoveredValue46 = recoveredValue58;
                  continue looprecoveredValue47;
               }
            }
         } else {
            int recoveredValue59 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
            if (recoveredValue40 >= recoveredValue59) {
               java.util.Iterator recoveredValue60 = ((com.spire.presentation.packages.sprvrx)(arg0)).iterator();
               java.util.Iterator recoveredValue61 = recoveredValue60;
               java.util.Iterator recoveredValue62 = (java.util.Iterator)(recoveredValue60);
               looprecoveredValue63: while (true) {
                  boolean recoveredValue64 = ((java.util.Iterator)(recoveredValue62)).hasNext();
                  if ((recoveredValue64 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue66 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue33), (double)(recoveredValue34));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue66);
                  } else {
                     java.lang.Object recoveredValue67 = ((java.util.Iterator)(recoveredValue61)).next();
                     com.spire.presentation.packages.sprypr recoveredValue68 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue67));
                     com.spire.presentation.packages.sprypr recoveredValue69 = recoveredValue68;
                     double recoveredValue70 = ((com.spire.presentation.packages.sprypr)(recoveredValue69)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue71 = (recoveredValue70 - recoveredValue38);
                     ((com.spire.presentation.packages.sprypr)(recoveredValue69)).spr_u233A__u00A9_((double)(recoveredValue71));
                     double recoveredValue72 = ((com.spire.presentation.packages.sprypr)(recoveredValue69)).spr_u3181_();
                     double recoveredValue73 = (recoveredValue72 - recoveredValue39);
                     ((com.spire.presentation.packages.sprypr)(recoveredValue69)).spr_u2502__u00A9_((double)(recoveredValue73));
                     java.util.Iterator recoveredValue74 = (java.util.Iterator)(recoveredValue61);
                     recoveredValue62 = recoveredValue74;
                     continue looprecoveredValue63;
                  }
               }
            } else {
               int recoveredValue75 = (recoveredValue41 % 2);
               int recoveredValue79;
               joinrecoveredValue76: {
         if (recoveredValue75 != 0) {
                  recoveredValue79 = (int)(0);
                  break joinrecoveredValue76;
               } else {
                  recoveredValue79 = (int)(1);
                  break joinrecoveredValue76;
               }
               }
               int recoveredValue80 = recoveredValue79;
               com.spire.presentation.packages.sprdjr recoveredValue81 = this.spr_u2506__u253C_();
               boolean recoveredValue82 = ((com.spire.presentation.packages.sprdjr)(recoveredValue81)).spr_u201C__u253D_();
               int recoveredValue88;
               joinrecoveredValue83: {
         if ((recoveredValue82 ? 1 : 0) != 0) {
                  recoveredValue88 = (int)(recoveredValue23);
                  break joinrecoveredValue83;
               } else {
                  if (recoveredValue80 != 0) {
                     recoveredValue88 = (int)(recoveredValue23);
                     break joinrecoveredValue83;
                  } else {
                     if (recoveredValue23 != 0) {
                        recoveredValue88 = (int)(0);
                        break joinrecoveredValue83;
                     } else {
                        recoveredValue88 = (int)(1);
                        break joinrecoveredValue83;
                     }
                  }
               }
               }
               int recoveredValue89 = recoveredValue88;
               double recoveredValue90 = 0.0D;
               double recoveredValue91 = 0.0D;
               int recoveredValue92 = recoveredValue40;
               int recoveredValue93 = 0;
               double recoveredValue94 = (double)(recoveredValue37);
               double recoveredValue95 = (double)(recoveredValue38);
               double recoveredValue96 = (double)(recoveredValue39);
               int recoveredValue97 = (int)(recoveredValue40);
               double recoveredValue98 = (double)(recoveredValue90);
               double recoveredValue99 = (double)(recoveredValue91);
               int recoveredValue100 = (int)(recoveredValue93);
               int recoveredValue101 = (int)(0);
               looprecoveredValue102: while (true) {
                  if (recoveredValue101 >= arg1) {
                     this.spr_u2531__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue92), (int)(arg1), (double)(recoveredValue98));
                     int recoveredValue103 = (arg2 - 1);
                     double recoveredValue109;
                     joinrecoveredValue104: {
               if (recoveredValue41 == recoveredValue103) {
                        recoveredValue109 = (double)(recoveredValue98);
                        break joinrecoveredValue104;
                     } else {
                        double recoveredValue106 = (recoveredValue98 + arg3);
                        double recoveredValue107 = recoveredValue106;
                        recoveredValue109 = (double)(recoveredValue107);
                        break joinrecoveredValue104;
                     }
                     }
                     double recoveredValue125;
                     joinrecoveredValue110: {
               if (recoveredValue11 == 0) {
                        int recoveredValue111 = (arg2 - 1);
                        double recoveredValue117;
                        joinrecoveredValue112: {
                  if (recoveredValue41 == recoveredValue111) {
                           recoveredValue117 = (double)(recoveredValue36);
                           break joinrecoveredValue112;
                        } else {
                           double recoveredValue114 = (recoveredValue36 - arg3);
                           double recoveredValue115 = recoveredValue114;
                           recoveredValue117 = (double)(recoveredValue115);
                           break joinrecoveredValue112;
                        }
                        }
                        double recoveredValue118 = com.spire.presentation.packages.sprxgr.spr_u2504__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue97), (int)(arg2));
                        double recoveredValue119 = (recoveredValue117 - recoveredValue118);
                        double recoveredValue120 = recoveredValue119;
                        recoveredValue125 = (double)(recoveredValue120);
                        break joinrecoveredValue110;
                     } else {
                        double recoveredValue122 = (recoveredValue36 + recoveredValue109);
                        double recoveredValue123 = recoveredValue122;
                        recoveredValue125 = (double)(recoveredValue123);
                        break joinrecoveredValue110;
                     }
                     }
                     double recoveredValue126 = (recoveredValue33 + recoveredValue109);
                     double recoveredValue127 = recoveredValue126;
                     double recoveredValue128 = (recoveredValue99 + recoveredValue35);
                     int recoveredValue129 = (recoveredValue128 > recoveredValue34 ? 1 : recoveredValue128 == recoveredValue34 ? 0 : -1);
                     double recoveredValue135;
                     joinrecoveredValue130: {
               if (recoveredValue129 <= 0) {
                        recoveredValue135 = (double)(recoveredValue34);
                        break joinrecoveredValue130;
                     } else {
                        double recoveredValue132 = (recoveredValue99 + recoveredValue35);
                        double recoveredValue133 = recoveredValue132;
                        recoveredValue135 = (double)(recoveredValue133);
                        break joinrecoveredValue130;
                     }
                     }
                     com.spire.presentation.packages.sprdjr recoveredValue136 = this.spr_u2506__u253C_();
                     boolean recoveredValue137 = ((com.spire.presentation.packages.sprdjr)(recoveredValue136)).spr_u201C__u253D_();
                     double recoveredValue164;
                     joinrecoveredValue138: {
               if ((recoveredValue137 ? 1 : 0) == 0) {
                        int recoveredValue139 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                        double recoveredValue154;
                        joinrecoveredValue140: {
                  if (recoveredValue97 >= recoveredValue139) {
                           recoveredValue154 = (double)(recoveredValue94);
                           break joinrecoveredValue140;
                        } else {
                           int recoveredValue145;
                           joinrecoveredValue142: {
                     if (recoveredValue89 == 0) {
                              recoveredValue145 = (int)(-1);
                              break joinrecoveredValue142;
                           } else {
                              recoveredValue145 = (int)(1);
                              break joinrecoveredValue142;
                           }
                           }
                           double recoveredValue146 = (double)(recoveredValue145);
                           java.lang.Object recoveredValue147 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue97));
                           com.spire.presentation.packages.sprypr recoveredValue148 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue147));
                           double recoveredValue149 = ((com.spire.presentation.packages.sprypr)(recoveredValue148)).spr_u2525__uFEFF__u2014_();
                           double recoveredValue150 = (recoveredValue146 * recoveredValue149);
                           double recoveredValue151 = (recoveredValue94 - recoveredValue150);
                           double recoveredValue152 = recoveredValue151;
                           recoveredValue154 = (double)(recoveredValue152);
                           break joinrecoveredValue140;
                        }
                        }
                        recoveredValue164 = (double)(recoveredValue154);
                        break joinrecoveredValue138;
                     } else {
                        double recoveredValue160;
                        joinrecoveredValue156: {
                  if (recoveredValue89 == 0) {
                           double recoveredValue157 = -(recoveredValue99);
                           recoveredValue160 = (double)(recoveredValue157);
                           break joinrecoveredValue156;
                        } else {
                           recoveredValue160 = (double)(recoveredValue99);
                           break joinrecoveredValue156;
                        }
                        }
                        double recoveredValue161 = (recoveredValue94 - recoveredValue160);
                        double recoveredValue162 = recoveredValue161;
                        recoveredValue164 = (double)(recoveredValue162);
                        break joinrecoveredValue138;
                     }
                     }
                     com.spire.presentation.packages.sprdjr recoveredValue165 = this.spr_u2506__u253C_();
                     boolean recoveredValue166 = ((com.spire.presentation.packages.sprdjr)(recoveredValue165)).spr_u257B__u253C_();
                     double recoveredValue215;
                     double recoveredValue216;
                     joinrecoveredValue167: {
               if ((recoveredValue166 ? 1 : 0) == 0) {
                        double recoveredValue172;
                        joinrecoveredValue168: {
                  if (recoveredValue89 == 0) {
                           double recoveredValue169 = -(arg4);
                           recoveredValue172 = (double)(recoveredValue169);
                           break joinrecoveredValue168;
                        } else {
                           recoveredValue172 = (double)(arg4);
                           break joinrecoveredValue168;
                        }
                        }
                        double recoveredValue173 = recoveredValue172;
                        com.spire.presentation.packages.sprdjr recoveredValue174 = this.spr_u2506__u253C_();
                        boolean recoveredValue175 = ((com.spire.presentation.packages.sprdjr)(recoveredValue174)).spr_u201C__u253D_();
                        double recoveredValue180;
                        joinrecoveredValue176: {
                  if ((recoveredValue175 ? 1 : 0) == 0) {
                           double recoveredValue177 = -(recoveredValue173);
                           recoveredValue180 = (double)(recoveredValue177);
                           break joinrecoveredValue176;
                        } else {
                           recoveredValue180 = (double)(recoveredValue173);
                           break joinrecoveredValue176;
                        }
                        }
                        double recoveredValue181 = (recoveredValue164 + recoveredValue180);
                        double recoveredValue182 = recoveredValue181;
                        com.spire.presentation.packages.sprdjr recoveredValue183 = this.spr_u2506__u253C_();
                        boolean recoveredValue184 = ((com.spire.presentation.packages.sprdjr)(recoveredValue183)).spr_u201C__u253D_();
                        if ((recoveredValue184 ? 1 : 0) == 0) {
                           double recoveredValue185 = arg4;
                           recoveredValue215 = (double)(recoveredValue185);
               recoveredValue216 = (double)(recoveredValue182);
                           break joinrecoveredValue167;
                        } else {
                           double recoveredValue187 = (recoveredValue35 + arg4);
                           double recoveredValue188 = recoveredValue187;
                           recoveredValue215 = (double)(recoveredValue188);
               recoveredValue216 = (double)(recoveredValue182);
                           break joinrecoveredValue167;
                        }
                     } else {
                        int recoveredValue190 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                        int recoveredValue191 = (recoveredValue190 - recoveredValue97);
                        int recoveredValue192 = java.lang.Math.min((int)(arg1), (int)(recoveredValue191));
                        int recoveredValue193 = recoveredValue192;
                        double recoveredValue194 = com.spire.presentation.packages.sprxgr.spr_u2530__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue97), (int)(recoveredValue193));
                        double recoveredValue195 = recoveredValue194;
                        int recoveredValue199;
                        joinrecoveredValue196: {
                  if (recoveredValue89 == 0) {
                           recoveredValue199 = (int)(-1);
                           break joinrecoveredValue196;
                        } else {
                           recoveredValue199 = (int)(1);
                           break joinrecoveredValue196;
                        }
                        }
                        double recoveredValue200 = (double)(recoveredValue199);
                        double recoveredValue201 = (recoveredValue99 - recoveredValue195);
                        double recoveredValue202 = (recoveredValue200 * recoveredValue201);
                        double recoveredValue203 = (recoveredValue202 / 2.0D);
                        double recoveredValue204 = recoveredValue203;
                        com.spire.presentation.packages.sprdjr recoveredValue205 = this.spr_u2506__u253C_();
                        boolean recoveredValue206 = ((com.spire.presentation.packages.sprdjr)(recoveredValue205)).spr_u201C__u253D_();
                        double recoveredValue211;
                        joinrecoveredValue207: {
                  if ((recoveredValue206 ? 1 : 0) == 0) {
                           double recoveredValue208 = -(recoveredValue204);
                           recoveredValue211 = (double)(recoveredValue208);
                           break joinrecoveredValue207;
                        } else {
                           recoveredValue211 = (double)(recoveredValue204);
                           break joinrecoveredValue207;
                        }
                        }
                        double recoveredValue212 = (recoveredValue164 + recoveredValue211);
                        double recoveredValue213 = recoveredValue212;
                        recoveredValue215 = (double)(recoveredValue35);
               recoveredValue216 = (double)(recoveredValue213);
                        break joinrecoveredValue167;
                     }
                     }
                     int recoveredValue217 = recoveredValue41 + (1);
                     double recoveredValue218 = (double)(recoveredValue127);
                     double recoveredValue219 = (double)(recoveredValue135);
                     double recoveredValue220 = (double)(recoveredValue215);
                     double recoveredValue221 = (double)(recoveredValue125);
                     double recoveredValue222 = (double)(recoveredValue216);
                     double recoveredValue223 = (double)(recoveredValue95);
                     double recoveredValue224 = (double)(recoveredValue96);
                     int recoveredValue225 = (int)(recoveredValue97);
                     int recoveredValue226 = (int)(recoveredValue217);
                     int recoveredValue227 = (int)(recoveredValue217);
                     recoveredValue33 = recoveredValue218;
                     recoveredValue34 = recoveredValue219;
                     recoveredValue35 = recoveredValue220;
                     recoveredValue36 = recoveredValue221;
                     recoveredValue37 = recoveredValue222;
                     recoveredValue38 = recoveredValue223;
                     recoveredValue39 = recoveredValue224;
                     recoveredValue40 = recoveredValue225;
                     recoveredValue41 = recoveredValue226;
                     recoveredValue42 = recoveredValue227;
                     continue looprecoveredValue43;
                  } else {
                     int recoveredValue228 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                     if (recoveredValue97 >= recoveredValue228) {
                        this.spr_u2531__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue92), (int)(arg1), (double)(recoveredValue98));
                        int recoveredValue229 = (arg2 - 1);
                        double recoveredValue235;
                        joinrecoveredValue230: {
                  if (recoveredValue41 == recoveredValue229) {
                           recoveredValue235 = (double)(recoveredValue98);
                           break joinrecoveredValue230;
                        } else {
                           double recoveredValue232 = (recoveredValue98 + arg3);
                           double recoveredValue233 = recoveredValue232;
                           recoveredValue235 = (double)(recoveredValue233);
                           break joinrecoveredValue230;
                        }
                        }
                        double recoveredValue251;
                        joinrecoveredValue236: {
                  if (recoveredValue11 == 0) {
                           int recoveredValue237 = (arg2 - 1);
                           double recoveredValue243;
                           joinrecoveredValue238: {
                     if (recoveredValue41 == recoveredValue237) {
                              recoveredValue243 = (double)(recoveredValue36);
                              break joinrecoveredValue238;
                           } else {
                              double recoveredValue240 = (recoveredValue36 - arg3);
                              double recoveredValue241 = recoveredValue240;
                              recoveredValue243 = (double)(recoveredValue241);
                              break joinrecoveredValue238;
                           }
                           }
                           double recoveredValue244 = com.spire.presentation.packages.sprxgr.spr_u2504__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue97), (int)(arg2));
                           double recoveredValue245 = (recoveredValue243 - recoveredValue244);
                           double recoveredValue246 = recoveredValue245;
                           recoveredValue251 = (double)(recoveredValue246);
                           break joinrecoveredValue236;
                        } else {
                           double recoveredValue248 = (recoveredValue36 + recoveredValue235);
                           double recoveredValue249 = recoveredValue248;
                           recoveredValue251 = (double)(recoveredValue249);
                           break joinrecoveredValue236;
                        }
                        }
                        double recoveredValue252 = (recoveredValue33 + recoveredValue235);
                        double recoveredValue253 = recoveredValue252;
                        double recoveredValue254 = (recoveredValue99 + recoveredValue35);
                        int recoveredValue255 = (recoveredValue254 > recoveredValue34 ? 1 : recoveredValue254 == recoveredValue34 ? 0 : -1);
                        double recoveredValue261;
                        joinrecoveredValue256: {
                  if (recoveredValue255 <= 0) {
                           recoveredValue261 = (double)(recoveredValue34);
                           break joinrecoveredValue256;
                        } else {
                           double recoveredValue258 = (recoveredValue99 + recoveredValue35);
                           double recoveredValue259 = recoveredValue258;
                           recoveredValue261 = (double)(recoveredValue259);
                           break joinrecoveredValue256;
                        }
                        }
                        com.spire.presentation.packages.sprdjr recoveredValue262 = this.spr_u2506__u253C_();
                        boolean recoveredValue263 = ((com.spire.presentation.packages.sprdjr)(recoveredValue262)).spr_u201C__u253D_();
                        double recoveredValue290;
                        joinrecoveredValue264: {
                  if ((recoveredValue263 ? 1 : 0) == 0) {
                           int recoveredValue265 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                           double recoveredValue280;
                           joinrecoveredValue266: {
                     if (recoveredValue97 >= recoveredValue265) {
                              recoveredValue280 = (double)(recoveredValue94);
                              break joinrecoveredValue266;
                           } else {
                              int recoveredValue271;
                              joinrecoveredValue268: {
                        if (recoveredValue89 == 0) {
                                 recoveredValue271 = (int)(-1);
                                 break joinrecoveredValue268;
                              } else {
                                 recoveredValue271 = (int)(1);
                                 break joinrecoveredValue268;
                              }
                              }
                              double recoveredValue272 = (double)(recoveredValue271);
                              java.lang.Object recoveredValue273 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue97));
                              com.spire.presentation.packages.sprypr recoveredValue274 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue273));
                              double recoveredValue275 = ((com.spire.presentation.packages.sprypr)(recoveredValue274)).spr_u2525__uFEFF__u2014_();
                              double recoveredValue276 = (recoveredValue272 * recoveredValue275);
                              double recoveredValue277 = (recoveredValue94 - recoveredValue276);
                              double recoveredValue278 = recoveredValue277;
                              recoveredValue280 = (double)(recoveredValue278);
                              break joinrecoveredValue266;
                           }
                           }
                           recoveredValue290 = (double)(recoveredValue280);
                           break joinrecoveredValue264;
                        } else {
                           double recoveredValue286;
                           joinrecoveredValue282: {
                     if (recoveredValue89 == 0) {
                              double recoveredValue283 = -(recoveredValue99);
                              recoveredValue286 = (double)(recoveredValue283);
                              break joinrecoveredValue282;
                           } else {
                              recoveredValue286 = (double)(recoveredValue99);
                              break joinrecoveredValue282;
                           }
                           }
                           double recoveredValue287 = (recoveredValue94 - recoveredValue286);
                           double recoveredValue288 = recoveredValue287;
                           recoveredValue290 = (double)(recoveredValue288);
                           break joinrecoveredValue264;
                        }
                        }
                        com.spire.presentation.packages.sprdjr recoveredValue291 = this.spr_u2506__u253C_();
                        boolean recoveredValue292 = ((com.spire.presentation.packages.sprdjr)(recoveredValue291)).spr_u257B__u253C_();
                        double recoveredValue341;
                        double recoveredValue342;
                        joinrecoveredValue293: {
                  if ((recoveredValue292 ? 1 : 0) == 0) {
                           double recoveredValue298;
                           joinrecoveredValue294: {
                     if (recoveredValue89 == 0) {
                              double recoveredValue295 = -(arg4);
                              recoveredValue298 = (double)(recoveredValue295);
                              break joinrecoveredValue294;
                           } else {
                              recoveredValue298 = (double)(arg4);
                              break joinrecoveredValue294;
                           }
                           }
                           double recoveredValue299 = recoveredValue298;
                           com.spire.presentation.packages.sprdjr recoveredValue300 = this.spr_u2506__u253C_();
                           boolean recoveredValue301 = ((com.spire.presentation.packages.sprdjr)(recoveredValue300)).spr_u201C__u253D_();
                           double recoveredValue306;
                           joinrecoveredValue302: {
                     if ((recoveredValue301 ? 1 : 0) == 0) {
                              double recoveredValue303 = -(recoveredValue299);
                              recoveredValue306 = (double)(recoveredValue303);
                              break joinrecoveredValue302;
                           } else {
                              recoveredValue306 = (double)(recoveredValue299);
                              break joinrecoveredValue302;
                           }
                           }
                           double recoveredValue307 = (recoveredValue290 + recoveredValue306);
                           double recoveredValue308 = recoveredValue307;
                           com.spire.presentation.packages.sprdjr recoveredValue309 = this.spr_u2506__u253C_();
                           boolean recoveredValue310 = ((com.spire.presentation.packages.sprdjr)(recoveredValue309)).spr_u201C__u253D_();
                           if ((recoveredValue310 ? 1 : 0) == 0) {
                              double recoveredValue311 = arg4;
                              recoveredValue341 = (double)(recoveredValue311);
                  recoveredValue342 = (double)(recoveredValue308);
                              break joinrecoveredValue293;
                           } else {
                              double recoveredValue313 = (recoveredValue35 + arg4);
                              double recoveredValue314 = recoveredValue313;
                              recoveredValue341 = (double)(recoveredValue314);
                  recoveredValue342 = (double)(recoveredValue308);
                              break joinrecoveredValue293;
                           }
                        } else {
                           int recoveredValue316 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                           int recoveredValue317 = (recoveredValue316 - recoveredValue97);
                           int recoveredValue318 = java.lang.Math.min((int)(arg1), (int)(recoveredValue317));
                           int recoveredValue319 = recoveredValue318;
                           double recoveredValue320 = com.spire.presentation.packages.sprxgr.spr_u2530__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue97), (int)(recoveredValue319));
                           double recoveredValue321 = recoveredValue320;
                           int recoveredValue325;
                           joinrecoveredValue322: {
                     if (recoveredValue89 == 0) {
                              recoveredValue325 = (int)(-1);
                              break joinrecoveredValue322;
                           } else {
                              recoveredValue325 = (int)(1);
                              break joinrecoveredValue322;
                           }
                           }
                           double recoveredValue326 = (double)(recoveredValue325);
                           double recoveredValue327 = (recoveredValue99 - recoveredValue321);
                           double recoveredValue328 = (recoveredValue326 * recoveredValue327);
                           double recoveredValue329 = (recoveredValue328 / 2.0D);
                           double recoveredValue330 = recoveredValue329;
                           com.spire.presentation.packages.sprdjr recoveredValue331 = this.spr_u2506__u253C_();
                           boolean recoveredValue332 = ((com.spire.presentation.packages.sprdjr)(recoveredValue331)).spr_u201C__u253D_();
                           double recoveredValue337;
                           joinrecoveredValue333: {
                     if ((recoveredValue332 ? 1 : 0) == 0) {
                              double recoveredValue334 = -(recoveredValue330);
                              recoveredValue337 = (double)(recoveredValue334);
                              break joinrecoveredValue333;
                           } else {
                              recoveredValue337 = (double)(recoveredValue330);
                              break joinrecoveredValue333;
                           }
                           }
                           double recoveredValue338 = (recoveredValue290 + recoveredValue337);
                           double recoveredValue339 = recoveredValue338;
                           recoveredValue341 = (double)(recoveredValue35);
                  recoveredValue342 = (double)(recoveredValue339);
                           break joinrecoveredValue293;
                        }
                        }
                        int recoveredValue343 = recoveredValue41 + (1);
                        double recoveredValue344 = (double)(recoveredValue253);
                        double recoveredValue345 = (double)(recoveredValue261);
                        double recoveredValue346 = (double)(recoveredValue341);
                        double recoveredValue347 = (double)(recoveredValue251);
                        double recoveredValue348 = (double)(recoveredValue342);
                        double recoveredValue349 = (double)(recoveredValue95);
                        double recoveredValue350 = (double)(recoveredValue96);
                        int recoveredValue351 = (int)(recoveredValue97);
                        int recoveredValue352 = (int)(recoveredValue343);
                        int recoveredValue353 = (int)(recoveredValue343);
                        recoveredValue33 = recoveredValue344;
                        recoveredValue34 = recoveredValue345;
                        recoveredValue35 = recoveredValue346;
                        recoveredValue36 = recoveredValue347;
                        recoveredValue37 = recoveredValue348;
                        recoveredValue38 = recoveredValue349;
                        recoveredValue39 = recoveredValue350;
                        recoveredValue40 = recoveredValue351;
                        recoveredValue41 = recoveredValue352;
                        recoveredValue42 = recoveredValue353;
                        continue looprecoveredValue43;
                     } else {
                        java.lang.Object recoveredValue354 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue97));
                        com.spire.presentation.packages.sprypr recoveredValue355 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue354));
                        double recoveredValue356 = ((com.spire.presentation.packages.sprypr)(recoveredValue355)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue357 = (arg1 - 1);
                        double recoveredValue364;
                        joinrecoveredValue358: {
                  if (recoveredValue100 >= recoveredValue357) {
                           recoveredValue364 = (double)(0.0D);
                           break joinrecoveredValue358;
                        } else {
                           java.lang.Object recoveredValue360 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue97));
                           com.spire.presentation.packages.sprypr recoveredValue361 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue360));
                           double recoveredValue362 = ((com.spire.presentation.packages.sprypr)(recoveredValue361)).spr_u246B__u253D_();
                           recoveredValue364 = (double)(recoveredValue362);
                           break joinrecoveredValue358;
                        }
                        }
                        double recoveredValue365 = (recoveredValue356 + recoveredValue364);
                        double recoveredValue366 = recoveredValue365;
                        double recoveredValue367 = (recoveredValue99 + recoveredValue366);
                        double recoveredValue368 = recoveredValue367;
                        java.lang.Object recoveredValue369 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue97));
                        com.spire.presentation.packages.sprypr recoveredValue370 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue369));
                        double recoveredValue371 = ((com.spire.presentation.packages.sprypr)(recoveredValue370)).spr_u222B__u00AC_();
                        double recoveredValue372 = java.lang.Math.max((double)(recoveredValue98), (double)(recoveredValue371));
                        double recoveredValue373 = recoveredValue372;
                        java.lang.Object recoveredValue374 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue97));
                        com.spire.presentation.packages.sprypr recoveredValue375 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue374));
                        ((com.spire.presentation.packages.sprypr)(recoveredValue375)).spr_u233A__u00A9_((double)(recoveredValue36));
                        java.lang.Object recoveredValue376 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue97));
                        com.spire.presentation.packages.sprypr recoveredValue377 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue376));
                        ((com.spire.presentation.packages.sprypr)(recoveredValue377)).spr_u2502__u00A9_((double)(recoveredValue94));
                        int recoveredValue378 = (recoveredValue36 < recoveredValue95 ? -1 : recoveredValue36 == recoveredValue95 ? 0 : 1);
                        double recoveredValue383;
                        joinrecoveredValue379: {
                  if (recoveredValue378 >= 0) {
                           recoveredValue383 = (double)(recoveredValue95);
                           break joinrecoveredValue379;
                        } else {
                           double recoveredValue381 = recoveredValue36;
                           recoveredValue383 = (double)(recoveredValue381);
                           break joinrecoveredValue379;
                        }
                        }
                        int recoveredValue384 = (recoveredValue94 < recoveredValue96 ? -1 : recoveredValue94 == recoveredValue96 ? 0 : 1);
                        double recoveredValue389;
                        joinrecoveredValue385: {
                  if (recoveredValue384 >= 0) {
                           recoveredValue389 = (double)(recoveredValue96);
                           break joinrecoveredValue385;
                        } else {
                           double recoveredValue387 = recoveredValue94;
                           recoveredValue389 = (double)(recoveredValue387);
                           break joinrecoveredValue385;
                        }
                        }
                        double recoveredValue414;
                        joinrecoveredValue390: {
                  if (recoveredValue89 == 0) {
                           int recoveredValue391 = (arg1 - 1);
                           double recoveredValue400;
                           joinrecoveredValue392: {
                     if (recoveredValue100 >= recoveredValue391) {
                              recoveredValue400 = (double)(recoveredValue94);
                              break joinrecoveredValue392;
                           } else {
                              java.lang.Object recoveredValue394 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue97));
                              com.spire.presentation.packages.sprypr recoveredValue395 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue394));
                              double recoveredValue396 = ((com.spire.presentation.packages.sprypr)(recoveredValue395)).spr_u246B__u253D_();
                              double recoveredValue397 = (recoveredValue94 - recoveredValue396);
                              double recoveredValue398 = recoveredValue397;
                              recoveredValue400 = (double)(recoveredValue398);
                              break joinrecoveredValue392;
                           }
                           }
                           int recoveredValue401 = (recoveredValue97 + 1);
                           int recoveredValue402 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                           if (recoveredValue401 >= recoveredValue402) {
                              recoveredValue414 = (double)(recoveredValue400);
                              break joinrecoveredValue390;
                           } else {
                              int recoveredValue404 = (recoveredValue97 + 1);
                              java.lang.Object recoveredValue405 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue404));
                              com.spire.presentation.packages.sprypr recoveredValue406 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue405));
                              double recoveredValue407 = ((com.spire.presentation.packages.sprypr)(recoveredValue406)).spr_u2525__uFEFF__u2014_();
                              double recoveredValue408 = (recoveredValue400 - recoveredValue407);
                              double recoveredValue409 = recoveredValue408;
                              recoveredValue414 = (double)(recoveredValue409);
                              break joinrecoveredValue390;
                           }
                        } else {
                           double recoveredValue411 = (recoveredValue94 + recoveredValue366);
                           double recoveredValue412 = recoveredValue411;
                           recoveredValue414 = (double)(recoveredValue412);
                           break joinrecoveredValue390;
                        }
                        }
                        int recoveredValue415 = recoveredValue97 + (1);
                        int recoveredValue416 = recoveredValue100 + (1);
                        double recoveredValue417 = (double)(recoveredValue414);
                        double recoveredValue418 = (double)(recoveredValue383);
                        double recoveredValue419 = (double)(recoveredValue389);
                        int recoveredValue420 = (int)(recoveredValue415);
                        double recoveredValue421 = (double)(recoveredValue373);
                        double recoveredValue422 = (double)(recoveredValue368);
                        int recoveredValue423 = (int)(recoveredValue416);
                        int recoveredValue424 = (int)(recoveredValue416);
                        recoveredValue94 = recoveredValue417;
                        recoveredValue95 = recoveredValue418;
                        recoveredValue96 = recoveredValue419;
                        recoveredValue97 = recoveredValue420;
                        recoveredValue98 = recoveredValue421;
                        recoveredValue99 = recoveredValue422;
                        recoveredValue100 = recoveredValue423;
                        recoveredValue101 = recoveredValue424;
                        continue looprecoveredValue102;
                     }
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprzlr spr_u06E9__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2, double arg3, double arg4) {
      com.spire.presentation.packages.sprdjr recoveredValue0 = this.spr_u2506__u253C_();
      com.spire.presentation.packages.sprhhr recoveredValue1 = ((com.spire.presentation.packages.sprdjr)(recoveredValue0)).spr_u3181__u2506_();
      com.spire.presentation.packages.sprhhr recoveredValue2 = com.spire.presentation.packages.sprhhr.spr_u203C_;
      int recoveredValue10;
      joinrecoveredValue3: {
if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(recoveredValue2))) {
         recoveredValue10 = (int)(1);
         break joinrecoveredValue3;
      } else {
         com.spire.presentation.packages.sprdjr recoveredValue5 = this.spr_u2506__u253C_();
         com.spire.presentation.packages.sprhhr recoveredValue6 = ((com.spire.presentation.packages.sprdjr)(recoveredValue5)).spr_u3181__u2506_();
         com.spire.presentation.packages.sprhhr recoveredValue7 = com.spire.presentation.packages.sprhhr.spr_u201C_;
         if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(recoveredValue7))) {
            recoveredValue10 = (int)(0);
            break joinrecoveredValue3;
         } else {
            recoveredValue10 = (int)(1);
            break joinrecoveredValue3;
         }
      }
      }
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprdjr recoveredValue12 = this.spr_u2506__u253C_();
      com.spire.presentation.packages.sprhhr recoveredValue13 = ((com.spire.presentation.packages.sprdjr)(recoveredValue12)).spr_u3181__u2506_();
      com.spire.presentation.packages.sprhhr recoveredValue14 = com.spire.presentation.packages.sprhhr.spr_u203C_;
      int recoveredValue22;
      joinrecoveredValue15: {
if (((java.lang.Object)(recoveredValue13)) == ((java.lang.Object)(recoveredValue14))) {
         recoveredValue22 = (int)(1);
         break joinrecoveredValue15;
      } else {
         com.spire.presentation.packages.sprdjr recoveredValue17 = this.spr_u2506__u253C_();
         com.spire.presentation.packages.sprhhr recoveredValue18 = ((com.spire.presentation.packages.sprdjr)(recoveredValue17)).spr_u3181__u2506_();
         com.spire.presentation.packages.sprhhr recoveredValue19 = com.spire.presentation.packages.sprhhr.spr_u2020_;
         if (((java.lang.Object)(recoveredValue18)) != ((java.lang.Object)(recoveredValue19))) {
            recoveredValue22 = (int)(0);
            break joinrecoveredValue15;
         } else {
            recoveredValue22 = (int)(1);
            break joinrecoveredValue15;
         }
      }
      }
      int recoveredValue23 = recoveredValue22;
      double recoveredValue24 = 0.0D;
      double recoveredValue25 = 0.0D;
      double recoveredValue26 = 0.0D;
      double recoveredValue27 = 0.0D;
      double recoveredValue28 = 0.0D;
      double recoveredValue29 = 1.7976931348623157e+308D;
      double recoveredValue30 = 1.7976931348623157e+308D;
      int recoveredValue31 = 0;
      int recoveredValue32 = 0;
      double recoveredValue33 = (double)(recoveredValue24);
      double recoveredValue34 = (double)(recoveredValue25);
      double recoveredValue35 = (double)(recoveredValue26);
      double recoveredValue36 = (double)(recoveredValue27);
      double recoveredValue37 = (double)(recoveredValue28);
      double recoveredValue38 = (double)(recoveredValue29);
      double recoveredValue39 = (double)(recoveredValue30);
      int recoveredValue40 = (int)(recoveredValue31);
      int recoveredValue41 = (int)(recoveredValue32);
      int recoveredValue42 = (int)(0);
      looprecoveredValue43: while (true) {
         if (recoveredValue42 >= arg1) {
            java.util.Iterator recoveredValue44 = ((com.spire.presentation.packages.sprvrx)(arg0)).iterator();
            java.util.Iterator recoveredValue45 = recoveredValue44;
            java.util.Iterator recoveredValue46 = (java.util.Iterator)(recoveredValue44);
            looprecoveredValue47: while (true) {
               boolean recoveredValue48 = ((java.util.Iterator)(recoveredValue46)).hasNext();
               if ((recoveredValue48 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzlr recoveredValue50 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue33), (double)(recoveredValue34));
                  return (com.spire.presentation.packages.sprzlr)(recoveredValue50);
               } else {
                  java.lang.Object recoveredValue51 = ((java.util.Iterator)(recoveredValue45)).next();
                  com.spire.presentation.packages.sprypr recoveredValue52 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue51));
                  com.spire.presentation.packages.sprypr recoveredValue53 = recoveredValue52;
                  double recoveredValue54 = ((com.spire.presentation.packages.sprypr)(recoveredValue53)).spr_u2546__uFEFF__u2014_();
                  double recoveredValue55 = (recoveredValue54 - recoveredValue38);
                  ((com.spire.presentation.packages.sprypr)(recoveredValue53)).spr_u233A__u00A9_((double)(recoveredValue55));
                  double recoveredValue56 = ((com.spire.presentation.packages.sprypr)(recoveredValue53)).spr_u3181_();
                  double recoveredValue57 = (recoveredValue56 - recoveredValue39);
                  ((com.spire.presentation.packages.sprypr)(recoveredValue53)).spr_u2502__u00A9_((double)(recoveredValue57));
                  java.util.Iterator recoveredValue58 = (java.util.Iterator)(recoveredValue45);
                  recoveredValue46 = recoveredValue58;
                  continue looprecoveredValue47;
               }
            }
         } else {
            int recoveredValue59 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
            if (recoveredValue40 >= recoveredValue59) {
               java.util.Iterator recoveredValue60 = ((com.spire.presentation.packages.sprvrx)(arg0)).iterator();
               java.util.Iterator recoveredValue61 = recoveredValue60;
               java.util.Iterator recoveredValue62 = (java.util.Iterator)(recoveredValue60);
               looprecoveredValue63: while (true) {
                  boolean recoveredValue64 = ((java.util.Iterator)(recoveredValue62)).hasNext();
                  if ((recoveredValue64 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue66 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue33), (double)(recoveredValue34));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue66);
                  } else {
                     java.lang.Object recoveredValue67 = ((java.util.Iterator)(recoveredValue61)).next();
                     com.spire.presentation.packages.sprypr recoveredValue68 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue67));
                     com.spire.presentation.packages.sprypr recoveredValue69 = recoveredValue68;
                     double recoveredValue70 = ((com.spire.presentation.packages.sprypr)(recoveredValue69)).spr_u2546__uFEFF__u2014_();
                     double recoveredValue71 = (recoveredValue70 - recoveredValue38);
                     ((com.spire.presentation.packages.sprypr)(recoveredValue69)).spr_u233A__u00A9_((double)(recoveredValue71));
                     double recoveredValue72 = ((com.spire.presentation.packages.sprypr)(recoveredValue69)).spr_u3181_();
                     double recoveredValue73 = (recoveredValue72 - recoveredValue39);
                     ((com.spire.presentation.packages.sprypr)(recoveredValue69)).spr_u2502__u00A9_((double)(recoveredValue73));
                     java.util.Iterator recoveredValue74 = (java.util.Iterator)(recoveredValue61);
                     recoveredValue62 = recoveredValue74;
                     continue looprecoveredValue63;
                  }
               }
            } else {
               int recoveredValue75 = (recoveredValue41 % 2);
               int recoveredValue79;
               joinrecoveredValue76: {
         if (recoveredValue75 != 0) {
                  recoveredValue79 = (int)(0);
                  break joinrecoveredValue76;
               } else {
                  recoveredValue79 = (int)(1);
                  break joinrecoveredValue76;
               }
               }
               int recoveredValue80 = recoveredValue79;
               com.spire.presentation.packages.sprdjr recoveredValue81 = this.spr_u2506__u253C_();
               boolean recoveredValue82 = ((com.spire.presentation.packages.sprdjr)(recoveredValue81)).spr_u201C__u253D_();
               int recoveredValue88;
               joinrecoveredValue83: {
         if ((recoveredValue82 ? 1 : 0) != 0) {
                  recoveredValue88 = (int)(recoveredValue11);
                  break joinrecoveredValue83;
               } else {
                  if (recoveredValue80 != 0) {
                     recoveredValue88 = (int)(recoveredValue11);
                     break joinrecoveredValue83;
                  } else {
                     if (recoveredValue11 != 0) {
                        recoveredValue88 = (int)(0);
                        break joinrecoveredValue83;
                     } else {
                        recoveredValue88 = (int)(1);
                        break joinrecoveredValue83;
                     }
                  }
               }
               }
               int recoveredValue89 = recoveredValue88;
               double recoveredValue90 = 0.0D;
               double recoveredValue91 = 0.0D;
               int recoveredValue92 = recoveredValue40;
               double recoveredValue93 = 0.0D;
               int recoveredValue94 = 0;
               double recoveredValue95 = (double)(recoveredValue36);
               double recoveredValue96 = (double)(recoveredValue38);
               double recoveredValue97 = (double)(recoveredValue39);
               int recoveredValue98 = (int)(recoveredValue40);
               double recoveredValue99 = (double)(recoveredValue90);
               double recoveredValue100 = (double)(recoveredValue91);
               double recoveredValue101 = (double)(recoveredValue93);
               int recoveredValue102 = (int)(recoveredValue94);
               int recoveredValue103 = (int)(0);
               looprecoveredValue104: while (true) {
                  if (recoveredValue103 >= arg2) {
                     this.spr_u2515__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue92), (int)(arg2), (double)(recoveredValue99), (double)(recoveredValue101));
                     double recoveredValue120;
                     joinrecoveredValue105: {
               if (recoveredValue23 == 0) {
                        int recoveredValue106 = (arg1 - 1);
                        double recoveredValue112;
                        joinrecoveredValue107: {
                  if (recoveredValue41 == recoveredValue106) {
                           recoveredValue112 = (double)(recoveredValue37);
                           break joinrecoveredValue107;
                        } else {
                           double recoveredValue109 = (recoveredValue37 - arg3);
                           double recoveredValue110 = recoveredValue109;
                           recoveredValue112 = (double)(recoveredValue110);
                           break joinrecoveredValue107;
                        }
                        }
                        double recoveredValue113 = com.spire.presentation.packages.sprxgr.spr_u2557__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue98), (int)(arg2));
                        double recoveredValue114 = (recoveredValue112 - recoveredValue113);
                        double recoveredValue115 = recoveredValue114;
                        recoveredValue120 = (double)(recoveredValue115);
                        break joinrecoveredValue105;
                     } else {
                        double recoveredValue117 = (recoveredValue37 + recoveredValue99);
                        double recoveredValue118 = recoveredValue117;
                        recoveredValue120 = (double)(recoveredValue118);
                        break joinrecoveredValue105;
                     }
                     }
                     double recoveredValue121 = (recoveredValue34 + recoveredValue99);
                     double recoveredValue122 = recoveredValue121;
                     double recoveredValue123 = (recoveredValue100 + recoveredValue35);
                     int recoveredValue124 = (recoveredValue123 > recoveredValue33 ? 1 : recoveredValue123 == recoveredValue33 ? 0 : -1);
                     double recoveredValue130;
                     joinrecoveredValue125: {
               if (recoveredValue124 <= 0) {
                        recoveredValue130 = (double)(recoveredValue33);
                        break joinrecoveredValue125;
                     } else {
                        double recoveredValue127 = (recoveredValue100 + recoveredValue35);
                        double recoveredValue128 = recoveredValue127;
                        recoveredValue130 = (double)(recoveredValue128);
                        break joinrecoveredValue125;
                     }
                     }
                     com.spire.presentation.packages.sprdjr recoveredValue131 = this.spr_u2506__u253C_();
                     boolean recoveredValue132 = ((com.spire.presentation.packages.sprdjr)(recoveredValue131)).spr_u201C__u253D_();
                     double recoveredValue159;
                     joinrecoveredValue133: {
               if ((recoveredValue132 ? 1 : 0) == 0) {
                        int recoveredValue134 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                        double recoveredValue149;
                        joinrecoveredValue135: {
                  if (recoveredValue98 >= recoveredValue134) {
                           recoveredValue149 = (double)(recoveredValue95);
                           break joinrecoveredValue135;
                        } else {
                           int recoveredValue140;
                           joinrecoveredValue137: {
                     if (recoveredValue89 == 0) {
                              recoveredValue140 = (int)(-1);
                              break joinrecoveredValue137;
                           } else {
                              recoveredValue140 = (int)(1);
                              break joinrecoveredValue137;
                           }
                           }
                           double recoveredValue141 = (double)(recoveredValue140);
                           java.lang.Object recoveredValue142 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue98));
                           com.spire.presentation.packages.sprypr recoveredValue143 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue142));
                           double recoveredValue144 = ((com.spire.presentation.packages.sprypr)(recoveredValue143)).spr_u222B__u00AC_();
                           double recoveredValue145 = (recoveredValue141 * recoveredValue144);
                           double recoveredValue146 = (recoveredValue95 - recoveredValue145);
                           double recoveredValue147 = recoveredValue146;
                           recoveredValue149 = (double)(recoveredValue147);
                           break joinrecoveredValue135;
                        }
                        }
                        recoveredValue159 = (double)(recoveredValue149);
                        break joinrecoveredValue133;
                     } else {
                        double recoveredValue155;
                        joinrecoveredValue151: {
                  if (recoveredValue89 == 0) {
                           double recoveredValue152 = -(recoveredValue100);
                           recoveredValue155 = (double)(recoveredValue152);
                           break joinrecoveredValue151;
                        } else {
                           recoveredValue155 = (double)(recoveredValue100);
                           break joinrecoveredValue151;
                        }
                        }
                        double recoveredValue156 = (recoveredValue95 - recoveredValue155);
                        double recoveredValue157 = recoveredValue156;
                        recoveredValue159 = (double)(recoveredValue157);
                        break joinrecoveredValue133;
                     }
                     }
                     com.spire.presentation.packages.sprdjr recoveredValue160 = this.spr_u2506__u253C_();
                     boolean recoveredValue161 = ((com.spire.presentation.packages.sprdjr)(recoveredValue160)).spr_u257B__u253C_();
                     double recoveredValue210;
                     double recoveredValue211;
                     joinrecoveredValue162: {
               if ((recoveredValue161 ? 1 : 0) == 0) {
                        double recoveredValue167;
                        joinrecoveredValue163: {
                  if (recoveredValue89 == 0) {
                           double recoveredValue164 = -(arg4);
                           recoveredValue167 = (double)(recoveredValue164);
                           break joinrecoveredValue163;
                        } else {
                           recoveredValue167 = (double)(arg4);
                           break joinrecoveredValue163;
                        }
                        }
                        double recoveredValue168 = recoveredValue167;
                        com.spire.presentation.packages.sprdjr recoveredValue169 = this.spr_u2506__u253C_();
                        boolean recoveredValue170 = ((com.spire.presentation.packages.sprdjr)(recoveredValue169)).spr_u201C__u253D_();
                        double recoveredValue175;
                        joinrecoveredValue171: {
                  if ((recoveredValue170 ? 1 : 0) == 0) {
                           double recoveredValue172 = -(recoveredValue168);
                           recoveredValue175 = (double)(recoveredValue172);
                           break joinrecoveredValue171;
                        } else {
                           recoveredValue175 = (double)(recoveredValue168);
                           break joinrecoveredValue171;
                        }
                        }
                        double recoveredValue176 = (recoveredValue159 + recoveredValue175);
                        double recoveredValue177 = recoveredValue176;
                        com.spire.presentation.packages.sprdjr recoveredValue178 = this.spr_u2506__u253C_();
                        boolean recoveredValue179 = ((com.spire.presentation.packages.sprdjr)(recoveredValue178)).spr_u201C__u253D_();
                        if ((recoveredValue179 ? 1 : 0) == 0) {
                           double recoveredValue180 = arg4;
                           recoveredValue210 = (double)(recoveredValue180);
               recoveredValue211 = (double)(recoveredValue177);
                           break joinrecoveredValue162;
                        } else {
                           double recoveredValue182 = (recoveredValue35 + arg4);
                           double recoveredValue183 = recoveredValue182;
                           recoveredValue210 = (double)(recoveredValue183);
               recoveredValue211 = (double)(recoveredValue177);
                           break joinrecoveredValue162;
                        }
                     } else {
                        int recoveredValue185 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                        int recoveredValue186 = (recoveredValue185 - recoveredValue98);
                        int recoveredValue187 = java.lang.Math.min((int)(arg2), (int)(recoveredValue186));
                        int recoveredValue188 = recoveredValue187;
                        double recoveredValue189 = com.spire.presentation.packages.sprxgr.spr_u215D__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue98), (int)(recoveredValue188));
                        double recoveredValue190 = recoveredValue189;
                        int recoveredValue194;
                        joinrecoveredValue191: {
                  if (recoveredValue89 == 0) {
                           recoveredValue194 = (int)(-1);
                           break joinrecoveredValue191;
                        } else {
                           recoveredValue194 = (int)(1);
                           break joinrecoveredValue191;
                        }
                        }
                        double recoveredValue195 = (double)(recoveredValue194);
                        double recoveredValue196 = (recoveredValue100 - recoveredValue190);
                        double recoveredValue197 = (recoveredValue195 * recoveredValue196);
                        double recoveredValue198 = (recoveredValue197 / 2.0D);
                        double recoveredValue199 = recoveredValue198;
                        com.spire.presentation.packages.sprdjr recoveredValue200 = this.spr_u2506__u253C_();
                        boolean recoveredValue201 = ((com.spire.presentation.packages.sprdjr)(recoveredValue200)).spr_u201C__u253D_();
                        double recoveredValue206;
                        joinrecoveredValue202: {
                  if ((recoveredValue201 ? 1 : 0) == 0) {
                           double recoveredValue203 = -(recoveredValue199);
                           recoveredValue206 = (double)(recoveredValue203);
                           break joinrecoveredValue202;
                        } else {
                           recoveredValue206 = (double)(recoveredValue199);
                           break joinrecoveredValue202;
                        }
                        }
                        double recoveredValue207 = (recoveredValue159 + recoveredValue206);
                        double recoveredValue208 = recoveredValue207;
                        recoveredValue210 = (double)(recoveredValue35);
               recoveredValue211 = (double)(recoveredValue208);
                        break joinrecoveredValue162;
                     }
                     }
                     int recoveredValue212 = recoveredValue41 + (1);
                     double recoveredValue213 = (double)(recoveredValue130);
                     double recoveredValue214 = (double)(recoveredValue122);
                     double recoveredValue215 = (double)(recoveredValue210);
                     double recoveredValue216 = (double)(recoveredValue211);
                     double recoveredValue217 = (double)(recoveredValue120);
                     double recoveredValue218 = (double)(recoveredValue96);
                     double recoveredValue219 = (double)(recoveredValue97);
                     int recoveredValue220 = (int)(recoveredValue98);
                     int recoveredValue221 = (int)(recoveredValue212);
                     int recoveredValue222 = (int)(recoveredValue212);
                     recoveredValue33 = recoveredValue213;
                     recoveredValue34 = recoveredValue214;
                     recoveredValue35 = recoveredValue215;
                     recoveredValue36 = recoveredValue216;
                     recoveredValue37 = recoveredValue217;
                     recoveredValue38 = recoveredValue218;
                     recoveredValue39 = recoveredValue219;
                     recoveredValue40 = recoveredValue220;
                     recoveredValue41 = recoveredValue221;
                     recoveredValue42 = recoveredValue222;
                     continue looprecoveredValue43;
                  } else {
                     int recoveredValue223 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                     if (recoveredValue98 >= recoveredValue223) {
                        this.spr_u2515__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue92), (int)(arg2), (double)(recoveredValue99), (double)(recoveredValue101));
                        double recoveredValue239;
                        joinrecoveredValue224: {
                  if (recoveredValue23 == 0) {
                           int recoveredValue225 = (arg1 - 1);
                           double recoveredValue231;
                           joinrecoveredValue226: {
                     if (recoveredValue41 == recoveredValue225) {
                              recoveredValue231 = (double)(recoveredValue37);
                              break joinrecoveredValue226;
                           } else {
                              double recoveredValue228 = (recoveredValue37 - arg3);
                              double recoveredValue229 = recoveredValue228;
                              recoveredValue231 = (double)(recoveredValue229);
                              break joinrecoveredValue226;
                           }
                           }
                           double recoveredValue232 = com.spire.presentation.packages.sprxgr.spr_u2557__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue98), (int)(arg2));
                           double recoveredValue233 = (recoveredValue231 - recoveredValue232);
                           double recoveredValue234 = recoveredValue233;
                           recoveredValue239 = (double)(recoveredValue234);
                           break joinrecoveredValue224;
                        } else {
                           double recoveredValue236 = (recoveredValue37 + recoveredValue99);
                           double recoveredValue237 = recoveredValue236;
                           recoveredValue239 = (double)(recoveredValue237);
                           break joinrecoveredValue224;
                        }
                        }
                        double recoveredValue240 = (recoveredValue34 + recoveredValue99);
                        double recoveredValue241 = recoveredValue240;
                        double recoveredValue242 = (recoveredValue100 + recoveredValue35);
                        int recoveredValue243 = (recoveredValue242 > recoveredValue33 ? 1 : recoveredValue242 == recoveredValue33 ? 0 : -1);
                        double recoveredValue249;
                        joinrecoveredValue244: {
                  if (recoveredValue243 <= 0) {
                           recoveredValue249 = (double)(recoveredValue33);
                           break joinrecoveredValue244;
                        } else {
                           double recoveredValue246 = (recoveredValue100 + recoveredValue35);
                           double recoveredValue247 = recoveredValue246;
                           recoveredValue249 = (double)(recoveredValue247);
                           break joinrecoveredValue244;
                        }
                        }
                        com.spire.presentation.packages.sprdjr recoveredValue250 = this.spr_u2506__u253C_();
                        boolean recoveredValue251 = ((com.spire.presentation.packages.sprdjr)(recoveredValue250)).spr_u201C__u253D_();
                        double recoveredValue278;
                        joinrecoveredValue252: {
                  if ((recoveredValue251 ? 1 : 0) == 0) {
                           int recoveredValue253 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                           double recoveredValue268;
                           joinrecoveredValue254: {
                     if (recoveredValue98 >= recoveredValue253) {
                              recoveredValue268 = (double)(recoveredValue95);
                              break joinrecoveredValue254;
                           } else {
                              int recoveredValue259;
                              joinrecoveredValue256: {
                        if (recoveredValue89 == 0) {
                                 recoveredValue259 = (int)(-1);
                                 break joinrecoveredValue256;
                              } else {
                                 recoveredValue259 = (int)(1);
                                 break joinrecoveredValue256;
                              }
                              }
                              double recoveredValue260 = (double)(recoveredValue259);
                              java.lang.Object recoveredValue261 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue98));
                              com.spire.presentation.packages.sprypr recoveredValue262 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue261));
                              double recoveredValue263 = ((com.spire.presentation.packages.sprypr)(recoveredValue262)).spr_u222B__u00AC_();
                              double recoveredValue264 = (recoveredValue260 * recoveredValue263);
                              double recoveredValue265 = (recoveredValue95 - recoveredValue264);
                              double recoveredValue266 = recoveredValue265;
                              recoveredValue268 = (double)(recoveredValue266);
                              break joinrecoveredValue254;
                           }
                           }
                           recoveredValue278 = (double)(recoveredValue268);
                           break joinrecoveredValue252;
                        } else {
                           double recoveredValue274;
                           joinrecoveredValue270: {
                     if (recoveredValue89 == 0) {
                              double recoveredValue271 = -(recoveredValue100);
                              recoveredValue274 = (double)(recoveredValue271);
                              break joinrecoveredValue270;
                           } else {
                              recoveredValue274 = (double)(recoveredValue100);
                              break joinrecoveredValue270;
                           }
                           }
                           double recoveredValue275 = (recoveredValue95 - recoveredValue274);
                           double recoveredValue276 = recoveredValue275;
                           recoveredValue278 = (double)(recoveredValue276);
                           break joinrecoveredValue252;
                        }
                        }
                        com.spire.presentation.packages.sprdjr recoveredValue279 = this.spr_u2506__u253C_();
                        boolean recoveredValue280 = ((com.spire.presentation.packages.sprdjr)(recoveredValue279)).spr_u257B__u253C_();
                        double recoveredValue329;
                        double recoveredValue330;
                        joinrecoveredValue281: {
                  if ((recoveredValue280 ? 1 : 0) == 0) {
                           double recoveredValue286;
                           joinrecoveredValue282: {
                     if (recoveredValue89 == 0) {
                              double recoveredValue283 = -(arg4);
                              recoveredValue286 = (double)(recoveredValue283);
                              break joinrecoveredValue282;
                           } else {
                              recoveredValue286 = (double)(arg4);
                              break joinrecoveredValue282;
                           }
                           }
                           double recoveredValue287 = recoveredValue286;
                           com.spire.presentation.packages.sprdjr recoveredValue288 = this.spr_u2506__u253C_();
                           boolean recoveredValue289 = ((com.spire.presentation.packages.sprdjr)(recoveredValue288)).spr_u201C__u253D_();
                           double recoveredValue294;
                           joinrecoveredValue290: {
                     if ((recoveredValue289 ? 1 : 0) == 0) {
                              double recoveredValue291 = -(recoveredValue287);
                              recoveredValue294 = (double)(recoveredValue291);
                              break joinrecoveredValue290;
                           } else {
                              recoveredValue294 = (double)(recoveredValue287);
                              break joinrecoveredValue290;
                           }
                           }
                           double recoveredValue295 = (recoveredValue278 + recoveredValue294);
                           double recoveredValue296 = recoveredValue295;
                           com.spire.presentation.packages.sprdjr recoveredValue297 = this.spr_u2506__u253C_();
                           boolean recoveredValue298 = ((com.spire.presentation.packages.sprdjr)(recoveredValue297)).spr_u201C__u253D_();
                           if ((recoveredValue298 ? 1 : 0) == 0) {
                              double recoveredValue299 = arg4;
                              recoveredValue329 = (double)(recoveredValue299);
                  recoveredValue330 = (double)(recoveredValue296);
                              break joinrecoveredValue281;
                           } else {
                              double recoveredValue301 = (recoveredValue35 + arg4);
                              double recoveredValue302 = recoveredValue301;
                              recoveredValue329 = (double)(recoveredValue302);
                  recoveredValue330 = (double)(recoveredValue296);
                              break joinrecoveredValue281;
                           }
                        } else {
                           int recoveredValue304 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                           int recoveredValue305 = (recoveredValue304 - recoveredValue98);
                           int recoveredValue306 = java.lang.Math.min((int)(arg2), (int)(recoveredValue305));
                           int recoveredValue307 = recoveredValue306;
                           double recoveredValue308 = com.spire.presentation.packages.sprxgr.spr_u215D__u253C_((com.spire.presentation.packages.sprvrx)(arg0), (int)(recoveredValue98), (int)(recoveredValue307));
                           double recoveredValue309 = recoveredValue308;
                           int recoveredValue313;
                           joinrecoveredValue310: {
                     if (recoveredValue89 == 0) {
                              recoveredValue313 = (int)(-1);
                              break joinrecoveredValue310;
                           } else {
                              recoveredValue313 = (int)(1);
                              break joinrecoveredValue310;
                           }
                           }
                           double recoveredValue314 = (double)(recoveredValue313);
                           double recoveredValue315 = (recoveredValue100 - recoveredValue309);
                           double recoveredValue316 = (recoveredValue314 * recoveredValue315);
                           double recoveredValue317 = (recoveredValue316 / 2.0D);
                           double recoveredValue318 = recoveredValue317;
                           com.spire.presentation.packages.sprdjr recoveredValue319 = this.spr_u2506__u253C_();
                           boolean recoveredValue320 = ((com.spire.presentation.packages.sprdjr)(recoveredValue319)).spr_u201C__u253D_();
                           double recoveredValue325;
                           joinrecoveredValue321: {
                     if ((recoveredValue320 ? 1 : 0) == 0) {
                              double recoveredValue322 = -(recoveredValue318);
                              recoveredValue325 = (double)(recoveredValue322);
                              break joinrecoveredValue321;
                           } else {
                              recoveredValue325 = (double)(recoveredValue318);
                              break joinrecoveredValue321;
                           }
                           }
                           double recoveredValue326 = (recoveredValue278 + recoveredValue325);
                           double recoveredValue327 = recoveredValue326;
                           recoveredValue329 = (double)(recoveredValue35);
                  recoveredValue330 = (double)(recoveredValue327);
                           break joinrecoveredValue281;
                        }
                        }
                        int recoveredValue331 = recoveredValue41 + (1);
                        double recoveredValue332 = (double)(recoveredValue249);
                        double recoveredValue333 = (double)(recoveredValue241);
                        double recoveredValue334 = (double)(recoveredValue329);
                        double recoveredValue335 = (double)(recoveredValue330);
                        double recoveredValue336 = (double)(recoveredValue239);
                        double recoveredValue337 = (double)(recoveredValue96);
                        double recoveredValue338 = (double)(recoveredValue97);
                        int recoveredValue339 = (int)(recoveredValue98);
                        int recoveredValue340 = (int)(recoveredValue331);
                        int recoveredValue341 = (int)(recoveredValue331);
                        recoveredValue33 = recoveredValue332;
                        recoveredValue34 = recoveredValue333;
                        recoveredValue35 = recoveredValue334;
                        recoveredValue36 = recoveredValue335;
                        recoveredValue37 = recoveredValue336;
                        recoveredValue38 = recoveredValue337;
                        recoveredValue39 = recoveredValue338;
                        recoveredValue40 = recoveredValue339;
                        recoveredValue41 = recoveredValue340;
                        recoveredValue42 = recoveredValue341;
                        continue looprecoveredValue43;
                     } else {
                        java.lang.Object recoveredValue342 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue98));
                        com.spire.presentation.packages.sprypr recoveredValue343 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue342));
                        double recoveredValue344 = ((com.spire.presentation.packages.sprypr)(recoveredValue343)).spr_u222B__u00AC_();
                        int recoveredValue345 = (arg2 - 1);
                        double recoveredValue352;
                        joinrecoveredValue346: {
                  if (recoveredValue102 >= recoveredValue345) {
                           recoveredValue352 = (double)(0.0D);
                           break joinrecoveredValue346;
                        } else {
                           java.lang.Object recoveredValue348 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue98));
                           com.spire.presentation.packages.sprypr recoveredValue349 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue348));
                           double recoveredValue350 = ((com.spire.presentation.packages.sprypr)(recoveredValue349)).spr_u232C__u253D_();
                           recoveredValue352 = (double)(recoveredValue350);
                           break joinrecoveredValue346;
                        }
                        }
                        double recoveredValue353 = (recoveredValue344 + recoveredValue352);
                        double recoveredValue354 = recoveredValue353;
                        double recoveredValue355 = (recoveredValue100 + recoveredValue354);
                        double recoveredValue356 = recoveredValue355;
                        int recoveredValue357 = (arg1 - 1);
                        double recoveredValue364;
                        joinrecoveredValue358: {
                  if (recoveredValue41 >= recoveredValue357) {
                           recoveredValue364 = (double)(0.0D);
                           break joinrecoveredValue358;
                        } else {
                           java.lang.Object recoveredValue360 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue98));
                           com.spire.presentation.packages.sprypr recoveredValue361 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue360));
                           double recoveredValue362 = ((com.spire.presentation.packages.sprypr)(recoveredValue361)).spr_u232C__u253D_();
                           recoveredValue364 = (double)(recoveredValue362);
                           break joinrecoveredValue358;
                        }
                        }
                        double recoveredValue365 = recoveredValue364;
                        java.lang.Object recoveredValue366 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue98));
                        com.spire.presentation.packages.sprypr recoveredValue367 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue366));
                        double recoveredValue368 = ((com.spire.presentation.packages.sprypr)(recoveredValue367)).spr_u2525__uFEFF__u2014_();
                        double recoveredValue369 = (recoveredValue368 + recoveredValue365);
                        double recoveredValue370 = java.lang.Math.max((double)(recoveredValue99), (double)(recoveredValue369));
                        double recoveredValue371 = recoveredValue370;
                        java.lang.Object recoveredValue372 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue98));
                        com.spire.presentation.packages.sprypr recoveredValue373 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue372));
                        ((com.spire.presentation.packages.sprypr)(recoveredValue373)).spr_u233A__u00A9_((double)(recoveredValue95));
                        java.lang.Object recoveredValue374 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue98));
                        com.spire.presentation.packages.sprypr recoveredValue375 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue374));
                        ((com.spire.presentation.packages.sprypr)(recoveredValue375)).spr_u2502__u00A9_((double)(recoveredValue37));
                        int recoveredValue376 = (recoveredValue95 < recoveredValue96 ? -1 : recoveredValue95 == recoveredValue96 ? 0 : 1);
                        double recoveredValue381;
                        joinrecoveredValue377: {
                  if (recoveredValue376 >= 0) {
                           recoveredValue381 = (double)(recoveredValue96);
                           break joinrecoveredValue377;
                        } else {
                           double recoveredValue379 = recoveredValue95;
                           recoveredValue381 = (double)(recoveredValue379);
                           break joinrecoveredValue377;
                        }
                        }
                        int recoveredValue382 = (recoveredValue37 < recoveredValue97 ? -1 : recoveredValue37 == recoveredValue97 ? 0 : 1);
                        double recoveredValue387;
                        joinrecoveredValue383: {
                  if (recoveredValue382 >= 0) {
                           recoveredValue387 = (double)(recoveredValue97);
                           break joinrecoveredValue383;
                        } else {
                           double recoveredValue385 = recoveredValue37;
                           recoveredValue387 = (double)(recoveredValue385);
                           break joinrecoveredValue383;
                        }
                        }
                        double recoveredValue412;
                        joinrecoveredValue388: {
                  if (recoveredValue89 == 0) {
                           int recoveredValue389 = (arg2 - 1);
                           double recoveredValue398;
                           joinrecoveredValue390: {
                     if (recoveredValue102 >= recoveredValue389) {
                              recoveredValue398 = (double)(recoveredValue95);
                              break joinrecoveredValue390;
                           } else {
                              java.lang.Object recoveredValue392 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue98));
                              com.spire.presentation.packages.sprypr recoveredValue393 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue392));
                              double recoveredValue394 = ((com.spire.presentation.packages.sprypr)(recoveredValue393)).spr_u232C__u253D_();
                              double recoveredValue395 = (recoveredValue95 - recoveredValue394);
                              double recoveredValue396 = recoveredValue395;
                              recoveredValue398 = (double)(recoveredValue396);
                              break joinrecoveredValue390;
                           }
                           }
                           int recoveredValue399 = (recoveredValue98 + 1);
                           int recoveredValue400 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
                           if (recoveredValue399 >= recoveredValue400) {
                              recoveredValue412 = (double)(recoveredValue398);
                              break joinrecoveredValue388;
                           } else {
                              int recoveredValue402 = (recoveredValue98 + 1);
                              java.lang.Object recoveredValue403 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue402));
                              com.spire.presentation.packages.sprypr recoveredValue404 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue403));
                              double recoveredValue405 = ((com.spire.presentation.packages.sprypr)(recoveredValue404)).spr_u222B__u00AC_();
                              double recoveredValue406 = (recoveredValue398 - recoveredValue405);
                              double recoveredValue407 = recoveredValue406;
                              recoveredValue412 = (double)(recoveredValue407);
                              break joinrecoveredValue388;
                           }
                        } else {
                           double recoveredValue409 = (recoveredValue95 + recoveredValue354);
                           double recoveredValue410 = recoveredValue409;
                           recoveredValue412 = (double)(recoveredValue410);
                           break joinrecoveredValue388;
                        }
                        }
                        int recoveredValue413 = recoveredValue98 + (1);
                        int recoveredValue414 = recoveredValue102 + (1);
                        double recoveredValue415 = (double)(recoveredValue412);
                        double recoveredValue416 = (double)(recoveredValue381);
                        double recoveredValue417 = (double)(recoveredValue387);
                        int recoveredValue418 = (int)(recoveredValue413);
                        double recoveredValue419 = (double)(recoveredValue371);
                        double recoveredValue420 = (double)(recoveredValue356);
                        double recoveredValue421 = (double)(recoveredValue365);
                        int recoveredValue422 = (int)(recoveredValue414);
                        int recoveredValue423 = (int)(recoveredValue414);
                        recoveredValue95 = recoveredValue415;
                        recoveredValue96 = recoveredValue416;
                        recoveredValue97 = recoveredValue417;
                        recoveredValue98 = recoveredValue418;
                        recoveredValue99 = recoveredValue419;
                        recoveredValue100 = recoveredValue420;
                        recoveredValue101 = recoveredValue421;
                        recoveredValue102 = recoveredValue422;
                        recoveredValue103 = recoveredValue423;
                        continue looprecoveredValue104;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2515__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2, double arg3, double arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg1);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 >= arg2) {
            return;
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
            if (recoveredValue1 >= recoveredValue5) {
               return;
            } else {
               double recoveredValue6 = 0.0D;
               com.spire.presentation.packages.sprdjr recoveredValue7 = this.spr_u2506__u253C_();
               com.spire.presentation.packages.sprior recoveredValue8 = ((com.spire.presentation.packages.sprdjr)(recoveredValue7)).spr_u2153__u253C_();
               com.spire.presentation.packages.sprior recoveredValue9 = com.spire.presentation.packages.sprior.spr_u2031_;
               double recoveredValue32;
               joinrecoveredValue10: {
         if (((java.lang.Object)(recoveredValue8)) != ((java.lang.Object)(recoveredValue9))) {
                  com.spire.presentation.packages.sprdjr recoveredValue11 = this.spr_u2506__u253C_();
                  com.spire.presentation.packages.sprior recoveredValue12 = ((com.spire.presentation.packages.sprdjr)(recoveredValue11)).spr_u2153__u253C_();
                  com.spire.presentation.packages.sprior recoveredValue13 = com.spire.presentation.packages.sprior.spr_u203C_;
                  double recoveredValue24;
                  joinrecoveredValue14: {
            if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue13))) {
                     recoveredValue24 = (double)(recoveredValue6);
                     break joinrecoveredValue14;
                  } else {
                     java.lang.Object recoveredValue16 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue1));
                     com.spire.presentation.packages.sprypr recoveredValue17 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue16));
                     double recoveredValue18 = ((com.spire.presentation.packages.sprypr)(recoveredValue17)).spr_u2525__uFEFF__u2014_();
                     double recoveredValue19 = (recoveredValue18 + arg4);
                     double recoveredValue20 = (arg3 - recoveredValue19);
                     double recoveredValue21 = (recoveredValue20 / 2.0D);
                     double recoveredValue22 = recoveredValue21;
                     recoveredValue24 = (double)(recoveredValue22);
                     break joinrecoveredValue14;
                  }
                  }
                  recoveredValue32 = (double)(recoveredValue24);
                  break joinrecoveredValue10;
               } else {
                  java.lang.Object recoveredValue26 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue1));
                  com.spire.presentation.packages.sprypr recoveredValue27 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue26));
                  double recoveredValue28 = ((com.spire.presentation.packages.sprypr)(recoveredValue27)).spr_u2525__uFEFF__u2014_();
                  double recoveredValue29 = (arg3 - recoveredValue28);
                  double recoveredValue30 = recoveredValue29;
                  recoveredValue32 = (double)(recoveredValue30);
                  break joinrecoveredValue10;
               }
               }
               java.lang.Object recoveredValue33 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue1));
               com.spire.presentation.packages.sprypr recoveredValue34 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue33));
               java.lang.Object recoveredValue35 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue1));
               com.spire.presentation.packages.sprypr recoveredValue36 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue35));
               double recoveredValue37 = ((com.spire.presentation.packages.sprypr)(recoveredValue36)).spr_u3181_();
               int recoveredValue38 = recoveredValue1 + (1);
               double recoveredValue39 = (recoveredValue37 + recoveredValue32);
               ((com.spire.presentation.packages.sprypr)(recoveredValue34)).spr_u2502__u00A9_((double)(recoveredValue39));
               int recoveredValue40 = recoveredValue2 + (1);
               int recoveredValue41 = (int)(recoveredValue38);
               int recoveredValue42 = (int)(recoveredValue40);
               int recoveredValue43 = (int)(recoveredValue40);
               recoveredValue1 = recoveredValue41;
               recoveredValue2 = recoveredValue42;
               recoveredValue3 = recoveredValue43;
               continue looprecoveredValue4;
            }
         }
      }
   }

   private void spr_u2531__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2, double arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg1);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 >= arg2) {
            return;
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
            if (recoveredValue1 >= recoveredValue5) {
               return;
            } else {
               double recoveredValue6 = 0.0D;
               com.spire.presentation.packages.sprdjr recoveredValue7 = this.spr_u2506__u253C_();
               com.spire.presentation.packages.sprwir recoveredValue8 = ((com.spire.presentation.packages.sprdjr)(recoveredValue7)).spr_u2018__u253C_();
               com.spire.presentation.packages.sprwir recoveredValue9 = com.spire.presentation.packages.sprwir.spr_u2020_;
               double recoveredValue31;
               joinrecoveredValue10: {
         if (((java.lang.Object)(recoveredValue8)) != ((java.lang.Object)(recoveredValue9))) {
                  com.spire.presentation.packages.sprdjr recoveredValue11 = this.spr_u2506__u253C_();
                  com.spire.presentation.packages.sprwir recoveredValue12 = ((com.spire.presentation.packages.sprdjr)(recoveredValue11)).spr_u2018__u253C_();
                  com.spire.presentation.packages.sprwir recoveredValue13 = com.spire.presentation.packages.sprwir.spr_u2018_;
                  double recoveredValue23;
                  joinrecoveredValue14: {
            if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue13))) {
                     recoveredValue23 = (double)(recoveredValue6);
                     break joinrecoveredValue14;
                  } else {
                     java.lang.Object recoveredValue16 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue1));
                     com.spire.presentation.packages.sprypr recoveredValue17 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue16));
                     double recoveredValue18 = ((com.spire.presentation.packages.sprypr)(recoveredValue17)).spr_u222B__u00AC_();
                     double recoveredValue19 = (arg3 - recoveredValue18);
                     double recoveredValue20 = (recoveredValue19 / 2.0D);
                     double recoveredValue21 = recoveredValue20;
                     recoveredValue23 = (double)(recoveredValue21);
                     break joinrecoveredValue14;
                  }
                  }
                  recoveredValue31 = (double)(recoveredValue23);
                  break joinrecoveredValue10;
               } else {
                  java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue1));
                  com.spire.presentation.packages.sprypr recoveredValue26 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue25));
                  double recoveredValue27 = ((com.spire.presentation.packages.sprypr)(recoveredValue26)).spr_u222B__u00AC_();
                  double recoveredValue28 = (arg3 - recoveredValue27);
                  double recoveredValue29 = recoveredValue28;
                  recoveredValue31 = (double)(recoveredValue29);
                  break joinrecoveredValue10;
               }
               }
               java.lang.Object recoveredValue32 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue1));
               com.spire.presentation.packages.sprypr recoveredValue33 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue32));
               java.lang.Object recoveredValue34 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue1));
               com.spire.presentation.packages.sprypr recoveredValue35 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue34));
               double recoveredValue36 = ((com.spire.presentation.packages.sprypr)(recoveredValue35)).spr_u2546__uFEFF__u2014_();
               int recoveredValue37 = recoveredValue1 + (1);
               double recoveredValue38 = (recoveredValue36 + recoveredValue31);
               ((com.spire.presentation.packages.sprypr)(recoveredValue33)).spr_u233A__u00A9_((double)(recoveredValue38));
               int recoveredValue39 = recoveredValue2 + (1);
               int recoveredValue40 = (int)(recoveredValue37);
               int recoveredValue41 = (int)(recoveredValue39);
               int recoveredValue42 = (int)(recoveredValue39);
               recoveredValue1 = recoveredValue40;
               recoveredValue2 = recoveredValue41;
               recoveredValue3 = recoveredValue42;
               continue looprecoveredValue4;
            }
         }
      }
   }

   private static double spr_u2530__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2) {
      double recoveredValue0 = 0.0D;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(arg1);
      double recoveredValue3 = (double)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= arg2) {
            return (double)(recoveredValue3);
         } else {
            int recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
            if (recoveredValue2 >= recoveredValue7) {
               return (double)(recoveredValue3);
            } else {
               java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue2));
               com.spire.presentation.packages.sprypr recoveredValue9 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue8));
               double recoveredValue10 = ((com.spire.presentation.packages.sprypr)(recoveredValue9)).spr_u2525__uFEFF__u2014_();
               int recoveredValue11 = (arg2 - 1);
               double recoveredValue18;
               joinrecoveredValue12: {
         if (recoveredValue4 >= recoveredValue11) {
                  recoveredValue18 = (double)(0.0D);
                  break joinrecoveredValue12;
               } else {
                  java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue2));
                  com.spire.presentation.packages.sprypr recoveredValue15 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue14));
                  double recoveredValue16 = ((com.spire.presentation.packages.sprypr)(recoveredValue15)).spr_u246B__u253D_();
                  recoveredValue18 = (double)(recoveredValue16);
                  break joinrecoveredValue12;
               }
               }
               double recoveredValue19 = (recoveredValue10 + recoveredValue18);
               int recoveredValue20 = recoveredValue2 + (1);
               double recoveredValue21 = (recoveredValue3 + recoveredValue19);
               double recoveredValue22 = recoveredValue21;
               int recoveredValue23 = recoveredValue4 + (1);
               int recoveredValue24 = (int)(recoveredValue20);
               double recoveredValue25 = (double)(recoveredValue22);
               int recoveredValue26 = (int)(recoveredValue23);
               int recoveredValue27 = (int)(recoveredValue23);
               recoveredValue2 = recoveredValue24;
               recoveredValue3 = recoveredValue25;
               recoveredValue4 = recoveredValue26;
               recoveredValue5 = recoveredValue27;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private static double spr_u2504__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2) {
      double recoveredValue0 = 0.0D;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(arg1);
      double recoveredValue3 = (double)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= arg2) {
            return (double)(recoveredValue3);
         } else {
            int recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
            if (recoveredValue2 >= recoveredValue7) {
               return (double)(recoveredValue3);
            } else {
               java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue2));
               com.spire.presentation.packages.sprypr recoveredValue9 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue8));
               double recoveredValue10 = ((com.spire.presentation.packages.sprypr)(recoveredValue9)).spr_u222B__u00AC_();
               int recoveredValue11 = (recoveredValue10 > recoveredValue3 ? 1 : recoveredValue10 == recoveredValue3 ? 0 : -1);
               double recoveredValue19;
               joinrecoveredValue12: {
         if (recoveredValue11 <= 0) {
                  recoveredValue19 = (double)(recoveredValue3);
                  break joinrecoveredValue12;
               } else {
                  java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue2));
                  com.spire.presentation.packages.sprypr recoveredValue15 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue14));
                  double recoveredValue16 = ((com.spire.presentation.packages.sprypr)(recoveredValue15)).spr_u222B__u00AC_();
                  double recoveredValue17 = recoveredValue16;
                  recoveredValue19 = (double)(recoveredValue17);
                  break joinrecoveredValue12;
               }
               }
               int recoveredValue20 = recoveredValue2 + (1);
               int recoveredValue21 = recoveredValue4 + (1);
               int recoveredValue22 = (int)(recoveredValue20);
               double recoveredValue23 = (double)(recoveredValue19);
               int recoveredValue24 = (int)(recoveredValue21);
               int recoveredValue25 = (int)(recoveredValue21);
               recoveredValue2 = recoveredValue22;
               recoveredValue3 = recoveredValue23;
               recoveredValue4 = recoveredValue24;
               recoveredValue5 = recoveredValue25;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private static double spr_u2557__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2) {
      double recoveredValue0 = 0.0D;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(arg1);
      double recoveredValue3 = (double)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= arg2) {
            return (double)(recoveredValue3);
         } else {
            int recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
            if (recoveredValue2 >= recoveredValue7) {
               return (double)(recoveredValue3);
            } else {
               java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue2));
               com.spire.presentation.packages.sprypr recoveredValue9 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue8));
               double recoveredValue10 = ((com.spire.presentation.packages.sprypr)(recoveredValue9)).spr_u2525__uFEFF__u2014_();
               int recoveredValue11 = (recoveredValue10 > recoveredValue3 ? 1 : recoveredValue10 == recoveredValue3 ? 0 : -1);
               double recoveredValue19;
               joinrecoveredValue12: {
         if (recoveredValue11 <= 0) {
                  recoveredValue19 = (double)(recoveredValue3);
                  break joinrecoveredValue12;
               } else {
                  java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue2));
                  com.spire.presentation.packages.sprypr recoveredValue15 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue14));
                  double recoveredValue16 = ((com.spire.presentation.packages.sprypr)(recoveredValue15)).spr_u2525__uFEFF__u2014_();
                  double recoveredValue17 = recoveredValue16;
                  recoveredValue19 = (double)(recoveredValue17);
                  break joinrecoveredValue12;
               }
               }
               int recoveredValue20 = recoveredValue2 + (1);
               int recoveredValue21 = recoveredValue4 + (1);
               int recoveredValue22 = (int)(recoveredValue20);
               double recoveredValue23 = (double)(recoveredValue19);
               int recoveredValue24 = (int)(recoveredValue21);
               int recoveredValue25 = (int)(recoveredValue21);
               recoveredValue2 = recoveredValue22;
               recoveredValue3 = recoveredValue23;
               recoveredValue4 = recoveredValue24;
               recoveredValue5 = recoveredValue25;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private static double spr_u215D__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, int arg1, int arg2) {
      double recoveredValue0 = 0.0D;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(arg1);
      double recoveredValue3 = (double)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= arg2) {
            return (double)(recoveredValue3);
         } else {
            int recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
            if (recoveredValue2 >= recoveredValue7) {
               return (double)(recoveredValue3);
            } else {
               java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue2));
               com.spire.presentation.packages.sprypr recoveredValue9 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue8));
               double recoveredValue10 = ((com.spire.presentation.packages.sprypr)(recoveredValue9)).spr_u222B__u00AC_();
               int recoveredValue11 = (arg2 - 1);
               double recoveredValue18;
               joinrecoveredValue12: {
         if (recoveredValue4 >= recoveredValue11) {
                  recoveredValue18 = (double)(0.0D);
                  break joinrecoveredValue12;
               } else {
                  java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(recoveredValue2));
                  com.spire.presentation.packages.sprypr recoveredValue15 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue14));
                  double recoveredValue16 = ((com.spire.presentation.packages.sprypr)(recoveredValue15)).spr_u232C__u253D_();
                  recoveredValue18 = (double)(recoveredValue16);
                  break joinrecoveredValue12;
               }
               }
               double recoveredValue19 = (recoveredValue10 + recoveredValue18);
               int recoveredValue20 = recoveredValue2 + (1);
               double recoveredValue21 = (recoveredValue3 + recoveredValue19);
               double recoveredValue22 = recoveredValue21;
               int recoveredValue23 = recoveredValue4 + (1);
               int recoveredValue24 = (int)(recoveredValue20);
               double recoveredValue25 = (double)(recoveredValue22);
               int recoveredValue26 = (int)(recoveredValue23);
               int recoveredValue27 = (int)(recoveredValue23);
               recoveredValue2 = recoveredValue24;
               recoveredValue3 = recoveredValue25;
               recoveredValue4 = recoveredValue26;
               recoveredValue5 = recoveredValue27;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private com.spire.presentation.packages.sprtkr spr_u21AE__u253C_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr> arg0, com.spire.presentation.packages.sprzlr arg1, double arg2, double arg3) {
      int recoveredValue0 = 1;
      int recoveredValue1 = 1;
      double recoveredValue2 = 1.0D;
      int recoveredValue3 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue0);
      int recoveredValue6 = (int)(recoveredValue1);
      double recoveredValue7 = (double)(recoveredValue2);
      int recoveredValue8 = (int)(recoveredValue4);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 <= 0) {
            java.util.Iterator recoveredValue10 = ((java.lang.Iterable)(arg0)).iterator();
            java.util.Iterator recoveredValue11 = recoveredValue10;
            java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue10);
            looprecoveredValue13: while (true) {
               boolean recoveredValue14 = ((java.util.Iterator)(recoveredValue12)).hasNext();
               if ((recoveredValue14 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprtkr recoveredValue15 = this.spr_u2553__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue5), (int)(recoveredValue6), (double)(arg2), (double)(arg3), (com.spire.presentation.packages.sprzlr)(arg1));
                  return (com.spire.presentation.packages.sprtkr)(recoveredValue15);
               } else {
                  java.lang.Object recoveredValue16 = ((java.util.Iterator)(recoveredValue11)).next();
                  com.spire.presentation.packages.sprypr recoveredValue17 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue16));
                  com.spire.presentation.packages.sprypr recoveredValue18 = recoveredValue17;
                  ((com.spire.presentation.packages.sprypr)(recoveredValue18)).spr_u252C__u253C_();
                  java.util.Iterator recoveredValue19 = (java.util.Iterator)(recoveredValue11);
                  recoveredValue12 = recoveredValue19;
                  continue looprecoveredValue13;
               }
            }
         } else {
            int recoveredValue20 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
            int recoveredValue21 = (recoveredValue20 - 1);
            int recoveredValue22 = recoveredValue21;
            int recoveredValue23 = 1;
            int recoveredValue24 = 1;
            int recoveredValue25 = (recoveredValue7 > 1.0D ? 1 : recoveredValue7 == 1.0D ? 0 : -1);
            if (recoveredValue25 == 0) {
               double recoveredValue26 = (arg2 * recoveredValue7);
               double recoveredValue27 = recoveredValue26;
               com.spire.presentation.packages.sprzlr recoveredValue28 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue23), (int)(recoveredValue24), (double)(recoveredValue27), (double)(arg3));
               com.spire.presentation.packages.sprzlr recoveredValue29 = recoveredValue28;
               com.spire.presentation.packages.sprdjr recoveredValue30 = this.spr_u2506__u253C_();
               boolean recoveredValue31 = ((com.spire.presentation.packages.sprdjr)(recoveredValue30)).spr_u233B__u253C_();
               if ((recoveredValue31 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzlr recoveredValue32 = (com.spire.presentation.packages.sprzlr)(recoveredValue29);
                  looprecoveredValue33: while (true) {
                     int recoveredValue34 = (int)(recoveredValue23);
                     int recoveredValue35 = (int)(recoveredValue22);
                     com.spire.presentation.packages.sprzlr recoveredValue36 = (com.spire.presentation.packages.sprzlr)(recoveredValue32);
                     int recoveredValue37 = (int)(recoveredValue22);
                     looprecoveredValue38: while (true) {
                        if (recoveredValue37 <= 0) {
                           com.spire.presentation.packages.sprzlr recoveredValue39 = (com.spire.presentation.packages.sprzlr)(recoveredValue36);
                           looprecoveredValue40: while (true) {
                              int recoveredValue41 = (int)(recoveredValue24);
                              int recoveredValue42 = (int)(recoveredValue35);
                              com.spire.presentation.packages.sprzlr recoveredValue43 = (com.spire.presentation.packages.sprzlr)(recoveredValue39);
                              int recoveredValue44 = (int)(recoveredValue35);
                              looprecoveredValue45: while (true) {
                                 if (recoveredValue44 <= 0) {
                                    if (recoveredValue42 <= 0) {
                                       int recoveredValue46 = (int)(recoveredValue34);
                                       int recoveredValue47 = (int)(recoveredValue41);
                                       double recoveredValue48 = (double)(recoveredValue7);
                                       int recoveredValue49 = (int)(recoveredValue42);
                                       recoveredValue5 = recoveredValue46;
                                       recoveredValue6 = recoveredValue47;
                                       recoveredValue7 = recoveredValue48;
                                       recoveredValue8 = recoveredValue49;
                                       continue looprecoveredValue9;
                                    } else {
                                       int recoveredValue50 = (recoveredValue41 + 1);
                                       com.spire.presentation.packages.sprzlr recoveredValue51 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue34), (int)(recoveredValue50), (double)(recoveredValue27), (double)(arg3));
                                       com.spire.presentation.packages.sprzlr recoveredValue52 = recoveredValue51;
                                       int recoveredValue53 = (recoveredValue34 + 1);
                                       com.spire.presentation.packages.sprzlr recoveredValue54 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue53), (int)(recoveredValue41), (double)(recoveredValue27), (double)(arg3));
                                       com.spire.presentation.packages.sprzlr recoveredValue55 = recoveredValue54;
                                       double recoveredValue56 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue57 = ((com.spire.presentation.packages.sprzlr)(recoveredValue55)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue58 = (recoveredValue56 / recoveredValue57);
                                       double recoveredValue59 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                       double recoveredValue60 = ((com.spire.presentation.packages.sprzlr)(recoveredValue55)).spr_u222B__u00AC_();
                                       double recoveredValue61 = (recoveredValue59 / recoveredValue60);
                                       double recoveredValue62 = java.lang.Math.min((double)(recoveredValue58), (double)(recoveredValue61));
                                       double recoveredValue63 = recoveredValue62;
                                       double recoveredValue64 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue65 = ((com.spire.presentation.packages.sprzlr)(recoveredValue52)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue66 = (recoveredValue64 / recoveredValue65);
                                       double recoveredValue67 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                       double recoveredValue68 = ((com.spire.presentation.packages.sprzlr)(recoveredValue52)).spr_u222B__u00AC_();
                                       double recoveredValue69 = (recoveredValue67 / recoveredValue68);
                                       double recoveredValue70 = java.lang.Math.min((double)(recoveredValue66), (double)(recoveredValue69));
                                       double recoveredValue71 = recoveredValue70;
                                       double recoveredValue72 = java.lang.Math.max((double)(recoveredValue63), (double)(recoveredValue71));
                                       double recoveredValue73 = (recoveredValue7 * recoveredValue72);
                                       double recoveredValue74 = recoveredValue73;
                                       int recoveredValue75 = (int)(recoveredValue34);
                                       int recoveredValue76 = (int)(recoveredValue41);
                                       double recoveredValue77 = (double)(recoveredValue74);
                                       int recoveredValue78 = (int)(recoveredValue42);
                                       recoveredValue5 = recoveredValue75;
                                       recoveredValue6 = recoveredValue76;
                                       recoveredValue7 = recoveredValue77;
                                       recoveredValue8 = recoveredValue78;
                                       continue looprecoveredValue9;
                                    }
                                 } else {
                                    double recoveredValue79 = ((com.spire.presentation.packages.sprzlr)(recoveredValue43)).spr_u222B__u00AC_();
                                    double recoveredValue80 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                    int recoveredValue81 = (recoveredValue79 < recoveredValue80 ? -1 : recoveredValue79 == recoveredValue80 ? 0 : 1);
                                    if (recoveredValue81 > 0) {
                                       if (recoveredValue42 <= 0) {
                                          int recoveredValue82 = (int)(recoveredValue34);
                                          int recoveredValue83 = (int)(recoveredValue41);
                                          double recoveredValue84 = (double)(recoveredValue7);
                                          int recoveredValue85 = (int)(recoveredValue42);
                                          recoveredValue5 = recoveredValue82;
                                          recoveredValue6 = recoveredValue83;
                                          recoveredValue7 = recoveredValue84;
                                          recoveredValue8 = recoveredValue85;
                                          continue looprecoveredValue9;
                                       } else {
                                          int recoveredValue86 = (recoveredValue41 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue87 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue34), (int)(recoveredValue86), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue88 = recoveredValue87;
                                          int recoveredValue89 = (recoveredValue34 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue90 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue89), (int)(recoveredValue41), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue91 = recoveredValue90;
                                          double recoveredValue92 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue93 = ((com.spire.presentation.packages.sprzlr)(recoveredValue91)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue94 = (recoveredValue92 / recoveredValue93);
                                          double recoveredValue95 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          double recoveredValue96 = ((com.spire.presentation.packages.sprzlr)(recoveredValue91)).spr_u222B__u00AC_();
                                          double recoveredValue97 = (recoveredValue95 / recoveredValue96);
                                          double recoveredValue98 = java.lang.Math.min((double)(recoveredValue94), (double)(recoveredValue97));
                                          double recoveredValue99 = recoveredValue98;
                                          double recoveredValue100 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue101 = ((com.spire.presentation.packages.sprzlr)(recoveredValue88)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue102 = (recoveredValue100 / recoveredValue101);
                                          double recoveredValue103 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          double recoveredValue104 = ((com.spire.presentation.packages.sprzlr)(recoveredValue88)).spr_u222B__u00AC_();
                                          double recoveredValue105 = (recoveredValue103 / recoveredValue104);
                                          double recoveredValue106 = java.lang.Math.min((double)(recoveredValue102), (double)(recoveredValue105));
                                          double recoveredValue107 = recoveredValue106;
                                          double recoveredValue108 = java.lang.Math.max((double)(recoveredValue99), (double)(recoveredValue107));
                                          double recoveredValue109 = (recoveredValue7 * recoveredValue108);
                                          double recoveredValue110 = recoveredValue109;
                                          int recoveredValue111 = (int)(recoveredValue34);
                                          int recoveredValue112 = (int)(recoveredValue41);
                                          double recoveredValue113 = (double)(recoveredValue110);
                                          int recoveredValue114 = (int)(recoveredValue42);
                                          recoveredValue5 = recoveredValue111;
                                          recoveredValue6 = recoveredValue112;
                                          recoveredValue7 = recoveredValue113;
                                          recoveredValue8 = recoveredValue114;
                                          continue looprecoveredValue9;
                                       }
                                    } else {
                                       int recoveredValue115 = (recoveredValue41 + 1);
                                       com.spire.presentation.packages.sprzlr recoveredValue116 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue34), (int)(recoveredValue115), (double)(recoveredValue27), (double)(arg3));
                                       com.spire.presentation.packages.sprzlr recoveredValue117 = recoveredValue116;
                                       double recoveredValue118 = ((com.spire.presentation.packages.sprzlr)(recoveredValue116)).spr_u222B__u00AC_();
                                       double recoveredValue119 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                       int recoveredValue120 = (recoveredValue118 < recoveredValue119 ? -1 : recoveredValue118 == recoveredValue119 ? 0 : 1);
                                       if (recoveredValue120 > 0) {
                                          com.spire.presentation.packages.sprzlr recoveredValue121 = (com.spire.presentation.packages.sprzlr)(recoveredValue117);
                                          recoveredValue39 = recoveredValue121;
                                          continue looprecoveredValue40;
                                       } else {
                                          int recoveredValue122 = (recoveredValue42 - recoveredValue34);
                                          int recoveredValue123 = recoveredValue41 + (1);
                                          int recoveredValue124 = recoveredValue122;
                                          int recoveredValue125 = (int)(recoveredValue123);
                                          int recoveredValue126 = (int)(recoveredValue124);
                                          com.spire.presentation.packages.sprzlr recoveredValue127 = (com.spire.presentation.packages.sprzlr)(recoveredValue117);
                                          int recoveredValue128 = (int)(recoveredValue122);
                                          recoveredValue41 = recoveredValue125;
                                          recoveredValue42 = recoveredValue126;
                                          recoveredValue43 = recoveredValue127;
                                          recoveredValue44 = recoveredValue128;
                                          continue looprecoveredValue45;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           double recoveredValue129 = ((com.spire.presentation.packages.sprzlr)(recoveredValue36)).spr_u2525__uFEFF__u2014_();
                           double recoveredValue130 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                           int recoveredValue131 = (recoveredValue129 < recoveredValue130 ? -1 : recoveredValue129 == recoveredValue130 ? 0 : 1);
                           if (recoveredValue131 > 0) {
                              com.spire.presentation.packages.sprzlr recoveredValue132 = (com.spire.presentation.packages.sprzlr)(recoveredValue36);
                              looprecoveredValue133: while (true) {
                                 int recoveredValue134 = (int)(recoveredValue24);
                                 int recoveredValue135 = (int)(recoveredValue35);
                                 com.spire.presentation.packages.sprzlr recoveredValue136 = (com.spire.presentation.packages.sprzlr)(recoveredValue132);
                                 int recoveredValue137 = (int)(recoveredValue35);
                                 looprecoveredValue138: while (true) {
                                    if (recoveredValue137 <= 0) {
                                       if (recoveredValue135 <= 0) {
                                          int recoveredValue139 = (int)(recoveredValue34);
                                          int recoveredValue140 = (int)(recoveredValue134);
                                          double recoveredValue141 = (double)(recoveredValue7);
                                          int recoveredValue142 = (int)(recoveredValue135);
                                          recoveredValue5 = recoveredValue139;
                                          recoveredValue6 = recoveredValue140;
                                          recoveredValue7 = recoveredValue141;
                                          recoveredValue8 = recoveredValue142;
                                          continue looprecoveredValue9;
                                       } else {
                                          int recoveredValue143 = (recoveredValue134 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue144 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue34), (int)(recoveredValue143), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue145 = recoveredValue144;
                                          int recoveredValue146 = (recoveredValue34 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue147 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue146), (int)(recoveredValue134), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue148 = recoveredValue147;
                                          double recoveredValue149 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue150 = ((com.spire.presentation.packages.sprzlr)(recoveredValue148)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue151 = (recoveredValue149 / recoveredValue150);
                                          double recoveredValue152 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          double recoveredValue153 = ((com.spire.presentation.packages.sprzlr)(recoveredValue148)).spr_u222B__u00AC_();
                                          double recoveredValue154 = (recoveredValue152 / recoveredValue153);
                                          double recoveredValue155 = java.lang.Math.min((double)(recoveredValue151), (double)(recoveredValue154));
                                          double recoveredValue156 = recoveredValue155;
                                          double recoveredValue157 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue158 = ((com.spire.presentation.packages.sprzlr)(recoveredValue145)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue159 = (recoveredValue157 / recoveredValue158);
                                          double recoveredValue160 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          double recoveredValue161 = ((com.spire.presentation.packages.sprzlr)(recoveredValue145)).spr_u222B__u00AC_();
                                          double recoveredValue162 = (recoveredValue160 / recoveredValue161);
                                          double recoveredValue163 = java.lang.Math.min((double)(recoveredValue159), (double)(recoveredValue162));
                                          double recoveredValue164 = recoveredValue163;
                                          double recoveredValue165 = java.lang.Math.max((double)(recoveredValue156), (double)(recoveredValue164));
                                          double recoveredValue166 = (recoveredValue7 * recoveredValue165);
                                          double recoveredValue167 = recoveredValue166;
                                          int recoveredValue168 = (int)(recoveredValue34);
                                          int recoveredValue169 = (int)(recoveredValue134);
                                          double recoveredValue170 = (double)(recoveredValue167);
                                          int recoveredValue171 = (int)(recoveredValue135);
                                          recoveredValue5 = recoveredValue168;
                                          recoveredValue6 = recoveredValue169;
                                          recoveredValue7 = recoveredValue170;
                                          recoveredValue8 = recoveredValue171;
                                          continue looprecoveredValue9;
                                       }
                                    } else {
                                       double recoveredValue172 = ((com.spire.presentation.packages.sprzlr)(recoveredValue136)).spr_u222B__u00AC_();
                                       double recoveredValue173 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                       int recoveredValue174 = (recoveredValue172 < recoveredValue173 ? -1 : recoveredValue172 == recoveredValue173 ? 0 : 1);
                                       if (recoveredValue174 > 0) {
                                          if (recoveredValue135 <= 0) {
                                             int recoveredValue175 = (int)(recoveredValue34);
                                             int recoveredValue176 = (int)(recoveredValue134);
                                             double recoveredValue177 = (double)(recoveredValue7);
                                             int recoveredValue178 = (int)(recoveredValue135);
                                             recoveredValue5 = recoveredValue175;
                                             recoveredValue6 = recoveredValue176;
                                             recoveredValue7 = recoveredValue177;
                                             recoveredValue8 = recoveredValue178;
                                             continue looprecoveredValue9;
                                          } else {
                                             int recoveredValue179 = (recoveredValue134 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue180 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue34), (int)(recoveredValue179), (double)(recoveredValue27), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue181 = recoveredValue180;
                                             int recoveredValue182 = (recoveredValue34 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue183 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue182), (int)(recoveredValue134), (double)(recoveredValue27), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue184 = recoveredValue183;
                                             double recoveredValue185 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue186 = ((com.spire.presentation.packages.sprzlr)(recoveredValue184)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue187 = (recoveredValue185 / recoveredValue186);
                                             double recoveredValue188 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             double recoveredValue189 = ((com.spire.presentation.packages.sprzlr)(recoveredValue184)).spr_u222B__u00AC_();
                                             double recoveredValue190 = (recoveredValue188 / recoveredValue189);
                                             double recoveredValue191 = java.lang.Math.min((double)(recoveredValue187), (double)(recoveredValue190));
                                             double recoveredValue192 = recoveredValue191;
                                             double recoveredValue193 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue194 = ((com.spire.presentation.packages.sprzlr)(recoveredValue181)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue195 = (recoveredValue193 / recoveredValue194);
                                             double recoveredValue196 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             double recoveredValue197 = ((com.spire.presentation.packages.sprzlr)(recoveredValue181)).spr_u222B__u00AC_();
                                             double recoveredValue198 = (recoveredValue196 / recoveredValue197);
                                             double recoveredValue199 = java.lang.Math.min((double)(recoveredValue195), (double)(recoveredValue198));
                                             double recoveredValue200 = recoveredValue199;
                                             double recoveredValue201 = java.lang.Math.max((double)(recoveredValue192), (double)(recoveredValue200));
                                             double recoveredValue202 = (recoveredValue7 * recoveredValue201);
                                             double recoveredValue203 = recoveredValue202;
                                             int recoveredValue204 = (int)(recoveredValue34);
                                             int recoveredValue205 = (int)(recoveredValue134);
                                             double recoveredValue206 = (double)(recoveredValue203);
                                             int recoveredValue207 = (int)(recoveredValue135);
                                             recoveredValue5 = recoveredValue204;
                                             recoveredValue6 = recoveredValue205;
                                             recoveredValue7 = recoveredValue206;
                                             recoveredValue8 = recoveredValue207;
                                             continue looprecoveredValue9;
                                          }
                                       } else {
                                          int recoveredValue208 = (recoveredValue134 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue209 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue34), (int)(recoveredValue208), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue210 = recoveredValue209;
                                          double recoveredValue211 = ((com.spire.presentation.packages.sprzlr)(recoveredValue209)).spr_u222B__u00AC_();
                                          double recoveredValue212 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          int recoveredValue213 = (recoveredValue211 < recoveredValue212 ? -1 : recoveredValue211 == recoveredValue212 ? 0 : 1);
                                          if (recoveredValue213 > 0) {
                                             com.spire.presentation.packages.sprzlr recoveredValue214 = (com.spire.presentation.packages.sprzlr)(recoveredValue210);
                                             recoveredValue132 = recoveredValue214;
                                             continue looprecoveredValue133;
                                          } else {
                                             int recoveredValue215 = (recoveredValue135 - recoveredValue34);
                                             int recoveredValue216 = recoveredValue134 + (1);
                                             int recoveredValue217 = recoveredValue215;
                                             int recoveredValue218 = (int)(recoveredValue216);
                                             int recoveredValue219 = (int)(recoveredValue217);
                                             com.spire.presentation.packages.sprzlr recoveredValue220 = (com.spire.presentation.packages.sprzlr)(recoveredValue210);
                                             int recoveredValue221 = (int)(recoveredValue215);
                                             recoveredValue134 = recoveredValue218;
                                             recoveredValue135 = recoveredValue219;
                                             recoveredValue136 = recoveredValue220;
                                             recoveredValue137 = recoveredValue221;
                                             continue looprecoveredValue138;
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue222 = (recoveredValue34 + 1);
                              com.spire.presentation.packages.sprzlr recoveredValue223 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue222), (int)(recoveredValue24), (double)(recoveredValue27), (double)(arg3));
                              com.spire.presentation.packages.sprzlr recoveredValue224 = recoveredValue223;
                              double recoveredValue225 = ((com.spire.presentation.packages.sprzlr)(recoveredValue223)).spr_u2525__uFEFF__u2014_();
                              double recoveredValue226 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                              int recoveredValue227 = (recoveredValue225 < recoveredValue226 ? -1 : recoveredValue225 == recoveredValue226 ? 0 : 1);
                              if (recoveredValue227 > 0) {
                                 com.spire.presentation.packages.sprzlr recoveredValue228 = (com.spire.presentation.packages.sprzlr)(recoveredValue224);
                                 recoveredValue32 = recoveredValue228;
                                 continue looprecoveredValue33;
                              } else {
                                 int recoveredValue229 = recoveredValue35 + (-1);
                                 int recoveredValue230 = recoveredValue34 + (1);
                                 int recoveredValue231 = (int)(recoveredValue230);
                                 int recoveredValue232 = (int)(recoveredValue229);
                                 com.spire.presentation.packages.sprzlr recoveredValue233 = (com.spire.presentation.packages.sprzlr)(recoveredValue224);
                                 int recoveredValue234 = (int)(recoveredValue229);
                                 recoveredValue34 = recoveredValue231;
                                 recoveredValue35 = recoveredValue232;
                                 recoveredValue36 = recoveredValue233;
                                 recoveredValue37 = recoveredValue234;
                                 continue looprecoveredValue38;
                              }
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprzlr recoveredValue235 = (com.spire.presentation.packages.sprzlr)(recoveredValue29);
                  looprecoveredValue236: while (true) {
                     int recoveredValue237 = (int)(recoveredValue24);
                     int recoveredValue238 = (int)(recoveredValue22);
                     com.spire.presentation.packages.sprzlr recoveredValue239 = (com.spire.presentation.packages.sprzlr)(recoveredValue235);
                     int recoveredValue240 = (int)(recoveredValue22);
                     looprecoveredValue241: while (true) {
                        if (recoveredValue240 <= 0) {
                           com.spire.presentation.packages.sprzlr recoveredValue242 = (com.spire.presentation.packages.sprzlr)(recoveredValue239);
                           looprecoveredValue243: while (true) {
                              int recoveredValue244 = (int)(recoveredValue23);
                              int recoveredValue245 = (int)(recoveredValue238);
                              com.spire.presentation.packages.sprzlr recoveredValue246 = (com.spire.presentation.packages.sprzlr)(recoveredValue242);
                              int recoveredValue247 = (int)(recoveredValue238);
                              looprecoveredValue248: while (true) {
                                 if (recoveredValue247 <= 0) {
                                    if (recoveredValue245 <= 0) {
                                       int recoveredValue249 = (int)(recoveredValue244);
                                       int recoveredValue250 = (int)(recoveredValue237);
                                       double recoveredValue251 = (double)(recoveredValue7);
                                       int recoveredValue252 = (int)(recoveredValue245);
                                       recoveredValue5 = recoveredValue249;
                                       recoveredValue6 = recoveredValue250;
                                       recoveredValue7 = recoveredValue251;
                                       recoveredValue8 = recoveredValue252;
                                       continue looprecoveredValue9;
                                    } else {
                                       int recoveredValue253 = (recoveredValue237 + 1);
                                       com.spire.presentation.packages.sprzlr recoveredValue254 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue244), (int)(recoveredValue253), (double)(recoveredValue27), (double)(arg3));
                                       com.spire.presentation.packages.sprzlr recoveredValue255 = recoveredValue254;
                                       int recoveredValue256 = (recoveredValue244 + 1);
                                       com.spire.presentation.packages.sprzlr recoveredValue257 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue256), (int)(recoveredValue237), (double)(recoveredValue27), (double)(arg3));
                                       com.spire.presentation.packages.sprzlr recoveredValue258 = recoveredValue257;
                                       double recoveredValue259 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue260 = ((com.spire.presentation.packages.sprzlr)(recoveredValue258)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue261 = (recoveredValue259 / recoveredValue260);
                                       double recoveredValue262 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                       double recoveredValue263 = ((com.spire.presentation.packages.sprzlr)(recoveredValue258)).spr_u222B__u00AC_();
                                       double recoveredValue264 = (recoveredValue262 / recoveredValue263);
                                       double recoveredValue265 = java.lang.Math.min((double)(recoveredValue261), (double)(recoveredValue264));
                                       double recoveredValue266 = recoveredValue265;
                                       double recoveredValue267 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue268 = ((com.spire.presentation.packages.sprzlr)(recoveredValue255)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue269 = (recoveredValue267 / recoveredValue268);
                                       double recoveredValue270 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                       double recoveredValue271 = ((com.spire.presentation.packages.sprzlr)(recoveredValue255)).spr_u222B__u00AC_();
                                       double recoveredValue272 = (recoveredValue270 / recoveredValue271);
                                       double recoveredValue273 = java.lang.Math.min((double)(recoveredValue269), (double)(recoveredValue272));
                                       double recoveredValue274 = recoveredValue273;
                                       double recoveredValue275 = java.lang.Math.max((double)(recoveredValue266), (double)(recoveredValue274));
                                       double recoveredValue276 = (recoveredValue7 * recoveredValue275);
                                       double recoveredValue277 = recoveredValue276;
                                       int recoveredValue278 = (int)(recoveredValue244);
                                       int recoveredValue279 = (int)(recoveredValue237);
                                       double recoveredValue280 = (double)(recoveredValue277);
                                       int recoveredValue281 = (int)(recoveredValue245);
                                       recoveredValue5 = recoveredValue278;
                                       recoveredValue6 = recoveredValue279;
                                       recoveredValue7 = recoveredValue280;
                                       recoveredValue8 = recoveredValue281;
                                       continue looprecoveredValue9;
                                    }
                                 } else {
                                    double recoveredValue282 = ((com.spire.presentation.packages.sprzlr)(recoveredValue246)).spr_u2525__uFEFF__u2014_();
                                    double recoveredValue283 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                    int recoveredValue284 = (recoveredValue282 < recoveredValue283 ? -1 : recoveredValue282 == recoveredValue283 ? 0 : 1);
                                    if (recoveredValue284 > 0) {
                                       if (recoveredValue245 <= 0) {
                                          int recoveredValue285 = (int)(recoveredValue244);
                                          int recoveredValue286 = (int)(recoveredValue237);
                                          double recoveredValue287 = (double)(recoveredValue7);
                                          int recoveredValue288 = (int)(recoveredValue245);
                                          recoveredValue5 = recoveredValue285;
                                          recoveredValue6 = recoveredValue286;
                                          recoveredValue7 = recoveredValue287;
                                          recoveredValue8 = recoveredValue288;
                                          continue looprecoveredValue9;
                                       } else {
                                          int recoveredValue289 = (recoveredValue237 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue290 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue244), (int)(recoveredValue289), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue291 = recoveredValue290;
                                          int recoveredValue292 = (recoveredValue244 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue293 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue292), (int)(recoveredValue237), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue294 = recoveredValue293;
                                          double recoveredValue295 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue296 = ((com.spire.presentation.packages.sprzlr)(recoveredValue294)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue297 = (recoveredValue295 / recoveredValue296);
                                          double recoveredValue298 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          double recoveredValue299 = ((com.spire.presentation.packages.sprzlr)(recoveredValue294)).spr_u222B__u00AC_();
                                          double recoveredValue300 = (recoveredValue298 / recoveredValue299);
                                          double recoveredValue301 = java.lang.Math.min((double)(recoveredValue297), (double)(recoveredValue300));
                                          double recoveredValue302 = recoveredValue301;
                                          double recoveredValue303 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue304 = ((com.spire.presentation.packages.sprzlr)(recoveredValue291)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue305 = (recoveredValue303 / recoveredValue304);
                                          double recoveredValue306 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          double recoveredValue307 = ((com.spire.presentation.packages.sprzlr)(recoveredValue291)).spr_u222B__u00AC_();
                                          double recoveredValue308 = (recoveredValue306 / recoveredValue307);
                                          double recoveredValue309 = java.lang.Math.min((double)(recoveredValue305), (double)(recoveredValue308));
                                          double recoveredValue310 = recoveredValue309;
                                          double recoveredValue311 = java.lang.Math.max((double)(recoveredValue302), (double)(recoveredValue310));
                                          double recoveredValue312 = (recoveredValue7 * recoveredValue311);
                                          double recoveredValue313 = recoveredValue312;
                                          int recoveredValue314 = (int)(recoveredValue244);
                                          int recoveredValue315 = (int)(recoveredValue237);
                                          double recoveredValue316 = (double)(recoveredValue313);
                                          int recoveredValue317 = (int)(recoveredValue245);
                                          recoveredValue5 = recoveredValue314;
                                          recoveredValue6 = recoveredValue315;
                                          recoveredValue7 = recoveredValue316;
                                          recoveredValue8 = recoveredValue317;
                                          continue looprecoveredValue9;
                                       }
                                    } else {
                                       int recoveredValue318 = (recoveredValue244 + 1);
                                       com.spire.presentation.packages.sprzlr recoveredValue319 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue318), (int)(recoveredValue237), (double)(recoveredValue27), (double)(arg3));
                                       com.spire.presentation.packages.sprzlr recoveredValue320 = recoveredValue319;
                                       double recoveredValue321 = ((com.spire.presentation.packages.sprzlr)(recoveredValue319)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue322 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                       int recoveredValue323 = (recoveredValue321 < recoveredValue322 ? -1 : recoveredValue321 == recoveredValue322 ? 0 : 1);
                                       if (recoveredValue323 > 0) {
                                          com.spire.presentation.packages.sprzlr recoveredValue324 = (com.spire.presentation.packages.sprzlr)(recoveredValue320);
                                          recoveredValue242 = recoveredValue324;
                                          continue looprecoveredValue243;
                                       } else {
                                          int recoveredValue325 = (recoveredValue245 - recoveredValue237);
                                          int recoveredValue326 = recoveredValue244 + (1);
                                          int recoveredValue327 = recoveredValue325;
                                          int recoveredValue328 = (int)(recoveredValue326);
                                          int recoveredValue329 = (int)(recoveredValue327);
                                          com.spire.presentation.packages.sprzlr recoveredValue330 = (com.spire.presentation.packages.sprzlr)(recoveredValue320);
                                          int recoveredValue331 = (int)(recoveredValue325);
                                          recoveredValue244 = recoveredValue328;
                                          recoveredValue245 = recoveredValue329;
                                          recoveredValue246 = recoveredValue330;
                                          recoveredValue247 = recoveredValue331;
                                          continue looprecoveredValue248;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           double recoveredValue332 = ((com.spire.presentation.packages.sprzlr)(recoveredValue239)).spr_u222B__u00AC_();
                           double recoveredValue333 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                           int recoveredValue334 = (recoveredValue332 < recoveredValue333 ? -1 : recoveredValue332 == recoveredValue333 ? 0 : 1);
                           if (recoveredValue334 > 0) {
                              com.spire.presentation.packages.sprzlr recoveredValue335 = (com.spire.presentation.packages.sprzlr)(recoveredValue239);
                              looprecoveredValue336: while (true) {
                                 int recoveredValue337 = (int)(recoveredValue23);
                                 int recoveredValue338 = (int)(recoveredValue238);
                                 com.spire.presentation.packages.sprzlr recoveredValue339 = (com.spire.presentation.packages.sprzlr)(recoveredValue335);
                                 int recoveredValue340 = (int)(recoveredValue238);
                                 looprecoveredValue341: while (true) {
                                    if (recoveredValue340 <= 0) {
                                       if (recoveredValue338 <= 0) {
                                          int recoveredValue342 = (int)(recoveredValue337);
                                          int recoveredValue343 = (int)(recoveredValue237);
                                          double recoveredValue344 = (double)(recoveredValue7);
                                          int recoveredValue345 = (int)(recoveredValue338);
                                          recoveredValue5 = recoveredValue342;
                                          recoveredValue6 = recoveredValue343;
                                          recoveredValue7 = recoveredValue344;
                                          recoveredValue8 = recoveredValue345;
                                          continue looprecoveredValue9;
                                       } else {
                                          int recoveredValue346 = (recoveredValue237 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue347 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue337), (int)(recoveredValue346), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue348 = recoveredValue347;
                                          int recoveredValue349 = (recoveredValue337 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue350 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue349), (int)(recoveredValue237), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue351 = recoveredValue350;
                                          double recoveredValue352 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue353 = ((com.spire.presentation.packages.sprzlr)(recoveredValue351)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue354 = (recoveredValue352 / recoveredValue353);
                                          double recoveredValue355 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          double recoveredValue356 = ((com.spire.presentation.packages.sprzlr)(recoveredValue351)).spr_u222B__u00AC_();
                                          double recoveredValue357 = (recoveredValue355 / recoveredValue356);
                                          double recoveredValue358 = java.lang.Math.min((double)(recoveredValue354), (double)(recoveredValue357));
                                          double recoveredValue359 = recoveredValue358;
                                          double recoveredValue360 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue361 = ((com.spire.presentation.packages.sprzlr)(recoveredValue348)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue362 = (recoveredValue360 / recoveredValue361);
                                          double recoveredValue363 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          double recoveredValue364 = ((com.spire.presentation.packages.sprzlr)(recoveredValue348)).spr_u222B__u00AC_();
                                          double recoveredValue365 = (recoveredValue363 / recoveredValue364);
                                          double recoveredValue366 = java.lang.Math.min((double)(recoveredValue362), (double)(recoveredValue365));
                                          double recoveredValue367 = recoveredValue366;
                                          double recoveredValue368 = java.lang.Math.max((double)(recoveredValue359), (double)(recoveredValue367));
                                          double recoveredValue369 = (recoveredValue7 * recoveredValue368);
                                          double recoveredValue370 = recoveredValue369;
                                          int recoveredValue371 = (int)(recoveredValue337);
                                          int recoveredValue372 = (int)(recoveredValue237);
                                          double recoveredValue373 = (double)(recoveredValue370);
                                          int recoveredValue374 = (int)(recoveredValue338);
                                          recoveredValue5 = recoveredValue371;
                                          recoveredValue6 = recoveredValue372;
                                          recoveredValue7 = recoveredValue373;
                                          recoveredValue8 = recoveredValue374;
                                          continue looprecoveredValue9;
                                       }
                                    } else {
                                       double recoveredValue375 = ((com.spire.presentation.packages.sprzlr)(recoveredValue339)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue376 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                       int recoveredValue377 = (recoveredValue375 < recoveredValue376 ? -1 : recoveredValue375 == recoveredValue376 ? 0 : 1);
                                       if (recoveredValue377 > 0) {
                                          if (recoveredValue338 <= 0) {
                                             int recoveredValue378 = (int)(recoveredValue337);
                                             int recoveredValue379 = (int)(recoveredValue237);
                                             double recoveredValue380 = (double)(recoveredValue7);
                                             int recoveredValue381 = (int)(recoveredValue338);
                                             recoveredValue5 = recoveredValue378;
                                             recoveredValue6 = recoveredValue379;
                                             recoveredValue7 = recoveredValue380;
                                             recoveredValue8 = recoveredValue381;
                                             continue looprecoveredValue9;
                                          } else {
                                             int recoveredValue382 = (recoveredValue237 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue383 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue337), (int)(recoveredValue382), (double)(recoveredValue27), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue384 = recoveredValue383;
                                             int recoveredValue385 = (recoveredValue337 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue386 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue385), (int)(recoveredValue237), (double)(recoveredValue27), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue387 = recoveredValue386;
                                             double recoveredValue388 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue389 = ((com.spire.presentation.packages.sprzlr)(recoveredValue387)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue390 = (recoveredValue388 / recoveredValue389);
                                             double recoveredValue391 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             double recoveredValue392 = ((com.spire.presentation.packages.sprzlr)(recoveredValue387)).spr_u222B__u00AC_();
                                             double recoveredValue393 = (recoveredValue391 / recoveredValue392);
                                             double recoveredValue394 = java.lang.Math.min((double)(recoveredValue390), (double)(recoveredValue393));
                                             double recoveredValue395 = recoveredValue394;
                                             double recoveredValue396 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue397 = ((com.spire.presentation.packages.sprzlr)(recoveredValue384)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue398 = (recoveredValue396 / recoveredValue397);
                                             double recoveredValue399 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             double recoveredValue400 = ((com.spire.presentation.packages.sprzlr)(recoveredValue384)).spr_u222B__u00AC_();
                                             double recoveredValue401 = (recoveredValue399 / recoveredValue400);
                                             double recoveredValue402 = java.lang.Math.min((double)(recoveredValue398), (double)(recoveredValue401));
                                             double recoveredValue403 = recoveredValue402;
                                             double recoveredValue404 = java.lang.Math.max((double)(recoveredValue395), (double)(recoveredValue403));
                                             double recoveredValue405 = (recoveredValue7 * recoveredValue404);
                                             double recoveredValue406 = recoveredValue405;
                                             int recoveredValue407 = (int)(recoveredValue337);
                                             int recoveredValue408 = (int)(recoveredValue237);
                                             double recoveredValue409 = (double)(recoveredValue406);
                                             int recoveredValue410 = (int)(recoveredValue338);
                                             recoveredValue5 = recoveredValue407;
                                             recoveredValue6 = recoveredValue408;
                                             recoveredValue7 = recoveredValue409;
                                             recoveredValue8 = recoveredValue410;
                                             continue looprecoveredValue9;
                                          }
                                       } else {
                                          int recoveredValue411 = (recoveredValue337 + 1);
                                          com.spire.presentation.packages.sprzlr recoveredValue412 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue411), (int)(recoveredValue237), (double)(recoveredValue27), (double)(arg3));
                                          com.spire.presentation.packages.sprzlr recoveredValue413 = recoveredValue412;
                                          double recoveredValue414 = ((com.spire.presentation.packages.sprzlr)(recoveredValue412)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue415 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          int recoveredValue416 = (recoveredValue414 < recoveredValue415 ? -1 : recoveredValue414 == recoveredValue415 ? 0 : 1);
                                          if (recoveredValue416 > 0) {
                                             com.spire.presentation.packages.sprzlr recoveredValue417 = (com.spire.presentation.packages.sprzlr)(recoveredValue413);
                                             recoveredValue335 = recoveredValue417;
                                             continue looprecoveredValue336;
                                          } else {
                                             int recoveredValue418 = (recoveredValue338 - recoveredValue237);
                                             int recoveredValue419 = recoveredValue337 + (1);
                                             int recoveredValue420 = recoveredValue418;
                                             int recoveredValue421 = (int)(recoveredValue419);
                                             int recoveredValue422 = (int)(recoveredValue420);
                                             com.spire.presentation.packages.sprzlr recoveredValue423 = (com.spire.presentation.packages.sprzlr)(recoveredValue413);
                                             int recoveredValue424 = (int)(recoveredValue418);
                                             recoveredValue337 = recoveredValue421;
                                             recoveredValue338 = recoveredValue422;
                                             recoveredValue339 = recoveredValue423;
                                             recoveredValue340 = recoveredValue424;
                                             continue looprecoveredValue341;
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue425 = (recoveredValue237 + 1);
                              com.spire.presentation.packages.sprzlr recoveredValue426 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue23), (int)(recoveredValue425), (double)(recoveredValue27), (double)(arg3));
                              com.spire.presentation.packages.sprzlr recoveredValue427 = recoveredValue426;
                              double recoveredValue428 = ((com.spire.presentation.packages.sprzlr)(recoveredValue426)).spr_u222B__u00AC_();
                              double recoveredValue429 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                              int recoveredValue430 = (recoveredValue428 < recoveredValue429 ? -1 : recoveredValue428 == recoveredValue429 ? 0 : 1);
                              if (recoveredValue430 > 0) {
                                 com.spire.presentation.packages.sprzlr recoveredValue431 = (com.spire.presentation.packages.sprzlr)(recoveredValue427);
                                 recoveredValue235 = recoveredValue431;
                                 continue looprecoveredValue236;
                              } else {
                                 int recoveredValue432 = recoveredValue238 + (-1);
                                 int recoveredValue433 = recoveredValue237 + (1);
                                 int recoveredValue434 = (int)(recoveredValue433);
                                 int recoveredValue435 = (int)(recoveredValue432);
                                 com.spire.presentation.packages.sprzlr recoveredValue436 = (com.spire.presentation.packages.sprzlr)(recoveredValue427);
                                 int recoveredValue437 = (int)(recoveredValue432);
                                 recoveredValue237 = recoveredValue434;
                                 recoveredValue238 = recoveredValue435;
                                 recoveredValue239 = recoveredValue436;
                                 recoveredValue240 = recoveredValue437;
                                 continue looprecoveredValue241;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               java.util.Iterator recoveredValue438 = ((java.lang.Iterable)(arg0)).iterator();
               java.util.Iterator recoveredValue439 = recoveredValue438;
               java.util.Iterator recoveredValue440 = (java.util.Iterator)(recoveredValue438);
               looprecoveredValue441: while (true) {
                  boolean recoveredValue442 = ((java.util.Iterator)(recoveredValue440)).hasNext();
                  if ((recoveredValue442 ? 1 : 0) == 0) {
                     double recoveredValue443 = (arg2 * recoveredValue7);
                     double recoveredValue444 = recoveredValue443;
                     com.spire.presentation.packages.sprzlr recoveredValue445 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue23), (int)(recoveredValue24), (double)(recoveredValue444), (double)(arg3));
                     com.spire.presentation.packages.sprzlr recoveredValue446 = recoveredValue445;
                     com.spire.presentation.packages.sprdjr recoveredValue447 = this.spr_u2506__u253C_();
                     boolean recoveredValue448 = ((com.spire.presentation.packages.sprdjr)(recoveredValue447)).spr_u233B__u253C_();
                     if ((recoveredValue448 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzlr recoveredValue449 = (com.spire.presentation.packages.sprzlr)(recoveredValue446);
                        looprecoveredValue450: while (true) {
                           int recoveredValue451 = (int)(recoveredValue23);
                           int recoveredValue452 = (int)(recoveredValue22);
                           com.spire.presentation.packages.sprzlr recoveredValue453 = (com.spire.presentation.packages.sprzlr)(recoveredValue449);
                           int recoveredValue454 = (int)(recoveredValue22);
                           looprecoveredValue455: while (true) {
                              if (recoveredValue454 <= 0) {
                                 com.spire.presentation.packages.sprzlr recoveredValue456 = (com.spire.presentation.packages.sprzlr)(recoveredValue453);
                                 looprecoveredValue457: while (true) {
                                    int recoveredValue458 = (int)(recoveredValue24);
                                    int recoveredValue459 = (int)(recoveredValue452);
                                    com.spire.presentation.packages.sprzlr recoveredValue460 = (com.spire.presentation.packages.sprzlr)(recoveredValue456);
                                    int recoveredValue461 = (int)(recoveredValue452);
                                    looprecoveredValue462: while (true) {
                                       if (recoveredValue461 <= 0) {
                                          if (recoveredValue459 <= 0) {
                                             int recoveredValue463 = (int)(recoveredValue451);
                                             int recoveredValue464 = (int)(recoveredValue458);
                                             double recoveredValue465 = (double)(recoveredValue7);
                                             int recoveredValue466 = (int)(recoveredValue459);
                                             recoveredValue5 = recoveredValue463;
                                             recoveredValue6 = recoveredValue464;
                                             recoveredValue7 = recoveredValue465;
                                             recoveredValue8 = recoveredValue466;
                                             continue looprecoveredValue9;
                                          } else {
                                             int recoveredValue467 = (recoveredValue458 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue468 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue451), (int)(recoveredValue467), (double)(recoveredValue444), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue469 = recoveredValue468;
                                             int recoveredValue470 = (recoveredValue451 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue471 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue470), (int)(recoveredValue458), (double)(recoveredValue444), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue472 = recoveredValue471;
                                             double recoveredValue473 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue474 = ((com.spire.presentation.packages.sprzlr)(recoveredValue472)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue475 = (recoveredValue473 / recoveredValue474);
                                             double recoveredValue476 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             double recoveredValue477 = ((com.spire.presentation.packages.sprzlr)(recoveredValue472)).spr_u222B__u00AC_();
                                             double recoveredValue478 = (recoveredValue476 / recoveredValue477);
                                             double recoveredValue479 = java.lang.Math.min((double)(recoveredValue475), (double)(recoveredValue478));
                                             double recoveredValue480 = recoveredValue479;
                                             double recoveredValue481 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue482 = ((com.spire.presentation.packages.sprzlr)(recoveredValue469)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue483 = (recoveredValue481 / recoveredValue482);
                                             double recoveredValue484 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             double recoveredValue485 = ((com.spire.presentation.packages.sprzlr)(recoveredValue469)).spr_u222B__u00AC_();
                                             double recoveredValue486 = (recoveredValue484 / recoveredValue485);
                                             double recoveredValue487 = java.lang.Math.min((double)(recoveredValue483), (double)(recoveredValue486));
                                             double recoveredValue488 = recoveredValue487;
                                             double recoveredValue489 = java.lang.Math.max((double)(recoveredValue480), (double)(recoveredValue488));
                                             double recoveredValue490 = (recoveredValue7 * recoveredValue489);
                                             double recoveredValue491 = recoveredValue490;
                                             int recoveredValue492 = (int)(recoveredValue451);
                                             int recoveredValue493 = (int)(recoveredValue458);
                                             double recoveredValue494 = (double)(recoveredValue491);
                                             int recoveredValue495 = (int)(recoveredValue459);
                                             recoveredValue5 = recoveredValue492;
                                             recoveredValue6 = recoveredValue493;
                                             recoveredValue7 = recoveredValue494;
                                             recoveredValue8 = recoveredValue495;
                                             continue looprecoveredValue9;
                                          }
                                       } else {
                                          double recoveredValue496 = ((com.spire.presentation.packages.sprzlr)(recoveredValue460)).spr_u222B__u00AC_();
                                          double recoveredValue497 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                          int recoveredValue498 = (recoveredValue496 < recoveredValue497 ? -1 : recoveredValue496 == recoveredValue497 ? 0 : 1);
                                          if (recoveredValue498 > 0) {
                                             if (recoveredValue459 <= 0) {
                                                int recoveredValue499 = (int)(recoveredValue451);
                                                int recoveredValue500 = (int)(recoveredValue458);
                                                double recoveredValue501 = (double)(recoveredValue7);
                                                int recoveredValue502 = (int)(recoveredValue459);
                                                recoveredValue5 = recoveredValue499;
                                                recoveredValue6 = recoveredValue500;
                                                recoveredValue7 = recoveredValue501;
                                                recoveredValue8 = recoveredValue502;
                                                continue looprecoveredValue9;
                                             } else {
                                                int recoveredValue503 = (recoveredValue458 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue504 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue451), (int)(recoveredValue503), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue505 = recoveredValue504;
                                                int recoveredValue506 = (recoveredValue451 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue507 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue506), (int)(recoveredValue458), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue508 = recoveredValue507;
                                                double recoveredValue509 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue510 = ((com.spire.presentation.packages.sprzlr)(recoveredValue508)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue511 = (recoveredValue509 / recoveredValue510);
                                                double recoveredValue512 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                double recoveredValue513 = ((com.spire.presentation.packages.sprzlr)(recoveredValue508)).spr_u222B__u00AC_();
                                                double recoveredValue514 = (recoveredValue512 / recoveredValue513);
                                                double recoveredValue515 = java.lang.Math.min((double)(recoveredValue511), (double)(recoveredValue514));
                                                double recoveredValue516 = recoveredValue515;
                                                double recoveredValue517 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue518 = ((com.spire.presentation.packages.sprzlr)(recoveredValue505)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue519 = (recoveredValue517 / recoveredValue518);
                                                double recoveredValue520 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                double recoveredValue521 = ((com.spire.presentation.packages.sprzlr)(recoveredValue505)).spr_u222B__u00AC_();
                                                double recoveredValue522 = (recoveredValue520 / recoveredValue521);
                                                double recoveredValue523 = java.lang.Math.min((double)(recoveredValue519), (double)(recoveredValue522));
                                                double recoveredValue524 = recoveredValue523;
                                                double recoveredValue525 = java.lang.Math.max((double)(recoveredValue516), (double)(recoveredValue524));
                                                double recoveredValue526 = (recoveredValue7 * recoveredValue525);
                                                double recoveredValue527 = recoveredValue526;
                                                int recoveredValue528 = (int)(recoveredValue451);
                                                int recoveredValue529 = (int)(recoveredValue458);
                                                double recoveredValue530 = (double)(recoveredValue527);
                                                int recoveredValue531 = (int)(recoveredValue459);
                                                recoveredValue5 = recoveredValue528;
                                                recoveredValue6 = recoveredValue529;
                                                recoveredValue7 = recoveredValue530;
                                                recoveredValue8 = recoveredValue531;
                                                continue looprecoveredValue9;
                                             }
                                          } else {
                                             int recoveredValue532 = (recoveredValue458 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue533 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue451), (int)(recoveredValue532), (double)(recoveredValue444), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue534 = recoveredValue533;
                                             double recoveredValue535 = ((com.spire.presentation.packages.sprzlr)(recoveredValue533)).spr_u222B__u00AC_();
                                             double recoveredValue536 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             int recoveredValue537 = (recoveredValue535 < recoveredValue536 ? -1 : recoveredValue535 == recoveredValue536 ? 0 : 1);
                                             if (recoveredValue537 > 0) {
                                                com.spire.presentation.packages.sprzlr recoveredValue538 = (com.spire.presentation.packages.sprzlr)(recoveredValue534);
                                                recoveredValue456 = recoveredValue538;
                                                continue looprecoveredValue457;
                                             } else {
                                                int recoveredValue539 = (recoveredValue459 - recoveredValue451);
                                                int recoveredValue540 = recoveredValue458 + (1);
                                                int recoveredValue541 = recoveredValue539;
                                                int recoveredValue542 = (int)(recoveredValue540);
                                                int recoveredValue543 = (int)(recoveredValue541);
                                                com.spire.presentation.packages.sprzlr recoveredValue544 = (com.spire.presentation.packages.sprzlr)(recoveredValue534);
                                                int recoveredValue545 = (int)(recoveredValue539);
                                                recoveredValue458 = recoveredValue542;
                                                recoveredValue459 = recoveredValue543;
                                                recoveredValue460 = recoveredValue544;
                                                recoveredValue461 = recoveredValue545;
                                                continue looprecoveredValue462;
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 double recoveredValue546 = ((com.spire.presentation.packages.sprzlr)(recoveredValue453)).spr_u2525__uFEFF__u2014_();
                                 double recoveredValue547 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                 int recoveredValue548 = (recoveredValue546 < recoveredValue547 ? -1 : recoveredValue546 == recoveredValue547 ? 0 : 1);
                                 if (recoveredValue548 > 0) {
                                    com.spire.presentation.packages.sprzlr recoveredValue549 = (com.spire.presentation.packages.sprzlr)(recoveredValue453);
                                    looprecoveredValue550: while (true) {
                                       int recoveredValue551 = (int)(recoveredValue24);
                                       int recoveredValue552 = (int)(recoveredValue452);
                                       com.spire.presentation.packages.sprzlr recoveredValue553 = (com.spire.presentation.packages.sprzlr)(recoveredValue549);
                                       int recoveredValue554 = (int)(recoveredValue452);
                                       looprecoveredValue555: while (true) {
                                          if (recoveredValue554 <= 0) {
                                             if (recoveredValue552 <= 0) {
                                                int recoveredValue556 = (int)(recoveredValue451);
                                                int recoveredValue557 = (int)(recoveredValue551);
                                                double recoveredValue558 = (double)(recoveredValue7);
                                                int recoveredValue559 = (int)(recoveredValue552);
                                                recoveredValue5 = recoveredValue556;
                                                recoveredValue6 = recoveredValue557;
                                                recoveredValue7 = recoveredValue558;
                                                recoveredValue8 = recoveredValue559;
                                                continue looprecoveredValue9;
                                             } else {
                                                int recoveredValue560 = (recoveredValue551 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue561 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue451), (int)(recoveredValue560), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue562 = recoveredValue561;
                                                int recoveredValue563 = (recoveredValue451 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue564 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue563), (int)(recoveredValue551), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue565 = recoveredValue564;
                                                double recoveredValue566 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue567 = ((com.spire.presentation.packages.sprzlr)(recoveredValue565)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue568 = (recoveredValue566 / recoveredValue567);
                                                double recoveredValue569 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                double recoveredValue570 = ((com.spire.presentation.packages.sprzlr)(recoveredValue565)).spr_u222B__u00AC_();
                                                double recoveredValue571 = (recoveredValue569 / recoveredValue570);
                                                double recoveredValue572 = java.lang.Math.min((double)(recoveredValue568), (double)(recoveredValue571));
                                                double recoveredValue573 = recoveredValue572;
                                                double recoveredValue574 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue575 = ((com.spire.presentation.packages.sprzlr)(recoveredValue562)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue576 = (recoveredValue574 / recoveredValue575);
                                                double recoveredValue577 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                double recoveredValue578 = ((com.spire.presentation.packages.sprzlr)(recoveredValue562)).spr_u222B__u00AC_();
                                                double recoveredValue579 = (recoveredValue577 / recoveredValue578);
                                                double recoveredValue580 = java.lang.Math.min((double)(recoveredValue576), (double)(recoveredValue579));
                                                double recoveredValue581 = recoveredValue580;
                                                double recoveredValue582 = java.lang.Math.max((double)(recoveredValue573), (double)(recoveredValue581));
                                                double recoveredValue583 = (recoveredValue7 * recoveredValue582);
                                                double recoveredValue584 = recoveredValue583;
                                                int recoveredValue585 = (int)(recoveredValue451);
                                                int recoveredValue586 = (int)(recoveredValue551);
                                                double recoveredValue587 = (double)(recoveredValue584);
                                                int recoveredValue588 = (int)(recoveredValue552);
                                                recoveredValue5 = recoveredValue585;
                                                recoveredValue6 = recoveredValue586;
                                                recoveredValue7 = recoveredValue587;
                                                recoveredValue8 = recoveredValue588;
                                                continue looprecoveredValue9;
                                             }
                                          } else {
                                             double recoveredValue589 = ((com.spire.presentation.packages.sprzlr)(recoveredValue553)).spr_u222B__u00AC_();
                                             double recoveredValue590 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             int recoveredValue591 = (recoveredValue589 < recoveredValue590 ? -1 : recoveredValue589 == recoveredValue590 ? 0 : 1);
                                             if (recoveredValue591 > 0) {
                                                if (recoveredValue552 <= 0) {
                                                   int recoveredValue592 = (int)(recoveredValue451);
                                                   int recoveredValue593 = (int)(recoveredValue551);
                                                   double recoveredValue594 = (double)(recoveredValue7);
                                                   int recoveredValue595 = (int)(recoveredValue552);
                                                   recoveredValue5 = recoveredValue592;
                                                   recoveredValue6 = recoveredValue593;
                                                   recoveredValue7 = recoveredValue594;
                                                   recoveredValue8 = recoveredValue595;
                                                   continue looprecoveredValue9;
                                                } else {
                                                   int recoveredValue596 = (recoveredValue551 + 1);
                                                   com.spire.presentation.packages.sprzlr recoveredValue597 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue451), (int)(recoveredValue596), (double)(recoveredValue444), (double)(arg3));
                                                   com.spire.presentation.packages.sprzlr recoveredValue598 = recoveredValue597;
                                                   int recoveredValue599 = (recoveredValue451 + 1);
                                                   com.spire.presentation.packages.sprzlr recoveredValue600 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue599), (int)(recoveredValue551), (double)(recoveredValue444), (double)(arg3));
                                                   com.spire.presentation.packages.sprzlr recoveredValue601 = recoveredValue600;
                                                   double recoveredValue602 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue603 = ((com.spire.presentation.packages.sprzlr)(recoveredValue601)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue604 = (recoveredValue602 / recoveredValue603);
                                                   double recoveredValue605 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                   double recoveredValue606 = ((com.spire.presentation.packages.sprzlr)(recoveredValue601)).spr_u222B__u00AC_();
                                                   double recoveredValue607 = (recoveredValue605 / recoveredValue606);
                                                   double recoveredValue608 = java.lang.Math.min((double)(recoveredValue604), (double)(recoveredValue607));
                                                   double recoveredValue609 = recoveredValue608;
                                                   double recoveredValue610 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue611 = ((com.spire.presentation.packages.sprzlr)(recoveredValue598)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue612 = (recoveredValue610 / recoveredValue611);
                                                   double recoveredValue613 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                   double recoveredValue614 = ((com.spire.presentation.packages.sprzlr)(recoveredValue598)).spr_u222B__u00AC_();
                                                   double recoveredValue615 = (recoveredValue613 / recoveredValue614);
                                                   double recoveredValue616 = java.lang.Math.min((double)(recoveredValue612), (double)(recoveredValue615));
                                                   double recoveredValue617 = recoveredValue616;
                                                   double recoveredValue618 = java.lang.Math.max((double)(recoveredValue609), (double)(recoveredValue617));
                                                   double recoveredValue619 = (recoveredValue7 * recoveredValue618);
                                                   double recoveredValue620 = recoveredValue619;
                                                   int recoveredValue621 = (int)(recoveredValue451);
                                                   int recoveredValue622 = (int)(recoveredValue551);
                                                   double recoveredValue623 = (double)(recoveredValue620);
                                                   int recoveredValue624 = (int)(recoveredValue552);
                                                   recoveredValue5 = recoveredValue621;
                                                   recoveredValue6 = recoveredValue622;
                                                   recoveredValue7 = recoveredValue623;
                                                   recoveredValue8 = recoveredValue624;
                                                   continue looprecoveredValue9;
                                                }
                                             } else {
                                                int recoveredValue625 = (recoveredValue551 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue626 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue451), (int)(recoveredValue625), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue627 = recoveredValue626;
                                                double recoveredValue628 = ((com.spire.presentation.packages.sprzlr)(recoveredValue626)).spr_u222B__u00AC_();
                                                double recoveredValue629 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                int recoveredValue630 = (recoveredValue628 < recoveredValue629 ? -1 : recoveredValue628 == recoveredValue629 ? 0 : 1);
                                                if (recoveredValue630 > 0) {
                                                   com.spire.presentation.packages.sprzlr recoveredValue631 = (com.spire.presentation.packages.sprzlr)(recoveredValue627);
                                                   recoveredValue549 = recoveredValue631;
                                                   continue looprecoveredValue550;
                                                } else {
                                                   int recoveredValue632 = (recoveredValue552 - recoveredValue451);
                                                   int recoveredValue633 = recoveredValue551 + (1);
                                                   int recoveredValue634 = recoveredValue632;
                                                   int recoveredValue635 = (int)(recoveredValue633);
                                                   int recoveredValue636 = (int)(recoveredValue634);
                                                   com.spire.presentation.packages.sprzlr recoveredValue637 = (com.spire.presentation.packages.sprzlr)(recoveredValue627);
                                                   int recoveredValue638 = (int)(recoveredValue632);
                                                   recoveredValue551 = recoveredValue635;
                                                   recoveredValue552 = recoveredValue636;
                                                   recoveredValue553 = recoveredValue637;
                                                   recoveredValue554 = recoveredValue638;
                                                   continue looprecoveredValue555;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue639 = (recoveredValue451 + 1);
                                    com.spire.presentation.packages.sprzlr recoveredValue640 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue639), (int)(recoveredValue24), (double)(recoveredValue444), (double)(arg3));
                                    com.spire.presentation.packages.sprzlr recoveredValue641 = recoveredValue640;
                                    double recoveredValue642 = ((com.spire.presentation.packages.sprzlr)(recoveredValue640)).spr_u2525__uFEFF__u2014_();
                                    double recoveredValue643 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                    int recoveredValue644 = (recoveredValue642 < recoveredValue643 ? -1 : recoveredValue642 == recoveredValue643 ? 0 : 1);
                                    if (recoveredValue644 > 0) {
                                       com.spire.presentation.packages.sprzlr recoveredValue645 = (com.spire.presentation.packages.sprzlr)(recoveredValue641);
                                       recoveredValue449 = recoveredValue645;
                                       continue looprecoveredValue450;
                                    } else {
                                       int recoveredValue646 = recoveredValue452 + (-1);
                                       int recoveredValue647 = recoveredValue451 + (1);
                                       int recoveredValue648 = (int)(recoveredValue647);
                                       int recoveredValue649 = (int)(recoveredValue646);
                                       com.spire.presentation.packages.sprzlr recoveredValue650 = (com.spire.presentation.packages.sprzlr)(recoveredValue641);
                                       int recoveredValue651 = (int)(recoveredValue646);
                                       recoveredValue451 = recoveredValue648;
                                       recoveredValue452 = recoveredValue649;
                                       recoveredValue453 = recoveredValue650;
                                       recoveredValue454 = recoveredValue651;
                                       continue looprecoveredValue455;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprzlr recoveredValue652 = (com.spire.presentation.packages.sprzlr)(recoveredValue446);
                        looprecoveredValue653: while (true) {
                           int recoveredValue654 = (int)(recoveredValue24);
                           int recoveredValue655 = (int)(recoveredValue22);
                           com.spire.presentation.packages.sprzlr recoveredValue656 = (com.spire.presentation.packages.sprzlr)(recoveredValue652);
                           int recoveredValue657 = (int)(recoveredValue22);
                           looprecoveredValue658: while (true) {
                              if (recoveredValue657 <= 0) {
                                 com.spire.presentation.packages.sprzlr recoveredValue659 = (com.spire.presentation.packages.sprzlr)(recoveredValue656);
                                 looprecoveredValue660: while (true) {
                                    int recoveredValue661 = (int)(recoveredValue23);
                                    int recoveredValue662 = (int)(recoveredValue655);
                                    com.spire.presentation.packages.sprzlr recoveredValue663 = (com.spire.presentation.packages.sprzlr)(recoveredValue659);
                                    int recoveredValue664 = (int)(recoveredValue655);
                                    looprecoveredValue665: while (true) {
                                       if (recoveredValue664 <= 0) {
                                          if (recoveredValue662 <= 0) {
                                             int recoveredValue666 = (int)(recoveredValue661);
                                             int recoveredValue667 = (int)(recoveredValue654);
                                             double recoveredValue668 = (double)(recoveredValue7);
                                             int recoveredValue669 = (int)(recoveredValue662);
                                             recoveredValue5 = recoveredValue666;
                                             recoveredValue6 = recoveredValue667;
                                             recoveredValue7 = recoveredValue668;
                                             recoveredValue8 = recoveredValue669;
                                             continue looprecoveredValue9;
                                          } else {
                                             int recoveredValue670 = (recoveredValue654 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue671 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue661), (int)(recoveredValue670), (double)(recoveredValue444), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue672 = recoveredValue671;
                                             int recoveredValue673 = (recoveredValue661 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue674 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue673), (int)(recoveredValue654), (double)(recoveredValue444), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue675 = recoveredValue674;
                                             double recoveredValue676 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue677 = ((com.spire.presentation.packages.sprzlr)(recoveredValue675)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue678 = (recoveredValue676 / recoveredValue677);
                                             double recoveredValue679 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             double recoveredValue680 = ((com.spire.presentation.packages.sprzlr)(recoveredValue675)).spr_u222B__u00AC_();
                                             double recoveredValue681 = (recoveredValue679 / recoveredValue680);
                                             double recoveredValue682 = java.lang.Math.min((double)(recoveredValue678), (double)(recoveredValue681));
                                             double recoveredValue683 = recoveredValue682;
                                             double recoveredValue684 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue685 = ((com.spire.presentation.packages.sprzlr)(recoveredValue672)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue686 = (recoveredValue684 / recoveredValue685);
                                             double recoveredValue687 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                             double recoveredValue688 = ((com.spire.presentation.packages.sprzlr)(recoveredValue672)).spr_u222B__u00AC_();
                                             double recoveredValue689 = (recoveredValue687 / recoveredValue688);
                                             double recoveredValue690 = java.lang.Math.min((double)(recoveredValue686), (double)(recoveredValue689));
                                             double recoveredValue691 = recoveredValue690;
                                             double recoveredValue692 = java.lang.Math.max((double)(recoveredValue683), (double)(recoveredValue691));
                                             double recoveredValue693 = (recoveredValue7 * recoveredValue692);
                                             double recoveredValue694 = recoveredValue693;
                                             int recoveredValue695 = (int)(recoveredValue661);
                                             int recoveredValue696 = (int)(recoveredValue654);
                                             double recoveredValue697 = (double)(recoveredValue694);
                                             int recoveredValue698 = (int)(recoveredValue662);
                                             recoveredValue5 = recoveredValue695;
                                             recoveredValue6 = recoveredValue696;
                                             recoveredValue7 = recoveredValue697;
                                             recoveredValue8 = recoveredValue698;
                                             continue looprecoveredValue9;
                                          }
                                       } else {
                                          double recoveredValue699 = ((com.spire.presentation.packages.sprzlr)(recoveredValue663)).spr_u2525__uFEFF__u2014_();
                                          double recoveredValue700 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                          int recoveredValue701 = (recoveredValue699 < recoveredValue700 ? -1 : recoveredValue699 == recoveredValue700 ? 0 : 1);
                                          if (recoveredValue701 > 0) {
                                             if (recoveredValue662 <= 0) {
                                                int recoveredValue702 = (int)(recoveredValue661);
                                                int recoveredValue703 = (int)(recoveredValue654);
                                                double recoveredValue704 = (double)(recoveredValue7);
                                                int recoveredValue705 = (int)(recoveredValue662);
                                                recoveredValue5 = recoveredValue702;
                                                recoveredValue6 = recoveredValue703;
                                                recoveredValue7 = recoveredValue704;
                                                recoveredValue8 = recoveredValue705;
                                                continue looprecoveredValue9;
                                             } else {
                                                int recoveredValue706 = (recoveredValue654 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue707 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue661), (int)(recoveredValue706), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue708 = recoveredValue707;
                                                int recoveredValue709 = (recoveredValue661 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue710 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue709), (int)(recoveredValue654), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue711 = recoveredValue710;
                                                double recoveredValue712 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue713 = ((com.spire.presentation.packages.sprzlr)(recoveredValue711)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue714 = (recoveredValue712 / recoveredValue713);
                                                double recoveredValue715 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                double recoveredValue716 = ((com.spire.presentation.packages.sprzlr)(recoveredValue711)).spr_u222B__u00AC_();
                                                double recoveredValue717 = (recoveredValue715 / recoveredValue716);
                                                double recoveredValue718 = java.lang.Math.min((double)(recoveredValue714), (double)(recoveredValue717));
                                                double recoveredValue719 = recoveredValue718;
                                                double recoveredValue720 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue721 = ((com.spire.presentation.packages.sprzlr)(recoveredValue708)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue722 = (recoveredValue720 / recoveredValue721);
                                                double recoveredValue723 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                double recoveredValue724 = ((com.spire.presentation.packages.sprzlr)(recoveredValue708)).spr_u222B__u00AC_();
                                                double recoveredValue725 = (recoveredValue723 / recoveredValue724);
                                                double recoveredValue726 = java.lang.Math.min((double)(recoveredValue722), (double)(recoveredValue725));
                                                double recoveredValue727 = recoveredValue726;
                                                double recoveredValue728 = java.lang.Math.max((double)(recoveredValue719), (double)(recoveredValue727));
                                                double recoveredValue729 = (recoveredValue7 * recoveredValue728);
                                                double recoveredValue730 = recoveredValue729;
                                                int recoveredValue731 = (int)(recoveredValue661);
                                                int recoveredValue732 = (int)(recoveredValue654);
                                                double recoveredValue733 = (double)(recoveredValue730);
                                                int recoveredValue734 = (int)(recoveredValue662);
                                                recoveredValue5 = recoveredValue731;
                                                recoveredValue6 = recoveredValue732;
                                                recoveredValue7 = recoveredValue733;
                                                recoveredValue8 = recoveredValue734;
                                                continue looprecoveredValue9;
                                             }
                                          } else {
                                             int recoveredValue735 = (recoveredValue661 + 1);
                                             com.spire.presentation.packages.sprzlr recoveredValue736 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue735), (int)(recoveredValue654), (double)(recoveredValue444), (double)(arg3));
                                             com.spire.presentation.packages.sprzlr recoveredValue737 = recoveredValue736;
                                             double recoveredValue738 = ((com.spire.presentation.packages.sprzlr)(recoveredValue736)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue739 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             int recoveredValue740 = (recoveredValue738 < recoveredValue739 ? -1 : recoveredValue738 == recoveredValue739 ? 0 : 1);
                                             if (recoveredValue740 > 0) {
                                                com.spire.presentation.packages.sprzlr recoveredValue741 = (com.spire.presentation.packages.sprzlr)(recoveredValue737);
                                                recoveredValue659 = recoveredValue741;
                                                continue looprecoveredValue660;
                                             } else {
                                                int recoveredValue742 = (recoveredValue662 - recoveredValue654);
                                                int recoveredValue743 = recoveredValue661 + (1);
                                                int recoveredValue744 = recoveredValue742;
                                                int recoveredValue745 = (int)(recoveredValue743);
                                                int recoveredValue746 = (int)(recoveredValue744);
                                                com.spire.presentation.packages.sprzlr recoveredValue747 = (com.spire.presentation.packages.sprzlr)(recoveredValue737);
                                                int recoveredValue748 = (int)(recoveredValue742);
                                                recoveredValue661 = recoveredValue745;
                                                recoveredValue662 = recoveredValue746;
                                                recoveredValue663 = recoveredValue747;
                                                recoveredValue664 = recoveredValue748;
                                                continue looprecoveredValue665;
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 double recoveredValue749 = ((com.spire.presentation.packages.sprzlr)(recoveredValue656)).spr_u222B__u00AC_();
                                 double recoveredValue750 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                 int recoveredValue751 = (recoveredValue749 < recoveredValue750 ? -1 : recoveredValue749 == recoveredValue750 ? 0 : 1);
                                 if (recoveredValue751 > 0) {
                                    com.spire.presentation.packages.sprzlr recoveredValue752 = (com.spire.presentation.packages.sprzlr)(recoveredValue656);
                                    looprecoveredValue753: while (true) {
                                       int recoveredValue754 = (int)(recoveredValue23);
                                       int recoveredValue755 = (int)(recoveredValue655);
                                       com.spire.presentation.packages.sprzlr recoveredValue756 = (com.spire.presentation.packages.sprzlr)(recoveredValue752);
                                       int recoveredValue757 = (int)(recoveredValue655);
                                       looprecoveredValue758: while (true) {
                                          if (recoveredValue757 <= 0) {
                                             if (recoveredValue755 <= 0) {
                                                int recoveredValue759 = (int)(recoveredValue754);
                                                int recoveredValue760 = (int)(recoveredValue654);
                                                double recoveredValue761 = (double)(recoveredValue7);
                                                int recoveredValue762 = (int)(recoveredValue755);
                                                recoveredValue5 = recoveredValue759;
                                                recoveredValue6 = recoveredValue760;
                                                recoveredValue7 = recoveredValue761;
                                                recoveredValue8 = recoveredValue762;
                                                continue looprecoveredValue9;
                                             } else {
                                                int recoveredValue763 = (recoveredValue654 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue764 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue754), (int)(recoveredValue763), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue765 = recoveredValue764;
                                                int recoveredValue766 = (recoveredValue754 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue767 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue766), (int)(recoveredValue654), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue768 = recoveredValue767;
                                                double recoveredValue769 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue770 = ((com.spire.presentation.packages.sprzlr)(recoveredValue768)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue771 = (recoveredValue769 / recoveredValue770);
                                                double recoveredValue772 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                double recoveredValue773 = ((com.spire.presentation.packages.sprzlr)(recoveredValue768)).spr_u222B__u00AC_();
                                                double recoveredValue774 = (recoveredValue772 / recoveredValue773);
                                                double recoveredValue775 = java.lang.Math.min((double)(recoveredValue771), (double)(recoveredValue774));
                                                double recoveredValue776 = recoveredValue775;
                                                double recoveredValue777 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue778 = ((com.spire.presentation.packages.sprzlr)(recoveredValue765)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue779 = (recoveredValue777 / recoveredValue778);
                                                double recoveredValue780 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                double recoveredValue781 = ((com.spire.presentation.packages.sprzlr)(recoveredValue765)).spr_u222B__u00AC_();
                                                double recoveredValue782 = (recoveredValue780 / recoveredValue781);
                                                double recoveredValue783 = java.lang.Math.min((double)(recoveredValue779), (double)(recoveredValue782));
                                                double recoveredValue784 = recoveredValue783;
                                                double recoveredValue785 = java.lang.Math.max((double)(recoveredValue776), (double)(recoveredValue784));
                                                double recoveredValue786 = (recoveredValue7 * recoveredValue785);
                                                double recoveredValue787 = recoveredValue786;
                                                int recoveredValue788 = (int)(recoveredValue754);
                                                int recoveredValue789 = (int)(recoveredValue654);
                                                double recoveredValue790 = (double)(recoveredValue787);
                                                int recoveredValue791 = (int)(recoveredValue755);
                                                recoveredValue5 = recoveredValue788;
                                                recoveredValue6 = recoveredValue789;
                                                recoveredValue7 = recoveredValue790;
                                                recoveredValue8 = recoveredValue791;
                                                continue looprecoveredValue9;
                                             }
                                          } else {
                                             double recoveredValue792 = ((com.spire.presentation.packages.sprzlr)(recoveredValue756)).spr_u2525__uFEFF__u2014_();
                                             double recoveredValue793 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                             int recoveredValue794 = (recoveredValue792 < recoveredValue793 ? -1 : recoveredValue792 == recoveredValue793 ? 0 : 1);
                                             if (recoveredValue794 > 0) {
                                                if (recoveredValue755 <= 0) {
                                                   int recoveredValue795 = (int)(recoveredValue754);
                                                   int recoveredValue796 = (int)(recoveredValue654);
                                                   double recoveredValue797 = (double)(recoveredValue7);
                                                   int recoveredValue798 = (int)(recoveredValue755);
                                                   recoveredValue5 = recoveredValue795;
                                                   recoveredValue6 = recoveredValue796;
                                                   recoveredValue7 = recoveredValue797;
                                                   recoveredValue8 = recoveredValue798;
                                                   continue looprecoveredValue9;
                                                } else {
                                                   int recoveredValue799 = (recoveredValue654 + 1);
                                                   com.spire.presentation.packages.sprzlr recoveredValue800 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue754), (int)(recoveredValue799), (double)(recoveredValue444), (double)(arg3));
                                                   com.spire.presentation.packages.sprzlr recoveredValue801 = recoveredValue800;
                                                   int recoveredValue802 = (recoveredValue754 + 1);
                                                   com.spire.presentation.packages.sprzlr recoveredValue803 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue802), (int)(recoveredValue654), (double)(recoveredValue444), (double)(arg3));
                                                   com.spire.presentation.packages.sprzlr recoveredValue804 = recoveredValue803;
                                                   double recoveredValue805 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue806 = ((com.spire.presentation.packages.sprzlr)(recoveredValue804)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue807 = (recoveredValue805 / recoveredValue806);
                                                   double recoveredValue808 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                   double recoveredValue809 = ((com.spire.presentation.packages.sprzlr)(recoveredValue804)).spr_u222B__u00AC_();
                                                   double recoveredValue810 = (recoveredValue808 / recoveredValue809);
                                                   double recoveredValue811 = java.lang.Math.min((double)(recoveredValue807), (double)(recoveredValue810));
                                                   double recoveredValue812 = recoveredValue811;
                                                   double recoveredValue813 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue814 = ((com.spire.presentation.packages.sprzlr)(recoveredValue801)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue815 = (recoveredValue813 / recoveredValue814);
                                                   double recoveredValue816 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                                   double recoveredValue817 = ((com.spire.presentation.packages.sprzlr)(recoveredValue801)).spr_u222B__u00AC_();
                                                   double recoveredValue818 = (recoveredValue816 / recoveredValue817);
                                                   double recoveredValue819 = java.lang.Math.min((double)(recoveredValue815), (double)(recoveredValue818));
                                                   double recoveredValue820 = recoveredValue819;
                                                   double recoveredValue821 = java.lang.Math.max((double)(recoveredValue812), (double)(recoveredValue820));
                                                   double recoveredValue822 = (recoveredValue7 * recoveredValue821);
                                                   double recoveredValue823 = recoveredValue822;
                                                   int recoveredValue824 = (int)(recoveredValue754);
                                                   int recoveredValue825 = (int)(recoveredValue654);
                                                   double recoveredValue826 = (double)(recoveredValue823);
                                                   int recoveredValue827 = (int)(recoveredValue755);
                                                   recoveredValue5 = recoveredValue824;
                                                   recoveredValue6 = recoveredValue825;
                                                   recoveredValue7 = recoveredValue826;
                                                   recoveredValue8 = recoveredValue827;
                                                   continue looprecoveredValue9;
                                                }
                                             } else {
                                                int recoveredValue828 = (recoveredValue754 + 1);
                                                com.spire.presentation.packages.sprzlr recoveredValue829 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue828), (int)(recoveredValue654), (double)(recoveredValue444), (double)(arg3));
                                                com.spire.presentation.packages.sprzlr recoveredValue830 = recoveredValue829;
                                                double recoveredValue831 = ((com.spire.presentation.packages.sprzlr)(recoveredValue829)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue832 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
                                                int recoveredValue833 = (recoveredValue831 < recoveredValue832 ? -1 : recoveredValue831 == recoveredValue832 ? 0 : 1);
                                                if (recoveredValue833 > 0) {
                                                   com.spire.presentation.packages.sprzlr recoveredValue834 = (com.spire.presentation.packages.sprzlr)(recoveredValue830);
                                                   recoveredValue752 = recoveredValue834;
                                                   continue looprecoveredValue753;
                                                } else {
                                                   int recoveredValue835 = (recoveredValue755 - recoveredValue654);
                                                   int recoveredValue836 = recoveredValue754 + (1);
                                                   int recoveredValue837 = recoveredValue835;
                                                   int recoveredValue838 = (int)(recoveredValue836);
                                                   int recoveredValue839 = (int)(recoveredValue837);
                                                   com.spire.presentation.packages.sprzlr recoveredValue840 = (com.spire.presentation.packages.sprzlr)(recoveredValue830);
                                                   int recoveredValue841 = (int)(recoveredValue835);
                                                   recoveredValue754 = recoveredValue838;
                                                   recoveredValue755 = recoveredValue839;
                                                   recoveredValue756 = recoveredValue840;
                                                   recoveredValue757 = recoveredValue841;
                                                   continue looprecoveredValue758;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue842 = (recoveredValue654 + 1);
                                    com.spire.presentation.packages.sprzlr recoveredValue843 = this.spr_u250E__u253C_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprypr>)(arg0), (int)(recoveredValue23), (int)(recoveredValue842), (double)(recoveredValue444), (double)(arg3));
                                    com.spire.presentation.packages.sprzlr recoveredValue844 = recoveredValue843;
                                    double recoveredValue845 = ((com.spire.presentation.packages.sprzlr)(recoveredValue843)).spr_u222B__u00AC_();
                                    double recoveredValue846 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
                                    int recoveredValue847 = (recoveredValue845 < recoveredValue846 ? -1 : recoveredValue845 == recoveredValue846 ? 0 : 1);
                                    if (recoveredValue847 > 0) {
                                       com.spire.presentation.packages.sprzlr recoveredValue848 = (com.spire.presentation.packages.sprzlr)(recoveredValue844);
                                       recoveredValue652 = recoveredValue848;
                                       continue looprecoveredValue653;
                                    } else {
                                       int recoveredValue849 = recoveredValue655 + (-1);
                                       int recoveredValue850 = recoveredValue654 + (1);
                                       int recoveredValue851 = (int)(recoveredValue850);
                                       int recoveredValue852 = (int)(recoveredValue849);
                                       com.spire.presentation.packages.sprzlr recoveredValue853 = (com.spire.presentation.packages.sprzlr)(recoveredValue844);
                                       int recoveredValue854 = (int)(recoveredValue849);
                                       recoveredValue654 = recoveredValue851;
                                       recoveredValue655 = recoveredValue852;
                                       recoveredValue656 = recoveredValue853;
                                       recoveredValue657 = recoveredValue854;
                                       continue looprecoveredValue658;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue855 = ((java.util.Iterator)(recoveredValue439)).next();
                     com.spire.presentation.packages.sprypr recoveredValue856 = (com.spire.presentation.packages.sprypr)((java.lang.Object)(recoveredValue855));
                     com.spire.presentation.packages.sprypr recoveredValue857 = recoveredValue856;
                     ((com.spire.presentation.packages.sprypr)(recoveredValue857)).spr_u25A8__u00A9_((double)(recoveredValue7));
                     java.util.Iterator recoveredValue858 = (java.util.Iterator)(recoveredValue439);
                     recoveredValue440 = recoveredValue858;
                     continue looprecoveredValue441;
                  }
               }
            }
         }
      }
   }
}
