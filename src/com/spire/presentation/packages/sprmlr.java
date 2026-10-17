package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ShapeType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprmlr extends spryqr {
   private sprtyo spr_u203C_;
   private sprcxq spr_u201D_;
   private sprwvn spr_u2031_;

   public sprwvn spr_u322C__u20DD__u253C_/* $VF was: spr㈬⃝┼ */() {
      sprjeka sprjeka = this.spr_u250F__u253D_/* $VF was: spr┏┽ */(null);
      sprwvn sprwvn = new sprwvn();

      while (sprjeka.size() != 0) {
         Iterator iterator = ((sprmlr)sprjeka.spr_u2153__u2506_/* $VF was: spr⅓┆ */()).spr_u2593__u00A7_/* $VF was: spr▓§ */().iterator();

         while (iterator.hasNext()) {
            for (Object __recoveredObject21 : ((sprhor)iterator.next()).spr_u2589__u253E_/* $VF was: spr▉┾ */()) { sprhor sprhor = (sprhor)__recoveredObject21;
               if (this.spr_u251B__u253C_/* $VF was: spr┛┼ */(this, sprhor.spr_u2121__u253C_/* $VF was: spr℡┼ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()) == null
                  && !sprwvn.contains(sprhor.spr_u2121__u253C_/* $VF was: spr℡┼ */())) {
                  sprwvn.add(sprhor.spr_u2121__u253C_/* $VF was: spr℡┼ */());
               }
            }
         }
      }

      return sprwvn;
   }

   public sprqpr spr_u2157__u253C_/* $VF was: spr⅗┼ */() {
      return this.spr_u258C__u253C_/* $VF was: spr▌┼ */().spr_u2031_;
   }

   public void spr_u233C__u253D_/* $VF was: spr⌼┽ */(sprebr sprebr, sprhor sprhor) {
      sprwvn sprwvn;
      if (!this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprebr)) {
         sprwvn sprwvnx = new sprwvn();
         sprwvn = sprwvnx;
         this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprebr, sprwvnx);
      } else {
         sprwvn = (sprwvn)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprebr);
      }

      sprwvn.add(sprhor);
   }

   public sprcxq spr_u258C__u253C_/* $VF was: spr▌┼ */() {
      return (sprcxq)this.spr_u2026_;
   }

   @Override
   public void spr_u2518__u253D_/* $VF was: spr┘┽ */(sprhor sprhor, sprmpr sprmpr) throws InvocationTargetException, InstantiationException, sprpvaa, IllegalAccessException, DocumentEditException {
      sprhor sprhorx = new sprhor(sprhor, this, sprmpr);
      sprwnr a;
      if ((a = (sprwnr)this.spr_u252D__u253C_/* $VF was: spr┭┼ */(sprmpr, sprwnr.class)) != null) {
         int i = a.spr_u2556__u253C_/* $VF was: spr╖┼ */() && sprmpr.spr_u2583_/* $VF was: spr▃ */() == sprclr.spr_u201D_ && sprmpr.spr_u2547__u253D_/* $VF was: spr╇┽ */() ? 1 : 0;
         sproir ax;
         sprlar axx;
         if (i != 0
            && (ax = this.spr_u2476__u253D_/* $VF was: spr⑶┽ */(sproir.class)) != null
            && (
               (axx = ax.spr_u2523__u2022_/* $VF was: spr┣• */()).spr_u2102__u253A_/* $VF was: sprℂ┺ */().size() > 0
                     && !axx.spr_u2102__u253A_/* $VF was: sprℂ┺ */().get(axx.spr_u2102__u253A_/* $VF was: sprℂ┺ */().size() - 1)
                  || axx.spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */().size() > 0
                     && spreip.spr_u2156__u201C_/* $VF was: spr⅖“ */("GdXg").equals(axx.spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */().get(axx.spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */().size() - 1))
            )) {
            i = 0;
         }

         if (i == 0) {
            if (sprhor != null) {
               sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().add(sprhorx);
            }

            a.spr_u2593__u00A7_/* $VF was: spr▓§ */().add(sprhorx);
            sprhorx.spr_u25A6__u253D_/* $VF was: spr▦┽ */(a);
            sprvpr sprvpr;
            if ((sprvpr = (sprvpr)this.spr_u252D__u253C_/* $VF was: spr┭┼ */(sprmpr, sprvpr.class)) != null
               && (sprvpr.spr_u201D__u253C_/* $VF was: spr”┼ */() != ShapeType.NONE || sprvpr.spr_u2589__u253C_/* $VF was: spr▉┼ */())) {
               sprhorx.spr_u2593__u253E_/* $VF was: spr▓┾ */()
                  .spr_u2158__u253F_/* $VF was: spr⅘┿ */(
                     this.spr_u2594__u253C_/* $VF was: spr▔┼ */().spr_u2504__u21C7_/* $VF was: spr┄⇇ */().getParent(),
                     this.spr_u2594__u253C_/* $VF was: spr▔┼ */().spr_u2504__u21C7_/* $VF was: spr┄⇇ */(),
                     sprvpr
                  );
               sprsgr sprsgr = (sprsgr)this.spr_u252D__u253C_/* $VF was: spr┭┼ */(sprmpr, sprsgr.class);
               sproor sproor = null;
               sproor sproorx;
               if (sprsgr != null) {
                  sproorx = sproor = sprmpr.spr_u222B__u253E_/* $VF was: spr∫┾ */(sprsgr.spr_u2523__u2022_/* $VF was: spr┣• */(), a.spr_u2556__u253C_/* $VF was: spr╖┼ */());
               } else {
                  if (a instanceof sprrrr) {
                     sproor = sprmpr.spr_u222B__u253E_/* $VF was: spr∫┾ */(new sprlar(), a.spr_u2556__u253C_/* $VF was: spr╖┼ */());
                  }

                  sproorx = sproor;
               }

               if (sproorx != null) {
                  Iterator axxx;
                  Iterator iterator2 = axxx = sproor.iterator();

                  while (iterator2.hasNext()) {
                     sprmpr axxxx = (sprmpr)axxx.next();
                     iterator2 = axxx;
                     sprhorx.spr_u2103__u253D_/* $VF was: spr℃┽ */().add(axxxx);
                  }
               }
            }

            Iterator iterator1;
            Iterator iterator3 = iterator1 = this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

            while (iterator3.hasNext()) {
               spryqr spryqr = (spryqr)iterator1.next();
               iterator3 = iterator1;
               spryqr.spr_u2518__u253D_/* $VF was: spr┘┽ */(sprhorx, sprmpr);
            }
         }
      }
   }

   @Override
   public void spr_u2155__u253C_/* $VF was: spr⅕┼ */() {
      for (Object __recoveredObject128 : this.spr_u2031_) { sprhor sprhor = (sprhor)__recoveredObject128;
         sprhor sprhorx;
         label54: {
            if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u253C__u253C_/* $VF was: spr┼┼ */())) {
               sprhor sprhorxx;
               if ((sprhorxx = (sprhor)sprhor.spr_u215A__u2506_/* $VF was: spr⅚┆ */()) == null && sprhor.spr_u222F__u2026_/* $VF was: spr∯… */() != null) {
                  sprhorxx = (sprhor)sprhor.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(0);
               }

               label51:
               while (true) {
                  sprhorx = sprhorxx;

                  while (true) {
                     if (sprhorx == null || sprhorxx == sprhor) {
                        break label51;
                     }

                     if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
                        sprhorxx.spr_u2121__u253C_/* $VF was: spr℡┼ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), this.spr_u253C__u253C_/* $VF was: spr┼┼ */()
                     )) {
                        sprhor.spr_u2503__u253E_/* $VF was: spr┃┾ */(sprhorxx.spr_u2592__u253D_/* $VF was: spr▒┽ */());
                        sprglr sprglr = sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */();
                        sprhorx = sprhor;
                        sprglr.spr_u2542__u253F_/* $VF was: spr╂┿ */(sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */());
                        break label54;
                     }

                     if ((sprhorxx = (sprhor)sprhorxx.spr_u215A__u2506_/* $VF was: spr⅚┆ */()) != null || sprhor.spr_u222F__u2026_/* $VF was: spr∯… */() == null) {
                        break;
                     }

                     sprhorx = sprhorxx = (sprhor)sprhor.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(0);
                  }
               }
            }

            sprhorx = sprhor;
         }

         if (sprhorx.spr_u2103__u253D_/* $VF was: spr℃┽ */().size() > 0) {
            sprwvn sprwvn = new sprwvn();
            spr_u224C__u253D_/* $VF was: spr≌┽ */(
               sprhor.spr_u2531__u2042_/* $VF was: spr┱⁂ */(), ((sprmpr)sprhor.spr_u2103__u253D_/* $VF was: spr℃┽ */().get(0)).spr_u2557__u253D_/* $VF was: spr╗┽ */(), sprwvn
            );
            Iterator iterator = sprwvn.iterator();

            while (iterator.hasNext()) {
               sprhor sprhorxx;
               if ((sprhorxx = (sprhor)iterator.next()) != sprhor
                  && !sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2505__u253F_/* $VF was: spr┅┿ */(sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */())
                  && sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u25D1__u253F_/* $VF was: spr◑┿ */() != sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */()) {
                  sprhorxx.spr_u2503__u253E_/* $VF was: spr┃┾ */(sprhor.spr_u2592__u253D_/* $VF was: spr▒┽ */());
                  sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2542__u253F_/* $VF was: spr╂┿ */(sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */());
               }
            }
         }
      }
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_.spr_u203C_;
   }

   public sprmlr(sprcxq sprcxq) {
      this.spr_u201D_ = sprcxq;
      this.spr_u203C_ = new sprtyo();
      this.spr_u2031_ = new sprwvn();
   }

   public String spr_u2502__u253D_/* $VF was: spr│┽ */(sprxpr sprxpr, sprhor sprhor) {
      String a;
      if ((a = sprdpr.spr_u2521__u253C_/* $VF was: spr┡┼ */(sprhor.spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u232C_, sprxpr)) != null) {
         return a;
      }

      sprhor ax;
      for (sprhor sprhorxx = ax = sprhor.spr_u222F__u2026_/* $VF was: spr∯… */(); sprhorxx != null; sprhorxx = ax = ax.spr_u222F__u2026_/* $VF was: spr∯… */()) {
         if ((a = sprdpr.spr_u2521__u253C_/* $VF was: spr┡┼ */(ax.spr_u25D0__u253C_/* $VF was: spr◐┼ */().spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u232C_, sprxpr)) != null) {
            return a;
         }
      }

      return this.spr_u233E__u253D_/* $VF was: spr⌾┽ */(sprxpr);
   }

   public String spr_u251C__u253D_/* $VF was: spr├┽ */() {
      return this.spr_u258C__u253C_/* $VF was: spr▌┼ */().spr_u2018_;
   }

   @Override
   public String toString() {
      return this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
   }

   public sprwvn spr_u2593__u00A7_/* $VF was: spr▓§ */() {
      return this.spr_u2031_;
   }

   public void spr_u258F__u2122_/* $VF was: spr▏™ */() throws Exception {
      sprjeka a;
      sprjeka sprjekax = a = new sprjeka();
      sprjekax.spr_u252A__u2522_/* $VF was: spr┪┢ */(this);
      spr_u251D__u253D_/* $VF was: spr┝┽ */(this, sprjekax);

      Iterator ax;
      while (a.size() != 0) {
         for (Iterator iterator1 = ax = ((sprmlr)a.spr_u2153__u2506_/* $VF was: spr⅓┆ */()).spr_u2593__u00A7_/* $VF was: spr▓§ */().iterator(); iterator1.hasNext(); iterator1 = ax) {
            ((sprhor)ax.next()).spr_u258F__u2122_/* $VF was: spr▏™ */();
         }
      }
   }

   public com.spire.presentation.packages.sprwvn spr_u2541__u253C_() {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprmlr.spr_u215F__u253C_((com.spire.presentation.packages.spryqr)(this), (com.spire.presentation.packages.sprwvn)(recoveredValue2));
      return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
   }

   public String spr_u253C__u253C_/* $VF was: spr┼┼ */() {
      return this.spr_u258C__u253C_/* $VF was: spr▌┼ */().spr_u2020_;
   }

   public sprair spr_u25CD__u253C_/* $VF was: spr◍┼ */(sprmpr sprmpr) throws IllegalAccessException, InvocationTargetException, InstantiationException, sprpvaa {
      sprair sprair = null;
      Iterator iterator = this.spr_u2594__u253C_/* $VF was: spr▔┼ */().spr_u2545__u253C_/* $VF was: spr╅┼ */().iterator();

      sprair sprairx;
      while (true) {
         if (iterator.hasNext()) {
            sprair sprairxx;
            if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
                  (sprairxx = (sprair)iterator.next()).spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u25A5__u253F_/* $VF was: spr▥┿ */(), sprmpr.spr_u2557__u253D_/* $VF was: spr╗┽ */()
               )
               || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprairxx.spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u222C__u2540_/* $VF was: spr∬╀ */(), this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               continue;
            }

            sprairx = sprair = sprairxx;
            break;
         }

         sprairx = sprair;
         break;
      }

      if (sprairx == null) {
         sprair = new sprair(null);
         sprair.spr_u2019__u2540_/* $VF was: spr’╀ */("{" + sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().toString().toUpperCase() + "}");
         sprair.spr_u00A9_ = sprclr.spr_u203C_;
         sprair.spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u2513__u253F_/* $VF was: spr┓┿ */(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         sprair.spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u253B__u253F_/* $VF was: spr┻┿ */(this.spr_u201D_.spr_u2018_);
         sprair.spr_u203B_ = (sprecz)this.spr_u2594__u253C_/* $VF was: spr▔┼ */()
            .spr_u2504__u21C7_/* $VF was: spr┄⇇ */()
            .spr_u2022__u2540_/* $VF was: spr•╀ */()
            .createElement("dgm", sprecz.spr_u201D_, "http://schemas.openxmlformats.org/drawingml/2006/diagram");
         sprair.spr_u203B_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         sprair.spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u2502__u253F_/* $VF was: spr│┿ */(this.spr_u201D_.spr_u2026_);
      }

      sprair.spr_u201C__u2540_/* $VF was: spr“╀ */().spr_u232E__u253F_/* $VF was: spr⌮┿ */(sprmpr.spr_u2557__u253D_/* $VF was: spr╗┽ */());
      return sprair;
   }

   public void spr_u258F__u253C_/* $VF was: spr▏┼ */(double d0) {
      Iterator a;
      Iterator iterator2 = a = this.spr_u2031_.iterator();

      while (iterator2.hasNext()) {
         sprhor sprhor = (sprhor)a.next();
         iterator2 = a;
         this.spr_u2526__u253C_/* $VF was: spr┦┼ */(sprhor, this, d0);
      }

      sprjeka sprjeka = this.spr_u250F__u253D_/* $VF was: spr┏┽ */(null);

      while (sprjeka.size() != 0) {
         Iterator ax;
         sprmlr sprmlr;
         iterator2 = ax = (sprmlr = (sprmlr)sprjeka.spr_u2153__u2506_/* $VF was: spr⅓┆ */()).spr_u2031_.iterator();

         while (iterator2.hasNext()) {
            sprhor axx = (sprhor)ax.next();
            iterator2 = ax;
            this.spr_u2526__u253C_/* $VF was: spr┦┼ */(axx, sprmlr, d0);
         }
      }
   }

   private void spr_u2526__u253C_(sprhor point, sprmlr node, double multiplier) {
      Iterator a;
      for(Iterator var10000 = a = node.spr_u203C_.spr_u257C__u00AC_().iterator(); var10000.hasNext(); var10000 = a) {
         sprebr var6 = (sprebr)a.next();
      }

   }

   private static void spr_u224C__u253D_(com.spire.presentation.packages.sprhor arg0, java.lang.String arg1, com.spire.presentation.packages.sprwvn arg2) {
      com.spire.presentation.packages.sproor recoveredValue0 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2103__u253D_();
      int recoveredValue1 = ((com.spire.presentation.packages.sproor)(recoveredValue0)).size();
      if (recoveredValue1 <= 0) {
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
               com.spire.presentation.packages.sprmlr.spr_u224C__u253D_((com.spire.presentation.packages.sprhor)(recoveredValue9), (java.lang.String)(arg1), (com.spire.presentation.packages.sprwvn)(arg2));
               java.util.Iterator recoveredValue10 = (java.util.Iterator)(recoveredValue4);
               recoveredValue5 = recoveredValue10;
               continue looprecoveredValue6;
            }
         }
      } else {
         com.spire.presentation.packages.sproor recoveredValue11 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2103__u253D_();
         java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.sproor)(recoveredValue11)).get((int)(0));
         com.spire.presentation.packages.sprmpr recoveredValue13 = (com.spire.presentation.packages.sprmpr)(recoveredValue12);
         com.spire.presentation.packages.sprmpr recoveredValue14 = (com.spire.presentation.packages.sprmpr)(recoveredValue13);
         java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprmpr)(recoveredValue14)).spr_u2557__u253D_();
         boolean recoveredValue16 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue15), (java.lang.String)(arg1));
         if ((recoveredValue16 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sproor recoveredValue17 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
            java.util.Iterator recoveredValue18 = ((java.lang.Iterable)(recoveredValue17)).iterator();
            java.util.Iterator recoveredValue19 = recoveredValue18;
            java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue18);
            looprecoveredValue21: while (true) {
               boolean recoveredValue22 = ((java.util.Iterator)(recoveredValue20)).hasNext();
               if ((recoveredValue22 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue23 = ((java.util.Iterator)(recoveredValue19)).next();
                  com.spire.presentation.packages.sprhor recoveredValue24 = (com.spire.presentation.packages.sprhor)(recoveredValue23);
                  com.spire.presentation.packages.sprmlr.spr_u224C__u253D_((com.spire.presentation.packages.sprhor)(recoveredValue24), (java.lang.String)(arg1), (com.spire.presentation.packages.sprwvn)(arg2));
                  java.util.Iterator recoveredValue25 = (java.util.Iterator)(recoveredValue19);
                  recoveredValue20 = recoveredValue25;
                  continue looprecoveredValue21;
               }
            }
         } else {
            com.spire.presentation.packages.sprglr recoveredValue26 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u2593__u253E_();
            boolean recoveredValue27 = ((com.spire.presentation.packages.sprglr)(recoveredValue26)).spr_u253F__u2516_();
            if ((recoveredValue27 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproor recoveredValue28 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
               java.util.Iterator recoveredValue29 = ((java.lang.Iterable)(recoveredValue28)).iterator();
               java.util.Iterator recoveredValue30 = recoveredValue29;
               java.util.Iterator recoveredValue31 = (java.util.Iterator)(recoveredValue29);
               looprecoveredValue32: while (true) {
                  boolean recoveredValue33 = ((java.util.Iterator)(recoveredValue31)).hasNext();
                  if ((recoveredValue33 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.Object recoveredValue34 = ((java.util.Iterator)(recoveredValue30)).next();
                     com.spire.presentation.packages.sprhor recoveredValue35 = (com.spire.presentation.packages.sprhor)(recoveredValue34);
                     com.spire.presentation.packages.sprmlr.spr_u224C__u253D_((com.spire.presentation.packages.sprhor)(recoveredValue35), (java.lang.String)(arg1), (com.spire.presentation.packages.sprwvn)(arg2));
                     java.util.Iterator recoveredValue36 = (java.util.Iterator)(recoveredValue30);
                     recoveredValue31 = recoveredValue36;
                     continue looprecoveredValue32;
                  }
               }
            } else {
               com.spire.presentation.packages.sprwnr recoveredValue37 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u250F_();
               boolean recoveredValue38 = (recoveredValue37 instanceof com.spire.presentation.packages.sprrrr);
               if ((recoveredValue38 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sproor recoveredValue39 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                  java.util.Iterator recoveredValue40 = ((java.lang.Iterable)(recoveredValue39)).iterator();
                  java.util.Iterator recoveredValue41 = recoveredValue40;
                  java.util.Iterator recoveredValue42 = (java.util.Iterator)(recoveredValue40);
                  looprecoveredValue43: while (true) {
                     boolean recoveredValue44 = ((java.util.Iterator)(recoveredValue42)).hasNext();
                     if ((recoveredValue44 ? 1 : 0) == 0) {
                        return;
                     } else {
                        java.lang.Object recoveredValue45 = ((java.util.Iterator)(recoveredValue41)).next();
                        com.spire.presentation.packages.sprhor recoveredValue46 = (com.spire.presentation.packages.sprhor)(recoveredValue45);
                        com.spire.presentation.packages.sprmlr.spr_u224C__u253D_((com.spire.presentation.packages.sprhor)(recoveredValue46), (java.lang.String)(arg1), (com.spire.presentation.packages.sprwvn)(arg2));
                        java.util.Iterator recoveredValue47 = (java.util.Iterator)(recoveredValue41);
                        recoveredValue42 = recoveredValue47;
                        continue looprecoveredValue43;
                     }
                  }
               } else {
                  boolean recoveredValue48 = ((com.spire.presentation.packages.sprwvn)(arg2)).add((java.lang.Object)(arg0));
                  com.spire.presentation.packages.sproor recoveredValue49 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
                  java.util.Iterator recoveredValue50 = ((java.lang.Iterable)(recoveredValue49)).iterator();
                  java.util.Iterator recoveredValue51 = recoveredValue50;
                  java.util.Iterator recoveredValue52 = (java.util.Iterator)(recoveredValue50);
                  looprecoveredValue53: while (true) {
                     boolean recoveredValue54 = ((java.util.Iterator)(recoveredValue52)).hasNext();
                     if ((recoveredValue54 ? 1 : 0) == 0) {
                        return;
                     } else {
                        java.lang.Object recoveredValue55 = ((java.util.Iterator)(recoveredValue51)).next();
                        com.spire.presentation.packages.sprhor recoveredValue56 = (com.spire.presentation.packages.sprhor)(recoveredValue55);
                        com.spire.presentation.packages.sprmlr.spr_u224C__u253D_((com.spire.presentation.packages.sprhor)(recoveredValue56), (java.lang.String)(arg1), (com.spire.presentation.packages.sprwvn)(arg2));
                        java.util.Iterator recoveredValue57 = (java.util.Iterator)(recoveredValue51);
                        recoveredValue52 = recoveredValue57;
                        continue looprecoveredValue53;
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u215F__u253C_(com.spire.presentation.packages.spryqr arg0, com.spire.presentation.packages.sprwvn arg1) {
      com.spire.presentation.packages.sprznr recoveredValue0 = ((com.spire.presentation.packages.spryqr)(arg0)).spr_u21C7__u2018_();
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = (java.util.Iterator)(recoveredValue1);
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.spryqr recoveredValue7 = (com.spire.presentation.packages.spryqr)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.spryqr recoveredValue8 = recoveredValue7;
            java.lang.Class recoveredValue9 = com.spire.presentation.packages.sprmlr.class;
            java.lang.Object recoveredValue10 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue7), (java.lang.Class)(recoveredValue9));
            com.spire.presentation.packages.sprmlr recoveredValue11 = (com.spire.presentation.packages.sprmlr)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprmlr recoveredValue12 = recoveredValue11;
            if (recoveredValue11 == null) {
               com.spire.presentation.packages.sprmlr.spr_u215F__u253C_((com.spire.presentation.packages.spryqr)(recoveredValue8), (com.spire.presentation.packages.sprwvn)(arg1));
               java.util.Iterator recoveredValue13 = (java.util.Iterator)(recoveredValue2);
               recoveredValue3 = recoveredValue13;
               continue looprecoveredValue4;
            } else {
               boolean recoveredValue14 = ((com.spire.presentation.packages.sprwvn)(arg1)).add((java.lang.Object)(recoveredValue12));
               com.spire.presentation.packages.sprmlr.spr_u215F__u253C_((com.spire.presentation.packages.spryqr)(recoveredValue8), (com.spire.presentation.packages.sprwvn)(arg1));
               java.util.Iterator recoveredValue15 = (java.util.Iterator)(recoveredValue2);
               recoveredValue3 = recoveredValue15;
               continue looprecoveredValue4;
            }
         }
      }
   }

   private java.lang.String spr_u233E__u253D_(com.spire.presentation.packages.sprxpr arg0) {
      com.spire.presentation.packages.sprxpr recoveredValue0 = com.spire.presentation.packages.sprxpr.spr_u2021_;
      if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue0)))) {
         return (java.lang.String)(null);
      }
      com.spire.presentation.packages.spryqr recoveredValue1 = (com.spire.presentation.packages.spryqr)(this);
      com.spire.presentation.packages.spryqr recoveredValue2 = (com.spire.presentation.packages.spryqr)(this);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 == null) {
            return (java.lang.String)(null);
         } else {
            java.lang.Class recoveredValue4 = com.spire.presentation.packages.sprmlr.class;
            java.lang.Object recoveredValue5 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1), (java.lang.Class)(recoveredValue4));
            com.spire.presentation.packages.sprmlr recoveredValue6 = (com.spire.presentation.packages.sprmlr)((java.lang.Object)(recoveredValue5));
            com.spire.presentation.packages.sprmlr recoveredValue7 = recoveredValue6;
            if (recoveredValue6 == null) {
               com.spire.presentation.packages.spryqr recoveredValue8 = ((com.spire.presentation.packages.spryqr)(recoveredValue1)).spr_u222F__u2026_();
               com.spire.presentation.packages.spryqr recoveredValue9 = recoveredValue8;
               com.spire.presentation.packages.spryqr recoveredValue10 = (com.spire.presentation.packages.spryqr)(recoveredValue9);
               com.spire.presentation.packages.spryqr recoveredValue11 = (com.spire.presentation.packages.spryqr)(recoveredValue8);
               recoveredValue1 = recoveredValue10;
               recoveredValue2 = recoveredValue11;
               continue looprecoveredValue3;
            } else {
               java.lang.Object recoveredValue12 = null;
               com.spire.presentation.packages.sprznr recoveredValue13 = ((com.spire.presentation.packages.sprmlr)(recoveredValue7)).spr_u21C7__u2018_();
               java.util.Iterator recoveredValue14 = ((java.lang.Iterable)(recoveredValue13)).iterator();
               java.util.Iterator recoveredValue15 = recoveredValue14;
               com.spire.presentation.packages.sprdpr recoveredValue16 = (com.spire.presentation.packages.sprdpr)((com.spire.presentation.packages.sprdpr)(recoveredValue12));
               looprecoveredValue17: while (true) {
                  boolean recoveredValue18 = ((java.util.Iterator)(recoveredValue15)).hasNext();
                  if ((recoveredValue18 ? 1 : 0) == 0) {
                     if (recoveredValue16 == null) {
                        com.spire.presentation.packages.spryqr recoveredValue19 = ((com.spire.presentation.packages.spryqr)(recoveredValue1)).spr_u222F__u2026_();
                        com.spire.presentation.packages.spryqr recoveredValue20 = recoveredValue19;
                        com.spire.presentation.packages.spryqr recoveredValue21 = (com.spire.presentation.packages.spryqr)(recoveredValue20);
                        com.spire.presentation.packages.spryqr recoveredValue22 = (com.spire.presentation.packages.spryqr)(recoveredValue19);
                        recoveredValue1 = recoveredValue21;
                        recoveredValue2 = recoveredValue22;
                        continue looprecoveredValue3;
                     } else {
                        java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprdpr)(recoveredValue16)).spr_u253A__u253C_((com.spire.presentation.packages.sprxpr)(arg0));
                        java.lang.String recoveredValue24 = recoveredValue23;
                        if (!(recoveredValue23 == null)) {
                           return (java.lang.String)(recoveredValue24);
                        }
                        com.spire.presentation.packages.spryqr recoveredValue25 = ((com.spire.presentation.packages.spryqr)(recoveredValue1)).spr_u222F__u2026_();
                        com.spire.presentation.packages.spryqr recoveredValue26 = recoveredValue25;
                        com.spire.presentation.packages.spryqr recoveredValue27 = (com.spire.presentation.packages.spryqr)(recoveredValue26);
                        com.spire.presentation.packages.spryqr recoveredValue28 = (com.spire.presentation.packages.spryqr)(recoveredValue25);
                        recoveredValue1 = recoveredValue27;
                        recoveredValue2 = recoveredValue28;
                        continue looprecoveredValue3;
                     }
                  } else {
                     java.lang.Object recoveredValue29 = ((java.util.Iterator)(recoveredValue15)).next();
                     com.spire.presentation.packages.spryqr recoveredValue30 = (com.spire.presentation.packages.spryqr)((java.lang.Object)(recoveredValue29));
                     java.lang.Class recoveredValue31 = com.spire.presentation.packages.sprdpr.class;
                     java.lang.Object recoveredValue32 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue30), (java.lang.Class)(recoveredValue31));
                     com.spire.presentation.packages.sprdpr recoveredValue33 = (com.spire.presentation.packages.sprdpr)((java.lang.Object)(recoveredValue32));
                     com.spire.presentation.packages.sprdpr recoveredValue34 = recoveredValue33;
                     if (recoveredValue33 == null) {
                        com.spire.presentation.packages.sprdpr recoveredValue35 = (com.spire.presentation.packages.sprdpr)(recoveredValue34);
                        recoveredValue16 = recoveredValue35;
                        continue looprecoveredValue17;
                     } else {
                        if (recoveredValue34 == null) {
                           com.spire.presentation.packages.spryqr recoveredValue36 = ((com.spire.presentation.packages.spryqr)(recoveredValue1)).spr_u222F__u2026_();
                           com.spire.presentation.packages.spryqr recoveredValue37 = recoveredValue36;
                           com.spire.presentation.packages.spryqr recoveredValue38 = (com.spire.presentation.packages.spryqr)(recoveredValue37);
                           com.spire.presentation.packages.spryqr recoveredValue39 = (com.spire.presentation.packages.spryqr)(recoveredValue36);
                           recoveredValue1 = recoveredValue38;
                           recoveredValue2 = recoveredValue39;
                           continue looprecoveredValue3;
                        } else {
                           java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprdpr)(recoveredValue34)).spr_u253A__u253C_((com.spire.presentation.packages.sprxpr)(arg0));
                           java.lang.String recoveredValue41 = recoveredValue40;
                           if (!(recoveredValue40 == null)) {
                              return (java.lang.String)(recoveredValue41);
                           }
                           com.spire.presentation.packages.spryqr recoveredValue42 = ((com.spire.presentation.packages.spryqr)(recoveredValue1)).spr_u222F__u2026_();
                           com.spire.presentation.packages.spryqr recoveredValue43 = recoveredValue42;
                           com.spire.presentation.packages.spryqr recoveredValue44 = (com.spire.presentation.packages.spryqr)(recoveredValue43);
                           com.spire.presentation.packages.spryqr recoveredValue45 = (com.spire.presentation.packages.spryqr)(recoveredValue42);
                           recoveredValue1 = recoveredValue44;
                           recoveredValue2 = recoveredValue45;
                           continue looprecoveredValue3;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u251D__u253D_(com.spire.presentation.packages.spryqr arg0, com.spire.presentation.packages.sprjeka arg1) {
      com.spire.presentation.packages.sprznr recoveredValue0 = ((com.spire.presentation.packages.spryqr)(arg0)).spr_u21C7__u2018_();
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprznr recoveredValue5 = ((com.spire.presentation.packages.spryqr)(arg0)).spr_u21C7__u2018_();
            java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue5)).iterator();
            java.util.Iterator recoveredValue7 = recoveredValue6;
            java.util.Iterator recoveredValue8 = (java.util.Iterator)(recoveredValue6);
            looprecoveredValue9: while (true) {
               boolean recoveredValue10 = ((java.util.Iterator)(recoveredValue8)).hasNext();
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue11 = ((java.util.Iterator)(recoveredValue7)).next();
                  com.spire.presentation.packages.spryqr recoveredValue12 = (com.spire.presentation.packages.spryqr)((java.lang.Object)(recoveredValue11));
                  com.spire.presentation.packages.spryqr recoveredValue13 = recoveredValue12;
                  com.spire.presentation.packages.sprmlr.spr_u251D__u253D_((com.spire.presentation.packages.spryqr)(recoveredValue13), (com.spire.presentation.packages.sprjeka)(arg1));
                  java.util.Iterator recoveredValue14 = (java.util.Iterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue14;
                  continue looprecoveredValue9;
               }
            }
         } else {
            java.lang.Object recoveredValue15 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.spryqr recoveredValue16 = (com.spire.presentation.packages.spryqr)((java.lang.Object)(recoveredValue15));
            com.spire.presentation.packages.spryqr recoveredValue17 = recoveredValue16;
            java.lang.Class recoveredValue18 = com.spire.presentation.packages.sprmlr.class;
            java.lang.Object recoveredValue19 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue16), (java.lang.Class)(recoveredValue18));
            com.spire.presentation.packages.sprmlr recoveredValue20 = (com.spire.presentation.packages.sprmlr)((java.lang.Object)(recoveredValue19));
            com.spire.presentation.packages.sprmlr recoveredValue21 = recoveredValue20;
            if (recoveredValue20 == null) {
               continue looprecoveredValue3;
            } else {
               ((com.spire.presentation.packages.sprjeka)(arg1)).spr_u252A__u2522_((java.lang.Object)(recoveredValue21));
               continue looprecoveredValue3;
            }
         }
      }
   }
}
