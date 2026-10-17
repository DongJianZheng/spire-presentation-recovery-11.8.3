package com.spire.presentation.packages;

import java.util.Iterator;

public class sprikr extends sprwnr {
   @Override
   public boolean spr_u2554__u253C_/* $VF was: spr╔┼ */(sprhor sprhor) throws Exception {
      this.spr_u25A0__u253C_/* $VF was: spr■┼ */(sprhor);
      sprzlr a = spr_u232D__u253C_/* $VF was: spr⌭┼ */(sprhor);
      sprzlr ax = sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u257A__u253F_/* $VF was: spr╺┿ */(true);
      sprzlr axx = sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u257A__u253F_/* $VF was: spr╺┿ */(false);
      sprzlr sprzlrxxx;
      sprhor sprhorx;
      if (this.spr_u2507__u253D_/* $VF was: spr┇┽ */()) {
         sprzlrxxx = new sprzlr(ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         sprhorx = sprhor;
         sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2339__u2540_/* $VF was: spr⌹╀ */(Math.min(axx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprzlrxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()));
         sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2157__u253E_/* $VF was: spr⅗┾ */(sprzlrxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      } else {
         sprzlrxxx = new sprzlr(a.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         sprhorx = sprhor;
         sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2339__u2540_/* $VF was: spr⌹╀ */(sprzlrxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
         sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2157__u253E_/* $VF was: spr⅗┾ */(Math.min(axx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), sprzlrxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
      }

      sprhorx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE3C__u2540_/* $VF was: spr︼╀ */(sprzlrxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2580__u253F_/* $VF was: spr▀┿ */(sprzlrxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprzlr sprzlrx = this.spr_u2509__u253D_/* $VF was: spr┉┽ */(sprhor);
      double d0 = sprzlrxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0.0 ? 1.0 : sprzlrx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / sprzlrxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      double d1 = sprzlrxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == 0.0 ? 1.0 : sprzlrx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / sprzlrxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int i = this.spr_u2508__u253D_/* $VF was: spr┈┽ */().spr_u2247__u253D_/* $VF was: spr≇┽ */() == sprirr.spr_u2026_ ? 1 : 0;
      double d2;
      if (i != 0) {
         d2 = Math.min(d0, d1);
         sprhorx = sprhor;
      } else {
         d2 = this.spr_u2507__u253D_/* $VF was: spr┇┽ */() ? d1 : d0;
         sprhorx = sprhor;
      }

      spr_u2517__u253C_/* $VF was: spr┗┼ */(
         sprhorx, this.spr_u2508__u253D_/* $VF was: spr┈┽ */().spr_u215E__u253C_/* $VF was: spr⅞┼ */(), this.spr_u2508__u253D_/* $VF was: spr┈┽ */().spr_u250D__u253D_/* $VF was: spr┍┽ */()
      );
      this.spr_u3181__u253C_/* $VF was: sprㆁ┼ */(sprhor);
      double d3 = 0.0;
      double axxx = 0.0;
      Iterator iterator = sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

      while (iterator.hasNext()) {
         sprglr axxxx;
         if ((axxxx = ((sprhor)iterator.next()).spr_u2593__u253E_/* $VF was: spr▓┾ */()).spr_u2545__u253D_/* $VF was: spr╅┽ */() > 0.0 || axxxx.spr_u06E9__u253E_/* $VF was: spr۩┾ */() > 0.0) {
            double axxxxx = axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            double d6 = axxxx.spr_u3181_();
            if (axxxxx < d3) {
               d3 = axxxxx;
            }

            if (d6 < axxx) {
               axxx = d6;
            }
         }
      }

      if (d3 != 0.0 || axxx != 0.0) {
         Iterator iterator2 = iterator = sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

         while (iterator2.hasNext()) {
            sprhor axxxx = (sprhor)iterator.next();
            iterator2 = iterator;
            axxxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u00A7__u253E_/* $VF was: spr§┾ */(-d3, -axxx);
         }
      }

      if (!spr_u222E__u253D_/* $VF was: spr∮┽ */(d2)) {
         if (sprhor.spr_u222F__u2026_/* $VF was: spr∯… */() != null) {
            sprhor.spr_u232E__u253E_/* $VF was: spr⌮┾ */(sprrjr.spr_u2031_, sprzlrxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            sprhor.spr_u232E__u253E_/* $VF was: spr⌮┾ */(sprrjr.spr_u222F_, sprzlrxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         }

         return true;
      } else {
         for (Iterator iterator3 = iterator = sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator(); iterator3.hasNext(); iterator3 = iterator) {
            sprhor sprhorxx = (sprhor)iterator.next();
            if (this.spr_u2507__u253D_/* $VF was: spr┇┽ */()) {
               if (i != 0) {
                  sprhorxx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(d2, sprrjr.spr_u2031_);
               }

               sprhorx = sprhorxx;
               sprhorxx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(d2, sprrjr.spr_u222F_);
            } else {
               if (i != 0) {
                  sprhorxx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(d2, sprrjr.spr_u222F_);
               }

               sprhorx = sprhorxx;
               sprhorxx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(d2, sprrjr.spr_u2031_);
            }

            sprhorx.spr_u250F_/* $VF was: spr┏ */().spr_u2550__u253C_/* $VF was: spr═┼ */(sprhorxx, d2);
         }

         if (sprhor.spr_u2510__u253E_/* $VF was: spr┐┾ */() != null) {
            sprwvn sprwvn = new sprwvn();
            sprupr[] asprupr;
            int j = (asprupr = sprhor.spr_u2510__u253E_/* $VF was: spr┐┾ */().spr_u2154__u253C_/* $VF was: spr⅔┼ */()).length;

            int k;
            for (int l = k = 0; l < j; l = ++k) {
               for (Object __recoveredObject110 : asprupr[k].spr_u252E__u253C_/* $VF was: spr┮┼ */(sprhor)) { sprhor sprhorxx = (sprhor)__recoveredObject110;
                  if (!sprwvn.contains(sprhorxx)) {
                     sprwvn.add(sprhorxx);
                  }
               }
            }

            Iterator iterator1 = sprwvn.iterator();

            while (iterator1.hasNext()) {
               sprhor sprhorxx;
               sprhorx = sprhorxx = (sprhor)iterator1.next();
               sprhorx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u21AE__u2540_/* $VF was: spr↮╀ */();
               if (!sprhorx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2529__u253F_/* $VF was: spr┩┿ */() && sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2503__u253F_/* $VF was: spr┃┿ */()) {
                  sprrjr[] asprrjr = new sprrjr[4];
                  boolean flag = true;
                  asprrjr[0] = sprrjr.spr_u2026_;
                  asprrjr[1] = sprrjr.spr_u2505_;
                  asprrjr[2] = sprrjr.spr_u2018_;
                  asprrjr[3] = sprrjr.spr_u201C_;
                  sprhorxx.spr_u2158__u253D_/* $VF was: spr⅘┽ */(d2, asprrjr);
               }
            }
         }

         sprhor.spr_u253A__u253D_/* $VF was: spr┺┽ */();
         return false;
      }
   }

   @Override
   public boolean spr_u25A1__u253C_/* $VF was: spr□┼ */(sprhor sprhor, sprzlr sprzlr) {
      double a = sprzlr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE34__u00A9_/* $VF was: spr︴© */();
      double ax = sprzlr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2159__u253F_/* $VF was: spr⅙┿ */();
      Iterator iterator = sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

      while (iterator.hasNext()) {
         sprhor axx;
         if ((axx = (sprhor)iterator.next()).spr_u250F_/* $VF was: spr┏ */() instanceof sprbqr) {
            double d2 = axx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u232C__u253E_/* $VF was: spr⌬┾ */() != 0.0
               ? sprzlr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / axx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u232C__u253E_/* $VF was: spr⌬┾ */()
               : 1.0;
            double d3 = axx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u258F__u253F_/* $VF was: spr▏┿ */() != 0.0
               ? sprzlr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / axx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u258F__u253F_/* $VF was: spr▏┿ */()
               : 1.0;
            if (spr_u222E__u253D_/* $VF was: spr∮┽ */(d2)) {
               axx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(d2, sprrjr.spr_u2031_);
            }

            if (spr_u222E__u253D_/* $VF was: spr∮┽ */(d3)) {
               axx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(d3, sprrjr.spr_u222F_);
            }
         } else {
            if (spr_u222E__u253D_/* $VF was: spr∮┽ */(a)) {
               axx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(a, sprrjr.spr_u2031_);
            }

            if (spr_u222E__u253D_/* $VF was: spr∮┽ */(ax)) {
               axx.spr_u25A8__u253D_/* $VF was: spr▨┽ */(ax, sprrjr.spr_u222F_);
            }
         }
      }

      spr_u21A1__u253D_/* $VF was: spr↡┽ */(sprhor, sprzlr);
      return spr_u222E__u253D_/* $VF was: spr∮┽ */(a) || spr_u222E__u253D_/* $VF was: spr∮┽ */(ax);
   }

   @Override
   public sprgpr spr_u21C6__u253D_/* $VF was: spr⇆┽ */(sprhor sprhor) {
      sprhor sprhorx;
      sprhor sprhorx__local180_14;
      label54: {
         double d0 = 0.0;
         double d1 = 0.0;
         sprhorx__local180_14 = null;
         sprhor sprhorxxx;
         if ((sprhorxxx = sprhor.spr_u222F__u2026_/* $VF was: spr∯… */()) != null) {
            int ax;
            int axx;
            int l = axx = (ax = sprhor.spr_u25A6_/* $VF was: spr▦ */() - 1) + 1;

            while (true) {
               if (l < sprhorxxx.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size()) {
                  sprhor axxx;
                  if ((axxx = (sprhor)sprhorxxx.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(axx)).spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2545__u253D_/* $VF was: spr╅┽ */() == 0.0
                     && axxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u06E9__u253E_/* $VF was: spr۩┾ */() == 0.0) {
                     l = ++axx;
                     continue;
                  }

                  sprhorx__local180_14 = sprhorx__local180_14 = axxx;
                  break;
               }

               sprhorx__local180_14 = sprhorx__local180_14;
               break;
            }

            if (sprhorx__local180_14 == null) {
               for (int k = axx = ax - 1; k >= 0; k = --axx) {
                  sprhor sprhorxx;
                  if ((sprhorxx = (sprhor)sprhorxxx.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(axx)).spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2545__u253D_/* $VF was: spr╅┽ */() != 0.0
                     || sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u06E9__u253E_/* $VF was: spr۩┾ */() != 0.0) {
                     sprhorx__local180_14 = sprhorx__local180_14 = sprhorxx;
                     break label54;
                  }
               }
            }
         }

         sprhorx__local180_14 = sprhorx__local180_14;
      }

      if (sprhorx__local180_14 == null) {
         sprhorx__local180_14 = sprhor;
      }

      double d6 = Math.abs(sprhorx__local180_14.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2545__u253D_/* $VF was: spr╅┽ */());
      double d7 = Math.abs(sprhorx__local180_14.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u06E9__u253E_/* $VF was: spr۩┾ */());
      sprgpr a = sprhor.spr_u322F__u20E0__u253D_/* $VF was: spr㈯⃠┽ */();
      double ax = sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2545__u253D_/* $VF was: spr╅┽ */();
      double axx = sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u06E9__u253E_/* $VF was: spr۩┾ */();
      sprgpr sprgprx = sprhor.spr_u2243__u253E_/* $VF was: spr≃┾ */();
      double d4;
      double d5;
      if (this.spr_u2507__u253D_/* $VF was: spr┇┽ */()) {
         d4 = (sprgprx.spr_u2595__u253E_/* $VF was: spr▕┾ */() + a.spr_u2595__u253E_/* $VF was: spr▕┾ */()) * ax;
         d5 = sprgprx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * axx + a.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * d7;
      } else {
         d4 = sprgprx.spr_u2595__u253E_/* $VF was: spr▕┾ */() * ax + a.spr_u2595__u253E_/* $VF was: spr▕┾ */() * d6;
         d5 = (sprgprx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() + a.spr_u3180__u253D_/* $VF was: sprㆀ┽ */()) * axx;
      }

      return new sprgpr(d4, d5);
   }

   private boolean spr_u2507__u253D_() {
      return this.spr_u2508__u253D_().spr_u2018__u253D_() == sprsor.spr_u201C_ || this.spr_u2508__u253D_().spr_u2018__u253D_() == sprsor.spr_u2020_;
   }

   private sprimr spr_u2508__u253D_() {
      return (sprimr)this.spr_u322D__u20DF__u224B_();
   }

   private static com.spire.presentation.packages.sprzlr spr_u232D__u253C_(com.spire.presentation.packages.sprhor arg0) {
      double recoveredValue0 = 0.0D;
      double recoveredValue1 = 0.0D;
      double recoveredValue2 = 1.7976931348623157e+308D;
      double recoveredValue3 = 1.7976931348623157e+308D;
      double recoveredValue4 = -1.7976931348623157e+308D;
      double recoveredValue5 = -1.7976931348623157e+308D;
      com.spire.presentation.packages.sproor recoveredValue6 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
      java.util.Iterator recoveredValue7 = ((java.lang.Iterable)(recoveredValue6)).iterator();
      java.util.Iterator recoveredValue8 = recoveredValue7;
      double recoveredValue9 = (double)(recoveredValue0);
      double recoveredValue10 = (double)(recoveredValue1);
      double recoveredValue11 = (double)(recoveredValue2);
      double recoveredValue12 = (double)(recoveredValue3);
      double recoveredValue13 = (double)(recoveredValue4);
      double recoveredValue14 = (double)(recoveredValue5);
      java.util.Iterator recoveredValue15 = (java.util.Iterator)(recoveredValue7);
      looprecoveredValue16: while (true) {
         boolean recoveredValue17 = ((java.util.Iterator)(recoveredValue15)).hasNext();
         if ((recoveredValue17 ? 1 : 0) == 0) {
            int recoveredValue18 = (recoveredValue11 > 1.7976931348623157e+308D ? 1 : recoveredValue11 == 1.7976931348623157e+308D ? 0 : -1);
            if (recoveredValue18 == 0) {
               double recoveredValue19 = 0.0D;
               int recoveredValue20 = (recoveredValue12 > 1.7976931348623157e+308D ? 1 : recoveredValue12 == 1.7976931348623157e+308D ? 0 : -1);
               if (recoveredValue20 == 0) {
                  double recoveredValue21 = 0.0D;
                  com.spire.presentation.packages.sprzlr recoveredValue23 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue21), (double)(recoveredValue19));
                  return (com.spire.presentation.packages.sprzlr)(recoveredValue23);
               } else {
                  int recoveredValue24 = (recoveredValue14 > -1.7976931348623157e+308D ? 1 : recoveredValue14 == -1.7976931348623157e+308D ? 0 : -1);
                  if (recoveredValue24 != 0) {
                     double recoveredValue25 = (recoveredValue14 - recoveredValue12);
                     double recoveredValue26 = java.lang.Math.abs((double)(recoveredValue25));
                     double recoveredValue27 = recoveredValue26;
                     com.spire.presentation.packages.sprzlr recoveredValue29 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue27), (double)(recoveredValue19));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue29);
                  } else {
                     double recoveredValue30 = 0.0D;
                     com.spire.presentation.packages.sprzlr recoveredValue32 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue30), (double)(recoveredValue19));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue32);
                  }
               }
            } else {
               int recoveredValue33 = (recoveredValue13 > -1.7976931348623157e+308D ? 1 : recoveredValue13 == -1.7976931348623157e+308D ? 0 : -1);
               if (recoveredValue33 != 0) {
                  double recoveredValue34 = (recoveredValue13 - recoveredValue11);
                  double recoveredValue35 = java.lang.Math.abs((double)(recoveredValue34));
                  double recoveredValue36 = recoveredValue35;
                  int recoveredValue37 = (recoveredValue12 > 1.7976931348623157e+308D ? 1 : recoveredValue12 == 1.7976931348623157e+308D ? 0 : -1);
                  if (recoveredValue37 == 0) {
                     double recoveredValue38 = 0.0D;
                     com.spire.presentation.packages.sprzlr recoveredValue40 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue38), (double)(recoveredValue36));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue40);
                  } else {
                     int recoveredValue41 = (recoveredValue14 > -1.7976931348623157e+308D ? 1 : recoveredValue14 == -1.7976931348623157e+308D ? 0 : -1);
                     if (recoveredValue41 != 0) {
                        double recoveredValue42 = (recoveredValue14 - recoveredValue12);
                        double recoveredValue43 = java.lang.Math.abs((double)(recoveredValue42));
                        double recoveredValue44 = recoveredValue43;
                        com.spire.presentation.packages.sprzlr recoveredValue46 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue44), (double)(recoveredValue36));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue46);
                     } else {
                        double recoveredValue47 = 0.0D;
                        com.spire.presentation.packages.sprzlr recoveredValue49 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue47), (double)(recoveredValue36));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue49);
                     }
                  }
               } else {
                  double recoveredValue50 = 0.0D;
                  int recoveredValue51 = (recoveredValue12 > 1.7976931348623157e+308D ? 1 : recoveredValue12 == 1.7976931348623157e+308D ? 0 : -1);
                  if (recoveredValue51 == 0) {
                     double recoveredValue52 = 0.0D;
                     com.spire.presentation.packages.sprzlr recoveredValue54 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue52), (double)(recoveredValue50));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue54);
                  } else {
                     int recoveredValue55 = (recoveredValue14 > -1.7976931348623157e+308D ? 1 : recoveredValue14 == -1.7976931348623157e+308D ? 0 : -1);
                     if (recoveredValue55 != 0) {
                        double recoveredValue56 = (recoveredValue14 - recoveredValue12);
                        double recoveredValue57 = java.lang.Math.abs((double)(recoveredValue56));
                        double recoveredValue58 = recoveredValue57;
                        com.spire.presentation.packages.sprzlr recoveredValue60 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue58), (double)(recoveredValue50));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue60);
                     } else {
                        double recoveredValue61 = 0.0D;
                        com.spire.presentation.packages.sprzlr recoveredValue63 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue61), (double)(recoveredValue50));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue63);
                     }
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue64 = ((java.util.Iterator)(recoveredValue8)).next();
            com.spire.presentation.packages.sprhor recoveredValue65 = (com.spire.presentation.packages.sprhor)(recoveredValue64);
            com.spire.presentation.packages.sprglr recoveredValue66 = ((com.spire.presentation.packages.sprhor)(recoveredValue65)).spr_u2593__u253E_();
            double recoveredValue67 = ((com.spire.presentation.packages.sprglr)(recoveredValue66)).spr_uFE34__u00A9_();
            double recoveredValue68 = recoveredValue67;
            com.spire.presentation.packages.sprglr recoveredValue69 = ((com.spire.presentation.packages.sprhor)(recoveredValue65)).spr_u2593__u253E_();
            double recoveredValue70 = ((com.spire.presentation.packages.sprglr)(recoveredValue69)).spr_u2159__u253F_();
            double recoveredValue71 = recoveredValue70;
            int recoveredValue72 = (recoveredValue70 > 0.0D ? 1 : recoveredValue70 == 0.0D ? 0 : -1);
            if (recoveredValue72 <= 0) {
               double recoveredValue73 = (recoveredValue9 + recoveredValue71);
               double recoveredValue74 = recoveredValue73;
               int recoveredValue75 = (recoveredValue68 > 0.0D ? 1 : recoveredValue68 == 0.0D ? 0 : -1);
               if (recoveredValue75 <= 0) {
                  double recoveredValue76 = (recoveredValue10 + recoveredValue68);
                  double recoveredValue77 = recoveredValue76;
                  double recoveredValue78 = (double)(recoveredValue74);
                  double recoveredValue79 = (double)(recoveredValue77);
                  double recoveredValue80 = (double)(recoveredValue11);
                  double recoveredValue81 = (double)(recoveredValue12);
                  double recoveredValue82 = (double)(recoveredValue13);
                  double recoveredValue83 = (double)(recoveredValue14);
                  java.util.Iterator recoveredValue84 = (java.util.Iterator)(recoveredValue8);
                  recoveredValue9 = recoveredValue78;
                  recoveredValue10 = recoveredValue79;
                  recoveredValue11 = recoveredValue80;
                  recoveredValue12 = recoveredValue81;
                  recoveredValue13 = recoveredValue82;
                  recoveredValue14 = recoveredValue83;
                  recoveredValue15 = recoveredValue84;
                  continue looprecoveredValue16;
               } else {
                  double recoveredValue85 = java.lang.Math.min((double)(recoveredValue12), (double)(recoveredValue10));
                  double recoveredValue86 = recoveredValue85;
                  double recoveredValue87 = (recoveredValue10 + recoveredValue68);
                  double recoveredValue88 = java.lang.Math.max((double)(recoveredValue14), (double)(recoveredValue87));
                  double recoveredValue89 = recoveredValue88;
                  double recoveredValue90 = (recoveredValue10 + recoveredValue68);
                  double recoveredValue91 = recoveredValue90;
                  double recoveredValue92 = (double)(recoveredValue74);
                  double recoveredValue93 = (double)(recoveredValue91);
                  double recoveredValue94 = (double)(recoveredValue11);
                  double recoveredValue95 = (double)(recoveredValue86);
                  double recoveredValue96 = (double)(recoveredValue13);
                  double recoveredValue97 = (double)(recoveredValue89);
                  java.util.Iterator recoveredValue98 = (java.util.Iterator)(recoveredValue8);
                  recoveredValue9 = recoveredValue92;
                  recoveredValue10 = recoveredValue93;
                  recoveredValue11 = recoveredValue94;
                  recoveredValue12 = recoveredValue95;
                  recoveredValue13 = recoveredValue96;
                  recoveredValue14 = recoveredValue97;
                  recoveredValue15 = recoveredValue98;
                  continue looprecoveredValue16;
               }
            } else {
               double recoveredValue99 = java.lang.Math.min((double)(recoveredValue11), (double)(recoveredValue9));
               double recoveredValue100 = recoveredValue99;
               double recoveredValue101 = (recoveredValue9 + recoveredValue71);
               double recoveredValue102 = java.lang.Math.max((double)(recoveredValue13), (double)(recoveredValue101));
               double recoveredValue103 = recoveredValue102;
               double recoveredValue104 = (recoveredValue9 + recoveredValue71);
               double recoveredValue105 = recoveredValue104;
               int recoveredValue106 = (recoveredValue68 > 0.0D ? 1 : recoveredValue68 == 0.0D ? 0 : -1);
               if (recoveredValue106 <= 0) {
                  double recoveredValue107 = (recoveredValue10 + recoveredValue68);
                  double recoveredValue108 = recoveredValue107;
                  double recoveredValue109 = (double)(recoveredValue105);
                  double recoveredValue110 = (double)(recoveredValue108);
                  double recoveredValue111 = (double)(recoveredValue100);
                  double recoveredValue112 = (double)(recoveredValue12);
                  double recoveredValue113 = (double)(recoveredValue103);
                  double recoveredValue114 = (double)(recoveredValue14);
                  java.util.Iterator recoveredValue115 = (java.util.Iterator)(recoveredValue8);
                  recoveredValue9 = recoveredValue109;
                  recoveredValue10 = recoveredValue110;
                  recoveredValue11 = recoveredValue111;
                  recoveredValue12 = recoveredValue112;
                  recoveredValue13 = recoveredValue113;
                  recoveredValue14 = recoveredValue114;
                  recoveredValue15 = recoveredValue115;
                  continue looprecoveredValue16;
               } else {
                  double recoveredValue116 = java.lang.Math.min((double)(recoveredValue12), (double)(recoveredValue10));
                  double recoveredValue117 = recoveredValue116;
                  double recoveredValue118 = (recoveredValue10 + recoveredValue68);
                  double recoveredValue119 = java.lang.Math.max((double)(recoveredValue14), (double)(recoveredValue118));
                  double recoveredValue120 = recoveredValue119;
                  double recoveredValue121 = (recoveredValue10 + recoveredValue68);
                  double recoveredValue122 = recoveredValue121;
                  double recoveredValue123 = (double)(recoveredValue105);
                  double recoveredValue124 = (double)(recoveredValue122);
                  double recoveredValue125 = (double)(recoveredValue100);
                  double recoveredValue126 = (double)(recoveredValue117);
                  double recoveredValue127 = (double)(recoveredValue103);
                  double recoveredValue128 = (double)(recoveredValue120);
                  java.util.Iterator recoveredValue129 = (java.util.Iterator)(recoveredValue8);
                  recoveredValue9 = recoveredValue123;
                  recoveredValue10 = recoveredValue124;
                  recoveredValue11 = recoveredValue125;
                  recoveredValue12 = recoveredValue126;
                  recoveredValue13 = recoveredValue127;
                  recoveredValue14 = recoveredValue128;
                  recoveredValue15 = recoveredValue129;
                  continue looprecoveredValue16;
               }
            }
         }
      }
   }

   private void spr_u3181__u253C_(com.spire.presentation.packages.sprhor arg0) {
      com.spire.presentation.packages.sprimr recoveredValue0 = this.spr_u2508__u253D_();
      com.spire.presentation.packages.sprsor recoveredValue1 = ((com.spire.presentation.packages.sprimr)(recoveredValue0)).spr_u2018__u253D_();
      com.spire.presentation.packages.sprsor recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprsor recoveredValue3 = com.spire.presentation.packages.sprsor.spr_u201C_;
      if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(recoveredValue3))) {
         int recoveredValue4 = 1;
         com.spire.presentation.packages.sproor recoveredValue5 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
         int recoveredValue6 = ((com.spire.presentation.packages.sproor)(recoveredValue5)).size();
         int recoveredValue7 = recoveredValue6;
         double recoveredValue8 = 0.0D;
         double recoveredValue9 = 0.0D;
         if (recoveredValue4 == 0) {
            int recoveredValue10 = 0;
            double recoveredValue11 = (double)(recoveredValue8);
            double recoveredValue12 = (double)(recoveredValue9);
            int recoveredValue13 = (int)(recoveredValue10);
            int recoveredValue14 = (int)(recoveredValue4);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 == 0) {
                  if (recoveredValue13 >= recoveredValue7) {
                     return;
                  } else {
                     com.spire.presentation.packages.sproor recoveredValue16 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                     java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.sproor)(recoveredValue16)).get((int)(recoveredValue13));
                     com.spire.presentation.packages.sprhor recoveredValue18 = (com.spire.presentation.packages.sprhor)(recoveredValue17);
                     com.spire.presentation.packages.sprhor recoveredValue19 = recoveredValue18;
                     boolean recoveredValue20 = this.spr_u2507__u253D_();
                     if ((recoveredValue20 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprglr recoveredValue21 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue22 = ((com.spire.presentation.packages.sprglr)(recoveredValue21)).spr_u2159__u253F_();
                        com.spire.presentation.packages.sprimr recoveredValue23 = this.spr_u2508__u253D_();
                        com.spire.presentation.packages.sprior recoveredValue24 = ((com.spire.presentation.packages.sprimr)(recoveredValue23)).spr_u2023__u253D_();
                        double recoveredValue25 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue19), (double)(recoveredValue11), (double)(recoveredValue22), (com.spire.presentation.packages.sprior)(recoveredValue24));
                        double recoveredValue26 = (recoveredValue11 + recoveredValue25);
                        double recoveredValue27 = recoveredValue26;
                        if (recoveredValue4 == 0) {
                           int recoveredValue28 = (recoveredValue13 + 1);
                           int recoveredValue29 = recoveredValue28;
                           double recoveredValue30 = (double)(recoveredValue27);
                           double recoveredValue31 = (double)(recoveredValue12);
                           int recoveredValue32 = (int)(recoveredValue29);
                           int recoveredValue33 = (int)(recoveredValue4);
                           recoveredValue11 = recoveredValue30;
                           recoveredValue12 = recoveredValue31;
                           recoveredValue13 = recoveredValue32;
                           recoveredValue14 = recoveredValue33;
                           continue looprecoveredValue15;
                        } else {
                           int recoveredValue34 = (recoveredValue13 + -1);
                           int recoveredValue35 = recoveredValue34;
                           double recoveredValue36 = (double)(recoveredValue27);
                           double recoveredValue37 = (double)(recoveredValue12);
                           int recoveredValue38 = (int)(recoveredValue35);
                           int recoveredValue39 = (int)(recoveredValue4);
                           recoveredValue11 = recoveredValue36;
                           recoveredValue12 = recoveredValue37;
                           recoveredValue13 = recoveredValue38;
                           recoveredValue14 = recoveredValue39;
                           continue looprecoveredValue15;
                        }
                     } else {
                        com.spire.presentation.packages.sprglr recoveredValue40 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue41 = ((com.spire.presentation.packages.sprglr)(recoveredValue40)).spr_uFE34__u00A9_();
                        com.spire.presentation.packages.sprimr recoveredValue42 = this.spr_u2508__u253D_();
                        com.spire.presentation.packages.sprwir recoveredValue43 = ((com.spire.presentation.packages.sprimr)(recoveredValue42)).spr_u2449__u253C_();
                        double recoveredValue44 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue19), (double)(recoveredValue12), (double)(recoveredValue41), (com.spire.presentation.packages.sprwir)(recoveredValue43));
                        double recoveredValue45 = (recoveredValue12 + recoveredValue44);
                        double recoveredValue46 = recoveredValue45;
                        if (recoveredValue4 == 0) {
                           int recoveredValue47 = (recoveredValue13 + 1);
                           int recoveredValue48 = recoveredValue47;
                           double recoveredValue49 = (double)(recoveredValue11);
                           double recoveredValue50 = (double)(recoveredValue46);
                           int recoveredValue51 = (int)(recoveredValue48);
                           int recoveredValue52 = (int)(recoveredValue4);
                           recoveredValue11 = recoveredValue49;
                           recoveredValue12 = recoveredValue50;
                           recoveredValue13 = recoveredValue51;
                           recoveredValue14 = recoveredValue52;
                           continue looprecoveredValue15;
                        } else {
                           int recoveredValue53 = (recoveredValue13 + -1);
                           int recoveredValue54 = recoveredValue53;
                           double recoveredValue55 = (double)(recoveredValue11);
                           double recoveredValue56 = (double)(recoveredValue46);
                           int recoveredValue57 = (int)(recoveredValue54);
                           int recoveredValue58 = (int)(recoveredValue4);
                           recoveredValue11 = recoveredValue55;
                           recoveredValue12 = recoveredValue56;
                           recoveredValue13 = recoveredValue57;
                           recoveredValue14 = recoveredValue58;
                           continue looprecoveredValue15;
                        }
                     }
                  }
               } else {
                  if (recoveredValue13 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sproor recoveredValue59 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                     java.lang.Object recoveredValue60 = ((com.spire.presentation.packages.sproor)(recoveredValue59)).get((int)(recoveredValue13));
                     com.spire.presentation.packages.sprhor recoveredValue61 = (com.spire.presentation.packages.sprhor)(recoveredValue60);
                     com.spire.presentation.packages.sprhor recoveredValue62 = recoveredValue61;
                     boolean recoveredValue63 = this.spr_u2507__u253D_();
                     if ((recoveredValue63 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprglr recoveredValue64 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue65 = ((com.spire.presentation.packages.sprglr)(recoveredValue64)).spr_u2159__u253F_();
                        com.spire.presentation.packages.sprimr recoveredValue66 = this.spr_u2508__u253D_();
                        com.spire.presentation.packages.sprior recoveredValue67 = ((com.spire.presentation.packages.sprimr)(recoveredValue66)).spr_u2023__u253D_();
                        double recoveredValue68 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue62), (double)(recoveredValue11), (double)(recoveredValue65), (com.spire.presentation.packages.sprior)(recoveredValue67));
                        double recoveredValue69 = (recoveredValue11 + recoveredValue68);
                        double recoveredValue70 = recoveredValue69;
                        if (recoveredValue4 == 0) {
                           int recoveredValue71 = (recoveredValue13 + 1);
                           int recoveredValue72 = recoveredValue71;
                           double recoveredValue73 = (double)(recoveredValue70);
                           double recoveredValue74 = (double)(recoveredValue12);
                           int recoveredValue75 = (int)(recoveredValue72);
                           int recoveredValue76 = (int)(recoveredValue4);
                           recoveredValue11 = recoveredValue73;
                           recoveredValue12 = recoveredValue74;
                           recoveredValue13 = recoveredValue75;
                           recoveredValue14 = recoveredValue76;
                           continue looprecoveredValue15;
                        } else {
                           int recoveredValue77 = (recoveredValue13 + -1);
                           int recoveredValue78 = recoveredValue77;
                           double recoveredValue79 = (double)(recoveredValue70);
                           double recoveredValue80 = (double)(recoveredValue12);
                           int recoveredValue81 = (int)(recoveredValue78);
                           int recoveredValue82 = (int)(recoveredValue4);
                           recoveredValue11 = recoveredValue79;
                           recoveredValue12 = recoveredValue80;
                           recoveredValue13 = recoveredValue81;
                           recoveredValue14 = recoveredValue82;
                           continue looprecoveredValue15;
                        }
                     } else {
                        com.spire.presentation.packages.sprglr recoveredValue83 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue84 = ((com.spire.presentation.packages.sprglr)(recoveredValue83)).spr_uFE34__u00A9_();
                        com.spire.presentation.packages.sprimr recoveredValue85 = this.spr_u2508__u253D_();
                        com.spire.presentation.packages.sprwir recoveredValue86 = ((com.spire.presentation.packages.sprimr)(recoveredValue85)).spr_u2449__u253C_();
                        double recoveredValue87 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue62), (double)(recoveredValue12), (double)(recoveredValue84), (com.spire.presentation.packages.sprwir)(recoveredValue86));
                        double recoveredValue88 = (recoveredValue12 + recoveredValue87);
                        double recoveredValue89 = recoveredValue88;
                        if (recoveredValue4 == 0) {
                           int recoveredValue90 = (recoveredValue13 + 1);
                           int recoveredValue91 = recoveredValue90;
                           double recoveredValue92 = (double)(recoveredValue11);
                           double recoveredValue93 = (double)(recoveredValue89);
                           int recoveredValue94 = (int)(recoveredValue91);
                           int recoveredValue95 = (int)(recoveredValue4);
                           recoveredValue11 = recoveredValue92;
                           recoveredValue12 = recoveredValue93;
                           recoveredValue13 = recoveredValue94;
                           recoveredValue14 = recoveredValue95;
                           continue looprecoveredValue15;
                        } else {
                           int recoveredValue96 = (recoveredValue13 + -1);
                           int recoveredValue97 = recoveredValue96;
                           double recoveredValue98 = (double)(recoveredValue11);
                           double recoveredValue99 = (double)(recoveredValue89);
                           int recoveredValue100 = (int)(recoveredValue97);
                           int recoveredValue101 = (int)(recoveredValue4);
                           recoveredValue11 = recoveredValue98;
                           recoveredValue12 = recoveredValue99;
                           recoveredValue13 = recoveredValue100;
                           recoveredValue14 = recoveredValue101;
                           continue looprecoveredValue15;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue102 = (recoveredValue7 - 1);
            int recoveredValue103 = recoveredValue102;
            double recoveredValue104 = (double)(recoveredValue8);
            double recoveredValue105 = (double)(recoveredValue9);
            int recoveredValue106 = (int)(recoveredValue103);
            int recoveredValue107 = (int)(recoveredValue4);
            looprecoveredValue108: while (true) {
               if (recoveredValue107 == 0) {
                  if (recoveredValue106 >= recoveredValue7) {
                     return;
                  } else {
                     com.spire.presentation.packages.sproor recoveredValue109 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                     java.lang.Object recoveredValue110 = ((com.spire.presentation.packages.sproor)(recoveredValue109)).get((int)(recoveredValue106));
                     com.spire.presentation.packages.sprhor recoveredValue111 = (com.spire.presentation.packages.sprhor)(recoveredValue110);
                     com.spire.presentation.packages.sprhor recoveredValue112 = recoveredValue111;
                     boolean recoveredValue113 = this.spr_u2507__u253D_();
                     if ((recoveredValue113 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprglr recoveredValue114 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue115 = ((com.spire.presentation.packages.sprglr)(recoveredValue114)).spr_u2159__u253F_();
                        com.spire.presentation.packages.sprimr recoveredValue116 = this.spr_u2508__u253D_();
                        com.spire.presentation.packages.sprior recoveredValue117 = ((com.spire.presentation.packages.sprimr)(recoveredValue116)).spr_u2023__u253D_();
                        double recoveredValue118 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue112), (double)(recoveredValue104), (double)(recoveredValue115), (com.spire.presentation.packages.sprior)(recoveredValue117));
                        double recoveredValue119 = (recoveredValue104 + recoveredValue118);
                        double recoveredValue120 = recoveredValue119;
                        if (recoveredValue4 == 0) {
                           int recoveredValue121 = (recoveredValue106 + 1);
                           int recoveredValue122 = recoveredValue121;
                           double recoveredValue123 = (double)(recoveredValue120);
                           double recoveredValue124 = (double)(recoveredValue105);
                           int recoveredValue125 = (int)(recoveredValue122);
                           int recoveredValue126 = (int)(recoveredValue4);
                           recoveredValue104 = recoveredValue123;
                           recoveredValue105 = recoveredValue124;
                           recoveredValue106 = recoveredValue125;
                           recoveredValue107 = recoveredValue126;
                           continue looprecoveredValue108;
                        } else {
                           int recoveredValue127 = (recoveredValue106 + -1);
                           int recoveredValue128 = recoveredValue127;
                           double recoveredValue129 = (double)(recoveredValue120);
                           double recoveredValue130 = (double)(recoveredValue105);
                           int recoveredValue131 = (int)(recoveredValue128);
                           int recoveredValue132 = (int)(recoveredValue4);
                           recoveredValue104 = recoveredValue129;
                           recoveredValue105 = recoveredValue130;
                           recoveredValue106 = recoveredValue131;
                           recoveredValue107 = recoveredValue132;
                           continue looprecoveredValue108;
                        }
                     } else {
                        com.spire.presentation.packages.sprglr recoveredValue133 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue134 = ((com.spire.presentation.packages.sprglr)(recoveredValue133)).spr_uFE34__u00A9_();
                        com.spire.presentation.packages.sprimr recoveredValue135 = this.spr_u2508__u253D_();
                        com.spire.presentation.packages.sprwir recoveredValue136 = ((com.spire.presentation.packages.sprimr)(recoveredValue135)).spr_u2449__u253C_();
                        double recoveredValue137 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue112), (double)(recoveredValue105), (double)(recoveredValue134), (com.spire.presentation.packages.sprwir)(recoveredValue136));
                        double recoveredValue138 = (recoveredValue105 + recoveredValue137);
                        double recoveredValue139 = recoveredValue138;
                        if (recoveredValue4 == 0) {
                           int recoveredValue140 = (recoveredValue106 + 1);
                           int recoveredValue141 = recoveredValue140;
                           double recoveredValue142 = (double)(recoveredValue104);
                           double recoveredValue143 = (double)(recoveredValue139);
                           int recoveredValue144 = (int)(recoveredValue141);
                           int recoveredValue145 = (int)(recoveredValue4);
                           recoveredValue104 = recoveredValue142;
                           recoveredValue105 = recoveredValue143;
                           recoveredValue106 = recoveredValue144;
                           recoveredValue107 = recoveredValue145;
                           continue looprecoveredValue108;
                        } else {
                           int recoveredValue146 = (recoveredValue106 + -1);
                           int recoveredValue147 = recoveredValue146;
                           double recoveredValue148 = (double)(recoveredValue104);
                           double recoveredValue149 = (double)(recoveredValue139);
                           int recoveredValue150 = (int)(recoveredValue147);
                           int recoveredValue151 = (int)(recoveredValue4);
                           recoveredValue104 = recoveredValue148;
                           recoveredValue105 = recoveredValue149;
                           recoveredValue106 = recoveredValue150;
                           recoveredValue107 = recoveredValue151;
                           continue looprecoveredValue108;
                        }
                     }
                  }
               } else {
                  if (recoveredValue106 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sproor recoveredValue152 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                     java.lang.Object recoveredValue153 = ((com.spire.presentation.packages.sproor)(recoveredValue152)).get((int)(recoveredValue106));
                     com.spire.presentation.packages.sprhor recoveredValue154 = (com.spire.presentation.packages.sprhor)(recoveredValue153);
                     com.spire.presentation.packages.sprhor recoveredValue155 = recoveredValue154;
                     boolean recoveredValue156 = this.spr_u2507__u253D_();
                     if ((recoveredValue156 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprglr recoveredValue157 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue158 = ((com.spire.presentation.packages.sprglr)(recoveredValue157)).spr_u2159__u253F_();
                        com.spire.presentation.packages.sprimr recoveredValue159 = this.spr_u2508__u253D_();
                        com.spire.presentation.packages.sprior recoveredValue160 = ((com.spire.presentation.packages.sprimr)(recoveredValue159)).spr_u2023__u253D_();
                        double recoveredValue161 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue155), (double)(recoveredValue104), (double)(recoveredValue158), (com.spire.presentation.packages.sprior)(recoveredValue160));
                        double recoveredValue162 = (recoveredValue104 + recoveredValue161);
                        double recoveredValue163 = recoveredValue162;
                        if (recoveredValue4 == 0) {
                           int recoveredValue164 = (recoveredValue106 + 1);
                           int recoveredValue165 = recoveredValue164;
                           double recoveredValue166 = (double)(recoveredValue163);
                           double recoveredValue167 = (double)(recoveredValue105);
                           int recoveredValue168 = (int)(recoveredValue165);
                           int recoveredValue169 = (int)(recoveredValue4);
                           recoveredValue104 = recoveredValue166;
                           recoveredValue105 = recoveredValue167;
                           recoveredValue106 = recoveredValue168;
                           recoveredValue107 = recoveredValue169;
                           continue looprecoveredValue108;
                        } else {
                           int recoveredValue170 = (recoveredValue106 + -1);
                           int recoveredValue171 = recoveredValue170;
                           double recoveredValue172 = (double)(recoveredValue163);
                           double recoveredValue173 = (double)(recoveredValue105);
                           int recoveredValue174 = (int)(recoveredValue171);
                           int recoveredValue175 = (int)(recoveredValue4);
                           recoveredValue104 = recoveredValue172;
                           recoveredValue105 = recoveredValue173;
                           recoveredValue106 = recoveredValue174;
                           recoveredValue107 = recoveredValue175;
                           continue looprecoveredValue108;
                        }
                     } else {
                        com.spire.presentation.packages.sprglr recoveredValue176 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                        double recoveredValue177 = ((com.spire.presentation.packages.sprglr)(recoveredValue176)).spr_uFE34__u00A9_();
                        com.spire.presentation.packages.sprimr recoveredValue178 = this.spr_u2508__u253D_();
                        com.spire.presentation.packages.sprwir recoveredValue179 = ((com.spire.presentation.packages.sprimr)(recoveredValue178)).spr_u2449__u253C_();
                        double recoveredValue180 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue155), (double)(recoveredValue105), (double)(recoveredValue177), (com.spire.presentation.packages.sprwir)(recoveredValue179));
                        double recoveredValue181 = (recoveredValue105 + recoveredValue180);
                        double recoveredValue182 = recoveredValue181;
                        if (recoveredValue4 == 0) {
                           int recoveredValue183 = (recoveredValue106 + 1);
                           int recoveredValue184 = recoveredValue183;
                           double recoveredValue185 = (double)(recoveredValue104);
                           double recoveredValue186 = (double)(recoveredValue182);
                           int recoveredValue187 = (int)(recoveredValue184);
                           int recoveredValue188 = (int)(recoveredValue4);
                           recoveredValue104 = recoveredValue185;
                           recoveredValue105 = recoveredValue186;
                           recoveredValue106 = recoveredValue187;
                           recoveredValue107 = recoveredValue188;
                           continue looprecoveredValue108;
                        } else {
                           int recoveredValue189 = (recoveredValue106 + -1);
                           int recoveredValue190 = recoveredValue189;
                           double recoveredValue191 = (double)(recoveredValue104);
                           double recoveredValue192 = (double)(recoveredValue182);
                           int recoveredValue193 = (int)(recoveredValue190);
                           int recoveredValue194 = (int)(recoveredValue4);
                           recoveredValue104 = recoveredValue191;
                           recoveredValue105 = recoveredValue192;
                           recoveredValue106 = recoveredValue193;
                           recoveredValue107 = recoveredValue194;
                           continue looprecoveredValue108;
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprsor recoveredValue195 = com.spire.presentation.packages.sprsor.spr_u2026_;
         if (((java.lang.Object)(recoveredValue2)) != ((java.lang.Object)(recoveredValue195))) {
            int recoveredValue196 = 0;
            com.spire.presentation.packages.sproor recoveredValue197 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
            int recoveredValue198 = ((com.spire.presentation.packages.sproor)(recoveredValue197)).size();
            int recoveredValue199 = recoveredValue198;
            double recoveredValue200 = 0.0D;
            double recoveredValue201 = 0.0D;
            if (recoveredValue196 == 0) {
               int recoveredValue202 = 0;
               double recoveredValue203 = (double)(recoveredValue200);
               double recoveredValue204 = (double)(recoveredValue201);
               int recoveredValue205 = (int)(recoveredValue202);
               int recoveredValue206 = (int)(recoveredValue196);
               looprecoveredValue207: while (true) {
                  if (recoveredValue206 == 0) {
                     if (recoveredValue205 >= recoveredValue199) {
                        return;
                     } else {
                        com.spire.presentation.packages.sproor recoveredValue208 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue209 = ((com.spire.presentation.packages.sproor)(recoveredValue208)).get((int)(recoveredValue205));
                        com.spire.presentation.packages.sprhor recoveredValue210 = (com.spire.presentation.packages.sprhor)(recoveredValue209);
                        com.spire.presentation.packages.sprhor recoveredValue211 = recoveredValue210;
                        boolean recoveredValue212 = this.spr_u2507__u253D_();
                        if ((recoveredValue212 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprglr recoveredValue213 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue214 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_u2159__u253F_();
                           com.spire.presentation.packages.sprimr recoveredValue215 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprior recoveredValue216 = ((com.spire.presentation.packages.sprimr)(recoveredValue215)).spr_u2023__u253D_();
                           double recoveredValue217 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue211), (double)(recoveredValue203), (double)(recoveredValue214), (com.spire.presentation.packages.sprior)(recoveredValue216));
                           double recoveredValue218 = (recoveredValue203 + recoveredValue217);
                           double recoveredValue219 = recoveredValue218;
                           if (recoveredValue196 == 0) {
                              int recoveredValue220 = (recoveredValue205 + 1);
                              int recoveredValue221 = recoveredValue220;
                              double recoveredValue222 = (double)(recoveredValue219);
                              double recoveredValue223 = (double)(recoveredValue204);
                              int recoveredValue224 = (int)(recoveredValue221);
                              int recoveredValue225 = (int)(recoveredValue196);
                              recoveredValue203 = recoveredValue222;
                              recoveredValue204 = recoveredValue223;
                              recoveredValue205 = recoveredValue224;
                              recoveredValue206 = recoveredValue225;
                              continue looprecoveredValue207;
                           } else {
                              int recoveredValue226 = (recoveredValue205 + -1);
                              int recoveredValue227 = recoveredValue226;
                              double recoveredValue228 = (double)(recoveredValue219);
                              double recoveredValue229 = (double)(recoveredValue204);
                              int recoveredValue230 = (int)(recoveredValue227);
                              int recoveredValue231 = (int)(recoveredValue196);
                              recoveredValue203 = recoveredValue228;
                              recoveredValue204 = recoveredValue229;
                              recoveredValue205 = recoveredValue230;
                              recoveredValue206 = recoveredValue231;
                              continue looprecoveredValue207;
                           }
                        } else {
                           com.spire.presentation.packages.sprglr recoveredValue232 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue233 = ((com.spire.presentation.packages.sprglr)(recoveredValue232)).spr_uFE34__u00A9_();
                           com.spire.presentation.packages.sprimr recoveredValue234 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprwir recoveredValue235 = ((com.spire.presentation.packages.sprimr)(recoveredValue234)).spr_u2449__u253C_();
                           double recoveredValue236 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue211), (double)(recoveredValue204), (double)(recoveredValue233), (com.spire.presentation.packages.sprwir)(recoveredValue235));
                           double recoveredValue237 = (recoveredValue204 + recoveredValue236);
                           double recoveredValue238 = recoveredValue237;
                           if (recoveredValue196 == 0) {
                              int recoveredValue239 = (recoveredValue205 + 1);
                              int recoveredValue240 = recoveredValue239;
                              double recoveredValue241 = (double)(recoveredValue203);
                              double recoveredValue242 = (double)(recoveredValue238);
                              int recoveredValue243 = (int)(recoveredValue240);
                              int recoveredValue244 = (int)(recoveredValue196);
                              recoveredValue203 = recoveredValue241;
                              recoveredValue204 = recoveredValue242;
                              recoveredValue205 = recoveredValue243;
                              recoveredValue206 = recoveredValue244;
                              continue looprecoveredValue207;
                           } else {
                              int recoveredValue245 = (recoveredValue205 + -1);
                              int recoveredValue246 = recoveredValue245;
                              double recoveredValue247 = (double)(recoveredValue203);
                              double recoveredValue248 = (double)(recoveredValue238);
                              int recoveredValue249 = (int)(recoveredValue246);
                              int recoveredValue250 = (int)(recoveredValue196);
                              recoveredValue203 = recoveredValue247;
                              recoveredValue204 = recoveredValue248;
                              recoveredValue205 = recoveredValue249;
                              recoveredValue206 = recoveredValue250;
                              continue looprecoveredValue207;
                           }
                        }
                     }
                  } else {
                     if (recoveredValue205 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sproor recoveredValue251 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue252 = ((com.spire.presentation.packages.sproor)(recoveredValue251)).get((int)(recoveredValue205));
                        com.spire.presentation.packages.sprhor recoveredValue253 = (com.spire.presentation.packages.sprhor)(recoveredValue252);
                        com.spire.presentation.packages.sprhor recoveredValue254 = recoveredValue253;
                        boolean recoveredValue255 = this.spr_u2507__u253D_();
                        if ((recoveredValue255 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprglr recoveredValue256 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue257 = ((com.spire.presentation.packages.sprglr)(recoveredValue256)).spr_u2159__u253F_();
                           com.spire.presentation.packages.sprimr recoveredValue258 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprior recoveredValue259 = ((com.spire.presentation.packages.sprimr)(recoveredValue258)).spr_u2023__u253D_();
                           double recoveredValue260 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue254), (double)(recoveredValue203), (double)(recoveredValue257), (com.spire.presentation.packages.sprior)(recoveredValue259));
                           double recoveredValue261 = (recoveredValue203 + recoveredValue260);
                           double recoveredValue262 = recoveredValue261;
                           if (recoveredValue196 == 0) {
                              int recoveredValue263 = (recoveredValue205 + 1);
                              int recoveredValue264 = recoveredValue263;
                              double recoveredValue265 = (double)(recoveredValue262);
                              double recoveredValue266 = (double)(recoveredValue204);
                              int recoveredValue267 = (int)(recoveredValue264);
                              int recoveredValue268 = (int)(recoveredValue196);
                              recoveredValue203 = recoveredValue265;
                              recoveredValue204 = recoveredValue266;
                              recoveredValue205 = recoveredValue267;
                              recoveredValue206 = recoveredValue268;
                              continue looprecoveredValue207;
                           } else {
                              int recoveredValue269 = (recoveredValue205 + -1);
                              int recoveredValue270 = recoveredValue269;
                              double recoveredValue271 = (double)(recoveredValue262);
                              double recoveredValue272 = (double)(recoveredValue204);
                              int recoveredValue273 = (int)(recoveredValue270);
                              int recoveredValue274 = (int)(recoveredValue196);
                              recoveredValue203 = recoveredValue271;
                              recoveredValue204 = recoveredValue272;
                              recoveredValue205 = recoveredValue273;
                              recoveredValue206 = recoveredValue274;
                              continue looprecoveredValue207;
                           }
                        } else {
                           com.spire.presentation.packages.sprglr recoveredValue275 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue276 = ((com.spire.presentation.packages.sprglr)(recoveredValue275)).spr_uFE34__u00A9_();
                           com.spire.presentation.packages.sprimr recoveredValue277 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprwir recoveredValue278 = ((com.spire.presentation.packages.sprimr)(recoveredValue277)).spr_u2449__u253C_();
                           double recoveredValue279 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue254), (double)(recoveredValue204), (double)(recoveredValue276), (com.spire.presentation.packages.sprwir)(recoveredValue278));
                           double recoveredValue280 = (recoveredValue204 + recoveredValue279);
                           double recoveredValue281 = recoveredValue280;
                           if (recoveredValue196 == 0) {
                              int recoveredValue282 = (recoveredValue205 + 1);
                              int recoveredValue283 = recoveredValue282;
                              double recoveredValue284 = (double)(recoveredValue203);
                              double recoveredValue285 = (double)(recoveredValue281);
                              int recoveredValue286 = (int)(recoveredValue283);
                              int recoveredValue287 = (int)(recoveredValue196);
                              recoveredValue203 = recoveredValue284;
                              recoveredValue204 = recoveredValue285;
                              recoveredValue205 = recoveredValue286;
                              recoveredValue206 = recoveredValue287;
                              continue looprecoveredValue207;
                           } else {
                              int recoveredValue288 = (recoveredValue205 + -1);
                              int recoveredValue289 = recoveredValue288;
                              double recoveredValue290 = (double)(recoveredValue203);
                              double recoveredValue291 = (double)(recoveredValue281);
                              int recoveredValue292 = (int)(recoveredValue289);
                              int recoveredValue293 = (int)(recoveredValue196);
                              recoveredValue203 = recoveredValue290;
                              recoveredValue204 = recoveredValue291;
                              recoveredValue205 = recoveredValue292;
                              recoveredValue206 = recoveredValue293;
                              continue looprecoveredValue207;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue294 = (recoveredValue199 - 1);
               int recoveredValue295 = recoveredValue294;
               double recoveredValue296 = (double)(recoveredValue200);
               double recoveredValue297 = (double)(recoveredValue201);
               int recoveredValue298 = (int)(recoveredValue295);
               int recoveredValue299 = (int)(recoveredValue196);
               looprecoveredValue300: while (true) {
                  if (recoveredValue299 == 0) {
                     if (recoveredValue298 >= recoveredValue199) {
                        return;
                     } else {
                        com.spire.presentation.packages.sproor recoveredValue301 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue302 = ((com.spire.presentation.packages.sproor)(recoveredValue301)).get((int)(recoveredValue298));
                        com.spire.presentation.packages.sprhor recoveredValue303 = (com.spire.presentation.packages.sprhor)(recoveredValue302);
                        com.spire.presentation.packages.sprhor recoveredValue304 = recoveredValue303;
                        boolean recoveredValue305 = this.spr_u2507__u253D_();
                        if ((recoveredValue305 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprglr recoveredValue306 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue307 = ((com.spire.presentation.packages.sprglr)(recoveredValue306)).spr_u2159__u253F_();
                           com.spire.presentation.packages.sprimr recoveredValue308 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprior recoveredValue309 = ((com.spire.presentation.packages.sprimr)(recoveredValue308)).spr_u2023__u253D_();
                           double recoveredValue310 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue304), (double)(recoveredValue296), (double)(recoveredValue307), (com.spire.presentation.packages.sprior)(recoveredValue309));
                           double recoveredValue311 = (recoveredValue296 + recoveredValue310);
                           double recoveredValue312 = recoveredValue311;
                           if (recoveredValue196 == 0) {
                              int recoveredValue313 = (recoveredValue298 + 1);
                              int recoveredValue314 = recoveredValue313;
                              double recoveredValue315 = (double)(recoveredValue312);
                              double recoveredValue316 = (double)(recoveredValue297);
                              int recoveredValue317 = (int)(recoveredValue314);
                              int recoveredValue318 = (int)(recoveredValue196);
                              recoveredValue296 = recoveredValue315;
                              recoveredValue297 = recoveredValue316;
                              recoveredValue298 = recoveredValue317;
                              recoveredValue299 = recoveredValue318;
                              continue looprecoveredValue300;
                           } else {
                              int recoveredValue319 = (recoveredValue298 + -1);
                              int recoveredValue320 = recoveredValue319;
                              double recoveredValue321 = (double)(recoveredValue312);
                              double recoveredValue322 = (double)(recoveredValue297);
                              int recoveredValue323 = (int)(recoveredValue320);
                              int recoveredValue324 = (int)(recoveredValue196);
                              recoveredValue296 = recoveredValue321;
                              recoveredValue297 = recoveredValue322;
                              recoveredValue298 = recoveredValue323;
                              recoveredValue299 = recoveredValue324;
                              continue looprecoveredValue300;
                           }
                        } else {
                           com.spire.presentation.packages.sprglr recoveredValue325 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue326 = ((com.spire.presentation.packages.sprglr)(recoveredValue325)).spr_uFE34__u00A9_();
                           com.spire.presentation.packages.sprimr recoveredValue327 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprwir recoveredValue328 = ((com.spire.presentation.packages.sprimr)(recoveredValue327)).spr_u2449__u253C_();
                           double recoveredValue329 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue304), (double)(recoveredValue297), (double)(recoveredValue326), (com.spire.presentation.packages.sprwir)(recoveredValue328));
                           double recoveredValue330 = (recoveredValue297 + recoveredValue329);
                           double recoveredValue331 = recoveredValue330;
                           if (recoveredValue196 == 0) {
                              int recoveredValue332 = (recoveredValue298 + 1);
                              int recoveredValue333 = recoveredValue332;
                              double recoveredValue334 = (double)(recoveredValue296);
                              double recoveredValue335 = (double)(recoveredValue331);
                              int recoveredValue336 = (int)(recoveredValue333);
                              int recoveredValue337 = (int)(recoveredValue196);
                              recoveredValue296 = recoveredValue334;
                              recoveredValue297 = recoveredValue335;
                              recoveredValue298 = recoveredValue336;
                              recoveredValue299 = recoveredValue337;
                              continue looprecoveredValue300;
                           } else {
                              int recoveredValue338 = (recoveredValue298 + -1);
                              int recoveredValue339 = recoveredValue338;
                              double recoveredValue340 = (double)(recoveredValue296);
                              double recoveredValue341 = (double)(recoveredValue331);
                              int recoveredValue342 = (int)(recoveredValue339);
                              int recoveredValue343 = (int)(recoveredValue196);
                              recoveredValue296 = recoveredValue340;
                              recoveredValue297 = recoveredValue341;
                              recoveredValue298 = recoveredValue342;
                              recoveredValue299 = recoveredValue343;
                              continue looprecoveredValue300;
                           }
                        }
                     }
                  } else {
                     if (recoveredValue298 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sproor recoveredValue344 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue345 = ((com.spire.presentation.packages.sproor)(recoveredValue344)).get((int)(recoveredValue298));
                        com.spire.presentation.packages.sprhor recoveredValue346 = (com.spire.presentation.packages.sprhor)(recoveredValue345);
                        com.spire.presentation.packages.sprhor recoveredValue347 = recoveredValue346;
                        boolean recoveredValue348 = this.spr_u2507__u253D_();
                        if ((recoveredValue348 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprglr recoveredValue349 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue350 = ((com.spire.presentation.packages.sprglr)(recoveredValue349)).spr_u2159__u253F_();
                           com.spire.presentation.packages.sprimr recoveredValue351 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprior recoveredValue352 = ((com.spire.presentation.packages.sprimr)(recoveredValue351)).spr_u2023__u253D_();
                           double recoveredValue353 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue347), (double)(recoveredValue296), (double)(recoveredValue350), (com.spire.presentation.packages.sprior)(recoveredValue352));
                           double recoveredValue354 = (recoveredValue296 + recoveredValue353);
                           double recoveredValue355 = recoveredValue354;
                           if (recoveredValue196 == 0) {
                              int recoveredValue356 = (recoveredValue298 + 1);
                              int recoveredValue357 = recoveredValue356;
                              double recoveredValue358 = (double)(recoveredValue355);
                              double recoveredValue359 = (double)(recoveredValue297);
                              int recoveredValue360 = (int)(recoveredValue357);
                              int recoveredValue361 = (int)(recoveredValue196);
                              recoveredValue296 = recoveredValue358;
                              recoveredValue297 = recoveredValue359;
                              recoveredValue298 = recoveredValue360;
                              recoveredValue299 = recoveredValue361;
                              continue looprecoveredValue300;
                           } else {
                              int recoveredValue362 = (recoveredValue298 + -1);
                              int recoveredValue363 = recoveredValue362;
                              double recoveredValue364 = (double)(recoveredValue355);
                              double recoveredValue365 = (double)(recoveredValue297);
                              int recoveredValue366 = (int)(recoveredValue363);
                              int recoveredValue367 = (int)(recoveredValue196);
                              recoveredValue296 = recoveredValue364;
                              recoveredValue297 = recoveredValue365;
                              recoveredValue298 = recoveredValue366;
                              recoveredValue299 = recoveredValue367;
                              continue looprecoveredValue300;
                           }
                        } else {
                           com.spire.presentation.packages.sprglr recoveredValue368 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue369 = ((com.spire.presentation.packages.sprglr)(recoveredValue368)).spr_uFE34__u00A9_();
                           com.spire.presentation.packages.sprimr recoveredValue370 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprwir recoveredValue371 = ((com.spire.presentation.packages.sprimr)(recoveredValue370)).spr_u2449__u253C_();
                           double recoveredValue372 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue347), (double)(recoveredValue297), (double)(recoveredValue369), (com.spire.presentation.packages.sprwir)(recoveredValue371));
                           double recoveredValue373 = (recoveredValue297 + recoveredValue372);
                           double recoveredValue374 = recoveredValue373;
                           if (recoveredValue196 == 0) {
                              int recoveredValue375 = (recoveredValue298 + 1);
                              int recoveredValue376 = recoveredValue375;
                              double recoveredValue377 = (double)(recoveredValue296);
                              double recoveredValue378 = (double)(recoveredValue374);
                              int recoveredValue379 = (int)(recoveredValue376);
                              int recoveredValue380 = (int)(recoveredValue196);
                              recoveredValue296 = recoveredValue377;
                              recoveredValue297 = recoveredValue378;
                              recoveredValue298 = recoveredValue379;
                              recoveredValue299 = recoveredValue380;
                              continue looprecoveredValue300;
                           } else {
                              int recoveredValue381 = (recoveredValue298 + -1);
                              int recoveredValue382 = recoveredValue381;
                              double recoveredValue383 = (double)(recoveredValue296);
                              double recoveredValue384 = (double)(recoveredValue374);
                              int recoveredValue385 = (int)(recoveredValue382);
                              int recoveredValue386 = (int)(recoveredValue196);
                              recoveredValue296 = recoveredValue383;
                              recoveredValue297 = recoveredValue384;
                              recoveredValue298 = recoveredValue385;
                              recoveredValue299 = recoveredValue386;
                              continue looprecoveredValue300;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue387 = 1;
            com.spire.presentation.packages.sproor recoveredValue388 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
            int recoveredValue389 = ((com.spire.presentation.packages.sproor)(recoveredValue388)).size();
            int recoveredValue390 = recoveredValue389;
            double recoveredValue391 = 0.0D;
            double recoveredValue392 = 0.0D;
            if (recoveredValue387 == 0) {
               int recoveredValue393 = 0;
               double recoveredValue394 = (double)(recoveredValue391);
               double recoveredValue395 = (double)(recoveredValue392);
               int recoveredValue396 = (int)(recoveredValue393);
               int recoveredValue397 = (int)(recoveredValue387);
               looprecoveredValue398: while (true) {
                  if (recoveredValue397 == 0) {
                     if (recoveredValue396 >= recoveredValue390) {
                        return;
                     } else {
                        com.spire.presentation.packages.sproor recoveredValue399 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue400 = ((com.spire.presentation.packages.sproor)(recoveredValue399)).get((int)(recoveredValue396));
                        com.spire.presentation.packages.sprhor recoveredValue401 = (com.spire.presentation.packages.sprhor)(recoveredValue400);
                        com.spire.presentation.packages.sprhor recoveredValue402 = recoveredValue401;
                        boolean recoveredValue403 = this.spr_u2507__u253D_();
                        if ((recoveredValue403 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprglr recoveredValue404 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue405 = ((com.spire.presentation.packages.sprglr)(recoveredValue404)).spr_u2159__u253F_();
                           com.spire.presentation.packages.sprimr recoveredValue406 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprior recoveredValue407 = ((com.spire.presentation.packages.sprimr)(recoveredValue406)).spr_u2023__u253D_();
                           double recoveredValue408 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue402), (double)(recoveredValue394), (double)(recoveredValue405), (com.spire.presentation.packages.sprior)(recoveredValue407));
                           double recoveredValue409 = (recoveredValue394 + recoveredValue408);
                           double recoveredValue410 = recoveredValue409;
                           if (recoveredValue387 == 0) {
                              int recoveredValue411 = (recoveredValue396 + 1);
                              int recoveredValue412 = recoveredValue411;
                              double recoveredValue413 = (double)(recoveredValue410);
                              double recoveredValue414 = (double)(recoveredValue395);
                              int recoveredValue415 = (int)(recoveredValue412);
                              int recoveredValue416 = (int)(recoveredValue387);
                              recoveredValue394 = recoveredValue413;
                              recoveredValue395 = recoveredValue414;
                              recoveredValue396 = recoveredValue415;
                              recoveredValue397 = recoveredValue416;
                              continue looprecoveredValue398;
                           } else {
                              int recoveredValue417 = (recoveredValue396 + -1);
                              int recoveredValue418 = recoveredValue417;
                              double recoveredValue419 = (double)(recoveredValue410);
                              double recoveredValue420 = (double)(recoveredValue395);
                              int recoveredValue421 = (int)(recoveredValue418);
                              int recoveredValue422 = (int)(recoveredValue387);
                              recoveredValue394 = recoveredValue419;
                              recoveredValue395 = recoveredValue420;
                              recoveredValue396 = recoveredValue421;
                              recoveredValue397 = recoveredValue422;
                              continue looprecoveredValue398;
                           }
                        } else {
                           com.spire.presentation.packages.sprglr recoveredValue423 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue424 = ((com.spire.presentation.packages.sprglr)(recoveredValue423)).spr_uFE34__u00A9_();
                           com.spire.presentation.packages.sprimr recoveredValue425 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprwir recoveredValue426 = ((com.spire.presentation.packages.sprimr)(recoveredValue425)).spr_u2449__u253C_();
                           double recoveredValue427 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue402), (double)(recoveredValue395), (double)(recoveredValue424), (com.spire.presentation.packages.sprwir)(recoveredValue426));
                           double recoveredValue428 = (recoveredValue395 + recoveredValue427);
                           double recoveredValue429 = recoveredValue428;
                           if (recoveredValue387 == 0) {
                              int recoveredValue430 = (recoveredValue396 + 1);
                              int recoveredValue431 = recoveredValue430;
                              double recoveredValue432 = (double)(recoveredValue394);
                              double recoveredValue433 = (double)(recoveredValue429);
                              int recoveredValue434 = (int)(recoveredValue431);
                              int recoveredValue435 = (int)(recoveredValue387);
                              recoveredValue394 = recoveredValue432;
                              recoveredValue395 = recoveredValue433;
                              recoveredValue396 = recoveredValue434;
                              recoveredValue397 = recoveredValue435;
                              continue looprecoveredValue398;
                           } else {
                              int recoveredValue436 = (recoveredValue396 + -1);
                              int recoveredValue437 = recoveredValue436;
                              double recoveredValue438 = (double)(recoveredValue394);
                              double recoveredValue439 = (double)(recoveredValue429);
                              int recoveredValue440 = (int)(recoveredValue437);
                              int recoveredValue441 = (int)(recoveredValue387);
                              recoveredValue394 = recoveredValue438;
                              recoveredValue395 = recoveredValue439;
                              recoveredValue396 = recoveredValue440;
                              recoveredValue397 = recoveredValue441;
                              continue looprecoveredValue398;
                           }
                        }
                     }
                  } else {
                     if (recoveredValue396 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sproor recoveredValue442 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue443 = ((com.spire.presentation.packages.sproor)(recoveredValue442)).get((int)(recoveredValue396));
                        com.spire.presentation.packages.sprhor recoveredValue444 = (com.spire.presentation.packages.sprhor)(recoveredValue443);
                        com.spire.presentation.packages.sprhor recoveredValue445 = recoveredValue444;
                        boolean recoveredValue446 = this.spr_u2507__u253D_();
                        if ((recoveredValue446 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprglr recoveredValue447 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue448 = ((com.spire.presentation.packages.sprglr)(recoveredValue447)).spr_u2159__u253F_();
                           com.spire.presentation.packages.sprimr recoveredValue449 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprior recoveredValue450 = ((com.spire.presentation.packages.sprimr)(recoveredValue449)).spr_u2023__u253D_();
                           double recoveredValue451 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue445), (double)(recoveredValue394), (double)(recoveredValue448), (com.spire.presentation.packages.sprior)(recoveredValue450));
                           double recoveredValue452 = (recoveredValue394 + recoveredValue451);
                           double recoveredValue453 = recoveredValue452;
                           if (recoveredValue387 == 0) {
                              int recoveredValue454 = (recoveredValue396 + 1);
                              int recoveredValue455 = recoveredValue454;
                              double recoveredValue456 = (double)(recoveredValue453);
                              double recoveredValue457 = (double)(recoveredValue395);
                              int recoveredValue458 = (int)(recoveredValue455);
                              int recoveredValue459 = (int)(recoveredValue387);
                              recoveredValue394 = recoveredValue456;
                              recoveredValue395 = recoveredValue457;
                              recoveredValue396 = recoveredValue458;
                              recoveredValue397 = recoveredValue459;
                              continue looprecoveredValue398;
                           } else {
                              int recoveredValue460 = (recoveredValue396 + -1);
                              int recoveredValue461 = recoveredValue460;
                              double recoveredValue462 = (double)(recoveredValue453);
                              double recoveredValue463 = (double)(recoveredValue395);
                              int recoveredValue464 = (int)(recoveredValue461);
                              int recoveredValue465 = (int)(recoveredValue387);
                              recoveredValue394 = recoveredValue462;
                              recoveredValue395 = recoveredValue463;
                              recoveredValue396 = recoveredValue464;
                              recoveredValue397 = recoveredValue465;
                              continue looprecoveredValue398;
                           }
                        } else {
                           com.spire.presentation.packages.sprglr recoveredValue466 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue467 = ((com.spire.presentation.packages.sprglr)(recoveredValue466)).spr_uFE34__u00A9_();
                           com.spire.presentation.packages.sprimr recoveredValue468 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprwir recoveredValue469 = ((com.spire.presentation.packages.sprimr)(recoveredValue468)).spr_u2449__u253C_();
                           double recoveredValue470 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue445), (double)(recoveredValue395), (double)(recoveredValue467), (com.spire.presentation.packages.sprwir)(recoveredValue469));
                           double recoveredValue471 = (recoveredValue395 + recoveredValue470);
                           double recoveredValue472 = recoveredValue471;
                           if (recoveredValue387 == 0) {
                              int recoveredValue473 = (recoveredValue396 + 1);
                              int recoveredValue474 = recoveredValue473;
                              double recoveredValue475 = (double)(recoveredValue394);
                              double recoveredValue476 = (double)(recoveredValue472);
                              int recoveredValue477 = (int)(recoveredValue474);
                              int recoveredValue478 = (int)(recoveredValue387);
                              recoveredValue394 = recoveredValue475;
                              recoveredValue395 = recoveredValue476;
                              recoveredValue396 = recoveredValue477;
                              recoveredValue397 = recoveredValue478;
                              continue looprecoveredValue398;
                           } else {
                              int recoveredValue479 = (recoveredValue396 + -1);
                              int recoveredValue480 = recoveredValue479;
                              double recoveredValue481 = (double)(recoveredValue394);
                              double recoveredValue482 = (double)(recoveredValue472);
                              int recoveredValue483 = (int)(recoveredValue480);
                              int recoveredValue484 = (int)(recoveredValue387);
                              recoveredValue394 = recoveredValue481;
                              recoveredValue395 = recoveredValue482;
                              recoveredValue396 = recoveredValue483;
                              recoveredValue397 = recoveredValue484;
                              continue looprecoveredValue398;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue485 = (recoveredValue390 - 1);
               int recoveredValue486 = recoveredValue485;
               double recoveredValue487 = (double)(recoveredValue391);
               double recoveredValue488 = (double)(recoveredValue392);
               int recoveredValue489 = (int)(recoveredValue486);
               int recoveredValue490 = (int)(recoveredValue387);
               looprecoveredValue491: while (true) {
                  if (recoveredValue490 == 0) {
                     if (recoveredValue489 >= recoveredValue390) {
                        return;
                     } else {
                        com.spire.presentation.packages.sproor recoveredValue492 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue493 = ((com.spire.presentation.packages.sproor)(recoveredValue492)).get((int)(recoveredValue489));
                        com.spire.presentation.packages.sprhor recoveredValue494 = (com.spire.presentation.packages.sprhor)(recoveredValue493);
                        com.spire.presentation.packages.sprhor recoveredValue495 = recoveredValue494;
                        boolean recoveredValue496 = this.spr_u2507__u253D_();
                        if ((recoveredValue496 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprglr recoveredValue497 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue498 = ((com.spire.presentation.packages.sprglr)(recoveredValue497)).spr_u2159__u253F_();
                           com.spire.presentation.packages.sprimr recoveredValue499 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprior recoveredValue500 = ((com.spire.presentation.packages.sprimr)(recoveredValue499)).spr_u2023__u253D_();
                           double recoveredValue501 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue495), (double)(recoveredValue487), (double)(recoveredValue498), (com.spire.presentation.packages.sprior)(recoveredValue500));
                           double recoveredValue502 = (recoveredValue487 + recoveredValue501);
                           double recoveredValue503 = recoveredValue502;
                           if (recoveredValue387 == 0) {
                              int recoveredValue504 = (recoveredValue489 + 1);
                              int recoveredValue505 = recoveredValue504;
                              double recoveredValue506 = (double)(recoveredValue503);
                              double recoveredValue507 = (double)(recoveredValue488);
                              int recoveredValue508 = (int)(recoveredValue505);
                              int recoveredValue509 = (int)(recoveredValue387);
                              recoveredValue487 = recoveredValue506;
                              recoveredValue488 = recoveredValue507;
                              recoveredValue489 = recoveredValue508;
                              recoveredValue490 = recoveredValue509;
                              continue looprecoveredValue491;
                           } else {
                              int recoveredValue510 = (recoveredValue489 + -1);
                              int recoveredValue511 = recoveredValue510;
                              double recoveredValue512 = (double)(recoveredValue503);
                              double recoveredValue513 = (double)(recoveredValue488);
                              int recoveredValue514 = (int)(recoveredValue511);
                              int recoveredValue515 = (int)(recoveredValue387);
                              recoveredValue487 = recoveredValue512;
                              recoveredValue488 = recoveredValue513;
                              recoveredValue489 = recoveredValue514;
                              recoveredValue490 = recoveredValue515;
                              continue looprecoveredValue491;
                           }
                        } else {
                           com.spire.presentation.packages.sprglr recoveredValue516 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue517 = ((com.spire.presentation.packages.sprglr)(recoveredValue516)).spr_uFE34__u00A9_();
                           com.spire.presentation.packages.sprimr recoveredValue518 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprwir recoveredValue519 = ((com.spire.presentation.packages.sprimr)(recoveredValue518)).spr_u2449__u253C_();
                           double recoveredValue520 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue495), (double)(recoveredValue488), (double)(recoveredValue517), (com.spire.presentation.packages.sprwir)(recoveredValue519));
                           double recoveredValue521 = (recoveredValue488 + recoveredValue520);
                           double recoveredValue522 = recoveredValue521;
                           if (recoveredValue387 == 0) {
                              int recoveredValue523 = (recoveredValue489 + 1);
                              int recoveredValue524 = recoveredValue523;
                              double recoveredValue525 = (double)(recoveredValue487);
                              double recoveredValue526 = (double)(recoveredValue522);
                              int recoveredValue527 = (int)(recoveredValue524);
                              int recoveredValue528 = (int)(recoveredValue387);
                              recoveredValue487 = recoveredValue525;
                              recoveredValue488 = recoveredValue526;
                              recoveredValue489 = recoveredValue527;
                              recoveredValue490 = recoveredValue528;
                              continue looprecoveredValue491;
                           } else {
                              int recoveredValue529 = (recoveredValue489 + -1);
                              int recoveredValue530 = recoveredValue529;
                              double recoveredValue531 = (double)(recoveredValue487);
                              double recoveredValue532 = (double)(recoveredValue522);
                              int recoveredValue533 = (int)(recoveredValue530);
                              int recoveredValue534 = (int)(recoveredValue387);
                              recoveredValue487 = recoveredValue531;
                              recoveredValue488 = recoveredValue532;
                              recoveredValue489 = recoveredValue533;
                              recoveredValue490 = recoveredValue534;
                              continue looprecoveredValue491;
                           }
                        }
                     }
                  } else {
                     if (recoveredValue489 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sproor recoveredValue535 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                        java.lang.Object recoveredValue536 = ((com.spire.presentation.packages.sproor)(recoveredValue535)).get((int)(recoveredValue489));
                        com.spire.presentation.packages.sprhor recoveredValue537 = (com.spire.presentation.packages.sprhor)(recoveredValue536);
                        com.spire.presentation.packages.sprhor recoveredValue538 = recoveredValue537;
                        boolean recoveredValue539 = this.spr_u2507__u253D_();
                        if ((recoveredValue539 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprglr recoveredValue540 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue541 = ((com.spire.presentation.packages.sprglr)(recoveredValue540)).spr_u2159__u253F_();
                           com.spire.presentation.packages.sprimr recoveredValue542 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprior recoveredValue543 = ((com.spire.presentation.packages.sprimr)(recoveredValue542)).spr_u2023__u253D_();
                           double recoveredValue544 = this.spr_u25A4__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue538), (double)(recoveredValue487), (double)(recoveredValue541), (com.spire.presentation.packages.sprior)(recoveredValue543));
                           double recoveredValue545 = (recoveredValue487 + recoveredValue544);
                           double recoveredValue546 = recoveredValue545;
                           if (recoveredValue387 == 0) {
                              int recoveredValue547 = (recoveredValue489 + 1);
                              int recoveredValue548 = recoveredValue547;
                              double recoveredValue549 = (double)(recoveredValue546);
                              double recoveredValue550 = (double)(recoveredValue488);
                              int recoveredValue551 = (int)(recoveredValue548);
                              int recoveredValue552 = (int)(recoveredValue387);
                              recoveredValue487 = recoveredValue549;
                              recoveredValue488 = recoveredValue550;
                              recoveredValue489 = recoveredValue551;
                              recoveredValue490 = recoveredValue552;
                              continue looprecoveredValue491;
                           } else {
                              int recoveredValue553 = (recoveredValue489 + -1);
                              int recoveredValue554 = recoveredValue553;
                              double recoveredValue555 = (double)(recoveredValue546);
                              double recoveredValue556 = (double)(recoveredValue488);
                              int recoveredValue557 = (int)(recoveredValue554);
                              int recoveredValue558 = (int)(recoveredValue387);
                              recoveredValue487 = recoveredValue555;
                              recoveredValue488 = recoveredValue556;
                              recoveredValue489 = recoveredValue557;
                              recoveredValue490 = recoveredValue558;
                              continue looprecoveredValue491;
                           }
                        } else {
                           com.spire.presentation.packages.sprglr recoveredValue559 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
                           double recoveredValue560 = ((com.spire.presentation.packages.sprglr)(recoveredValue559)).spr_uFE34__u00A9_();
                           com.spire.presentation.packages.sprimr recoveredValue561 = this.spr_u2508__u253D_();
                           com.spire.presentation.packages.sprwir recoveredValue562 = ((com.spire.presentation.packages.sprimr)(recoveredValue561)).spr_u2449__u253C_();
                           double recoveredValue563 = this.spr_u2159__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue538), (double)(recoveredValue488), (double)(recoveredValue560), (com.spire.presentation.packages.sprwir)(recoveredValue562));
                           double recoveredValue564 = (recoveredValue488 + recoveredValue563);
                           double recoveredValue565 = recoveredValue564;
                           if (recoveredValue387 == 0) {
                              int recoveredValue566 = (recoveredValue489 + 1);
                              int recoveredValue567 = recoveredValue566;
                              double recoveredValue568 = (double)(recoveredValue487);
                              double recoveredValue569 = (double)(recoveredValue565);
                              int recoveredValue570 = (int)(recoveredValue567);
                              int recoveredValue571 = (int)(recoveredValue387);
                              recoveredValue487 = recoveredValue568;
                              recoveredValue488 = recoveredValue569;
                              recoveredValue489 = recoveredValue570;
                              recoveredValue490 = recoveredValue571;
                              continue looprecoveredValue491;
                           } else {
                              int recoveredValue572 = (recoveredValue489 + -1);
                              int recoveredValue573 = recoveredValue572;
                              double recoveredValue574 = (double)(recoveredValue487);
                              double recoveredValue575 = (double)(recoveredValue565);
                              int recoveredValue576 = (int)(recoveredValue573);
                              int recoveredValue577 = (int)(recoveredValue387);
                              recoveredValue487 = recoveredValue574;
                              recoveredValue488 = recoveredValue575;
                              recoveredValue489 = recoveredValue576;
                              recoveredValue490 = recoveredValue577;
                              continue looprecoveredValue491;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u21A1__u253D_(com.spire.presentation.packages.sprhor arg0, com.spire.presentation.packages.sprzlr arg1) {
      com.spire.presentation.packages.sprwnr recoveredValue0 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u250F_();
      boolean recoveredValue1 = (recoveredValue0 instanceof com.spire.presentation.packages.sprflr);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sproor recoveredValue2 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
         java.util.Iterator recoveredValue3 = ((java.lang.Iterable)(recoveredValue2)).iterator();
         java.util.Iterator recoveredValue4 = recoveredValue3;
         java.util.Iterator recoveredValue5 = (java.util.Iterator)(recoveredValue3);
         looprecoveredValue6: while (true) {
            boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
            if ((recoveredValue7 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue4)).next();
               com.spire.presentation.packages.sprhor recoveredValue9 = (com.spire.presentation.packages.sprhor)(recoveredValue8);
               com.spire.presentation.packages.sprikr.spr_u21A1__u253D_((com.spire.presentation.packages.sprhor)(recoveredValue9), (com.spire.presentation.packages.sprzlr)(arg1));
               java.util.Iterator recoveredValue10 = (java.util.Iterator)(recoveredValue4);
               recoveredValue5 = recoveredValue10;
               continue looprecoveredValue6;
            }
         }
      } else {
         com.spire.presentation.packages.sprrjr recoveredValue11 = com.spire.presentation.packages.sprrjr.spr_u2031_;
         double recoveredValue12 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u222B__u00AC_();
         ((com.spire.presentation.packages.sprhor)(arg0)).spr_u25CF__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue11), (double)(recoveredValue12));
         com.spire.presentation.packages.sprrjr recoveredValue13 = com.spire.presentation.packages.sprrjr.spr_u222F_;
         double recoveredValue14 = ((com.spire.presentation.packages.sprzlr)(arg1)).spr_u2525__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprhor)(arg0)).spr_u25CF__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue13), (double)(recoveredValue14));
         com.spire.presentation.packages.sproor recoveredValue15 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
         java.util.Iterator recoveredValue16 = ((java.lang.Iterable)(recoveredValue15)).iterator();
         java.util.Iterator recoveredValue17 = recoveredValue16;
         java.util.Iterator recoveredValue18 = (java.util.Iterator)(recoveredValue16);
         looprecoveredValue19: while (true) {
            boolean recoveredValue20 = ((java.util.Iterator)(recoveredValue18)).hasNext();
            if ((recoveredValue20 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue21 = ((java.util.Iterator)(recoveredValue17)).next();
               com.spire.presentation.packages.sprhor recoveredValue22 = (com.spire.presentation.packages.sprhor)(recoveredValue21);
               com.spire.presentation.packages.sprikr.spr_u21A1__u253D_((com.spire.presentation.packages.sprhor)(recoveredValue22), (com.spire.presentation.packages.sprzlr)(arg1));
               java.util.Iterator recoveredValue23 = (java.util.Iterator)(recoveredValue17);
               recoveredValue18 = recoveredValue23;
               continue looprecoveredValue19;
            }
         }
      }
   }

   private double spr_u25A4__u253C_(com.spire.presentation.packages.sprhor arg0, double arg1, double arg2, com.spire.presentation.packages.sprior arg3) {
      double recoveredValue0 = 0.0D;
      com.spire.presentation.packages.sprior recoveredValue1 = com.spire.presentation.packages.sprior.spr_u203C_;
      if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue1))) {
         com.spire.presentation.packages.sprior recoveredValue2 = com.spire.presentation.packages.sprior.spr_u2031_;
         if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue2))) {
            com.spire.presentation.packages.sprglr recoveredValue3 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            com.spire.presentation.packages.sprgpr recoveredValue5 = new com.spire.presentation.packages.sprgpr((double)(arg1), (double)(recoveredValue0));
            ((com.spire.presentation.packages.sprglr)(recoveredValue3)).spr_u2103__u253F_((com.spire.presentation.packages.sprgpr)(recoveredValue5));
            com.spire.presentation.packages.sprglr recoveredValue6 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            double recoveredValue7 = ((com.spire.presentation.packages.sprglr)(recoveredValue6)).spr_uFE34__u00A9_();
            return (double)(recoveredValue7);
         } else {
            com.spire.presentation.packages.sprglr recoveredValue8 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            double recoveredValue9 = ((com.spire.presentation.packages.sprglr)(recoveredValue8)).spr_u2159__u253F_();
            double recoveredValue10 = (arg2 - recoveredValue9);
            double recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprglr recoveredValue12 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            com.spire.presentation.packages.sprgpr recoveredValue14 = new com.spire.presentation.packages.sprgpr((double)(arg1), (double)(recoveredValue11));
            ((com.spire.presentation.packages.sprglr)(recoveredValue12)).spr_u2103__u253F_((com.spire.presentation.packages.sprgpr)(recoveredValue14));
            com.spire.presentation.packages.sprglr recoveredValue15 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            double recoveredValue16 = ((com.spire.presentation.packages.sprglr)(recoveredValue15)).spr_uFE34__u00A9_();
            return (double)(recoveredValue16);
         }
      } else {
         com.spire.presentation.packages.sprglr recoveredValue17 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
         double recoveredValue18 = ((com.spire.presentation.packages.sprglr)(recoveredValue17)).spr_u2159__u253F_();
         double recoveredValue19 = (arg2 - recoveredValue18);
         double recoveredValue20 = (recoveredValue19 / 2.0D);
         double recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprglr recoveredValue22 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
         com.spire.presentation.packages.sprgpr recoveredValue24 = new com.spire.presentation.packages.sprgpr((double)(arg1), (double)(recoveredValue21));
         ((com.spire.presentation.packages.sprglr)(recoveredValue22)).spr_u2103__u253F_((com.spire.presentation.packages.sprgpr)(recoveredValue24));
         com.spire.presentation.packages.sprglr recoveredValue25 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
         double recoveredValue26 = ((com.spire.presentation.packages.sprglr)(recoveredValue25)).spr_uFE34__u00A9_();
         return (double)(recoveredValue26);
      }
   }

   private double spr_u2159__u253C_(com.spire.presentation.packages.sprhor arg0, double arg1, double arg2, com.spire.presentation.packages.sprwir arg3) {
      double recoveredValue0 = 0.0D;
      com.spire.presentation.packages.sprwir recoveredValue1 = com.spire.presentation.packages.sprwir.spr_u2018_;
      if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue1))) {
         com.spire.presentation.packages.sprwir recoveredValue2 = com.spire.presentation.packages.sprwir.spr_u2020_;
         if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue2))) {
            com.spire.presentation.packages.sprglr recoveredValue3 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            com.spire.presentation.packages.sprgpr recoveredValue5 = new com.spire.presentation.packages.sprgpr((double)(recoveredValue0), (double)(arg1));
            ((com.spire.presentation.packages.sprglr)(recoveredValue3)).spr_u2103__u253F_((com.spire.presentation.packages.sprgpr)(recoveredValue5));
            com.spire.presentation.packages.sprglr recoveredValue6 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            double recoveredValue7 = ((com.spire.presentation.packages.sprglr)(recoveredValue6)).spr_u2159__u253F_();
            return (double)(recoveredValue7);
         } else {
            com.spire.presentation.packages.sprglr recoveredValue8 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            double recoveredValue9 = ((com.spire.presentation.packages.sprglr)(recoveredValue8)).spr_uFE34__u00A9_();
            double recoveredValue10 = (arg2 - recoveredValue9);
            double recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprglr recoveredValue12 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            com.spire.presentation.packages.sprgpr recoveredValue14 = new com.spire.presentation.packages.sprgpr((double)(recoveredValue11), (double)(arg1));
            ((com.spire.presentation.packages.sprglr)(recoveredValue12)).spr_u2103__u253F_((com.spire.presentation.packages.sprgpr)(recoveredValue14));
            com.spire.presentation.packages.sprglr recoveredValue15 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            double recoveredValue16 = ((com.spire.presentation.packages.sprglr)(recoveredValue15)).spr_u2159__u253F_();
            return (double)(recoveredValue16);
         }
      } else {
         com.spire.presentation.packages.sprglr recoveredValue17 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
         double recoveredValue18 = ((com.spire.presentation.packages.sprglr)(recoveredValue17)).spr_uFE34__u00A9_();
         double recoveredValue19 = (arg2 - recoveredValue18);
         double recoveredValue20 = (recoveredValue19 / 2.0D);
         double recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprglr recoveredValue22 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
         com.spire.presentation.packages.sprgpr recoveredValue24 = new com.spire.presentation.packages.sprgpr((double)(recoveredValue21), (double)(arg1));
         ((com.spire.presentation.packages.sprglr)(recoveredValue22)).spr_u2103__u253F_((com.spire.presentation.packages.sprgpr)(recoveredValue24));
         com.spire.presentation.packages.sprglr recoveredValue25 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
         double recoveredValue26 = ((com.spire.presentation.packages.sprglr)(recoveredValue25)).spr_u2159__u253F_();
         return (double)(recoveredValue26);
      }
   }

   private com.spire.presentation.packages.sprzlr spr_u2509__u253D_(com.spire.presentation.packages.sprhor arg0) {
      com.spire.presentation.packages.sprrjr recoveredValue0 = com.spire.presentation.packages.sprrjr.spr_u2031_;
      double recoveredValue1 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue0));
      double recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprrjr recoveredValue3 = com.spire.presentation.packages.sprrjr.spr_u222F_;
      double recoveredValue4 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2551__u253D_((com.spire.presentation.packages.sprrjr)(recoveredValue3));
      double recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue2 > 0.0D ? 1 : recoveredValue2 == 0.0D ? 0 : -1);
      if (recoveredValue6 != 0) {
         int recoveredValue7 = (recoveredValue5 > 0.0D ? 1 : recoveredValue5 == 0.0D ? 0 : -1);
         if (recoveredValue7 != 0) {
            com.spire.presentation.packages.sprrjr recoveredValue8 = com.spire.presentation.packages.sprrjr.spr_u2031_;
            double recoveredValue9 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2545__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue8));
            double recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprrjr recoveredValue11 = com.spire.presentation.packages.sprrjr.spr_u222F_;
            double recoveredValue12 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2545__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue11));
            double recoveredValue13 = recoveredValue12;
            boolean recoveredValue14 = java.lang.Double.isNaN((double)(recoveredValue10));
            if ((recoveredValue14 ? 1 : 0) != 0) {
               boolean recoveredValue15 = java.lang.Double.isNaN((double)(recoveredValue13));
               if ((recoveredValue15 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprzlr recoveredValue17 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue5));
                  return (com.spire.presentation.packages.sprzlr)(recoveredValue17);
               } else {
                  int recoveredValue18 = (recoveredValue13 > recoveredValue5 ? 1 : recoveredValue13 == recoveredValue5 ? 0 : -1);
                  if (recoveredValue18 <= 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue20 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue5));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue20);
                  } else {
                     double recoveredValue21 = recoveredValue13;
                     com.spire.presentation.packages.sprzlr recoveredValue23 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue21));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue23);
                  }
               }
            } else {
               int recoveredValue24 = (recoveredValue10 > recoveredValue2 ? 1 : recoveredValue10 == recoveredValue2 ? 0 : -1);
               if (recoveredValue24 <= 0) {
                  boolean recoveredValue25 = java.lang.Double.isNaN((double)(recoveredValue13));
                  if ((recoveredValue25 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue27 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue5));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue27);
                  } else {
                     int recoveredValue28 = (recoveredValue13 > recoveredValue5 ? 1 : recoveredValue13 == recoveredValue5 ? 0 : -1);
                     if (recoveredValue28 <= 0) {
                        com.spire.presentation.packages.sprzlr recoveredValue30 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue5));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue30);
                     } else {
                        double recoveredValue31 = recoveredValue13;
                        com.spire.presentation.packages.sprzlr recoveredValue33 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue31));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue33);
                     }
                  }
               } else {
                  double recoveredValue34 = recoveredValue10;
                  boolean recoveredValue35 = java.lang.Double.isNaN((double)(recoveredValue13));
                  if ((recoveredValue35 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue37 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue34), (double)(recoveredValue5));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue37);
                  } else {
                     int recoveredValue38 = (recoveredValue13 > recoveredValue5 ? 1 : recoveredValue13 == recoveredValue5 ? 0 : -1);
                     if (recoveredValue38 <= 0) {
                        com.spire.presentation.packages.sprzlr recoveredValue40 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue34), (double)(recoveredValue5));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue40);
                     } else {
                        double recoveredValue41 = recoveredValue13;
                        com.spire.presentation.packages.sprzlr recoveredValue43 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue34), (double)(recoveredValue41));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue43);
                     }
                  }
               }
            }
         } else {
            double recoveredValue44 = java.lang.Double.longBitsToDouble(9218868437227405312L);
            com.spire.presentation.packages.sprrjr recoveredValue45 = com.spire.presentation.packages.sprrjr.spr_u2031_;
            double recoveredValue46 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2545__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue45));
            double recoveredValue47 = recoveredValue46;
            com.spire.presentation.packages.sprrjr recoveredValue48 = com.spire.presentation.packages.sprrjr.spr_u222F_;
            double recoveredValue49 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2545__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue48));
            double recoveredValue50 = recoveredValue49;
            boolean recoveredValue51 = java.lang.Double.isNaN((double)(recoveredValue47));
            if ((recoveredValue51 ? 1 : 0) != 0) {
               boolean recoveredValue52 = java.lang.Double.isNaN((double)(recoveredValue50));
               if ((recoveredValue52 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprzlr recoveredValue54 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue44));
                  return (com.spire.presentation.packages.sprzlr)(recoveredValue54);
               } else {
                  int recoveredValue55 = (recoveredValue50 > recoveredValue44 ? 1 : recoveredValue50 == recoveredValue44 ? 0 : -1);
                  if (recoveredValue55 <= 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue57 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue44));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue57);
                  } else {
                     double recoveredValue58 = recoveredValue50;
                     com.spire.presentation.packages.sprzlr recoveredValue60 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue58));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue60);
                  }
               }
            } else {
               int recoveredValue61 = (recoveredValue47 > recoveredValue2 ? 1 : recoveredValue47 == recoveredValue2 ? 0 : -1);
               if (recoveredValue61 <= 0) {
                  boolean recoveredValue62 = java.lang.Double.isNaN((double)(recoveredValue50));
                  if ((recoveredValue62 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue64 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue44));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue64);
                  } else {
                     int recoveredValue65 = (recoveredValue50 > recoveredValue44 ? 1 : recoveredValue50 == recoveredValue44 ? 0 : -1);
                     if (recoveredValue65 <= 0) {
                        com.spire.presentation.packages.sprzlr recoveredValue67 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue44));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue67);
                     } else {
                        double recoveredValue68 = recoveredValue50;
                        com.spire.presentation.packages.sprzlr recoveredValue70 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue2), (double)(recoveredValue68));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue70);
                     }
                  }
               } else {
                  double recoveredValue71 = recoveredValue47;
                  boolean recoveredValue72 = java.lang.Double.isNaN((double)(recoveredValue50));
                  if ((recoveredValue72 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue74 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue71), (double)(recoveredValue44));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue74);
                  } else {
                     int recoveredValue75 = (recoveredValue50 > recoveredValue44 ? 1 : recoveredValue50 == recoveredValue44 ? 0 : -1);
                     if (recoveredValue75 <= 0) {
                        com.spire.presentation.packages.sprzlr recoveredValue77 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue71), (double)(recoveredValue44));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue77);
                     } else {
                        double recoveredValue78 = recoveredValue50;
                        com.spire.presentation.packages.sprzlr recoveredValue80 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue71), (double)(recoveredValue78));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue80);
                     }
                  }
               }
            }
         }
      } else {
         double recoveredValue81 = java.lang.Double.longBitsToDouble(9218868437227405312L);
         int recoveredValue82 = (recoveredValue5 > 0.0D ? 1 : recoveredValue5 == 0.0D ? 0 : -1);
         if (recoveredValue82 != 0) {
            com.spire.presentation.packages.sprrjr recoveredValue83 = com.spire.presentation.packages.sprrjr.spr_u2031_;
            double recoveredValue84 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2545__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue83));
            double recoveredValue85 = recoveredValue84;
            com.spire.presentation.packages.sprrjr recoveredValue86 = com.spire.presentation.packages.sprrjr.spr_u222F_;
            double recoveredValue87 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2545__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue86));
            double recoveredValue88 = recoveredValue87;
            boolean recoveredValue89 = java.lang.Double.isNaN((double)(recoveredValue85));
            if ((recoveredValue89 ? 1 : 0) != 0) {
               boolean recoveredValue90 = java.lang.Double.isNaN((double)(recoveredValue88));
               if ((recoveredValue90 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprzlr recoveredValue92 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue5));
                  return (com.spire.presentation.packages.sprzlr)(recoveredValue92);
               } else {
                  int recoveredValue93 = (recoveredValue88 > recoveredValue5 ? 1 : recoveredValue88 == recoveredValue5 ? 0 : -1);
                  if (recoveredValue93 <= 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue95 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue5));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue95);
                  } else {
                     double recoveredValue96 = recoveredValue88;
                     com.spire.presentation.packages.sprzlr recoveredValue98 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue96));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue98);
                  }
               }
            } else {
               int recoveredValue99 = (recoveredValue85 > recoveredValue81 ? 1 : recoveredValue85 == recoveredValue81 ? 0 : -1);
               if (recoveredValue99 <= 0) {
                  boolean recoveredValue100 = java.lang.Double.isNaN((double)(recoveredValue88));
                  if ((recoveredValue100 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue102 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue5));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue102);
                  } else {
                     int recoveredValue103 = (recoveredValue88 > recoveredValue5 ? 1 : recoveredValue88 == recoveredValue5 ? 0 : -1);
                     if (recoveredValue103 <= 0) {
                        com.spire.presentation.packages.sprzlr recoveredValue105 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue5));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue105);
                     } else {
                        double recoveredValue106 = recoveredValue88;
                        com.spire.presentation.packages.sprzlr recoveredValue108 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue106));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue108);
                     }
                  }
               } else {
                  double recoveredValue109 = recoveredValue85;
                  boolean recoveredValue110 = java.lang.Double.isNaN((double)(recoveredValue88));
                  if ((recoveredValue110 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue112 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue109), (double)(recoveredValue5));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue112);
                  } else {
                     int recoveredValue113 = (recoveredValue88 > recoveredValue5 ? 1 : recoveredValue88 == recoveredValue5 ? 0 : -1);
                     if (recoveredValue113 <= 0) {
                        com.spire.presentation.packages.sprzlr recoveredValue115 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue109), (double)(recoveredValue5));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue115);
                     } else {
                        double recoveredValue116 = recoveredValue88;
                        com.spire.presentation.packages.sprzlr recoveredValue118 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue109), (double)(recoveredValue116));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue118);
                     }
                  }
               }
            }
         } else {
            double recoveredValue119 = java.lang.Double.longBitsToDouble(9218868437227405312L);
            com.spire.presentation.packages.sprrjr recoveredValue120 = com.spire.presentation.packages.sprrjr.spr_u2031_;
            double recoveredValue121 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2545__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue120));
            double recoveredValue122 = recoveredValue121;
            com.spire.presentation.packages.sprrjr recoveredValue123 = com.spire.presentation.packages.sprrjr.spr_u222F_;
            double recoveredValue124 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2545__u253E_((com.spire.presentation.packages.sprrjr)(recoveredValue123));
            double recoveredValue125 = recoveredValue124;
            boolean recoveredValue126 = java.lang.Double.isNaN((double)(recoveredValue122));
            if ((recoveredValue126 ? 1 : 0) != 0) {
               boolean recoveredValue127 = java.lang.Double.isNaN((double)(recoveredValue125));
               if ((recoveredValue127 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprzlr recoveredValue129 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue119));
                  return (com.spire.presentation.packages.sprzlr)(recoveredValue129);
               } else {
                  int recoveredValue130 = (recoveredValue125 > recoveredValue119 ? 1 : recoveredValue125 == recoveredValue119 ? 0 : -1);
                  if (recoveredValue130 <= 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue132 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue119));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue132);
                  } else {
                     double recoveredValue133 = recoveredValue125;
                     com.spire.presentation.packages.sprzlr recoveredValue135 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue133));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue135);
                  }
               }
            } else {
               int recoveredValue136 = (recoveredValue122 > recoveredValue81 ? 1 : recoveredValue122 == recoveredValue81 ? 0 : -1);
               if (recoveredValue136 <= 0) {
                  boolean recoveredValue137 = java.lang.Double.isNaN((double)(recoveredValue125));
                  if ((recoveredValue137 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue139 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue119));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue139);
                  } else {
                     int recoveredValue140 = (recoveredValue125 > recoveredValue119 ? 1 : recoveredValue125 == recoveredValue119 ? 0 : -1);
                     if (recoveredValue140 <= 0) {
                        com.spire.presentation.packages.sprzlr recoveredValue142 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue119));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue142);
                     } else {
                        double recoveredValue143 = recoveredValue125;
                        com.spire.presentation.packages.sprzlr recoveredValue145 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue81), (double)(recoveredValue143));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue145);
                     }
                  }
               } else {
                  double recoveredValue146 = recoveredValue122;
                  boolean recoveredValue147 = java.lang.Double.isNaN((double)(recoveredValue125));
                  if ((recoveredValue147 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprzlr recoveredValue149 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue146), (double)(recoveredValue119));
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue149);
                  } else {
                     int recoveredValue150 = (recoveredValue125 > recoveredValue119 ? 1 : recoveredValue125 == recoveredValue119 ? 0 : -1);
                     if (recoveredValue150 <= 0) {
                        com.spire.presentation.packages.sprzlr recoveredValue152 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue146), (double)(recoveredValue119));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue152);
                     } else {
                        double recoveredValue153 = recoveredValue125;
                        com.spire.presentation.packages.sprzlr recoveredValue155 = new com.spire.presentation.packages.sprzlr((double)(recoveredValue146), (double)(recoveredValue153));
                        return (com.spire.presentation.packages.sprzlr)(recoveredValue155);
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u25A0__u253C_(com.spire.presentation.packages.sprhor arg0) throws java.lang.Exception {
      boolean recoveredValue0 = this.spr_u2507__u253D_();
      com.spire.presentation.packages.sprrjr recoveredValue6;
      joinrecoveredValue1: {
if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprrjr recoveredValue2 = com.spire.presentation.packages.sprrjr.spr_u2031_;
         recoveredValue6 = (com.spire.presentation.packages.sprrjr)(recoveredValue2);
         break joinrecoveredValue1;
      } else {
         com.spire.presentation.packages.sprrjr recoveredValue4 = com.spire.presentation.packages.sprrjr.spr_u222F_;
         recoveredValue6 = (com.spire.presentation.packages.sprrjr)(recoveredValue4);
         break joinrecoveredValue1;
      }
      }
      com.spire.presentation.packages.sprrjr recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.spraor recoveredValue8 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2510__u253E_();
      if (recoveredValue8 == null) {
         return;
      } else {
         com.spire.presentation.packages.spraor recoveredValue9 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2510__u253E_();
         com.spire.presentation.packages.sprupr[] recoveredValue10 = ((com.spire.presentation.packages.spraor)(recoveredValue9)).spr_u2154__u253C_();
         com.spire.presentation.packages.sprupr[] recoveredValue11 = recoveredValue10;
         int recoveredValue12 = recoveredValue10.length;
         int recoveredValue13 = recoveredValue12;
         int recoveredValue14 = 0;
         int recoveredValue15 = (int)(recoveredValue14);
         int recoveredValue16 = (int)(0);
         looprecoveredValue17: while (true) {
            if (recoveredValue16 >= recoveredValue13) {
               return;
            } else {
               com.spire.presentation.packages.sprupr recoveredValue18 = recoveredValue11[recoveredValue15];
               com.spire.presentation.packages.sprupr recoveredValue19 = recoveredValue18;
               com.spire.presentation.packages.sprtmr recoveredValue20 = ((com.spire.presentation.packages.sprupr)(recoveredValue18)).spr_u2523__u253C_();
               com.spire.presentation.packages.sprtmr recoveredValue21 = com.spire.presentation.packages.sprtmr.spr_u201C_;
               if (((java.lang.Object)(recoveredValue20)) == ((java.lang.Object)(recoveredValue21))) {
                  int recoveredValue22 = recoveredValue15 + (1);
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue15 = recoveredValue23;
                  recoveredValue16 = recoveredValue24;
                  continue looprecoveredValue17;
               } else {
                  com.spire.presentation.packages.sprrjr recoveredValue25 = ((com.spire.presentation.packages.sprupr)(recoveredValue19)).spr_u2583_();
                  if (((java.lang.Object)(recoveredValue7)) != ((java.lang.Object)(recoveredValue25))) {
                     int recoveredValue26 = recoveredValue15 + (1);
                     int recoveredValue27 = (int)(recoveredValue26);
                     int recoveredValue28 = (int)(recoveredValue26);
                     recoveredValue15 = recoveredValue27;
                     recoveredValue16 = recoveredValue28;
                     continue looprecoveredValue17;
                  } else {
                     com.spire.presentation.packages.sprzlr recoveredValue29 = this.spr_u2509__u253D_((com.spire.presentation.packages.sprhor)(arg0));
                     com.spire.presentation.packages.sprzlr recoveredValue30 = recoveredValue29;
                     com.spire.presentation.packages.sprvrx recoveredValue31 = ((com.spire.presentation.packages.sprupr)(recoveredValue19)).spr_u2525__u253D_((com.spire.presentation.packages.sprhor)(arg0));
                     com.spire.presentation.packages.sprvrx recoveredValue32 = recoveredValue31;
                     double recoveredValue33 = 0.0D;
                     double recoveredValue34 = 0.0D;
                     double recoveredValue35 = 0.0D;
                     double recoveredValue36 = 0.0D;
                     java.lang.Object recoveredValue37 = ((com.spire.presentation.packages.sprvrx)(recoveredValue32)).get((int)(0));
                     com.spire.presentation.packages.sprhor recoveredValue38 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue37));
                     int recoveredValue39 = ((com.spire.presentation.packages.sprhor)(recoveredValue38)).spr_u25A6_();
                     int recoveredValue40 = (recoveredValue39 - 1);
                     int recoveredValue41 = recoveredValue40;
                     int recoveredValue42 = ((com.spire.presentation.packages.sprvrx)(recoveredValue32)).size();
                     int recoveredValue43 = (recoveredValue42 - 1);
                     java.lang.Object recoveredValue44 = ((com.spire.presentation.packages.sprvrx)(recoveredValue32)).get((int)(recoveredValue43));
                     com.spire.presentation.packages.sprhor recoveredValue45 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue44));
                     int recoveredValue46 = ((com.spire.presentation.packages.sprhor)(recoveredValue45)).spr_u25A6_();
                     int recoveredValue47 = recoveredValue46;
                     ((com.spire.presentation.packages.sprvrx)(recoveredValue32)).clear();
                     int recoveredValue48 = 0;
                     double recoveredValue49 = (double)(recoveredValue33);
                     double recoveredValue50 = (double)(recoveredValue34);
                     int recoveredValue51 = (int)(recoveredValue48);
                     int recoveredValue52 = (int)(0);
                     looprecoveredValue53: while (true) {
                        if (recoveredValue52 >= recoveredValue41) {
                           com.spire.presentation.packages.sproor recoveredValue54 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                           int recoveredValue55 = ((com.spire.presentation.packages.sproor)(recoveredValue54)).size();
                           double recoveredValue71;
                           double recoveredValue72;
                           joinrecoveredValue56: {
                     if (recoveredValue47 >= recoveredValue55) {
                              recoveredValue71 = (double)(recoveredValue49);
                     recoveredValue72 = (double)(recoveredValue50);
                              break joinrecoveredValue56;
                           } else {
                              com.spire.presentation.packages.sproor recoveredValue58 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                              java.lang.Object recoveredValue59 = ((com.spire.presentation.packages.sproor)(recoveredValue58)).get((int)(recoveredValue47));
                              com.spire.presentation.packages.sprhor recoveredValue60 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue59));
                              com.spire.presentation.packages.sprhor recoveredValue61 = recoveredValue60;
                              com.spire.presentation.packages.sprglr recoveredValue62 = ((com.spire.presentation.packages.sprhor)(recoveredValue61)).spr_u2593__u253E_();
                              double recoveredValue63 = ((com.spire.presentation.packages.sprglr)(recoveredValue62)).spr_uFE34__u00A9_();
                              double recoveredValue64 = (recoveredValue49 + recoveredValue63);
                              double recoveredValue65 = recoveredValue64;
                              com.spire.presentation.packages.sprglr recoveredValue66 = ((com.spire.presentation.packages.sprhor)(recoveredValue61)).spr_u2593__u253E_();
                              double recoveredValue67 = ((com.spire.presentation.packages.sprglr)(recoveredValue66)).spr_u2159__u253F_();
                              double recoveredValue68 = (recoveredValue50 + recoveredValue67);
                              double recoveredValue69 = recoveredValue68;
                              recoveredValue71 = (double)(recoveredValue65);
                     recoveredValue72 = (double)(recoveredValue69);
                              break joinrecoveredValue56;
                           }
                           }
                           int recoveredValue73 = recoveredValue41;
                           double recoveredValue74 = (double)(recoveredValue35);
                           double recoveredValue75 = (double)(recoveredValue36);
                           int recoveredValue76 = (int)(recoveredValue73);
                           int recoveredValue77 = (int)(recoveredValue41);
                           looprecoveredValue78: while (true) {
                              if (recoveredValue77 >= recoveredValue47) {
                                 java.util.Iterator recoveredValue79 = ((java.lang.Iterable)(recoveredValue32)).iterator();
                                 java.util.Iterator recoveredValue80 = recoveredValue79;
                                 looprecoveredValue81: while (true) {
                                    boolean recoveredValue82 = ((java.util.Iterator)(recoveredValue80)).hasNext();
                                    if ((recoveredValue82 ? 1 : 0) == 0) {
                                       int recoveredValue83 = recoveredValue15 + (1);
                                       int recoveredValue84 = (int)(recoveredValue83);
                                       int recoveredValue85 = (int)(recoveredValue83);
                                       recoveredValue15 = recoveredValue84;
                                       recoveredValue16 = recoveredValue85;
                                       continue looprecoveredValue17;
                                    } else {
                                       java.lang.Object recoveredValue86 = ((java.util.Iterator)(recoveredValue80)).next();
                                       com.spire.presentation.packages.sprhor recoveredValue87 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue86));
                                       com.spire.presentation.packages.sprhor recoveredValue88 = recoveredValue87;
                                       double recoveredValue89 = ((com.spire.presentation.packages.sprzlr)(recoveredValue30)).spr_u222B__u00AC_();
                                       double recoveredValue90 = (recoveredValue89 - recoveredValue71);
                                       double recoveredValue91 = recoveredValue90;
                                       double recoveredValue92 = ((com.spire.presentation.packages.sprzlr)(recoveredValue30)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue93 = (recoveredValue92 - recoveredValue72);
                                       double recoveredValue94 = recoveredValue93;
                                       boolean recoveredValue95 = this.spr_u2507__u253D_();
                                       double recoveredValue101;
                                       joinrecoveredValue96: {
                                 if ((recoveredValue95 ? 1 : 0) == 0) {
                                          double recoveredValue97 = (recoveredValue91 / recoveredValue74);
                                          recoveredValue101 = (double)(recoveredValue97);
                                          break joinrecoveredValue96;
                                       } else {
                                          double recoveredValue99 = (recoveredValue94 / recoveredValue75);
                                          recoveredValue101 = (double)(recoveredValue99);
                                          break joinrecoveredValue96;
                                       }
                                       }
                                       double recoveredValue102 = recoveredValue101;
                                       boolean recoveredValue103 = com.spire.presentation.packages.sprikr.spr_u222E__u253D_((double)(recoveredValue102));
                                       if ((recoveredValue103 ? 1 : 0) == 0) {
                                          continue looprecoveredValue81;
                                       } else {
                                          ((com.spire.presentation.packages.sprhor)(recoveredValue88)).spr_u25A8__u253D_((double)(recoveredValue102), (com.spire.presentation.packages.sprrjr)(recoveredValue7));
                                          ((com.spire.presentation.packages.sprhor)(recoveredValue88)).spr_u253A__u253D_();
                                          ((com.spire.presentation.packages.sprhor)(recoveredValue88)).spr_u2109__u253D_();
                                          continue looprecoveredValue81;
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sproor recoveredValue104 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                                 java.lang.Object recoveredValue105 = ((com.spire.presentation.packages.sproor)(recoveredValue104)).get((int)(recoveredValue76));
                                 com.spire.presentation.packages.sprhor recoveredValue106 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue105));
                                 com.spire.presentation.packages.sprhor recoveredValue107 = recoveredValue106;
                                 boolean recoveredValue108 = ((com.spire.presentation.packages.sprvrx)(recoveredValue32)).add((java.lang.Object)(recoveredValue107));
                                 com.spire.presentation.packages.sprglr recoveredValue109 = ((com.spire.presentation.packages.sprhor)(recoveredValue107)).spr_u2593__u253E_();
                                 double recoveredValue110 = ((com.spire.presentation.packages.sprglr)(recoveredValue109)).spr_uFE34__u00A9_();
                                 double recoveredValue111 = (recoveredValue74 + recoveredValue110);
                                 double recoveredValue112 = recoveredValue111;
                                 com.spire.presentation.packages.sprglr recoveredValue113 = ((com.spire.presentation.packages.sprhor)(recoveredValue107)).spr_u2593__u253E_();
                                 int recoveredValue114 = recoveredValue76 + (1);
                                 double recoveredValue115 = ((com.spire.presentation.packages.sprglr)(recoveredValue113)).spr_u2159__u253F_();
                                 double recoveredValue116 = (recoveredValue75 + recoveredValue115);
                                 double recoveredValue117 = recoveredValue116;
                                 double recoveredValue118 = (double)(recoveredValue112);
                                 double recoveredValue119 = (double)(recoveredValue117);
                                 int recoveredValue120 = (int)(recoveredValue114);
                                 int recoveredValue121 = (int)(recoveredValue114);
                                 recoveredValue74 = recoveredValue118;
                                 recoveredValue75 = recoveredValue119;
                                 recoveredValue76 = recoveredValue120;
                                 recoveredValue77 = recoveredValue121;
                                 continue looprecoveredValue78;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sproor recoveredValue122 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                           java.lang.Object recoveredValue123 = ((com.spire.presentation.packages.sproor)(recoveredValue122)).get((int)(recoveredValue51));
                           com.spire.presentation.packages.sprhor recoveredValue124 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue123));
                           com.spire.presentation.packages.sprhor recoveredValue125 = recoveredValue124;
                           com.spire.presentation.packages.sprglr recoveredValue126 = ((com.spire.presentation.packages.sprhor)(recoveredValue125)).spr_u2593__u253E_();
                           double recoveredValue127 = ((com.spire.presentation.packages.sprglr)(recoveredValue126)).spr_uFE34__u00A9_();
                           double recoveredValue128 = (recoveredValue49 + recoveredValue127);
                           double recoveredValue129 = recoveredValue128;
                           com.spire.presentation.packages.sprglr recoveredValue130 = ((com.spire.presentation.packages.sprhor)(recoveredValue125)).spr_u2593__u253E_();
                           int recoveredValue131 = recoveredValue51 + (1);
                           double recoveredValue132 = ((com.spire.presentation.packages.sprglr)(recoveredValue130)).spr_u2159__u253F_();
                           double recoveredValue133 = (recoveredValue50 + recoveredValue132);
                           double recoveredValue134 = recoveredValue133;
                           double recoveredValue135 = (double)(recoveredValue129);
                           double recoveredValue136 = (double)(recoveredValue134);
                           int recoveredValue137 = (int)(recoveredValue131);
                           int recoveredValue138 = (int)(recoveredValue131);
                           recoveredValue49 = recoveredValue135;
                           recoveredValue50 = recoveredValue136;
                           recoveredValue51 = recoveredValue137;
                           recoveredValue52 = recoveredValue138;
                           continue looprecoveredValue53;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
