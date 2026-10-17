package com.spire.presentation.packages;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class sprstm extends sprqqe implements sprlm {
   public sprxgf spr_u2031_;

   public String spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      return this.spr_u2031_ instanceof sprgen ? ((sprgen)this.spr_u2031_).spr_u3181__u21C6_/* $VF was: sprㆁ⇆ */() : ((sprjfn)this.spr_u2031_).spr_u215E__u21A0_/* $VF was: spr⅞↠ */();
   }

   public static sprstm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("yEuDyH:DnHw\rwXiY:O\u007f\r\u007fUjAsNsYvT:Y{J}H~"));
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
      }
   }

   

   

   public static com.spire.presentation.packages.sprstm spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprstm recoveredValue0 = (com.spire.presentation.packages.sprstm)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprstm)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprstm);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprstm recoveredValue2 = (com.spire.presentation.packages.sprstm)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprstm)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprgen);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprstm recoveredValue6 = new com.spire.presentation.packages.sprstm((com.spire.presentation.packages.sprxgf)(((com.spire.presentation.packages.sprgen)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprstm)(recoveredValue6);
         }
         boolean recoveredValue7 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprjfn);
         if (!((recoveredValue7 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprstm recoveredValue10 = new com.spire.presentation.packages.sprstm((com.spire.presentation.packages.sprxgf)(((com.spire.presentation.packages.sprjfn)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprstm)(recoveredValue10);
         }
         java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdqz.spr_u2156__u201C_((java.lang.String)(("y3g3c*b}c?f8o),4b}j<o)c/ug,"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue21;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() {
      try {
         return this.spr_u2031_ instanceof sprgen ? ((sprgen)this.spr_u2031_).spr_u25CD__u222B_/* $VF was: spr◍∫ */() : ((sprjfn)this.spr_u2031_).spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprdqz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e3z<`4h}h<x8,.x/e3kg,")).append(parseexception.getMessage()).toString()
         );
      }
   }


   public sprstm(java.util.Date arg0) {
      super();
      java.util.SimpleTimeZone recoveredValue3 = new java.util.SimpleTimeZone((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdqz.spr_u2156__u201C_((java.lang.String)(("V"))))));
      java.util.SimpleTimeZone recoveredValue4 = recoveredValue3;
      java.text.SimpleDateFormat recoveredValue9 = new java.text.SimpleDateFormat((java.lang.String)((com.spire.presentation.packages.sprgur.spr_u2156__u201C_((java.lang.String)(("TcTc`WI~eR@w^i"))))), (java.util.Locale)((com.spire.presentation.packages.sprwgn.spr_u2031_)));
      java.text.SimpleDateFormat recoveredValue10 = recoveredValue9;
      ((java.text.SimpleDateFormat)(recoveredValue9)).setTimeZone((java.util.TimeZone)(recoveredValue4));
      java.lang.StringBuilder recoveredValue12 = new java.lang.StringBuilder();
      java.lang.String recoveredValue13 = ((java.text.SimpleDateFormat)(recoveredValue10)).format((java.util.Date)(arg0));
      java.lang.StringBuilder recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue12)).insert((int)(0), (java.lang.String)(recoveredValue13));
      java.lang.String recoveredValue15 = "V";
      java.lang.String recoveredValue16 = com.spire.presentation.packages.sprdqz.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
      java.lang.StringBuilder recoveredValue17 = ((java.lang.StringBuilder)(recoveredValue14)).append((java.lang.String)(recoveredValue16));
      java.lang.String recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue17)).toString();
      java.lang.String recoveredValue19 = recoveredValue18;
      java.lang.String recoveredValue20 = ((java.lang.String)(recoveredValue18)).substring((int)(0), (int)(4));
      int recoveredValue21 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue20));
      int recoveredValue22 = recoveredValue21;
      if (recoveredValue21 < 1950) {
         com.spire.presentation.packages.sprkxm recoveredValue24 = new com.spire.presentation.packages.sprkxm((java.lang.String)(recoveredValue19));
         this.spr_u2031_ = recoveredValue24;
         return;
      } else {
         if (!(recoveredValue22 <= 2049)) {
            com.spire.presentation.packages.sprkxm recoveredValue26 = new com.spire.presentation.packages.sprkxm((java.lang.String)(recoveredValue19));
            this.spr_u2031_ = recoveredValue26;
            return;
         }
         com.spire.presentation.packages.sprdwm recoveredValue29 = new com.spire.presentation.packages.sprdwm((java.lang.String)((((java.lang.String)(recoveredValue19)).substring((int)(2)))));
         this.spr_u2031_ = recoveredValue29;
         return;
      }
   }

   public sprstm(java.util.Date arg0, java.util.Locale arg1) {
      super();
      java.util.SimpleTimeZone recoveredValue3 = new java.util.SimpleTimeZone((int)(0), (java.lang.String)((com.spire.presentation.packages.sprgur.spr_u2156__u201C_((java.lang.String)(("@"))))));
      java.util.SimpleTimeZone recoveredValue4 = recoveredValue3;
      java.text.SimpleDateFormat recoveredValue8 = new java.text.SimpleDateFormat((java.lang.String)((com.spire.presentation.packages.sprdqz.spr_u2156__u201C_((java.lang.String)(("$u$u\u0010A9h\u0015D0a.\u007f"))))), (java.util.Locale)(arg1));
      java.text.SimpleDateFormat recoveredValue9 = recoveredValue8;
      ((java.text.SimpleDateFormat)(recoveredValue8)).setTimeZone((java.util.TimeZone)(recoveredValue4));
      java.lang.StringBuilder recoveredValue11 = new java.lang.StringBuilder();
      java.lang.String recoveredValue12 = ((java.text.SimpleDateFormat)(recoveredValue9)).format((java.util.Date)(arg0));
      java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue11)).insert((int)(0), (java.lang.String)(recoveredValue12));
      java.lang.String recoveredValue14 = "@";
      java.lang.String recoveredValue15 = com.spire.presentation.packages.sprgur.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
      java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue13)).append((java.lang.String)(recoveredValue15));
      java.lang.String recoveredValue17 = ((java.lang.StringBuilder)(recoveredValue16)).toString();
      java.lang.String recoveredValue18 = recoveredValue17;
      java.lang.String recoveredValue19 = ((java.lang.String)(recoveredValue17)).substring((int)(0), (int)(4));
      int recoveredValue20 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue19));
      int recoveredValue21 = recoveredValue20;
      if (recoveredValue20 < 1950) {
         com.spire.presentation.packages.sprkxm recoveredValue23 = new com.spire.presentation.packages.sprkxm((java.lang.String)(recoveredValue18));
         this.spr_u2031_ = recoveredValue23;
         return;
      } else {
         if (!(recoveredValue21 <= 2049)) {
            com.spire.presentation.packages.sprkxm recoveredValue25 = new com.spire.presentation.packages.sprkxm((java.lang.String)(recoveredValue18));
            this.spr_u2031_ = recoveredValue25;
            return;
         }
         com.spire.presentation.packages.sprdwm recoveredValue28 = new com.spire.presentation.packages.sprdwm((java.lang.String)((((java.lang.String)(recoveredValue18)).substring((int)(2)))));
         this.spr_u2031_ = recoveredValue28;
         return;
      }
   }

   private sprstm(com.spire.presentation.packages.sprxgf arg0) {
      super();
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprgen);
      if ((recoveredValue0 ? 1 : 0) != 0) {
         this.spr_u2031_ = arg0;
         return;
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprjfn);
         if (!((recoveredValue1 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgur.spr_u2156__u201C_((java.lang.String)(("oCqCuZt\ruOpHyY:]{^iH~\rnB:ys@\u007f"))))));
            throw recoveredValue5;
         }
         this.spr_u2031_ = arg0;
         return;
      }
   }
}
