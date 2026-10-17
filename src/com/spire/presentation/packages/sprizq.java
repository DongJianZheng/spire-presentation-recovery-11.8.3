package com.spire.presentation.packages;

public class sprizq extends sprggr {
   private static sprizq spr_u2031_ = new sprizq();

   public static sprizq spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      return spr_u2031_;
   }

   private sprizq() {
      super();
      try {
         java.lang.String recoveredValue0 = "u\f{Le\u0013\u007f\u0011sLf\u0007pLq\u0006x\u0006d\u0002zLd\u0006x\u0007s\u00119\u0005y\rbLW\u0007y\u0001s$z\u001af\u000bZ\ne\u00178\u0017n\u0017";
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprmuea.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
         java.lang.String recoveredValue2 = recoveredValue1;
         java.lang.Thread recoveredValue3 = java.lang.Thread.currentThread();
         java.lang.ClassLoader recoveredValue4 = ((java.lang.Thread)(recoveredValue3)).getContextClassLoader();
         java.io.InputStream recoveredValue5 = ((java.lang.ClassLoader)(recoveredValue4)).getResourceAsStream((java.lang.String)(recoveredValue2));
         java.io.InputStream recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.spridja recoveredValue9 = new com.spire.presentation.packages.spridja((com.spire.presentation.packages.spreen)((com.spire.presentation.packages.spreen.spr_u2591__u2501_((java.io.InputStream)(recoveredValue6)))));
         com.spire.presentation.packages.spridja recoveredValue10 = recoveredValue9;
         looprecoveredValue11: while (true) {
            java.lang.String recoveredValue12 = ((com.spire.presentation.packages.spridja)(recoveredValue10)).spr_u3004__u233A_();
            java.lang.String recoveredValue13 = recoveredValue12;
            if (recoveredValue12 == null) {
               ((java.io.InputStream)(recoveredValue6)).close();
               ((com.spire.presentation.packages.spridja)(recoveredValue10)).spr_u222C__uFEFF__u2014_();
               return;
            } else {
               java.lang.String recoveredValue14 = "&";
               java.lang.String recoveredValue15 = com.spire.presentation.packages.sprlql.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
               java.lang.String[] recoveredValue16 = ((java.lang.String)(recoveredValue13)).split((java.lang.String)(recoveredValue15));
               java.lang.String[] recoveredValue17 = recoveredValue16;
               java.lang.String recoveredValue18 = recoveredValue16[1];
               java.lang.String recoveredValue19 = recoveredValue18;
               java.lang.String recoveredValue20 = " ";
               boolean recoveredValue21 = ((java.lang.String)(recoveredValue18)).contains((java.lang.CharSequence)(recoveredValue20));
               if ((recoveredValue21 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue22 = " ";
                  java.lang.String[] recoveredValue23 = ((java.lang.String)(recoveredValue19)).split((java.lang.String)(recoveredValue22));
                  java.lang.String[] recoveredValue24 = recoveredValue23;
                  java.lang.String recoveredValue25 = recoveredValue17[0];
                  int[] recoveredValue26 = new int[2];
                  java.lang.String recoveredValue27 = recoveredValue24[0];
                  int recoveredValue28 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue27), (int)(16));
                  recoveredValue26[0] = recoveredValue28;
                  java.lang.String recoveredValue29 = recoveredValue24[1];
                  int recoveredValue30 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue29), (int)(16));
                  recoveredValue26[1] = recoveredValue30;
                  ((com.spire.presentation.packages.sprizq)(this)).spr_u2522__u252D_((java.lang.String)(recoveredValue25), (int[])(recoveredValue26));
                  continue looprecoveredValue11;
               } else {
                  java.lang.String recoveredValue31 = recoveredValue17[0];
                  int[] recoveredValue32 = new int[1];
                  java.lang.String recoveredValue33 = recoveredValue17[1];
                  int recoveredValue34 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue33), (int)(16));
                  recoveredValue32[0] = recoveredValue34;
                  ((com.spire.presentation.packages.sprizq)(this)).spr_u2522__u252D_((java.lang.String)(recoveredValue31), (int[])(recoveredValue32));
                  continue looprecoveredValue11;
               }
            }
         }
      } catch (java.lang.Exception recoveredValue35) {
         ((java.lang.Exception)(recoveredValue35)).printStackTrace();
         return;
      }
   }

}
