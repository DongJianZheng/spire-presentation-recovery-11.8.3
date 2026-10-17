package com.spire.presentation.packages;

import java.io.IOException;
import java.net.ProtocolException;

public final class sprqwp implements sprjka {
   private final sprsia spr_u203C_;
   private final sprwvp spr_u201D_;
   private final boolean spr_u2031_;

   @Override
   public void spr_u222C__u00AE_/* $VF was: spr∬® */() {
   }

   @Override
   public void close() throws IOException {
      this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public boolean spr_u215B__u00AE_/* $VF was: spr⅛® */(sprvia sprvia) throws IOException {
      int i;
      int j;
      try {
         i = this.spr_u203C_.spr_u2519__u00AC_/* $VF was: spr┙¬ */();
         j = this.spr_u203C_.spr_u2519__u00AC_/* $VF was: spr┙¬ */();
      } catch (IOException ioexception) {
         return false;
      }

      boolean flag = (i & -2147483648) != 0;
      int k = (j & 0xFF000000) >>> 24;
      int l = j & 16777215;
      if (!flag) {
         int k1 = i & 2147483647;
         boolean flag1 = (k & 1) != 0;
         sprvia.spr_u2013__u2122_/* $VF was: spr–™ */(flag1, k1, this.spr_u203C_, l);
         return true;
      }

      int i1 = (i & 2147418112) >>> 16;
      int j1 = i & 65535;
      if (i1 != 3) {
         throw new ProtocolException(new StringBuilder().insert(0, sprtada.spr_u2156__u201C_/* $VF was: spr⅖“ */("B%F3]/Z`\u0015}\u0014s\u000e`")).append(i1).toString());
      }

      switch (j1) {
         case 1:

            this.spr_u253B__u2536_/* $VF was: spr┻┶ */(sprvia, k, l);
            return true;
         case 2:
            this.spr_u257B__u252B_/* $VF was: spr╻┫ */(sprvia, k, l);
            return true;
         case 3:
            this.spr_u2581__u2536_/* $VF was: spr▁┶ */(sprvia, k, l);
            return true;
         case 4:
            this.spr_u2510__u2536_/* $VF was: spr┐┶ */(sprvia, k, l);
            return true;
         case 5:
         default:
            this.spr_u203C_.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(l);
            return true;
         case 6:
            this.spr_u2581__u252B_/* $VF was: spr▁┫ */(sprvia, k, l);
            return true;
         case 7:
            this.spr_u254B__u2536_/* $VF was: spr╋┶ */(sprvia, k, l);
            return true;
         case 8:
            this.spr_u2326__u2536_/* $VF was: spr⌦┶ */(sprvia, k, l);
            return true;
         case 9:
            this.spr_u251C__u2536_/* $VF was: spr├┶ */(sprvia, k, l);
            return true;
      }
   }

   public sprqwp(sprsia sprsia, boolean i) {
      this.spr_u203C_ = sprsia;
      this.spr_u201D_ = new sprwvp(this.spr_u203C_);
      this.spr_u2031_ = (boolean)i;
   }

   private void spr_u2581__u2536_(com.spire.presentation.packages.sprvia arg0, int arg1, int arg2) throws java.io.IOException {
      if (!(arg2 == 8)) {
         java.lang.String recoveredValue0 = "\u0014m\u0010q\u001ff\u0013`\u001fg\u0014f\u0005u\r\u0014,Q.S4\\z\u0014eP`\u0015}\u0014x";
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprtada.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
         java.lang.Object[] recoveredValue2 = new java.lang.Object[1];
         java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(arg2));
         ((java.lang.Object[])(recoveredValue2))[0] = recoveredValue3;
         java.io.IOException recoveredValue4 = com.spire.presentation.packages.sprqwp.spr_u2042__u2536_((java.lang.String)(recoveredValue1), (java.lang.Object[])(recoveredValue2));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprsia recoveredValue5 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprsia)(recoveredValue5)).spr_u2519__u00AC_();
      int recoveredValue7 = (recoveredValue6 & 2147483647);
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprsia recoveredValue9 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprsia)(recoveredValue9)).spr_u2519__u00AC_();
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprmrp recoveredValue12 = com.spire.presentation.packages.sprmrp.spr_u222B__u2535_((int)(recoveredValue10));
      com.spire.presentation.packages.sprmrp recoveredValue13 = recoveredValue12;
      if (!(recoveredValue12 != null)) {
         java.lang.String recoveredValue14 = "\u001b2\u001f.\u00109\u001c?\u00108\u001b9\n*\u0002K:\u0005*\u0013?\u000e,\u001f*\u000fo\u000e=\u0019 \u0019o\b \u000f*QoN+";
         java.lang.String recoveredValue15 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
         java.lang.Object[] recoveredValue16 = new java.lang.Object[1];
         java.lang.Integer recoveredValue17 = java.lang.Integer.valueOf((int)(recoveredValue11));
         ((java.lang.Object[])(recoveredValue16))[0] = recoveredValue17;
         java.io.IOException recoveredValue18 = com.spire.presentation.packages.sprqwp.spr_u2042__u2536_((java.lang.String)(recoveredValue15), (java.lang.Object[])(recoveredValue16));
         throw recoveredValue18;
      }
      ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2581__u00A9_((int)(recoveredValue8), (com.spire.presentation.packages.sprmrp)(recoveredValue13));
      return;
   }

   private void spr_u251C__u2536_(com.spire.presentation.packages.sprvia arg0, int arg1, int arg2) throws java.io.IOException {
      if (!(arg2 == 8)) {
         java.lang.String recoveredValue0 = "`\u0019d\u0005k\u0017}\u000ep\u000fc\u001fa\u0010p\u0001`\u0005\u0014,Q.S4\\z\u0014eP`\u0015}\u0014x";
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprtada.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
         java.lang.Object[] recoveredValue2 = new java.lang.Object[1];
         java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(arg2));
         ((java.lang.Object[])(recoveredValue2))[0] = recoveredValue3;
         java.io.IOException recoveredValue4 = com.spire.presentation.packages.sprqwp.spr_u2042__u2536_((java.lang.String)(recoveredValue1), (java.lang.Object[])(recoveredValue2));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprsia recoveredValue5 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprsia)(recoveredValue5)).spr_u2519__u00AC_();
      int recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprsia recoveredValue8 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprsia)(recoveredValue8)).spr_u2519__u00AC_();
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = (recoveredValue7 & 2147483647);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (recoveredValue10 & 2147483647);
      long recoveredValue14 = (long)(recoveredValue13);
      long recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (recoveredValue14 > 0L ? 1 : recoveredValue14 == 0L ? 0 : -1);
      if (!(recoveredValue16 != 0)) {
         java.lang.String recoveredValue17 = "8\u0002!\u000f \u001c\u001c\u00025\u000e\u0006\u0005,\u0019*\u0006*\u0005;K8\n<K\u007f";
         java.lang.String recoveredValue18 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
         java.lang.Object[] recoveredValue19 = new java.lang.Object[1];
         java.lang.Long recoveredValue20 = java.lang.Long.valueOf((long)(recoveredValue15));
         ((java.lang.Object[])(recoveredValue19))[0] = recoveredValue20;
         java.io.IOException recoveredValue21 = com.spire.presentation.packages.sprqwp.spr_u2042__u2536_((java.lang.String)(recoveredValue18), (java.lang.Object[])(recoveredValue19));
         throw recoveredValue21;
      }
      ((com.spire.presentation.packages.sprvia)(arg0)).spr_u215E__u00AE_((int)(recoveredValue12), (long)(recoveredValue15));
      return;
   }

   private void spr_u2581__u252B_(com.spire.presentation.packages.sprvia arg0, int arg1, int arg2) throws java.io.IOException {
      if (!(arg2 == 4)) {
         java.lang.String recoveredValue0 = "\u0014m\u0010q\u001fd\tz\u0007\u0014,Q.S4\\z\u0014eP`\u0015}\u0014t";
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprtada.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
         java.lang.Object[] recoveredValue2 = new java.lang.Object[1];
         java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(arg2));
         ((java.lang.Object[])(recoveredValue2))[0] = recoveredValue3;
         java.io.IOException recoveredValue4 = com.spire.presentation.packages.sprqwp.spr_u2042__u2536_((java.lang.String)(recoveredValue1), (java.lang.Object[])(recoveredValue2));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprsia recoveredValue5 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprsia)(recoveredValue5)).spr_u2519__u00AC_();
      int recoveredValue7 = recoveredValue6;
      boolean recoveredValue8 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u2031_;
      int recoveredValue9 = (recoveredValue7 & 1);
      if (recoveredValue9 != 1) {
         if ((recoveredValue8 ? 1 : 0) != 0) {
            int recoveredValue10 = 0;
            ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2020__u00AE_((boolean)(((recoveredValue10 & 1) != 0)), (int)(recoveredValue7), (int)(0));
            return;
         } else {
            int recoveredValue11 = 1;
            ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2020__u00AE_((boolean)(((recoveredValue11 & 1) != 0)), (int)(recoveredValue7), (int)(0));
            return;
         }
      } else {
         if ((recoveredValue8 ? 1 : 0) != 1) {
            int recoveredValue12 = 0;
            ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2020__u00AE_((boolean)(((recoveredValue12 & 1) != 0)), (int)(recoveredValue7), (int)(0));
            return;
         } else {
            int recoveredValue13 = 1;
            ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2020__u00AE_((boolean)(((recoveredValue13 & 1) != 0)), (int)(recoveredValue7), (int)(0));
            return;
         }
      }
   }

   private static java.io.IOException spr_u2042__u2536_(java.lang.String arg0, java.lang.Object... arg1) throws java.io.IOException {
      java.io.IOException recoveredValue2 = new java.io.IOException((java.lang.String)((java.lang.String.format((java.lang.String)(arg0), (java.lang.Object[])(arg1)))));
      throw recoveredValue2;
   }

   private void spr_u254B__u2536_(com.spire.presentation.packages.sprvia arg0, int arg1, int arg2) throws java.io.IOException {
      if (!(arg2 == 8)) {
         java.lang.String recoveredValue0 = "\u0014m\u0010q\u001fs\u000fu\u0017u\u0019\u0014,Q.S4\\z\u0014eP`\u0015}\u0014x";
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprtada.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
         java.lang.Object[] recoveredValue2 = new java.lang.Object[1];
         java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(arg2));
         ((java.lang.Object[])(recoveredValue2))[0] = recoveredValue3;
         java.io.IOException recoveredValue4 = com.spire.presentation.packages.sprqwp.spr_u2042__u2536_((java.lang.String)(recoveredValue1), (java.lang.Object[])(recoveredValue2));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprsia recoveredValue5 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprsia)(recoveredValue5)).spr_u2519__u00AC_();
      int recoveredValue7 = (recoveredValue6 & 2147483647);
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprsia recoveredValue9 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprsia)(recoveredValue9)).spr_u2519__u00AC_();
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprmrp recoveredValue12 = com.spire.presentation.packages.sprmrp.spr_u21C7__u2535_((int)(recoveredValue10));
      com.spire.presentation.packages.sprmrp recoveredValue13 = recoveredValue12;
      if (!(recoveredValue12 != null)) {
         java.lang.String recoveredValue14 = "\u001b2\u001f.\u0010,\u0000*\u0018*\u0016K:\u0005*\u0013?\u000e,\u001f*\u000fo\u000e=\u0019 \u0019o\b \u000f*QoN+";
         java.lang.String recoveredValue15 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
         java.lang.Object[] recoveredValue16 = new java.lang.Object[1];
         java.lang.Integer recoveredValue17 = java.lang.Integer.valueOf((int)(recoveredValue11));
         ((java.lang.Object[])(recoveredValue16))[0] = recoveredValue17;
         java.io.IOException recoveredValue18 = com.spire.presentation.packages.sprqwp.spr_u2042__u2536_((java.lang.String)(recoveredValue15), (java.lang.Object[])(recoveredValue16));
         throw recoveredValue18;
      }
      com.spire.presentation.packages.sprvrp recoveredValue19 = com.spire.presentation.packages.sprvrp.spr_u203C_;
      ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2590__u00A9_((int)(recoveredValue8), (com.spire.presentation.packages.sprmrp)(recoveredValue13), (com.spire.presentation.packages.sprvrp)(recoveredValue19));
      return;
   }

   private void spr_u257B__u252B_(com.spire.presentation.packages.sprvia arg0, int arg1, int arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprsia recoveredValue0 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprsia)(recoveredValue0)).spr_u2519__u00AC_();
      int recoveredValue2 = (recoveredValue1 & 2147483647);
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprwvp recoveredValue4 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u201D_;
      int recoveredValue5 = (arg2 - 4);
      java.util.List recoveredValue6 = ((com.spire.presentation.packages.sprwvp)(recoveredValue4)).spr_u251A__u2536_((int)(recoveredValue5));
      java.util.List recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (arg1 & 1);
      if (recoveredValue8 == 0) {
         int recoveredValue9 = 0;
         com.spire.presentation.packages.sprbpp recoveredValue10 = com.spire.presentation.packages.sprbpp.spr_u2026_;
         ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2584__u00AE_((boolean)(((0 & 1) != 0)), (boolean)(((recoveredValue9 & 1) != 0)), (int)(recoveredValue3), (int)(-1), (java.util.List)(recoveredValue7), (com.spire.presentation.packages.sprbpp)(recoveredValue10));
         return;
      } else {
         int recoveredValue11 = 1;
         com.spire.presentation.packages.sprbpp recoveredValue12 = com.spire.presentation.packages.sprbpp.spr_u2026_;
         ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2584__u00AE_((boolean)(((0 & 1) != 0)), (boolean)(((recoveredValue11 & 1) != 0)), (int)(recoveredValue3), (int)(-1), (java.util.List)(recoveredValue7), (com.spire.presentation.packages.sprbpp)(recoveredValue12));
         return;
      }
   }

   private void spr_u253B__u2536_(com.spire.presentation.packages.sprvia arg0, int arg1, int arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprsia recoveredValue0 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprsia)(recoveredValue0)).spr_u2519__u00AC_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprsia recoveredValue3 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprsia)(recoveredValue3)).spr_u2519__u00AC_();
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue2 & 2147483647);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue5 & 2147483647);
      int recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprsia recoveredValue10 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      short recoveredValue11 = ((com.spire.presentation.packages.sprsia)(recoveredValue10)).spr_u2592__u00AE_();
      com.spire.presentation.packages.sprwvp recoveredValue12 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u201D_;
      int recoveredValue13 = (arg2 - 10);
      java.util.List recoveredValue14 = ((com.spire.presentation.packages.sprwvp)(recoveredValue12)).spr_u251A__u2536_((int)(recoveredValue13));
      java.util.List recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (arg1 & 1);
      if (recoveredValue16 == 0) {
         int recoveredValue17 = 0;
         int recoveredValue18 = (arg1 & 2);
         if (recoveredValue18 == 0) {
            int recoveredValue19 = 0;
            com.spire.presentation.packages.sprbpp recoveredValue20 = com.spire.presentation.packages.sprbpp.spr_u2031_;
            ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2584__u00AE_((boolean)(((recoveredValue19 & 1) != 0)), (boolean)(((recoveredValue17 & 1) != 0)), (int)(recoveredValue7), (int)(recoveredValue9), (java.util.List)(recoveredValue15), (com.spire.presentation.packages.sprbpp)(recoveredValue20));
            return;
         } else {
            int recoveredValue21 = 1;
            com.spire.presentation.packages.sprbpp recoveredValue22 = com.spire.presentation.packages.sprbpp.spr_u2031_;
            ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2584__u00AE_((boolean)(((recoveredValue21 & 1) != 0)), (boolean)(((recoveredValue17 & 1) != 0)), (int)(recoveredValue7), (int)(recoveredValue9), (java.util.List)(recoveredValue15), (com.spire.presentation.packages.sprbpp)(recoveredValue22));
            return;
         }
      } else {
         int recoveredValue23 = 1;
         int recoveredValue24 = (arg1 & 2);
         if (recoveredValue24 == 0) {
            int recoveredValue25 = 0;
            com.spire.presentation.packages.sprbpp recoveredValue26 = com.spire.presentation.packages.sprbpp.spr_u2031_;
            ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2584__u00AE_((boolean)(((recoveredValue25 & 1) != 0)), (boolean)(((recoveredValue23 & 1) != 0)), (int)(recoveredValue7), (int)(recoveredValue9), (java.util.List)(recoveredValue15), (com.spire.presentation.packages.sprbpp)(recoveredValue26));
            return;
         } else {
            int recoveredValue27 = 1;
            com.spire.presentation.packages.sprbpp recoveredValue28 = com.spire.presentation.packages.sprbpp.spr_u2031_;
            ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2584__u00AE_((boolean)(((recoveredValue27 & 1) != 0)), (boolean)(((recoveredValue23 & 1) != 0)), (int)(recoveredValue7), (int)(recoveredValue9), (java.util.List)(recoveredValue15), (com.spire.presentation.packages.sprbpp)(recoveredValue28));
            return;
         }
      }
   }

   private void spr_u2326__u2536_(com.spire.presentation.packages.sprvia arg0, int arg1, int arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprsia recoveredValue0 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprsia)(recoveredValue0)).spr_u2519__u00AC_();
      int recoveredValue2 = (recoveredValue1 & 2147483647);
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprwvp recoveredValue4 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u201D_;
      int recoveredValue5 = (arg2 - 4);
      java.util.List recoveredValue6 = ((com.spire.presentation.packages.sprwvp)(recoveredValue4)).spr_u251A__u2536_((int)(recoveredValue5));
      java.util.List recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprbpp recoveredValue8 = com.spire.presentation.packages.sprbpp.spr_u2020_;
      ((com.spire.presentation.packages.sprvia)(arg0)).spr_u2584__u00AE_((boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (int)(recoveredValue3), (int)(-1), (java.util.List)(recoveredValue7), (com.spire.presentation.packages.sprbpp)(recoveredValue8));
      return;
   }

   private void spr_u2510__u2536_(com.spire.presentation.packages.sprvia arg0, int arg1, int arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprsia recoveredValue0 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprsia)(recoveredValue0)).spr_u2519__u00AC_();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (8 * recoveredValue2);
      int recoveredValue4 = (4 + recoveredValue3);
      if (!(arg2 == recoveredValue4)) {
         java.lang.String recoveredValue5 = "?\u0016;\n4\u001c.\u001b?\u0006%\b8o\u0007*\u0005(\u001f'QoN+KnVo_o@oSoAoN+";
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprxjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
         java.lang.Object[] recoveredValue7 = new java.lang.Object[2];
         java.lang.Integer recoveredValue8 = java.lang.Integer.valueOf((int)(arg2));
         ((java.lang.Object[])(recoveredValue7))[0] = recoveredValue8;
         java.lang.Integer recoveredValue9 = java.lang.Integer.valueOf((int)(recoveredValue2));
         ((java.lang.Object[])(recoveredValue7))[1] = recoveredValue9;
         java.io.IOException recoveredValue10 = com.spire.presentation.packages.sprqwp.spr_u2042__u2536_((java.lang.String)(recoveredValue6), (java.lang.Object[])(recoveredValue7));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprzqp recoveredValue12 = new com.spire.presentation.packages.sprzqp();
      com.spire.presentation.packages.sprzqp recoveredValue13 = recoveredValue12;
      int recoveredValue14 = 0;
      int recoveredValue15 = (int)(recoveredValue14);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         if (recoveredValue16 >= recoveredValue2) {
            int recoveredValue18 = (arg1 & 1);
            if (recoveredValue18 == 0) {
               int recoveredValue19 = 0;
               ((com.spire.presentation.packages.sprvia)(arg0)).spr_u258B__u00A9_((boolean)(((recoveredValue19 & 1) != 0)), (com.spire.presentation.packages.sprzqp)(recoveredValue13));
               return;
            } else {
               int recoveredValue20 = 1;
               ((com.spire.presentation.packages.sprvia)(arg0)).spr_u258B__u00A9_((boolean)(((recoveredValue20 & 1) != 0)), (com.spire.presentation.packages.sprzqp)(recoveredValue13));
               return;
            }
         } else {
            com.spire.presentation.packages.sprsia recoveredValue21 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
            int recoveredValue22 = ((com.spire.presentation.packages.sprsia)(recoveredValue21)).spr_u2519__u00AC_();
            int recoveredValue23 = recoveredValue22;
            com.spire.presentation.packages.sprsia recoveredValue24 = ((com.spire.presentation.packages.sprqwp)(this)).spr_u203C_;
            int recoveredValue25 = ((com.spire.presentation.packages.sprsia)(recoveredValue24)).spr_u2519__u00AC_();
            int recoveredValue26 = recoveredValue25;
            int recoveredValue27 = (recoveredValue23 & -16777216);
            int recoveredValue28 = (recoveredValue27 >>> 24);
            int recoveredValue29 = recoveredValue28;
            int recoveredValue30 = (recoveredValue23 & 16777215);
            int recoveredValue31 = recoveredValue15 + (1);
            com.spire.presentation.packages.sprzqp recoveredValue32 = ((com.spire.presentation.packages.sprzqp)(recoveredValue13)).spr_u2122__u2536_((int)(recoveredValue30), (int)(recoveredValue29), (int)(recoveredValue26));
            int recoveredValue33 = (int)(recoveredValue31);
            int recoveredValue34 = (int)(recoveredValue31);
            recoveredValue15 = recoveredValue33;
            recoveredValue16 = recoveredValue34;
            continue looprecoveredValue17;
         }
      }
   }
}
