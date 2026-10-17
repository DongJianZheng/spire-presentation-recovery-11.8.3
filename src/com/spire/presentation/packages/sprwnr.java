package com.spire.presentation.packages;

import java.util.Iterator;

public abstract class sprwnr extends spryqr {
   private sprwvn spr_u203C_;
   private sprmlr spr_u201D_;
   private sprljr spr_u2031_;

   public static sprgpr spr_u2022__u253D_/* $VF was: spr•┽ */(sprhor sprhor, sprwir sprwir, sprior sprior) {
      sprzlr sprzlrx;
      sprzlr sprzlrxx;
      sprzlr sprzlrxxx;
      double d0;
      double d1;
      sprzlr sprzlr;
      label30: {
         sprglr sprglr = sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */();
         sprzlrx = new sprzlr(sprglr.spr_uFE34__u00A9_/* $VF was: spr︴© */(), sprglr.spr_u2159__u253F_/* $VF was: spr⅙┿ */());
         sprzlrxx = new sprzlr(sprglr.spr_u232C__u253E_/* $VF was: spr⌬┾ */(), sprglr.spr_u258F__u253F_/* $VF was: spr▏┿ */());
         sprzlrxxx = new sprzlr(sprglr.spr_u2544__u253F_/* $VF was: spr╄┿ */(), sprglr.spr_u25A9__u253F_/* $VF was: spr▩┿ */());
         d0 = 0.0;
         d1 = 0.0;
         if (sprzlrxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() >= sprzlrxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
            if (sprwir.spr_u2540_/* $VF was: spr╀ */() == sprwir.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()) {
               d0 = (sprzlrxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprzlrx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / 2.0;
               if (sprglr.spr_u322E__u20DE__u253E_/* $VF was: spr㈮⃞┾ */(sprqrr.spr_u201D_) > 0.0 && d0 > sprzlrx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                  sprzlr = sprzlrxxx;
                  d0 = (sprzlrx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprglr.spr_u322E__u20DE__u253E_/* $VF was: spr㈮⃞┾ */(sprqrr.spr_u201D_)) / 2.0;
                  break label30;
               }
            } else if (sprwir.spr_u2540_/* $VF was: spr╀ */() == sprwir.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()) {
               d0 = sprzlrxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprzlrx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            }
         }

         sprzlr = sprzlrxxx;
      }

      if (sprzlr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() >= sprzlrxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
         if (sprior.spr_u2540_/* $VF was: spr╀ */() == sprior.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()) {
            d1 = (sprzlrxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprzlrx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / 2.0;
         } else if (sprior.spr_u2540_/* $VF was: spr╀ */() == sprior.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()) {
            d1 = sprzlrxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprzlrx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         }
      }

      return new sprgpr(d0, d1);
   }

   public abstract boolean spr_u2554__u253C_/* $VF was: spr╔┼ */(sprhor sprhor) throws Exception;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u21C6__u253C_/* $VF was: spr⇆┼ */(sprhor sprhor) {
      if (sprhor.spr_u2541__u253E_/* $VF was: spr╁┾ */() != null) {
         sprkhr sprkhr = new sprkhr();
         spryjr[] a;
         int i = (a = sprhor.spr_u2541__u253E_/* $VF was: spr╁┾ */().spr_u258B__u253E_/* $VF was: spr▋┾ */()).length;

         int ax;
         for (int j1 = ax = 0; j1 < i; j1 = ++ax) {
            spryjr spryjr;
            spryjr spryjrx = spryjr = a[ax];
            double axx = sprhor.spr_u2579__u253E_/* $VF was: spr╹┾ */(spryjr);
            double axxx = sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(spryjr.spr_u250B__u253E_/* $VF was: spr┋┾ */()) * axx;
            double d2 = sprhor.spr_u2242__u253E_/* $VF was: spr≂┾ */(spryjrx.spr_u250B__u253E_/* $VF was: spr┋┾ */()) * axx;
            if (spr_u222F__u253C_/* $VF was: spr∯┼ */(axxx, d2) && !spr_u2546__u253C_/* $VF was: spr╆┼ */(sprhor, spryjr.spr_u2583_/* $VF was: spr▃ */())) {
               sprmqr sprmqr = sprkhr.spr_u257C__u253D_/* $VF was: spr╼┽ */(sprhor, spryjr.spr_u2583_/* $VF was: spr▃ */());
               switch (sprqhr.spr_u201D_[spryjr.spr_u2328__u2513_/* $VF was: spr⌨┓ */().ordinal()]) {
                  case 1:

                     sprmqr.spr_u322C__u20DD__u253D_/* $VF was: spr㈬⃝┽ */(axxx);
                     break;
                  case 2:
                     sprmqr.spr_u257F__u253E_/* $VF was: spr╿┾ */(axxx);
                     break;
                  case 3:
                  case 4:
                  default:
                     sprmqr.spr_u258E__u250F_/* $VF was: spr▎┏ */(axxx);
               }

               int k = 0;
               int axxxx;
               if (sprhor.spr_u2510__u253E_/* $VF was: spr┐┾ */() != null && sprhor.spr_u2510__u253E_/* $VF was: spr┐┾ */().spr_u25D0__u253C_/* $VF was: spr◐┼ */() != null) {
                  for (int i1 = axxxx = 0; i1 < sprhor.spr_u2510__u253E_/* $VF was: spr┐┾ */().spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = ++axxxx) {
                     if (spryjr.spr_u2583_/* $VF was: spr▃ */() == sprhor.spr_u2510__u253E_/* $VF was: spr┐┾ */().spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u2534_/* $VF was: spr┴ */(axxxx).spr_u2026_
                        && Float.isInfinite(sprhor.spr_u2510__u253E_/* $VF was: spr┐┾ */().spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u2534_/* $VF was: spr┴ */(axxxx).spr_u2019_)) {
                        k = 1;
                     }
                  }
               }

               if (k != 0
                  && sprhor.spr_u2531__u2042_/* $VF was: spr┱⁂ */() != null
                  && sprhor.spr_u2531__u2042_/* $VF was: spr┱⁂ */().spr_u2242__u253E_/* $VF was: spr≂┾ */(spryjr.spr_u2583_/* $VF was: spr▃ */()) > 0.0
                  && sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */() != null
                  && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2582__u2520_/* $VF was: spr▂┠ */(), spremr.class) != null
                  && ((spremr)sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2582__u2520_/* $VF was: spr▂┠ */()).spr_u2122_ != null
                  && ((spremr)sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2582__u2520_/* $VF was: spr▂┠ */()).spr_u2122_.spr_u2042_ != null
                  && sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("~DaUkE}")
                     .equals(((spremr)sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2582__u2520_/* $VF was: spr▂┠ */()).spr_u2122_.spr_u2042_.spr_u2031_)) {
                  sprhor.spr_u232E__u253E_/* $VF was: spr⌮┾ */(
                     spryjr.spr_u2583_/* $VF was: spr▃ */(), sprhor.spr_u2531__u2042_/* $VF was: spr┱⁂ */().spr_u2242__u253E_/* $VF was: spr≂┾ */(spryjr.spr_u2583_/* $VF was: spr▃ */())
                  );
               } else {
                  sprhor.spr_u232E__u253E_/* $VF was: spr⌮┾ */(spryjr.spr_u2583_/* $VF was: spr▃ */(), sprmqr.spr_u2540_/* $VF was: spr╀ */());
               }
            }
         }
      }
   }

   public boolean spr_u2501__u253C_/* $VF was: spr━┼ */(sprrjr sprrjr) {
      return false;
   }

   public void spr_u2550__u253C_/* $VF was: spr═┼ */(sprhor sprhor, double d0) {
   }

   @Override
   public String toString() {
      String s = this.spr_u2121__u253C_/* $VF was: spr℡┼ */() != null ? this.spr_u2121__u253C_/* $VF was: spr℡┼ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() : "";
      return new StringBuilder().insert(0, this.getClass().getName()).append(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("V9V")).append(s).toString();
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "";
   }

   public void spr_u3180__u253C_/* $VF was: sprㆀ┼ */(sprhor sprhor) throws Exception {
   }

   public sprmlr spr_u2121__u253C_/* $VF was: spr℡┼ */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = this.spr_u2476__u253D_/* $VF was: spr⑶┽ */(sprmlr.class);
      }

      return this.spr_u201D_;
   }

