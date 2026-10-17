package com.spire.presentation.packages;

import java.util.Iterator;

public class sprqms extends sprcos implements sprkq {
   private sprwvn spr_u201D_ = new sprwvn();
   private sprjbs spr_u2031_;

   public void spr_u2242__u2512_/* $VF was: spr≂┒ */(double d0, double d1) {
      this.spr_u250A__u2557_/* $VF was: spr┊╗ */().spr_u2242__u2512_/* $VF was: spr≂┒ */(d0, d1);
   }

   public void spr_u21AE__u2557_/* $VF was: spr↮╗ */(sprjbs sprjbs) {
      if (null == sprjbs) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_ = sprjbs.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public void spr_u252B__u00AE_/* $VF was: spr┫® */() {
      this.spr_u250A__u2557_/* $VF was: spr┊╗ */().spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public void spr_u2543__u2547_/* $VF was: spr╃╇ */(double d0, double d1, sprpis sprpis, boolean i, boolean j) {
      sprgns sprgns = new sprgns(d0, d1, sprpis, (boolean)i, (boolean)j);
      this.spr_u201D_.add(sprgns);
   }

   public sprjbs spr_u2588__u2547_/* $VF was: spr█╇ */() {
      return this.spr_u2031_ == null
         ? new sprjbs(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u257B__u00A7_/* $VF was: spr╻§ */(), this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */())
         : this.spr_u2031_;
   }

   public void spr_u2509__u250F_/* $VF was: spr┉┏ */(double d0, double d1) {
      this.spr_u250A__u2557_/* $VF was: spr┊╗ */().spr_u2509__u250F_/* $VF was: spr┉┏ */(d0, d1);
   }

      public void spr_u2534__u2557_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      com.spire.presentation.packages.sprgns recoveredValue0 = this.spr_u250A__u2557_();
      ((com.spire.presentation.packages.sprgns)(recoveredValue0)).spr_u2534__u2557_((com.spire.presentation.packages.sprfcs)(arg0), (com.spire.presentation.packages.sprfcs)(arg1));
      return;
   }


   public sprrks[] spr_u2500__u2547_/* $VF was: spr─╇ */(double d0) {
      sprwvn sprwvn = new sprwvn();

      Iterator a;
      for (Iterator iterator3 = a = this.spr_u201D_.iterator(); iterator3.hasNext(); iterator3 = a) {
         sprwvn sprwvnx = ((sprgns)a.next()).spr_u2533__u2547_/* $VF was: spr┳╇ */();
         sprrks sprrks = new sprrks();

         Iterator ax;
         for (Iterator iterator2 = ax = sprwvnx.iterator(); iterator2.hasNext(); iterator2 = ax) {
            sprkfs axx;
            sprgos axxx = (axx = (sprkfs)ax.next()).spr_u2532__u2557_/* $VF was: spr┲╗ */();
            axxx.spr_u2018__u2547_/* $VF was: spr‘╇ */();
            axxx.spr_u2539__u2546_/* $VF was: spr┹╆ */(axx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0, axx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0);
            double axxxx = this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / axx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            double axxxxx = this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / axx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            sprkfs sprkfsx;
            if (Math.abs(axx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) < 1.0E-6) {
               if (!(
                  Math.abs(axx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */()) < 1.0E-6
               )) {
                  throw new sprjrja();
               }

               axxxx = 1.0;
               sprkfsx = axx;
            } else {
               sprkfsx = axx;
            }

            sprgos sprgosx;
            if (Math.abs(sprkfsx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) < 1.0E-6) {
               if (!(
                  Math.abs(axx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */())
                     < 1.0E-6
               )) {
                  throw new sprjrja();
               }

               axxxxx = 1.0;
               sprgosx = axxx;
            } else {
               sprgosx = axxx;
            }

            sprgosx.spr_u2514__u2546_/* $VF was: spr└╆ */(axxxx, axxxxx, false);
            axxx.spr_u222F__u2546_/* $VF was: spr∯╆ */(
               -this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */() / 2.0,
               -this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */() / 2.0,
               false
            );
            axxx.spr_u253E__u2546_/* $VF was: spr┾╆ */(
               this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u233E__u2557_/* $VF was: spr⌾╗ */(), this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u2545__u2547_/* $VF was: spr╅╇ */()
            );
            axxx.spr_u2022__u2546_/* $VF was: spr•╆ */(this.spr_u2514__u2544_/* $VF was: spr└╄ */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() / 60000.0, false);
            axxx.spr_u201D__u2546_/* $VF was: spr”╆ */();
            axxx.spr_u2326__u2546_/* $VF was: spr⌦╆ */();
            sprsuja[] asprsuja = axxx.spr_u258D__u2515_/* $VF was: spr▍┕ */();
            sprxls sprxls = new sprxls(axx.spr_u21C7__u00AC_/* $VF was: spr⇇¬ */(), axx.spr_u250E__u250F_/* $VF was: spr┎┏ */());

            int axxxxxx;
            for (int j = axxxxxx = 0; j < asprsuja.length; j = axxxxxx) {
               double d3 = asprsuja[axxxxxx].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float f = asprsuja[axxxxxx].spr_u3181_();
               axxxxxx++;
               sprxls.spr_u2153__u2547_/* $VF was: spr⅓╇ */(new sprfcs(d3, f));
            }

            if (axx.spr_u21C6__u2509_/* $VF was: spr⇆┉ */()) {
               sprxls.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }

            sprrks.spr_u2019__u2547_/* $VF was: spr’╇ */(sprxls);
         }

         sprwvn.add(sprrks);
      }

      return (sprrks[])sprwvn.toArray();
   }

   public void spr_u251D__u2547_/* $VF was: spr┝╇ */(sprgns sprgns) {
      this.spr_u201D_.add(sprgns);
   }

   public void spr_u2523__u2547_/* $VF was: spr┣╇ */(double d0, double d1, double d2, double d3) {
      this.spr_u250A__u2557_/* $VF was: spr┊╗ */().spr_u2523__u2547_/* $VF was: spr┣╇ */(d0, d1, d2, d3);
   }

   public sprqms spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprqms a;
      (a = new sprqms(this.spr_u2514__u2544_/* $VF was: spr└╄ */())).spr_u2031_ = this.spr_u2031_.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      Iterator ax;
      Iterator iterator1 = ax = this.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         sprgns axx = (sprgns)ax.next();
         iterator1 = ax;
         a.spr_u201D_.add(axx.spr_u233E__u2544_/* $VF was: spr⌾╄ */());
      }

