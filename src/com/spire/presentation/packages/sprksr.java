package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public final class sprksr implements sprkq {
   private sprfsr spr_u201C_;
   private sprgeja[] spr_u2018_;
   private sprgos[] spr_u2020_;
   private static final int spr_u2026_ = 12700;
   private sprqtr spr_u203C_;
   private ArrayList spr_u201D_;
   private sprrwr spr_u2031_;

   public sprdrja[] spr_u2557__u2544_/* $VF was: spr╗╄ */(sprgeja[] asprgeja) throws Exception {
      sprrsr[] a;
      sprdrja[] asprdrja1 = new sprdrja[(a = this.spr_u2157__u2544_/* $VF was: spr⅗╄ */(this.spr_u2031_.spr_u21C6__u2545_/* $VF was: spr⇆╅ */(), 3116.0)).length];
      boolean flag = true;
      sprdrja[] ax = asprdrja1;
      boolean flag1 = false;
      asprgeja[0] = new sprgeja();
      if (a.length > 0) {
         float f = Float.MAX_VALUE;
         float f1 = Float.MAX_VALUE;
         float f2 = -Float.MAX_VALUE;
         float f3 = -Float.MAX_VALUE;

         int axx;
         for (int i1 = axx = 0; i1 < a.length; i1 = ++axx) {
            sprxls[] asprxls = a[axx].spr_u2159__u2544_/* $VF was: spr⅙╄ */().spr_u258C__u2543_/* $VF was: spr▌╃ */();
            sprdrja axxx = new sprdrja();
            ax[axx] = axxx;
            sprxls[] axxxx = asprxls;
            int j = asprxls.length;

            int axxxxx;
            for (int j1 = axxxxx = 0; j1 < j; j1 = ++axxxxx) {
               sprxls axxxxxx;
               if ((axxxxxx = axxxx[axxxxx]).spr_uFEFF__u2014__u2557_/* $VF was: spr﻿—╗ */() > 0) {
                  sprsuja[] asprsuja1 = new sprsuja[axxxxxx.spr_uFEFF__u2014__u2557_/* $VF was: spr﻿—╗ */()];
                  flag = true;
                  sprsuja[] asprsuja = asprsuja1;

                  int axxxxxxx;
                  for (int k1 = axxxxxxx = 0; k1 < axxxxxx.spr_uFEFF__u2014__u2557_/* $VF was: spr﻿—╗ */(); k1 = axxxxxxx) {
                     sprfcs sprfcs = axxxxxx.spr_u2534_/* $VF was: spr┴ */(axxxxxxx);
                     float axxxxxxxx = (float)(sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / 12700.0);
                     float f5 = (float)(sprfcs.spr_u3181_() / 12700.0);
                     if (f > axxxxxxxx) {
                        f = axxxxxxxx;
                     }

                     if (f1 > f5) {
                        f1 = f5;
                     }

                     if (f2 < axxxxxxxx) {
                        f2 = axxxxxxxx;
                     }

                     if (f3 < f5) {
                        f3 = f5;
                     }

                     int l1 = axxxxxxx;
                     sprsuja sprsuja = new sprsuja(axxxxxxxx, f5);
                     axxxxxxx++;
                     asprsuja[l1] = sprsuja;
                  }

                  axxx.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja);
               }
            }
         }

         asprgeja[0] = new sprgeja(f, f1, Math.abs(f2 - f), Math.abs(f3 - f1));
      }

      return ax;
   }

   public sprisr[] spr_u00A7__u00A9_/* $VF was: spr§© */() {
      ArrayList arraylist = this.spr_u201D_;
      sprisr[] asprisr = new sprisr[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprisr[])arraylist.toArray(asprisr);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public void spr_u2539__u2545_/* $VF was: spr┹╅ */(sprqtr sprqtr) {
      if (sprqtr != this.spr_u203C_) {
         try {
            this.spr_u203C_ = null != sprqtr ? sprqtr.spr_u233E__u2544_/* $VF was: spr⌾╄ */() : null;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public sprgeja[] spr_u257A__u2544_/* $VF was: spr╺╄ */() {
      return this.spr_u2018_;
   }

   public sprksr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprksr a;
      sprksr sprksrx = a = new sprksr(this.spr_u2031_);
      a.spr_u201C_ = this.spr_u201C_.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      sprksrx.spr_u2539__u2545_/* $VF was: spr┹╅ */(this.spr_u203C_);
      Iterator ax;
      Iterator iterator1 = ax = this.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprisr axx = (sprisr)ax.next();
         iterator1 = ax;
         a.spr_u201D_.add(axx.spr_u233E__u2544_/* $VF was: spr⌾╄ */());
      }

      return a;
   }

      public void spr_u2247__u2545_(com.spire.presentation.packages.sprvz arg0, com.spire.presentation.packages.sprvz arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvz)(arg0)).size();
      int recoveredValue1 = ((com.spire.presentation.packages.sprvz)(arg1)).size();
      if (!(recoveredValue0 == recoveredValue1)) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsnl.spr_u2156__u201C_((java.lang.String)(("g6Q7PyK?\u0004:L8V\tE-L*\u00045M*PyI,W-\u0004;AyA(Q8H*\u0004:K,J-\u00046ByG1E+f6Q7@*\u00045M*P"))))));
         throw recoveredValue5;
      }
      int recoveredValue6 = ((com.spire.presentation.packages.sprvz)(arg0)).size();
      com.spire.presentation.packages.sprgos[] recoveredValue7 = new com.spire.presentation.packages.sprgos[recoveredValue6];
      ((com.spire.presentation.packages.sprksr)(this)).spr_u2020_ = recoveredValue7;
      int recoveredValue8 = ((com.spire.presentation.packages.sprvz)(arg1)).size();
      com.spire.presentation.packages.sprgeja[] recoveredValue9 = new com.spire.presentation.packages.sprgeja[recoveredValue8];
      ((com.spire.presentation.packages.sprksr)(this)).spr_u2018_ = recoveredValue9;
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         int recoveredValue14 = ((com.spire.presentation.packages.sprvz)(arg0)).size();
         if (recoveredValue12 >= recoveredValue14) {
            return;
         } else {
            com.spire.presentation.packages.sprgos recoveredValue18 = new com.spire.presentation.packages.sprgos((com.spire.presentation.packages.sprdrja)(((com.spire.presentation.packages.sprdrja)((java.lang.Object)((((com.spire.presentation.packages.sprvz)(arg0)).spr_u232C__u00A9_((int)(recoveredValue11))))))), (float)(12700.0F));
            com.spire.presentation.packages.sprgos recoveredValue19 = recoveredValue18;
            com.spire.presentation.packages.sprgos[] recoveredValue20 = ((com.spire.presentation.packages.sprksr)(this)).spr_u2020_;
            ((java.lang.Object[])(recoveredValue20))[recoveredValue11] = recoveredValue19;
            java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprvz)(arg1)).spr_u232C__u00A9_((int)(recoveredValue11));
            com.spire.presentation.packages.sprgeja recoveredValue22 = (com.spire.presentation.packages.sprgeja)((java.lang.Object)(recoveredValue21));
            com.spire.presentation.packages.sprgeja recoveredValue23 = recoveredValue22;
            com.spire.presentation.packages.sprgeja[] recoveredValue24 = ((com.spire.presentation.packages.sprksr)(this)).spr_u2018_;
            com.spire.presentation.packages.sprgeja recoveredValue34 = new com.spire.presentation.packages.sprgeja((float)((((((com.spire.presentation.packages.sprgeja)(recoveredValue23)).spr_u2546__uFEFF__u2014_()) * 12700.0F))), (float)((((((com.spire.presentation.packages.sprgeja)(recoveredValue23)).spr_u3181_()) * 12700.0F))), (float)((((((com.spire.presentation.packages.sprgeja)(recoveredValue23)).spr_u222B__u00AC_()) * 12700.0F))), (float)((((((com.spire.presentation.packages.sprgeja)(recoveredValue23)).spr_u2525__uFEFF__u2014_()) * 12700.0F))));
            int recoveredValue35 = recoveredValue11 + (1);
            ((java.lang.Object[])(recoveredValue24))[recoveredValue11] = recoveredValue34;
            int recoveredValue36 = (int)(recoveredValue35);
            int recoveredValue37 = (int)(recoveredValue35);
            recoveredValue11 = recoveredValue36;
            recoveredValue12 = recoveredValue37;
            continue looprecoveredValue13;
         }
      }
   }


   public sprgos[] spr_u224C__u2545_/* $VF was: spr≌╅ */() {
      return this.spr_u2020_;
   }

   public sprfsr spr_u25A5__u251F_/* $VF was: spr▥┟ */() {
      return this.spr_u201C_;
   }

   public sprrsr[] spr_u2157__u2544_/* $VF was: spr⅗╄ */(sprgms sprgms, double d0) throws Exception {
      return new sprqwr(this, sprgms, d0).spr_u2339__u2545_/* $VF was: spr⌹╅ */();
   }

   public void spr_u2534__u2544_/* $VF was: spr┴╄ */(sprisr sprisr) {
      if (sprisr == null) {
         throw new NullPointerException("paragraph");
      }

      this.spr_u201D_.add(sprisr);
   }

   public sprqtr spr_u2046__u2545_/* $VF was: spr⁆╅ */() {
      return this.spr_u203C_;
   }

   public sprksr(sprrwr sprrwr) {
      if (sprrwr == null) {
         throw new NullPointerException();
      }

      this.spr_u201C_ = new sprfsr();
      this.spr_u2031_ = sprrwr;
      this.spr_u201D_ = new ArrayList();
   }
}