   public boolean spr_u21C7__u253C_/* $VF was: spr⇇┼ */() {
      return true;
   }

   public boolean spr_u250C__u253C_(com.spire.presentation.packages.sprhor arg0) {
      int recoveredValue0 = 1;
      com.spire.presentation.packages.spreor recoveredValue1 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2541__u253E_();
      if (recoveredValue1 == null) {
         return ((recoveredValue0 & 1) != 0);
      } else {
         com.spire.presentation.packages.spreor recoveredValue2 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2541__u253E_();
         com.spire.presentation.packages.spryjr[] recoveredValue3 = ((com.spire.presentation.packages.spreor)(recoveredValue2)).spr_u2446__u253E_();
         com.spire.presentation.packages.spryjr[] recoveredValue4 = recoveredValue3;
         int recoveredValue5 = recoveredValue3.length;
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue0);
         int recoveredValue9 = (int)(recoveredValue7);
         int recoveredValue10 = (int)(0);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 >= recoveredValue6) {
               return ((recoveredValue8 & 1) != 0);
            } else {
               com.spire.presentation.packages.spryjr recoveredValue12 = recoveredValue4[recoveredValue9];
               com.spire.presentation.packages.spryjr recoveredValue13 = recoveredValue12;
               com.spire.presentation.packages.sprrjr recoveredValue14 = ((com.spire.presentation.packages.spryjr)(recoveredValue12)).spr_u2583_();
               com.spire.presentation.packages.sprrjr recoveredValue15 = com.spire.presentation.packages.sprrjr.spr_u222F_;
               if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue15))) {
                  int recoveredValue16 = recoveredValue9 + (1);
                  int recoveredValue17 = (int)(recoveredValue8);
                  int recoveredValue18 = (int)(recoveredValue16);
                  int recoveredValue19 = (int)(recoveredValue16);
                  recoveredValue8 = recoveredValue17;
                  recoveredValue9 = recoveredValue18;
                  recoveredValue10 = recoveredValue19;
                  continue looprecoveredValue11;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue20 = ((com.spire.presentation.packages.spryjr)(recoveredValue13)).spr_u2525__u253D_((com.spire.presentation.packages.sprhor)(arg0));
                  com.spire.presentation.packages.sprrjr recoveredValue21 = ((com.spire.presentation.packages.spryjr)(recoveredValue13)).spr_u2583_();
                  boolean recoveredValue22 = this.spr_u2516__u253C_((com.spire.presentation.packages.sprwvn)(recoveredValue20), (com.spire.presentation.packages.sprrjr)(recoveredValue21));
                  int recoveredValue23 = (recoveredValue8 & (recoveredValue22 ? 1 : 0));
                  int recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = recoveredValue9 + (1);
                  int recoveredValue26 = (int)(recoveredValue24);
                  int recoveredValue27 = (int)(recoveredValue25);
                  int recoveredValue28 = (int)(recoveredValue25);
                  recoveredValue8 = recoveredValue26;
                  recoveredValue9 = recoveredValue27;
                  recoveredValue10 = recoveredValue28;
                  continue looprecoveredValue11;
               }
            }
         }
      }
   }

   public sprwvn spr_u2593__u00A7_/* $VF was: spr▓§ */() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprwvn();
      }

      return this.spr_u203C_;
   }

   public sprgpr spr_u21C6__u253D_/* $VF was: spr⇆┽ */(sprhor sprhor) {
      sprgpr sprgpr = com.spire.presentation.packages.sprgpr.spr_u252A__u253D_/* $VF was: spr┪┽ */(sprhor.spr_u2243__u253E_/* $VF was: spr≃┾ */(), sprhor.spr_u322F__u20E0__u253D_/* $VF was: spr㈯⃠┽ */());
      return new sprgpr(
         sprgpr.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2545__u253D_/* $VF was: spr╅┽ */(),
         sprgpr.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u06E9__u253E_/* $VF was: spr۩┾ */()
      );
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean spr_u2327__u253C_/* $VF was: spr⌧┼ */(sprhor sprhor) {
      int i = 1;
      if (sprhor.spr_u2541__u253E_/* $VF was: spr╁┾ */() != null) {
         sprkhr sprkhr = new sprkhr();
         spryjr[] a;
         int j = (a = sprhor.spr_u2541__u253E_/* $VF was: spr╁┾ */().spr_u2121__u253D_/* $VF was: spr℡┽ */()).length;

         int ax;
         label98:
         for (int l = ax = 0; l < j; l = ++ax) {
            spryjr axx;
            sprhor axxx;
            if ((axxx = (axx = a[ax]).spr_u250A__u253E_/* $VF was: spr┊┾ */(sprhor)) != null && spr_u322E__u20DE__u253C_/* $VF was: spr㈮⃞┼ */(axxx)) {
               Iterator iterator = axx.spr_u2525__u253D_/* $VF was: spr┥┽ */(sprhor).iterator();

               while (true) {
                  Iterator iterator1 = iterator;

                  while (true) {
                     if (!iterator1.hasNext()) {
                        continue label98;
                     }

                     sprhor sprhorxx = (sprhor)iterator.next();
                     if (axx.spr_u2583_/* $VF was: spr▃ */() != sprrjr.spr_u222F_
                        || axx.spr_u250B__u253E_/* $VF was: spr┋┾ */() != sprrjr.spr_u2026_
                        || !sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2529__u253F_/* $VF was: spr┩┿ */()) {
                        double axxxx = sprhor.spr_u2579__u253E_/* $VF was: spr╹┾ */(axx);
                        double axxxxx = axxx.spr_u2551__u253D_/* $VF was: spr║┽ */(axx.spr_u250B__u253E_/* $VF was: spr┋┾ */()) * axxxx;
                        double d2 = axxx.spr_u2242__u253E_/* $VF was: spr≂┾ */(axx.spr_u250B__u253E_/* $VF was: spr┋┾ */()) * axxxx;
                        if (spr_u222F__u253C_/* $VF was: spr∯┼ */(axxxxx, d2) || axx.spr_u2328__u2513_/* $VF was: spr⌨┓ */() == sprhnr.spr_u2020_) {
                           double d3 = sprhorxx.spr_u2551__u253D_/* $VF was: spr║┽ */(axx.spr_u2583_/* $VF was: spr▃ */());
                           if (spr_u222F__u253C_/* $VF was: spr∯┼ */(axxxxx, d3)) {
                              sprmqr sprmqr = sprkhr.spr_u257C__u253D_/* $VF was: spr╼┽ */(sprhorxx, axx.spr_u2583_/* $VF was: spr▃ */());
                              sprmqr sprmqrx;
                              switch (sprqhr.spr_u201D_[axx.spr_u2328__u2513_/* $VF was: spr⌨┓ */().ordinal()]) {
                                 case 1:
                                    sprmqrx = sprmqr;


                                    sprmqr.spr_u322C__u20DD__u253D_/* $VF was: spr㈬⃝┽ */(axxxxx);
                                    break;
                                 case 2:
                                    sprmqrx = sprmqr;
                                    sprmqr.spr_u257F__u253E_/* $VF was: spr╿┾ */(axxxxx);
                                    break;
                                 case 3:
                                    sprmqrx = sprmqr;
                                    sprmqr.spr_u258E__u250F_/* $VF was: spr▎┏ */(axxxxx);
                                    break;
                                 case 4:
                                 default:
                                    if (axx.spr_u2523__u253C_/* $VF was: spr┣┼ */() == sprtmr.spr_u201D_
                                       && sprdqr.spr_u2528__u253E_/* $VF was: spr┨┾ */(axx.spr_u2583_/* $VF was: spr▃ */())
                                       && sprdqr.spr_u2528__u253E_/* $VF was: spr┨┾ */(axx.spr_u250B__u253E_/* $VF was: spr┋┾ */())) {
                                       sprmqrx = sprmqr;
                                    } else {
                                       if (axx.spr_u244A__u253E_/* $VF was: spr⑊┾ */() != sprtmr.spr_u201C_ && (Math.abs(d3) > Math.abs(axxxxx) || d3 == 0.0)) {
                                          sprmqr.spr_u258E__u250F_/* $VF was: spr▎┏ */(axxxxx);
                                       }

                                       sprmqrx = sprmqr;
                                    }
                              }

                              if (!spr_u222F__u253C_/* $VF was: spr∯┼ */(sprmqrx.spr_u2540_/* $VF was: spr╀ */(), axxxxx)) {
                                 sprhorxx.spr_u232E__u253E_/* $VF was: spr⌮┾ */(axx.spr_u2583_/* $VF was: spr▃ */(), sprmqr.spr_u2540_/* $VF was: spr╀ */());
                                 i &= sprhorxx.spr_u2551__u253D_/* $VF was: spr║┽ */(axx.spr_u2583_/* $VF was: spr▃ */()) != axxxxx ? 1 : 0;
                              }
                           }
                        }
                        break;
                     }

                     iterator1 = iterator;
                  }
               }
            }
         }
      }

      return i != 0;
   }

   public static void spr_u2517__u253C_/* $VF was: spr┗┼ */(sprhor sprhor, sprwir sprwir, sprior sprior) {
      sprgpr sprgpr = spr_u2022__u253D_/* $VF was: spr•┽ */(sprhor, sprwir, sprior);
      sprgpr sprgprx = new sprgpr();
      double d0;
      sprior spriorx;
      if (sprwir.spr_u2540_/* $VF was: spr╀ */() == sprwir.spr_u201D_.spr_u2540_/* $VF was: spr╀ */()) {
         d0 = sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         spriorx = sprior;
      } else {
         d0 = sprgpr.spr_u2595__u253E_/* $VF was: spr▕┾ */();
         spriorx = sprior;
      }

      sprgprx = new sprgpr(
         d0,
         spriorx.spr_u2540_/* $VF was: spr╀ */() == sprior.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()
            ? sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u3181_()
            : sprgpr.spr_u3180__u253D_/* $VF was: sprㆀ┽ */()
      );
      sprgpr sprgprxx = sprgprx;
      sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2103__u253F_/* $VF was: spr℃┿ */(sprgprxx);
   }

   public boolean spr_u252F__u253C_/* $VF was: spr┯┼ */() {
      return false;
   }

   public sprljr spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u25A1__u253C_/* $VF was: spr□┼ */(sprhor sprhor, sprzlr sprzlr) {
      double a = sprzlr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u232C__u253E_/* $VF was: spr⌬┾ */();
      double ax = sprzlr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u258F__u253F_/* $VF was: spr▏┿ */();

      for (Object __recoveredObject303 : sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */()) { sprhor sprhorx = (sprhor)__recoveredObject303;
         if (spr_u222E__u253D_/* $VF was: spr∮┽ */(a)) {
            sprhorx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(a, sprrjr.spr_u2031_);
         }

         if (spr_u222E__u253D_/* $VF was: spr∮┽ */(ax)) {
            sprhorx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(ax, sprrjr.spr_u222F_);
         }
      }

      return spr_u222E__u253D_/* $VF was: spr∮┽ */(a) || spr_u222E__u253D_/* $VF was: spr∮┽ */(ax);
   }

   public static boolean spr_u222F__u253C_/* $VF was: spr∯┼ */(double d0, double d1) {
      if (d0 == 0.0 && d1 == 0.0) {
         return false;
      }

      d0 = Math.abs(d0);
      d1 = Math.abs(d1);
      return spr_u222E__u253D_/* $VF was: spr∮┽ */(Math.min(d0, d1) / Math.max(d0, d1));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprwnr spr_u2516__u253D_/* $VF was: spr┖┽ */(sprcir sprcir) throws sprecr {
      sprwnr sprwnrx;
      sprwnr sprwnr;
      switch (sprqhr.spr_u2031_[sprcir.spr_u203C_.ordinal()]) {
         case 1:
            sprwnr = sprwnrx = new sprikr();
            break;
         case 2:
            sprwnr = sprwnrx = new sprynr();
            break;
         case 3:
            sprwnr = sprwnrx = new sprxgr();
            break;
         case 4:
            sprwnr = sprwnrx = new sprrrr();
            break;
         case 5:
            sprwnr = sprwnrx = new sprbqr();
            break;
         case 6:
            sprwnr = sprwnrx = new sprflr();
            break;
         case 7:
            sprwnr = sprwnrx = new sprokr();
            break;
         case 8:
            sprwnr = sprwnrx = new sprphr();
            break;
         case 9:
            sprwnr = sprwnrx = new sprdkr();
            break;
         case 10:
            sprwnr = sprwnrx = new sprulr();
            break;
         default:
            throw new sprecr(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[X}C~FaB|Sj\u0016][oDzw|B.ZoOaCz\u0016oZiY|_z^c"));
      }

      sprwnr.spr_u2031_ = sprljr.spr_u2516__u253D_/* $VF was: spr┖┽ */(sprcir);
      return sprwnrx;
   }

   public boolean spr_u2527__u253C_/* $VF was: spr┧┼ */() {
      return !this.spr_u252F__u253C_/* $VF was: spr┯┼ */();
   }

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
               double d2 = axxx.spr_u2242__u253E_/* $VF was: spr≂┾ */(axx.spr_u250B__u253E_/* $VF was: spr┋┾ */()) * axxxx;
               if (spr_u222F__u253C_/* $VF was: spr∯┼ */(axxxxx, d2)) {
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

   public boolean spr_u2556__u253C_/* $VF was: spr╖┼ */() {
      return false;
   }

   public static boolean spr_u322E__u20DE__u253C_/* $VF was: spr㈮⃞┼ */(sprhor sprhor) {
      return sprhor.spr_u203B__u253E_/* $VF was: spr※┾ */()
         ? true
         : sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() > 0
            && (sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2545__u253D_/* $VF was: spr╅┽ */() != 0.0 || sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u2031_) != 0.0)
            && (sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u06E9__u253E_/* $VF was: spr۩┾ */() != 0.0 || sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u222F_) != 0.0);
   }

   public boolean spr_u00A9__u253D_(com.spire.presentation.packages.sprhor arg0) {
      int recoveredValue0 = 1;
      com.spire.presentation.packages.spreor recoveredValue1 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2541__u253E_();
      if (recoveredValue1 == null) {
         com.spire.presentation.packages.spraor recoveredValue2 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2510__u253E_();
         if (recoveredValue2 == null) {
            return ((recoveredValue0 & 1) != 0);
         } else {
            com.spire.presentation.packages.spraor recoveredValue3 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2510__u253E_();
            com.spire.presentation.packages.sprupr[] recoveredValue4 = ((com.spire.presentation.packages.spraor)(recoveredValue3)).spr_u2154__u253C_();
            com.spire.presentation.packages.sprupr[] recoveredValue5 = recoveredValue4;
            int recoveredValue6 = recoveredValue4.length;
            int recoveredValue7 = recoveredValue6;
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(recoveredValue0);
            int recoveredValue10 = (int)(recoveredValue8);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               if (recoveredValue11 >= recoveredValue7) {
                  return ((recoveredValue9 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprupr recoveredValue13 = recoveredValue5[recoveredValue10];
                  com.spire.presentation.packages.sprupr recoveredValue14 = recoveredValue13;
                  com.spire.presentation.packages.sprtmr recoveredValue15 = ((com.spire.presentation.packages.sprupr)(recoveredValue13)).spr_u2523__u253C_();
                  com.spire.presentation.packages.sprtmr recoveredValue16 = com.spire.presentation.packages.sprtmr.spr_u201C_;
                  if (((java.lang.Object)(recoveredValue15)) == ((java.lang.Object)(recoveredValue16))) {
                     int recoveredValue17 = recoveredValue10 + (1);
                     int recoveredValue18 = (int)(recoveredValue9);
                     int recoveredValue19 = (int)(recoveredValue17);
                     int recoveredValue20 = (int)(recoveredValue17);
                     recoveredValue9 = recoveredValue18;
                     recoveredValue10 = recoveredValue19;
                     recoveredValue11 = recoveredValue20;
                     continue looprecoveredValue12;
                  } else {
                     com.spire.presentation.packages.sprrjr recoveredValue21 = ((com.spire.presentation.packages.sprupr)(recoveredValue14)).spr_u2583_();
                     boolean recoveredValue22 = com.spire.presentation.packages.sprdqr.spr_uFE34__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue21));
                     if ((recoveredValue22 ? 1 : 0) == 0) {
                        int recoveredValue23 = recoveredValue10 + (1);
                        int recoveredValue24 = (int)(recoveredValue9);
                        int recoveredValue25 = (int)(recoveredValue23);
                        int recoveredValue26 = (int)(recoveredValue23);
                        recoveredValue9 = recoveredValue24;
                        recoveredValue10 = recoveredValue25;
                        recoveredValue11 = recoveredValue26;
                        continue looprecoveredValue12;
                     } else {
                        com.spire.presentation.packages.sprvrx recoveredValue27 = ((com.spire.presentation.packages.sprupr)(recoveredValue14)).spr_u2525__u253D_((com.spire.presentation.packages.sprhor)(arg0));
                        com.spire.presentation.packages.sprwvn recoveredValue28 = com.spire.presentation.packages.sprwvn.spr_u2503__u2510_((java.util.List)(recoveredValue27));
                        com.spire.presentation.packages.sprrjr recoveredValue29 = ((com.spire.presentation.packages.sprupr)(recoveredValue14)).spr_u2583_();
                        boolean recoveredValue30 = this.spr_u2031__u253C_((com.spire.presentation.packages.sprwvn)(recoveredValue28), (com.spire.presentation.packages.sprrjr)(recoveredValue29));
                        int recoveredValue31 = (recoveredValue9 & (recoveredValue30 ? 1 : 0));
                        int recoveredValue32 = recoveredValue31;
                        int recoveredValue33 = recoveredValue10 + (1);
                        int recoveredValue34 = (int)(recoveredValue32);
                        int recoveredValue35 = (int)(recoveredValue33);
                        int recoveredValue36 = (int)(recoveredValue33);
                        recoveredValue9 = recoveredValue34;
                        recoveredValue10 = recoveredValue35;
                        recoveredValue11 = recoveredValue36;
                        continue looprecoveredValue12;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.spreor recoveredValue37 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2541__u253E_();
         com.spire.presentation.packages.spryjr[] recoveredValue38 = ((com.spire.presentation.packages.spreor)(recoveredValue37)).spr_u2446__u253E_();
         com.spire.presentation.packages.spryjr[] recoveredValue39 = recoveredValue38;
         int recoveredValue40 = recoveredValue38.length;
         int recoveredValue41 = recoveredValue40;
         int recoveredValue42 = 0;
         int recoveredValue43 = (int)(recoveredValue0);
         int recoveredValue44 = (int)(recoveredValue42);
         int recoveredValue45 = (int)(0);
         looprecoveredValue46: while (true) {
            if (recoveredValue45 >= recoveredValue41) {
               com.spire.presentation.packages.spraor recoveredValue47 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2510__u253E_();
               if (recoveredValue47 == null) {
                  return ((recoveredValue43 & 1) != 0);
               } else {
                  com.spire.presentation.packages.spraor recoveredValue48 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2510__u253E_();
                  com.spire.presentation.packages.sprupr[] recoveredValue49 = ((com.spire.presentation.packages.spraor)(recoveredValue48)).spr_u2154__u253C_();
                  com.spire.presentation.packages.sprupr[] recoveredValue50 = recoveredValue49;
                  int recoveredValue51 = recoveredValue49.length;
                  int recoveredValue52 = recoveredValue51;
                  int recoveredValue53 = 0;
                  int recoveredValue54 = (int)(recoveredValue43);
                  int recoveredValue55 = (int)(recoveredValue53);
                  int recoveredValue56 = (int)(0);
                  looprecoveredValue57: while (true) {
                     if (recoveredValue56 >= recoveredValue52) {
                        return ((recoveredValue54 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprupr recoveredValue58 = recoveredValue50[recoveredValue55];
                        com.spire.presentation.packages.sprupr recoveredValue59 = recoveredValue58;
                        com.spire.presentation.packages.sprtmr recoveredValue60 = ((com.spire.presentation.packages.sprupr)(recoveredValue58)).spr_u2523__u253C_();
                        com.spire.presentation.packages.sprtmr recoveredValue61 = com.spire.presentation.packages.sprtmr.spr_u201C_;
                        if (((java.lang.Object)(recoveredValue60)) == ((java.lang.Object)(recoveredValue61))) {
                           int recoveredValue62 = recoveredValue55 + (1);
                           int recoveredValue63 = (int)(recoveredValue54);
                           int recoveredValue64 = (int)(recoveredValue62);
                           int recoveredValue65 = (int)(recoveredValue62);
                           recoveredValue54 = recoveredValue63;
                           recoveredValue55 = recoveredValue64;
                           recoveredValue56 = recoveredValue65;
                           continue looprecoveredValue57;
                        } else {
                           com.spire.presentation.packages.sprrjr recoveredValue66 = ((com.spire.presentation.packages.sprupr)(recoveredValue59)).spr_u2583_();
                           boolean recoveredValue67 = com.spire.presentation.packages.sprdqr.spr_uFE34__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue66));
                           if ((recoveredValue67 ? 1 : 0) == 0) {
                              int recoveredValue68 = recoveredValue55 + (1);
                              int recoveredValue69 = (int)(recoveredValue54);
                              int recoveredValue70 = (int)(recoveredValue68);
                              int recoveredValue71 = (int)(recoveredValue68);
                              recoveredValue54 = recoveredValue69;
                              recoveredValue55 = recoveredValue70;
                              recoveredValue56 = recoveredValue71;
                              continue looprecoveredValue57;
                           } else {
                              com.spire.presentation.packages.sprvrx recoveredValue72 = ((com.spire.presentation.packages.sprupr)(recoveredValue59)).spr_u2525__u253D_((com.spire.presentation.packages.sprhor)(arg0));
                              com.spire.presentation.packages.sprwvn recoveredValue73 = com.spire.presentation.packages.sprwvn.spr_u2503__u2510_((java.util.List)(recoveredValue72));
                              com.spire.presentation.packages.sprrjr recoveredValue74 = ((com.spire.presentation.packages.sprupr)(recoveredValue59)).spr_u2583_();
                              boolean recoveredValue75 = this.spr_u2031__u253C_((com.spire.presentation.packages.sprwvn)(recoveredValue73), (com.spire.presentation.packages.sprrjr)(recoveredValue74));
                              int recoveredValue76 = (recoveredValue54 & (recoveredValue75 ? 1 : 0));
                              int recoveredValue77 = recoveredValue76;
                              int recoveredValue78 = recoveredValue55 + (1);
                              int recoveredValue79 = (int)(recoveredValue77);
                              int recoveredValue80 = (int)(recoveredValue78);
                              int recoveredValue81 = (int)(recoveredValue78);
                              recoveredValue54 = recoveredValue79;
                              recoveredValue55 = recoveredValue80;
                              recoveredValue56 = recoveredValue81;
                              continue looprecoveredValue57;
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spryjr recoveredValue82 = recoveredValue39[recoveredValue44];
               com.spire.presentation.packages.spryjr recoveredValue83 = recoveredValue82;
               com.spire.presentation.packages.sprrjr recoveredValue84 = ((com.spire.presentation.packages.spryjr)(recoveredValue82)).spr_u2583_();
               boolean recoveredValue85 = com.spire.presentation.packages.sprdqr.spr_uFE34__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue84));
               if ((recoveredValue85 ? 1 : 0) == 0) {
                  int recoveredValue86 = recoveredValue44 + (1);
                  int recoveredValue87 = (int)(recoveredValue43);
                  int recoveredValue88 = (int)(recoveredValue86);
                  int recoveredValue89 = (int)(recoveredValue86);
                  recoveredValue43 = recoveredValue87;
                  recoveredValue44 = recoveredValue88;
                  recoveredValue45 = recoveredValue89;
                  continue looprecoveredValue46;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue90 = ((com.spire.presentation.packages.spryjr)(recoveredValue83)).spr_u2525__u253D_((com.spire.presentation.packages.sprhor)(arg0));
                  com.spire.presentation.packages.sprrjr recoveredValue91 = ((com.spire.presentation.packages.spryjr)(recoveredValue83)).spr_u2583_();
                  boolean recoveredValue92 = this.spr_u2031__u253C_((com.spire.presentation.packages.sprwvn)(recoveredValue90), (com.spire.presentation.packages.sprrjr)(recoveredValue91));
                  int recoveredValue93 = (recoveredValue43 & (recoveredValue92 ? 1 : 0));
                  int recoveredValue94 = recoveredValue93;
                  int recoveredValue95 = recoveredValue44 + (1);
                  int recoveredValue96 = (int)(recoveredValue94);
                  int recoveredValue97 = (int)(recoveredValue95);
                  int recoveredValue98 = (int)(recoveredValue95);
                  recoveredValue43 = recoveredValue96;
                  recoveredValue44 = recoveredValue97;
                  recoveredValue45 = recoveredValue98;
                  continue looprecoveredValue46;
               }
            }
         }
      }
   }

   public boolean spr_u2543__u253C_(com.spire.presentation.packages.sprhor arg0) throws java.lang.Exception {
      int recoveredValue0 = 1;
      com.spire.presentation.packages.spraor recoveredValue1 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2510__u253E_();
      if (recoveredValue1 == null) {
         return ((recoveredValue0 & 1) != 0);
      } else {
         com.spire.presentation.packages.spraor recoveredValue2 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2510__u253E_();
         com.spire.presentation.packages.sprupr[] recoveredValue3 = ((com.spire.presentation.packages.spraor)(recoveredValue2)).spr_u2154__u253C_();
         com.spire.presentation.packages.sprupr[] recoveredValue4 = recoveredValue3;
         int recoveredValue5 = recoveredValue3.length;
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue0);
         int recoveredValue9 = (int)(recoveredValue7);
         int recoveredValue10 = (int)(0);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 >= recoveredValue6) {
               return ((recoveredValue8 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprupr recoveredValue12 = recoveredValue4[recoveredValue9];
               com.spire.presentation.packages.sprupr recoveredValue13 = recoveredValue12;
               com.spire.presentation.packages.sprwvn recoveredValue14 = ((com.spire.presentation.packages.sprupr)(recoveredValue12)).spr_u252E__u253C_((com.spire.presentation.packages.sprhor)(arg0));
               java.util.Iterator recoveredValue15 = ((java.lang.Iterable)(recoveredValue14)).iterator();
               java.util.Iterator recoveredValue16 = recoveredValue15;
               int recoveredValue17 = (int)(recoveredValue8);
               java.util.Iterator recoveredValue18 = (java.util.Iterator)(recoveredValue15);
               looprecoveredValue19: while (true) {
                  boolean recoveredValue20 = ((java.util.Iterator)(recoveredValue18)).hasNext();
                  if ((recoveredValue20 ? 1 : 0) == 0) {
                     int recoveredValue21 = recoveredValue9 + (1);
                     int recoveredValue22 = (int)(recoveredValue17);
                     int recoveredValue23 = (int)(recoveredValue21);
                     int recoveredValue24 = (int)(recoveredValue21);
                     recoveredValue8 = recoveredValue22;
                     recoveredValue9 = recoveredValue23;
                     recoveredValue10 = recoveredValue24;
                     continue looprecoveredValue11;
                  } else {
                     java.lang.Object recoveredValue25 = ((java.util.Iterator)(recoveredValue16)).next();
                     com.spire.presentation.packages.sprhor recoveredValue26 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue25));
                     com.spire.presentation.packages.sprhor recoveredValue27 = recoveredValue26;
                     com.spire.presentation.packages.sprtmr recoveredValue28 = ((com.spire.presentation.packages.sprupr)(recoveredValue13)).spr_u2523__u253C_();
                     com.spire.presentation.packages.sprtmr recoveredValue29 = com.spire.presentation.packages.sprtmr.spr_u201D_;
                     if (((java.lang.Object)(recoveredValue28)) != ((java.lang.Object)(recoveredValue29))) {
                        com.spire.presentation.packages.sprwnr recoveredValue30 = ((com.spire.presentation.packages.sprhor)(recoveredValue27)).spr_u250F_();
                        com.spire.presentation.packages.sprrrr recoveredValue31 = (com.spire.presentation.packages.sprrrr)((java.lang.Object)(recoveredValue30));
                        double recoveredValue32 = ((com.spire.presentation.packages.sprupr)(recoveredValue13)).spr_u2540_();
                        double recoveredValue33 = ((com.spire.presentation.packages.sprupr)(recoveredValue13)).spr_u2540_();
                        boolean recoveredValue34 = ((com.spire.presentation.packages.sprrrr)(recoveredValue31)).spr_u25A8__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue27), (double)(recoveredValue32), (double)(recoveredValue33));
                        int recoveredValue35 = (recoveredValue17 & (recoveredValue34 ? 1 : 0));
                        int recoveredValue36 = recoveredValue35;
                        int recoveredValue37 = (int)(recoveredValue36);
                        java.util.Iterator recoveredValue38 = (java.util.Iterator)(recoveredValue16);
                        recoveredValue17 = recoveredValue37;
                        recoveredValue18 = recoveredValue38;
                        continue looprecoveredValue19;
                     } else {
                        com.spire.presentation.packages.sprglr recoveredValue39 = ((com.spire.presentation.packages.sprhor)(recoveredValue27)).spr_u2593__u253E_();
                        ((com.spire.presentation.packages.sprglr)(recoveredValue39)).spr_u21AE__u2540_();
                        com.spire.presentation.packages.sprwnr recoveredValue40 = ((com.spire.presentation.packages.sprhor)(recoveredValue27)).spr_u250F_();
                        com.spire.presentation.packages.sprrrr recoveredValue41 = (com.spire.presentation.packages.sprrrr)((java.lang.Object)(recoveredValue40));
                        double recoveredValue42 = ((com.spire.presentation.packages.sprupr)(recoveredValue13)).spr_u2540_();
                        double recoveredValue43 = ((com.spire.presentation.packages.sprupr)(recoveredValue13)).spr_u2540_();
                        boolean recoveredValue44 = ((com.spire.presentation.packages.sprrrr)(recoveredValue41)).spr_u25A8__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue27), (double)(recoveredValue42), (double)(recoveredValue43));
                        int recoveredValue45 = (recoveredValue17 & (recoveredValue44 ? 1 : 0));
                        int recoveredValue46 = recoveredValue45;
                        int recoveredValue47 = (int)(recoveredValue46);
                        java.util.Iterator recoveredValue48 = (java.util.Iterator)(recoveredValue16);
                        recoveredValue17 = recoveredValue47;
                        recoveredValue18 = recoveredValue48;
                        continue looprecoveredValue19;
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean spr_u222E__u253D_/* $VF was: spr∮┽ */(double d0) {
      return d0 < 0.9999;
   }

   private boolean spr_u2031__u253C_(com.spire.presentation.packages.sprwvn arg0, com.spire.presentation.packages.sprrjr arg1) {
      int recoveredValue0 = 1;
      double recoveredValue1 = java.lang.Double.longBitsToDouble(9221120237041090560L);
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(arg0)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      double recoveredValue4 = (double)(recoveredValue1);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            boolean recoveredValue7 = java.lang.Double.isNaN((double)(recoveredValue4));
            if ((recoveredValue7 ? 1 : 0) != 0) {
               return ((recoveredValue0 & 1) != 0);
            } else {
               java.util.Iterator recoveredValue8 = ((java.lang.Iterable)(arg0)).iterator();
               java.util.Iterator recoveredValue9 = recoveredValue8;
               int recoveredValue10 = (int)(recoveredValue0);
               looprecoveredValue11: while (true) {
                  boolean recoveredValue12 = ((java.util.Iterator)(recoveredValue9)).hasNext();
                  if ((recoveredValue12 ? 1 : 0) == 0) {
                     return ((recoveredValue10 & 1) != 0);
                  } else {
                     java.lang.Object recoveredValue13 = ((java.util.Iterator)(recoveredValue9)).next();
                     com.spire.presentation.packages.sprhor recoveredValue14 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue13));
                     com.spire.presentation.packages.sprhor recoveredValue15 = recoveredValue14;
                     com.spire.presentation.packages.sprwnr recoveredValue16 = ((com.spire.presentation.packages.sprhor)(recoveredValue14)).spr_u250F_();
                     boolean recoveredValue17 = ((java.lang.Object)(recoveredValue16) instanceof com.spire.presentation.packages.sprrrr);
                     if ((recoveredValue17 ? 1 : 0) == 0) {
                        int recoveredValue18 = (int)(recoveredValue10);
                        recoveredValue10 = recoveredValue18;
                        continue looprecoveredValue11;
                     } else {
                        com.spire.presentation.packages.sprglr recoveredValue19 = ((com.spire.presentation.packages.sprhor)(recoveredValue15)).spr_u2593__u253E_();
                        boolean recoveredValue20 = ((com.spire.presentation.packages.sprglr)(recoveredValue19)).spr_u2503__u253F_();
                        if ((recoveredValue20 ? 1 : 0) == 0) {
                           int recoveredValue21 = (int)(recoveredValue10);
                           recoveredValue10 = recoveredValue21;
                           continue looprecoveredValue11;
                        } else {
                           double recoveredValue22 = ((com.spire.presentation.packages.sprhor)(recoveredValue15)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(arg1));
                           double recoveredValue23 = recoveredValue22;
                           int recoveredValue24 = (recoveredValue4 < recoveredValue23 ? -1 : recoveredValue4 == recoveredValue23 ? 0 : 1);
                           if (recoveredValue24 >= 0) {
                              int recoveredValue25 = (int)(recoveredValue10);
                              recoveredValue10 = recoveredValue25;
                              continue looprecoveredValue11;
                           } else {
                              boolean recoveredValue26 = com.spire.presentation.packages.sprwnr.spr_u222F__u253C_((double)(recoveredValue23), (double)(recoveredValue4));
                              if ((recoveredValue26 ? 1 : 0) == 0) {
                                 int recoveredValue27 = (int)(recoveredValue10);
                                 recoveredValue10 = recoveredValue27;
                                 continue looprecoveredValue11;
                              } else {
                                 ((com.spire.presentation.packages.sprhor)(recoveredValue15)).spr_u25CF__u253E_((com.spire.presentation.packages.sprrjr)(arg1), (double)(recoveredValue4));
                                 int recoveredValue28 = 0;
                                 int recoveredValue29 = (int)(recoveredValue28);
                                 recoveredValue10 = recoveredValue29;
                                 continue looprecoveredValue11;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue30 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprhor recoveredValue31 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue30));
            com.spire.presentation.packages.sprhor recoveredValue32 = recoveredValue31;
            com.spire.presentation.packages.sprwnr recoveredValue33 = ((com.spire.presentation.packages.sprhor)(recoveredValue31)).spr_u250F_();
            boolean recoveredValue34 = ((java.lang.Object)(recoveredValue33) instanceof com.spire.presentation.packages.sprrrr);
            if ((recoveredValue34 ? 1 : 0) == 0) {
               double recoveredValue35 = (double)(recoveredValue4);
               recoveredValue4 = recoveredValue35;
               continue looprecoveredValue5;
            } else {
               com.spire.presentation.packages.sprglr recoveredValue36 = ((com.spire.presentation.packages.sprhor)(recoveredValue32)).spr_u2593__u253E_();
               boolean recoveredValue37 = ((com.spire.presentation.packages.sprglr)(recoveredValue36)).spr_u2503__u253F_();
               if ((recoveredValue37 ? 1 : 0) == 0) {
                  double recoveredValue38 = (double)(recoveredValue4);
                  recoveredValue4 = recoveredValue38;
                  continue looprecoveredValue5;
               } else {
                  double recoveredValue39 = ((com.spire.presentation.packages.sprhor)(recoveredValue32)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(arg1));
                  double recoveredValue40 = recoveredValue39;
                  boolean recoveredValue41 = java.lang.Double.isNaN((double)(recoveredValue4));
                  if ((recoveredValue41 ? 1 : 0) != 0) {
                     double recoveredValue42 = recoveredValue40;
                     double recoveredValue43 = (double)(recoveredValue42);
                     recoveredValue4 = recoveredValue43;
                     continue looprecoveredValue5;
                  } else {
                     int recoveredValue44 = (recoveredValue4 > recoveredValue40 ? 1 : recoveredValue4 == recoveredValue40 ? 0 : -1);
                     if (recoveredValue44 <= 0) {
                        double recoveredValue45 = (double)(recoveredValue4);
                        recoveredValue4 = recoveredValue45;
                        continue looprecoveredValue5;
                     } else {
                        double recoveredValue46 = recoveredValue40;
                        double recoveredValue47 = (double)(recoveredValue46);
                        recoveredValue4 = recoveredValue47;
                        continue looprecoveredValue5;
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u2546__u253C_(com.spire.presentation.packages.sprhor arg0, com.spire.presentation.packages.sprrjr arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprdqr.spr_u2528__u253E_((com.spire.presentation.packages.sprrjr)(arg1));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprhor recoveredValue1 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u222F__u2026_();
         com.spire.presentation.packages.sprhor recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprhor recoveredValue3 = (com.spire.presentation.packages.sprhor)(recoveredValue2);
         com.spire.presentation.packages.sprhor recoveredValue4 = (com.spire.presentation.packages.sprhor)(recoveredValue1);
         looprecoveredValue5: while (true) {
            if (recoveredValue4 == null) {
               return ((0 & 1) != 0);
            } else {
               boolean recoveredValue6 = com.spire.presentation.packages.sprwnr.spr_u257C__u253C_((com.spire.presentation.packages.sprrjr)(arg1), (com.spire.presentation.packages.sprhor)(recoveredValue3), (com.spire.presentation.packages.sprhor)(arg0));
               if ((recoveredValue6 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprhor recoveredValue7 = ((com.spire.presentation.packages.sprhor)(recoveredValue3)).spr_u222F__u2026_();
                  com.spire.presentation.packages.sprhor recoveredValue8 = recoveredValue7;
                  com.spire.presentation.packages.sprhor recoveredValue9 = (com.spire.presentation.packages.sprhor)(recoveredValue8);
                  com.spire.presentation.packages.sprhor recoveredValue10 = (com.spire.presentation.packages.sprhor)(recoveredValue7);
                  recoveredValue3 = recoveredValue9;
                  recoveredValue4 = recoveredValue10;
                  continue looprecoveredValue5;
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private static boolean spr_u257C__u253C_(com.spire.presentation.packages.sprrjr arg0, com.spire.presentation.packages.sprhor arg1, com.spire.presentation.packages.sprhor arg2) {
      com.spire.presentation.packages.spreor recoveredValue0 = ((com.spire.presentation.packages.sprhor)(arg1)).spr_u2541__u253E_();
      if (recoveredValue0 == null) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.spreor recoveredValue1 = ((com.spire.presentation.packages.sprhor)(arg1)).spr_u2541__u253E_();
         com.spire.presentation.packages.spryjr[] recoveredValue2 = ((com.spire.presentation.packages.spreor)(recoveredValue1)).spr_u2121__u253D_();
         com.spire.presentation.packages.spryjr[] recoveredValue3 = recoveredValue2;
         int recoveredValue4 = recoveredValue2.length;
         int recoveredValue5 = recoveredValue4;
         int recoveredValue6 = 0;
         int recoveredValue7 = (int)(recoveredValue6);
         int recoveredValue8 = (int)(0);
         looprecoveredValue9: while (true) {
            if (recoveredValue8 >= recoveredValue5) {
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.spryjr recoveredValue10 = recoveredValue3[recoveredValue7];
               com.spire.presentation.packages.spryjr recoveredValue11 = recoveredValue10;
               com.spire.presentation.packages.sprrjr recoveredValue12 = ((com.spire.presentation.packages.spryjr)(recoveredValue10)).spr_u2583_();
               if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(arg0))) {
                  int recoveredValue13 = recoveredValue7 + (1);
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(recoveredValue13);
                  recoveredValue7 = recoveredValue14;
                  recoveredValue8 = recoveredValue15;
                  continue looprecoveredValue9;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue16 = ((com.spire.presentation.packages.spryjr)(recoveredValue11)).spr_u2525__u253D_((com.spire.presentation.packages.sprhor)(arg1));
                  boolean recoveredValue17 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).contains((java.lang.Object)(arg2));
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                     int recoveredValue18 = recoveredValue7 + (1);
                     int recoveredValue19 = (int)(recoveredValue18);
                     int recoveredValue20 = (int)(recoveredValue18);
                     recoveredValue7 = recoveredValue19;
                     recoveredValue8 = recoveredValue20;
                     continue looprecoveredValue9;
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }

   private boolean spr_u2516__u253C_(com.spire.presentation.packages.sprwvn arg0, com.spire.presentation.packages.sprrjr arg1) {
      int recoveredValue0 = 1;
      double recoveredValue1 = java.lang.Double.longBitsToDouble(9221120237041090560L);
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(arg0)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      double recoveredValue4 = (double)(recoveredValue1);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            boolean recoveredValue7 = java.lang.Double.isNaN((double)(recoveredValue4));
            if ((recoveredValue7 ? 1 : 0) != 0) {
               return ((recoveredValue0 & 1) != 0);
            } else {
               java.util.Iterator recoveredValue8 = ((java.lang.Iterable)(arg0)).iterator();
               java.util.Iterator recoveredValue9 = recoveredValue8;
               int recoveredValue10 = (int)(recoveredValue0);
               looprecoveredValue11: while (true) {
                  boolean recoveredValue12 = ((java.util.Iterator)(recoveredValue9)).hasNext();
                  if ((recoveredValue12 ? 1 : 0) == 0) {
                     return ((recoveredValue10 & 1) != 0);
                  } else {
                     java.lang.Object recoveredValue13 = ((java.util.Iterator)(recoveredValue9)).next();
                     com.spire.presentation.packages.sprhor recoveredValue14 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue13));
                     com.spire.presentation.packages.sprhor recoveredValue15 = recoveredValue14;
                     com.spire.presentation.packages.sprwnr recoveredValue16 = ((com.spire.presentation.packages.sprhor)(recoveredValue14)).spr_u250F_();
                     boolean recoveredValue17 = ((java.lang.Object)(recoveredValue16) instanceof com.spire.presentation.packages.sprrrr);
                     if ((recoveredValue17 ? 1 : 0) == 0) {
                        int recoveredValue18 = (int)(recoveredValue10);
                        recoveredValue10 = recoveredValue18;
                        continue looprecoveredValue11;
                     } else {
                        double recoveredValue19 = ((com.spire.presentation.packages.sprhor)(recoveredValue15)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(arg1));
                        double recoveredValue20 = recoveredValue19;
                        boolean recoveredValue21 = com.spire.presentation.packages.sprwnr.spr_u222F__u253C_((double)(recoveredValue19), (double)(recoveredValue4));
                        if ((recoveredValue21 ? 1 : 0) == 0) {
                           int recoveredValue22 = (int)(recoveredValue10);
                           recoveredValue10 = recoveredValue22;
                           continue looprecoveredValue11;
                        } else {
                           ((com.spire.presentation.packages.sprhor)(recoveredValue15)).spr_u232E__u253E_((com.spire.presentation.packages.sprrjr)(arg1), (double)(recoveredValue4));
                           com.spire.presentation.packages.sprrjr recoveredValue23 = com.spire.presentation.packages.sprrjr.spr_u222F_;
                           if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue23))) {
                              com.spire.presentation.packages.sprglr recoveredValue24 = ((com.spire.presentation.packages.sprhor)(recoveredValue15)).spr_u2593__u253E_();
                              ((com.spire.presentation.packages.sprglr)(recoveredValue24)).spr_u2525__u253F_((boolean)(((1 & 1) != 0)));
                              int recoveredValue25 = 0;
                              int recoveredValue26 = (int)(recoveredValue25);
                              recoveredValue10 = recoveredValue26;
                              continue looprecoveredValue11;
                           } else {
                              com.spire.presentation.packages.sprglr recoveredValue27 = ((com.spire.presentation.packages.sprhor)(recoveredValue15)).spr_u2593__u253E_();
                              ((com.spire.presentation.packages.sprglr)(recoveredValue27)).spr_u2511__u253F_((boolean)(((1 & 1) != 0)));
                              int recoveredValue28 = 0;
                              int recoveredValue29 = (int)(recoveredValue28);
                              recoveredValue10 = recoveredValue29;
                              continue looprecoveredValue11;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue30 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprhor recoveredValue31 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue30));
            com.spire.presentation.packages.sprhor recoveredValue32 = recoveredValue31;
            com.spire.presentation.packages.sprwnr recoveredValue33 = ((com.spire.presentation.packages.sprhor)(recoveredValue31)).spr_u250F_();
            boolean recoveredValue34 = ((java.lang.Object)(recoveredValue33) instanceof com.spire.presentation.packages.sprrrr);
            if ((recoveredValue34 ? 1 : 0) == 0) {
               double recoveredValue35 = (double)(recoveredValue4);
               recoveredValue4 = recoveredValue35;
               continue looprecoveredValue5;
            } else {
               com.spire.presentation.packages.sprglr recoveredValue36 = ((com.spire.presentation.packages.sprhor)(recoveredValue32)).spr_u2593__u253E_();
               boolean recoveredValue37 = ((com.spire.presentation.packages.sprglr)(recoveredValue36)).spr_u2503__u253F_();
               if ((recoveredValue37 ? 1 : 0) == 0) {
                  double recoveredValue38 = (double)(recoveredValue4);
                  recoveredValue4 = recoveredValue38;
                  continue looprecoveredValue5;
               } else {
                  com.spire.presentation.packages.sprrjr recoveredValue39 = com.spire.presentation.packages.sprrjr.spr_u222F_;
                  if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue39))) {
                     com.spire.presentation.packages.sprglr recoveredValue40 = ((com.spire.presentation.packages.sprhor)(recoveredValue32)).spr_u2593__u253E_();
                     boolean recoveredValue41 = ((com.spire.presentation.packages.sprglr)(recoveredValue40)).spr_u322F__u20E0__u253F_();
                     boolean recoveredValue42 = recoveredValue41;
                     if ((recoveredValue42 ? 1 : 0) == 0) {
                        double recoveredValue43 = (double)(recoveredValue4);
                        recoveredValue4 = recoveredValue43;
                        continue looprecoveredValue5;
                     } else {
                        double recoveredValue44 = ((com.spire.presentation.packages.sprhor)(recoveredValue32)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(arg1));
                        double recoveredValue45 = recoveredValue44;
                        boolean recoveredValue46 = java.lang.Double.isNaN((double)(recoveredValue4));
                        if ((recoveredValue46 ? 1 : 0) != 0) {
                           double recoveredValue47 = recoveredValue45;
                           double recoveredValue48 = (double)(recoveredValue47);
                           recoveredValue4 = recoveredValue48;
                           continue looprecoveredValue5;
                        } else {
                           int recoveredValue49 = (recoveredValue4 < recoveredValue45 ? -1 : recoveredValue4 == recoveredValue45 ? 0 : 1);
                           if (recoveredValue49 >= 0) {
                              double recoveredValue50 = (double)(recoveredValue4);
                              recoveredValue4 = recoveredValue50;
                              continue looprecoveredValue5;
                           } else {
                              double recoveredValue51 = recoveredValue45;
                              double recoveredValue52 = (double)(recoveredValue51);
                              recoveredValue4 = recoveredValue52;
                              continue looprecoveredValue5;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprglr recoveredValue53 = ((com.spire.presentation.packages.sprhor)(recoveredValue32)).spr_u2593__u253E_();
                     boolean recoveredValue54 = ((com.spire.presentation.packages.sprglr)(recoveredValue53)).spr_u2529__u253F_();
                     boolean recoveredValue55 = recoveredValue54;
                     if ((recoveredValue55 ? 1 : 0) == 0) {
                        double recoveredValue56 = (double)(recoveredValue4);
                        recoveredValue4 = recoveredValue56;
                        continue looprecoveredValue5;
                     } else {
                        double recoveredValue57 = ((com.spire.presentation.packages.sprhor)(recoveredValue32)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(arg1));
                        double recoveredValue58 = recoveredValue57;
                        boolean recoveredValue59 = java.lang.Double.isNaN((double)(recoveredValue4));
                        if ((recoveredValue59 ? 1 : 0) != 0) {
                           double recoveredValue60 = recoveredValue58;
                           double recoveredValue61 = (double)(recoveredValue60);
                           recoveredValue4 = recoveredValue61;
                           continue looprecoveredValue5;
                        } else {
                           int recoveredValue62 = (recoveredValue4 < recoveredValue58 ? -1 : recoveredValue4 == recoveredValue58 ? 0 : 1);
                           if (recoveredValue62 >= 0) {
                              double recoveredValue63 = (double)(recoveredValue4);
                              recoveredValue4 = recoveredValue63;
                              continue looprecoveredValue5;
                           } else {
                              double recoveredValue64 = recoveredValue58;
                              double recoveredValue65 = (double)(recoveredValue64);
                              recoveredValue4 = recoveredValue65;
                              continue looprecoveredValue5;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
