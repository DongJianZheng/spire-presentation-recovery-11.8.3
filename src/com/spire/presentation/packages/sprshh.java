package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprshh implements sprkg {
   private sprjj[] spr_u201D_;
   private final sprtih spr_u2031_;

   @Override
   public spril spr_u215E__uFEFF__u2014_/* $VF was: spr⅞﻿— */(int i) throws IOException {
      return new sprjhh(this, i);
   }

   public sprjj[] spr_u2158__u233A_/* $VF was: spr⅘⌺ */() {
      return this.spr_u201D_;
   }

   @Override
   public InputStream spr_u2018__u00AC_/* $VF was: spr‘¬ */(sprfhh sprfhh, InputStream inputstream) throws IOException {
      return inputstream;
   }

   public OutputStream spr_u2502__u233A_/* $VF was: spr│⌺ */() {
      if (this.spr_u201D_.length == 1) {
         return this.spr_u201D_[0].spr_u233C_/* $VF was: spr⌼ */();
      }

      OutputStream outputstream = this.spr_u201D_[0].spr_u233C_/* $VF was: spr⌼ */();

      int i;
      for (int j = i = 1; j < this.spr_u201D_.length; j = i) {
         OutputStream outputstream1 = this.spr_u201D_[i].spr_u233C_/* $VF was: spr⌼ */();
         i++;
         outputstream = new sprmve(outputstream1, outputstream);
      }

      return outputstream;
   }

   public sprshh(sprsh sprsh, sprfhh sprfhh) {
      this.spr_u2031_ = (sprtih)sprsh;
      this.spr_u201D_ = this.spr_u2157__u2339_/* $VF was: spr⅗⌹ */(sprfhh);
   }

   public static com.spire.presentation.packages.sprtih spr_u2546__u233A_(com.spire.presentation.packages.sprshh arg0) {
      com.spire.presentation.packages.sprtih recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprjj[] spr_u2157__u2339_(com.spire.presentation.packages.sprfhh arg0) {
      try {
         java.util.Map recoveredValue0 = ((com.spire.presentation.packages.sprfhh)(arg0)).spr_u25A2__u233A_();
         java.util.Map recoveredValue1 = recoveredValue0;
         java.lang.String recoveredValue2 = "&>(6'0";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         java.lang.Object recoveredValue4 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(recoveredValue3));
         java.lang.String recoveredValue5 = (java.lang.String)((java.lang.Object)(recoveredValue4));
         java.lang.String recoveredValue6 = recoveredValue5;
         if (!(recoveredValue5 != null)) {
            java.lang.IllegalStateException recoveredValue10 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprmuda.spr_u2156__u201C_((java.lang.String)(("?HQJ\u0018D\u0010K\u0016\u0007\u0017N\u0014K\u0015\u0007\u001eIQD\u001eI\u0005B\u001fS\\S\bW\u0014\u0007\u0019B\u0010C\u0014U"))))));
            throw recoveredValue10;
         }
         int recoveredValue11 = ((java.lang.String)(recoveredValue6)).indexOf((int)(61));
         int recoveredValue12 = (recoveredValue11 + 1);
         java.lang.String recoveredValue13 = ((java.lang.String)(recoveredValue6)).substring((int)(recoveredValue12));
         java.lang.String recoveredValue14 = ",";
         java.lang.String[] recoveredValue15 = ((java.lang.String)(recoveredValue13)).split((java.lang.String)(recoveredValue14));
         java.lang.String[] recoveredValue16 = recoveredValue15;
         int recoveredValue17 = recoveredValue15.length;
         com.spire.presentation.packages.sprjj[] recoveredValue18 = new com.spire.presentation.packages.sprjj[recoveredValue17];
         com.spire.presentation.packages.sprjj[] recoveredValue19 = recoveredValue18;
         int recoveredValue20 = 0;
         int recoveredValue21 = (int)(recoveredValue20);
         int recoveredValue22 = (int)(0);
         looprecoveredValue23: while (true) {
            int recoveredValue24 = recoveredValue16.length;
            if (recoveredValue22 >= recoveredValue24) {
               return (com.spire.presentation.packages.sprjj[])(recoveredValue19);
            } else {
               java.lang.String recoveredValue25 = recoveredValue16[recoveredValue21];
               java.lang.String recoveredValue26 = com.spire.presentation.packages.sprich.spr_u253F__u233A_((java.lang.String)(recoveredValue25));
               java.lang.String recoveredValue27 = ((java.lang.String)(recoveredValue26)).trim();
               java.lang.String recoveredValue28 = recoveredValue27;
               com.spire.presentation.packages.sprtih recoveredValue29 = ((com.spire.presentation.packages.sprshh)(this)).spr_u2031_;
               com.spire.presentation.packages.sprlj recoveredValue30 = ((com.spire.presentation.packages.sprtih)(recoveredValue29)).spr_u2503__u233A_();
               com.spire.presentation.packages.sprddm recoveredValue33 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprich.spr_u00A9__u2242_((java.lang.String)(recoveredValue28)))));
               com.spire.presentation.packages.sprjj recoveredValue34 = ((com.spire.presentation.packages.sprlj)(recoveredValue30)).spr_u2013__u00AC_((com.spire.presentation.packages.sprddm)(recoveredValue33));
               int recoveredValue35 = recoveredValue21 + (1);
               ((java.lang.Object[])(recoveredValue19))[recoveredValue21] = recoveredValue34;
               int recoveredValue36 = (int)(recoveredValue35);
               int recoveredValue37 = (int)(recoveredValue35);
               recoveredValue21 = recoveredValue36;
               recoveredValue22 = recoveredValue37;
               continue looprecoveredValue23;
            }
         }
      } catch (com.spire.presentation.packages.sprhjg recoveredValue38) {
         return (com.spire.presentation.packages.sprjj[])(null);
      }
   }
}
