package com.spire.presentation.packages;


import com.spire.presentation.packages.sprepr;
import com.spire.presentation.packages.sprgpr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.spronr;
import com.spire.presentation.packages.sprrnr;
import com.spire.presentation.packages.sprurr;
import com.spire.presentation.packages.sprwvq;
import com.spire.presentation.packages.spryir;
import com.spire.presentation.DocumentReadException;
import java.lang.reflect.InvocationTargetException;

public class sprcmr extends sprepr {
   public sprcmr(spryir spryir, sprurr sprurr) throws IllegalAccessException, InvocationTargetException, InstantiationException, DocumentReadException {
      double d0 = spryir.spr_u254B__u253D_/* $VF was: spr╋┽ */() ? spryir.spr_u2013__u253E_/* $VF was: spr–┾ */() : spryir.spr_u00A9__u250B_/* $VF was: spr©┋ */();
      double d1 = spryir.spr_u254B__u253D_/* $VF was: spr╋┽ */() ? spryir.spr_u00A9__u250B_/* $VF was: spr©┋ */() : spryir.spr_u2013__u253E_/* $VF was: spr–┾ */();
      double d2 = d1 - d0 < 0.0 ? -1.0 : 1.0;
      if (d1 - d0 < 0.0 && Math.abs(d1 - d0) > 180.0) {
         d2 *= -1.0;
      }

      double d3 = this.spr_u2578__u253D_/* $VF was: spr╸┽ */(d0);
      spronr spronr = new spronr(
         spryir.spr_u2447__u253E_/* $VF was: spr⑇┾ */() + spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() * Math.cos(d3),
         spryir.spr_u253B__u253E_/* $VF was: spr┻┾ */() + spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() * Math.sin(d3)
      );
      sprgpr a = new sprrnr(spryir.spr_u2447__u253E_/* $VF was: spr⑇┾ */(), spryir.spr_u253B__u253E_/* $VF was: spr┻┾ */(), spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spronr.spr_u3181_())
         .spr_u2553__u253E_/* $VF was: spr╓┾ */();
      double d4 = this.spr_u2578__u253D_/* $VF was: spr╸┽ */(d1);
      spronr spronrx = new spronr(
         spryir.spr_u2447__u253E_/* $VF was: spr⑇┾ */() + spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() * Math.cos(d4),
         spryir.spr_u253B__u253E_/* $VF was: spr┻┾ */() + spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() * Math.sin(d4)
      );
      sprgpr sprgprx = new sprrnr(spryir.spr_u2447__u253E_/* $VF was: spr⑇┾ */(), spryir.spr_u253B__u253E_/* $VF was: spr┻┾ */(), spronrx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spronrx.spr_u3181_())
         .spr_u2553__u253E_/* $VF was: spr╓┾ */();
      if (sprurr.spr_u224C__u253C_/* $VF was: spr≌┼ */()) {
         d0 += this.spr_u2538__u253D_/* $VF was: spr┸┽ */(sprurr.spr_u2586__u253D_/* $VF was: spr▆┽ */(), spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */()) * d2;
      }

      d3 = this.spr_u2578__u253D_/* $VF was: spr╸┽ */(d0);
      spronr spronrxx = new spronr(
         spryir.spr_u2447__u253E_/* $VF was: spr⑇┾ */() + spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() * Math.cos(d3),
         spryir.spr_u253B__u253E_/* $VF was: spr┻┾ */() + spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() * Math.sin(d3)
      );
      sprgpr sprgprx__local38_14 = new sprrnr(
            spryir.spr_u2447__u253E_/* $VF was: spr⑇┾ */(), spryir.spr_u253B__u253E_/* $VF was: spr┻┾ */(), spronrxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spronrxx.spr_u3181_()
         )
         .spr_u2553__u253E_/* $VF was: spr╓┾ */();
      if (sprurr.spr_u2500__u253C_/* $VF was: spr─┼ */()) {
         d1 -= this.spr_u2538__u253D_/* $VF was: spr┸┽ */(sprurr.spr_u2586__u253D_/* $VF was: spr▆┽ */(), spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */()) * d2;
      }

      d4 = this.spr_u2578__u253D_/* $VF was: spr╸┽ */(d1);
      spronr spronrxxx = new spronr(
         spryir.spr_u2447__u253E_/* $VF was: spr⑇┾ */() + spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() * Math.cos(d4),
         spryir.spr_u253B__u253E_/* $VF was: spr┻┾ */() + spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() * Math.sin(d4)
      );
      sprgpr sprgprxx = new sprrnr(
            spryir.spr_u2447__u253E_/* $VF was: spr⑇┾ */(), spryir.spr_u253B__u253E_/* $VF was: spr┻┾ */(), spronrxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spronrxxx.spr_u3181_()
         )
         .spr_u2553__u253E_/* $VF was: spr╓┾ */();
      double ax;
      if ((ax = d1 - d0) < 0.0 && Math.abs(ax) > 180.0) {
         ax += 360.0;
      }

      sprwvq sprwvq = new sprwvq(null);
      sprhfr sprhfr = null;
      sprhfr = (sprhfr)sprwvq.spr_u2156__u253B_/* $VF was: spr⅖┻ */(1, "path", "http://schemas.openxmlformats.org/drawingml/2006/main");
      this.spr_u2155__u253D_/* $VF was: spr⅕┽ */(
         sprwvq,
         sprhfr,
         new spronr(spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(), spronr.spr_u3181_() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */())
      );
      sprcmr sprcmr;
      if (sprurr.spr_u224C__u253C_/* $VF was: spr≌┼ */()) {
         this.spr_u2527__u253D_/* $VF was: spr┧┽ */(
            sprwvq,
            sprhfr,
            new spronr(
               spronrxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  - sprgprx__local38_14.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */()
                  - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               spronrxx.spr_u3181_() - sprgprx__local38_14.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */()
            )
         );
         sprcmr = this;
         this.spr_u2527__u253D_/* $VF was: spr┧┽ */(
            sprwvq,
            sprhfr,
            new spronr(
               spronrxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  - sprgprx__local38_14.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */()
                  - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               spronrxx.spr_u3181_() - sprgprx__local38_14.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */()
            )
         );
      } else {
         this.spr_u2527__u253D_/* $VF was: spr┧┽ */(
            sprwvq,
            sprhfr,
            new spronr(
               spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - a.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */() - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               spronr.spr_u3181_() - a.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */()
            )
         );
         sprcmr = this;
      }

      sprcmr.spr_u2020__u253E_/* $VF was: spr†┾ */(sprwvq, sprhfr, spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() + sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */(), d0, ax);
      if (sprurr.spr_u2500__u253C_/* $VF was: spr─┼ */()) {
         this.spr_u2527__u253D_/* $VF was: spr┧┽ */(
            sprwvq,
            sprhfr,
            new spronr(
               spronrxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  - sprgprxx.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */()
                  - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               spronrxxx.spr_u3181_() - sprgprxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */()
            )
         );
         sprcmr = this;
         this.spr_u2527__u253D_/* $VF was: spr┧┽ */(
            sprwvq,
            sprhfr,
            new spronr(spronrx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(), spronrx.spr_u3181_() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */())
         );
         this.spr_u2527__u253D_/* $VF was: spr┧┽ */(
            sprwvq,
            sprhfr,
            new spronr(
               spronrxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  + sprgprxx.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */()
                  - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               spronrxxx.spr_u3181_() + sprgprxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */()
            )
         );
         this.spr_u2527__u253D_/* $VF was: spr┧┽ */(
            sprwvq,
            sprhfr,
            new spronr(
               spronrxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  + sprgprxx.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */()
                  - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               spronrxxx.spr_u3181_() + sprgprxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */()
            )
         );
      } else {
         this.spr_u2527__u253D_/* $VF was: spr┧┽ */(
            sprwvq,
            sprhfr,
            new spronr(
               spronrx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  + sprgprx__local38_14.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */()
                  - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               spronrx.spr_u3181_() + sprgprx__local38_14.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */()
            )
         );
         sprcmr = this;
      }

      sprcmr.spr_u2020__u253E_/* $VF was: spr†┾ */(sprwvq, sprhfr, spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() - sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */(), d1, -ax);
      if (sprurr.spr_u224C__u253C_/* $VF was: spr≌┼ */()) {
         this.spr_u2527__u253D_/* $VF was: spr┧┽ */(
            sprwvq,
            sprhfr,
            new spronr(
               spronrxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  + sprgprx__local38_14.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */()
                  - spryir.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               spronrxx.spr_u3181_() + sprgprx__local38_14.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */() - spryir.spr_u250E__u250A_/* $VF was: spr┎┊ */()
            )
         );
      }

      sprhfr sprhfrx = (sprhfr)sprwvq.spr_u2156__u253B_/* $VF was: spr⅖┻ */(1, "custGeom", "http://schemas.openxmlformats.org/drawingml/2006/main");
      sprhfr axx;
      (axx = (sprhfr)sprwvq.spr_u2156__u253B_/* $VF was: spr⅖┻ */(1, "pathLst", "http://schemas.openxmlformats.org/drawingml/2006/main")).spr_u2554__u253B_/* $VF was: spr╔┻ */(sprhfr);
      sprhfrx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axx);
      this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrx);
   }

   private void spr_u2527__u253D_(sprwvq doc, sprhfr path, spronr lineTo) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr a = (sprhfr)doc.spr_u2156__u253B_(1, "lnTo", "http://schemas.openxmlformats.org/drawingml/2006/main");
      sprhfr a__local178_14 = (sprhfr)doc.spr_u2156__u253B_(1, "pt", "http://schemas.openxmlformats.org/drawingml/2006/main");
      a__local178_14.spr_uFE3C__u253B_("x", Integer.toString((int)(lineTo.spr_u2546__uFEFF__u2014_() * (double)12700.0F)));
      a__local178_14.spr_uFE3C__u253B_("y", Integer.toString((int)(lineTo.spr_u3181_() * (double)12700.0F)));
      a__local178_14.spr_u2554__u253B_(a__local178_14);
      path.spr_u2554__u253B_(a__local178_14);
   }

   private double spr_u2578__u253D_(double value) {
      return value * (Math.PI / 180D);
   }

   private /* synthetic */ double spr_u2538__u253D_(double length, double radius) {
        return 180.0 * length / (Math.PI * radius);
    }


   private void spr_u2020__u253E_(com.spire.presentation.packages.sprwvq arg0, com.spire.presentation.packages.sprhfr arg1, double arg2, double arg3, double arg4) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
      java.lang.String recoveredValue0 = "arcTo";
      java.lang.String recoveredValue1 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      com.spire.presentation.packages.sprkgr recoveredValue2 = ((com.spire.presentation.packages.sprwvq)(arg0)).spr_u2156__u253B_((int)(1), (java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprhfr recoveredValue3 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprhfr recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = "swAng";
      java.lang.String recoveredValue6 = "stAng";
      java.lang.String recoveredValue7 = "wR";
      java.lang.String recoveredValue8 = "hR";
      double recoveredValue9 = (arg2 * 12700.0D);
      int recoveredValue10 = (int)(recoveredValue9);
      java.lang.String recoveredValue11 = java.lang.Integer.toString((int)(recoveredValue10));
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue8), (java.lang.String)(recoveredValue11));
      double recoveredValue12 = (arg2 * 12700.0D);
      int recoveredValue13 = (int)(recoveredValue12);
      java.lang.String recoveredValue14 = java.lang.Integer.toString((int)(recoveredValue13));
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue7), (java.lang.String)(recoveredValue14));
      double recoveredValue15 = (arg3 * 60000.0D);
      int recoveredValue16 = (int)(recoveredValue15);
      java.lang.String recoveredValue17 = java.lang.Integer.toString((int)(recoveredValue16));
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue17));
      double recoveredValue18 = (arg4 * 60000.0D);
      int recoveredValue19 = (int)(recoveredValue18);
      java.lang.String recoveredValue20 = java.lang.Integer.toString((int)(recoveredValue19));
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue20));
      com.spire.presentation.packages.sprkgr recoveredValue21 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue4));
      return;
   }

   private void spr_u2155__u253D_(com.spire.presentation.packages.sprwvq arg0, com.spire.presentation.packages.sprhfr arg1, com.spire.presentation.packages.spronr arg2) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
      java.lang.String recoveredValue0 = "moveTo";
      java.lang.String recoveredValue1 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      com.spire.presentation.packages.sprkgr recoveredValue2 = ((com.spire.presentation.packages.sprwvq)(arg0)).spr_u2156__u253B_((int)(1), (java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprhfr recoveredValue3 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprhfr recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = "pt";
      java.lang.String recoveredValue6 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      com.spire.presentation.packages.sprkgr recoveredValue7 = ((com.spire.presentation.packages.sprwvq)(arg0)).spr_u2156__u253B_((int)(1), (java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue6));
      com.spire.presentation.packages.sprhfr recoveredValue8 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue7));
      com.spire.presentation.packages.sprhfr recoveredValue9 = recoveredValue8;
      java.lang.String recoveredValue10 = "y";
      java.lang.String recoveredValue11 = "x";
      double recoveredValue12 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue13 = (recoveredValue12 * 12700.0D);
      int recoveredValue14 = (int)(recoveredValue13);
      java.lang.String recoveredValue15 = java.lang.Integer.toString((int)(recoveredValue14));
      ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue15));
      double recoveredValue16 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_();
      double recoveredValue17 = (recoveredValue16 * 12700.0D);
      int recoveredValue18 = (int)(recoveredValue17);
      java.lang.String recoveredValue19 = java.lang.Integer.toString((int)(recoveredValue18));
      ((com.spire.presentation.packages.sprhfr)(recoveredValue9)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue19));
      com.spire.presentation.packages.sprkgr recoveredValue20 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue9));
      com.spire.presentation.packages.sprkgr recoveredValue21 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue4));
      return;
   }
}