      return a;
   }

   public sprqms(sprgms sprgms) {
      super(sprgms);
   }

      public void spr_u250E__u2557_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1, com.spire.presentation.packages.sprfcs arg2) {
      com.spire.presentation.packages.sprgns recoveredValue0 = this.spr_u250A__u2557_();
      ((com.spire.presentation.packages.sprgns)(recoveredValue0)).spr_u250E__u2557_((com.spire.presentation.packages.sprfcs)(arg0), (com.spire.presentation.packages.sprfcs)(arg1), (com.spire.presentation.packages.sprfcs)(arg2));
      return;
   }


   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   private com.spire.presentation.packages.sprgns spr_u250A__u2557_() {
      com.spire.presentation.packages.sprwvn recoveredValue0 = ((com.spire.presentation.packages.sprqms)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprwvn)(recoveredValue0)).size();
      if (!(recoveredValue1 != 0)) {
         java.lang.IllegalStateException recoveredValue5 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.AppException.spr_u2156__u201C_((java.lang.String)(("\u0001\u0005\u0010D4M`J\"O%F4\u0005(D3\u0005.J4\u0005\"@%K`D$A%An"))))));
         throw recoveredValue5;
      }
      com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.sprqms)(this)).spr_u201D_;
      com.spire.presentation.packages.sprwvn recoveredValue7 = ((com.spire.presentation.packages.sprqms)(this)).spr_u201D_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprwvn)(recoveredValue7)).size();
      int recoveredValue9 = (recoveredValue8 - 1);
      java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprwvn)(recoveredValue6)).get((int)(recoveredValue9));
      com.spire.presentation.packages.sprgns recoveredValue11 = (com.spire.presentation.packages.sprgns)((java.lang.Object)(recoveredValue10));
      return (com.spire.presentation.packages.sprgns)(recoveredValue11);
   }
}
