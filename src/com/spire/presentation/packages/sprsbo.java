package com.spire.presentation.packages;


import com.spire.presentation.packages.spraco;
import com.spire.presentation.packages.sprfqn;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.spriln;
import com.spire.presentation.packages.sprjjn;
import com.spire.presentation.packages.sprlsn;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.sprsmn;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtbo;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvjn;
import com.spire.presentation.packages.sprxnn;
import java.util.Iterator;

@sprtea
public class sprsbo extends sprsmn {
   private sprqgp spr_u2020_;
   private sprtbo spr_u2026_;
   private sprgeja spr_u203C_;
   private boolean spr_u201D_;
   private sprsuja spr_u2031_ = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();

   @Override
   public void spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn sprxnn) {
      if (this.spr_u201D_) {
         this.spr_u2545__u2508_/* $VF was: spr╅┈ */(sprxnn.spr_u3004__u2509_/* $VF was: spr〄┉ */());
         this.spr_u201D_ = false;
      } else if (sprsuja.spr_u2339__u232E__uFEFF__u2014_/* $VF was: spr⌹⌮﻿— */(this.spr_u2031_, sprxnn.spr_u3004__u2509_/* $VF was: spr〄┉ */())) {
         this.spr_u2524__u2507_/* $VF was: spr┤┇ */(sprxnn.spr_u3004__u2509_/* $VF was: spr〄┉ */());
      }

      sprsuja[] asprsuja1 = new sprsuja[3];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;
      asprsuja[0] = sprxnn.spr_u215C__u250A_/* $VF was: spr⅜┊ */();
      asprsuja[1] = sprxnn.spr_u00B6__u250B_/* $VF was: spr¶┋ */();
      asprsuja[2] = sprxnn.spr_u2525__u250A_/* $VF was: spr┥┊ */();
      this.spr_u232C__u2508_/* $VF was: spr⌬┈ */(asprsuja);
      this.spr_u2031_ = sprxnn.spr_u2525__u250A_/* $VF was: spr┥┊ */();
   }

   public sprsbo(sprgeja sprgeja, sprqgp sprqgp) {
      this.spr_u203C_ = sprgeja;
      this.spr_u2020_ = sprqgp;
      this.spr_u2026_ = new sprtbo();
   }

   @Override
   public void spr_u2580__u2507_/* $VF was: spr▀┇ */(sprvjn sprvjn) {
      sprvjn.spr_u2591__u2509_/* $VF was: spr░┉ */(this);
   }

   @Override
   public void spr_u215F__u2507_/* $VF was: spr⅟┇ */(sprjjn sprjjn) {
      spriln sprilnx = (spriln)sprjjn.spr_u00AC__u203C_/* $VF was: spr¬‼ */().get(0);
      sprjjn sprjjnx;
      if (this.spr_u201D_) {
         sprjjnx = sprjjn;
         this.spr_u2545__u2508_/* $VF was: spr╅┈ */(sprilnx.spr_u3004__u2509_/* $VF was: spr〄┉ */());
         this.spr_u201D_ = false;
      } else {
         if (sprsuja.spr_u2339__u232E__uFEFF__u2014_/* $VF was: spr⌹⌮﻿— */(this.spr_u2031_, sprilnx.spr_u3004__u2509_/* $VF was: spr〄┉ */())) {
            this.spr_u2524__u2507_/* $VF was: spr┤┇ */(sprilnx.spr_u3004__u2509_/* $VF was: spr〄┉ */());
         }

         sprjjnx = sprjjn;
      }

      Iterator iterator;
      Iterator iterator1 = iterator = sprjjnx.spr_u00AC__u203C_/* $VF was: spr¬‼ */().iterator();

      while (iterator1.hasNext()) {
         spriln sprilnx__local63_17 = (spriln)iterator.next();
         sprsuja[] asprsuja1 = new sprsuja[3];
         boolean flag = true;
         sprsuja[] asprsuja = asprsuja1;
         iterator1 = iterator;
         asprsuja[0] = sprilnx__local63_17.spr_u215C__u250A_/* $VF was: spr⅜┊ */();
         asprsuja[1] = sprilnx__local63_17.spr_u00B6__u250B_/* $VF was: spr¶┋ */();
         asprsuja[2] = sprilnx__local63_17.spr_u2525__u250A_/* $VF was: spr┥┊ */();
         this.spr_u232C__u2508_/* $VF was: spr⌬┈ */(asprsuja);
         this.spr_u2031_ = sprilnx__local63_17.spr_u2525__u250A_/* $VF was: spr┥┊ */();
      }
   }

   @Override
   public void spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn sprlsn) {
      this.spr_u201D_ = true;
      this.spr_u2031_ = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
   }

   @Override
   public void spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn sprlsn) {
      if (!this.spr_u201D_ && sprlsn.spr_u21C6__u2509_/* $VF was: spr⇆┉ */()) {
         this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   @Override
   public void spr_u251C__u2508_/* $VF was: spr├┈ */(sprfqn sprfqn) {
      sprsuja[] asprsuja;
      Object[] aobject1 = new Object[(asprsuja = sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2584__u222B_/* $VF was: spr▄∫ */()).length];
      boolean flag = true;
      Object[] aobject = aobject1;
      System.arraycopy(asprsuja, 0, aobject, 0, asprsuja.length);
      if (this.spr_u2540__u250D_/* $VF was: spr╀┍ */(aobject)) {
         if (sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() <= 0) {
            return;
         }

         int i;
         for (int j = i = 0; j < sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++i) {
            if (this.spr_u201D_) {
               this.spr_u2545__u2508_/* $VF was: spr╅┈ */(sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(0));
               this.spr_u2031_ = sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(0);
               this.spr_u201D_ = false;
            } else {
               if (sprsuja.spr_u2339__u232E__uFEFF__u2014_/* $VF was: spr⌹⌮﻿— */(this.spr_u2031_, sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(i))) {
                  this.spr_u2524__u2507_/* $VF was: spr┤┇ */(sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(i));
               }

               this.spr_u2031_ = sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(i);
            }
         }
      }
   }

   @sprtea
   public sprtbo spr_u25A8__u250D_/* $VF was: spr▨┍ */(sprgeja sprgeja) {
      sprtbo sprtbo = new sprtbo();
      sprsuja sprsujaxxx = new sprsuja(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_() - this.spr_u203C_.spr_u3181_());
      sprsuja sprsujax = new sprsuja(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */() - this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_() - this.spr_u203C_.spr_u3181_());
      sprsuja sprsujaxx = new sprsuja(
         sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */() - this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - this.spr_u203C_.spr_u3181_()
      );
      sprsuja sprsujaxxx__local126_15 = new sprsuja(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - this.spr_u203C_.spr_u3181_()
      );
      sprtbo.spr_u2594__u2512_/* $VF was: spr▔┒ */(spraco.spr_u251E__u2511_/* $VF was: spr┞┑ */(sprsujaxxx__local126_15));
      sprtbo.spr_u2504__u2512_/* $VF was: spr┄┒ */(spraco.spr_u251E__u2511_/* $VF was: spr┞┑ */(sprsujax));
      sprtbo.spr_u2504__u2512_/* $VF was: spr┄┒ */(spraco.spr_u251E__u2511_/* $VF was: spr┞┑ */(sprsujaxx));
      sprtbo.spr_u2504__u2512_/* $VF was: spr┄┒ */(spraco.spr_u251E__u2511_/* $VF was: spr┞┑ */(sprsujaxxx__local126_15));
      sprtbo.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return sprtbo;
   }

   @sprtea
   public sprtbo spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2026_;
   }

   private void spr_u2545__u2508_(sprsuja arg0) {
      sprsuja var2 = this.spr_u2020_.spr_u2513__u2518_(arg0);
      sprsuja var3 = new sprsuja(var2.spr_u2546__uFEFF__u2014_() - this.spr_u203C_.spr_u2546__uFEFF__u2014_(), var2.spr_u3181_() - this.spr_u203C_.spr_u3181_());
      this.spr_u2026_.spr_u2594__u2512_(spraco.spr_u251E__u2511_(var3));
   }

   private void spr_u2524__u2507_(sprsuja arg0) {
      sprsuja var2 = this.spr_u2020_.spr_u2513__u2518_(arg0);
      sprsuja var3 = new sprsuja(var2.spr_u2546__uFEFF__u2014_() - this.spr_u203C_.spr_u2546__uFEFF__u2014_(), var2.spr_u3181_() - this.spr_u203C_.spr_u3181_());
      this.spr_u2026_.spr_u2504__u2512_(spraco.spr_u251E__u2511_(var3));
   }

   private /* synthetic */ void spr_u232C__u2508_(sprsuja[] arg0) {
        sprsuja[] sprsujaArray = (sprsuja[])arg0.clone();
        sprsbo sprsbo2 = this;
        sprsbo2.spr_u2020_.spr_u2525__u2515_(sprsujaArray);
        sprsuja sprsuja2 = new sprsuja(sprsujaArray[0].spr_u2546__uFEFF__u2014_() - this.spr_u203C_.spr_u2546__uFEFF__u2014_(), sprsujaArray[0].spr_u3181_() - this.spr_u203C_.spr_u3181_());
        sprsuja sprsuja3 = new sprsuja(sprsujaArray[1].spr_u2546__uFEFF__u2014_() - this.spr_u203C_.spr_u2546__uFEFF__u2014_(), sprsujaArray[1].spr_u3181_() - this.spr_u203C_.spr_u3181_());
        sprsuja sprsuja4 = new sprsuja(sprsujaArray[2].spr_u2546__uFEFF__u2014_() - this.spr_u203C_.spr_u2546__uFEFF__u2014_(), sprsujaArray[2].spr_u3181_() - this.spr_u203C_.spr_u3181_());
        sprsbo2.spr_u2026_.spr_u257D__u2512_(spraco.spr_u251E__u2511_((sprsuja)sprsuja2), spraco.spr_u251E__u2511_((sprsuja)sprsuja3), spraco.spr_u251E__u2511_((sprsuja)sprsuja4));
    }

   private void spr_u222C__uFEFF__u2014_() {
      com.spire.presentation.packages.sprtbo recoveredValue0 = this.spr_u2026_;
      com.spire.presentation.packages.sprtbo recoveredValue1 = ((com.spire.presentation.packages.sprtbo)(recoveredValue0)).spr_u222C__uFEFF__u2014_();
      return;
   }

   private boolean spr_u2540__u250D_(java.lang.Object... arg0) {
      java.lang.Object[] recoveredValue0 = arg0;
      int recoveredValue1 = arg0.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            return ((1 & 1) != 0);
         } else {
            java.lang.Object recoveredValue7 = recoveredValue0[recoveredValue4];
            java.lang.Object recoveredValue8 = recoveredValue7;
            boolean recoveredValue9 = (recoveredValue7 instanceof com.spire.presentation.packages.sprsuja);
            if ((recoveredValue9 ? 1 : 0) == 0) {
               int recoveredValue10 = recoveredValue4 + (1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue4 = recoveredValue11;
               recoveredValue5 = recoveredValue12;
               continue looprecoveredValue6;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue13 = (com.spire.presentation.packages.sprsuja)(recoveredValue8);
               float recoveredValue14 = ((com.spire.presentation.packages.sprsuja)(recoveredValue13)).spr_u2546__uFEFF__u2014_();
               boolean recoveredValue15 = java.lang.Float.isNaN((float)(recoveredValue14));
               if ((recoveredValue15 ? 1 : 0) != 0) {
                  return ((0 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprsuja recoveredValue16 = (com.spire.presentation.packages.sprsuja)(recoveredValue8);
                  float recoveredValue17 = ((com.spire.presentation.packages.sprsuja)(recoveredValue16)).spr_u3181_();
                  boolean recoveredValue18 = java.lang.Float.isNaN((float)(recoveredValue17));
                  if ((recoveredValue18 ? 1 : 0) == 0) {
                     int recoveredValue19 = recoveredValue4 + (1);
                     int recoveredValue20 = (int)(recoveredValue19);
                     int recoveredValue21 = (int)(recoveredValue19);
                     recoveredValue4 = recoveredValue20;
                     recoveredValue5 = recoveredValue21;
                     continue looprecoveredValue6;
                  } else {
                     return ((0 & 1) != 0);
                  }
               }
            }
         }
      }
   }
}
