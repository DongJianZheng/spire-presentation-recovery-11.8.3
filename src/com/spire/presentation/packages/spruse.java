package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public abstract class spruse extends sprate {
   private boolean spr_u203C_ = false;
   private boolean spr_u201D_;
   private int spr_u2031_;

   public void spr_u215F__u222B_(int arg0, byte[] arg1) throws java.io.IOException {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spruse)(this)).spr_u203C_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.io.OutputStream recoveredValue1 = ((com.spire.presentation.packages.sprate)(this)).spr_u2031_;
         ((com.spire.presentation.packages.spruse)(this)).spr_u322E__u20DE__u21C6_((java.io.OutputStream)(recoveredValue1), (int)(arg0), (byte[])(arg1));
         return;
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.spruse)(this)).spr_u2031_;
         int recoveredValue3 = (recoveredValue2 | 128);
         int recoveredValue4 = recoveredValue3;
         boolean recoveredValue5 = ((com.spire.presentation.packages.spruse)(this)).spr_u201D_;
         if ((recoveredValue5 ? 1 : 0) == 0) {
            int recoveredValue6 = (arg0 & 32);
            if (recoveredValue6 == 0) {
               java.io.OutputStream recoveredValue7 = ((com.spire.presentation.packages.sprate)(this)).spr_u2031_;
               ((com.spire.presentation.packages.spruse)(this)).spr_u322E__u20DE__u21C6_((java.io.OutputStream)(recoveredValue7), (int)(recoveredValue4), (byte[])(arg1));
               return;
            } else {
               java.io.OutputStream recoveredValue8 = ((com.spire.presentation.packages.sprate)(this)).spr_u2031_;
               int recoveredValue9 = (recoveredValue4 | 32);
               ((com.spire.presentation.packages.spruse)(this)).spr_u322E__u20DE__u21C6_((java.io.OutputStream)(recoveredValue8), (int)(recoveredValue9), (byte[])(arg1));
               return;
            }
         } else {
            int recoveredValue10 = ((com.spire.presentation.packages.spruse)(this)).spr_u2031_;
            int recoveredValue11 = (recoveredValue10 | 32);
            int recoveredValue12 = (recoveredValue11 | 128);
            int recoveredValue13 = recoveredValue12;
            java.io.ByteArrayOutputStream recoveredValue15 = new java.io.ByteArrayOutputStream();
            java.io.ByteArrayOutputStream recoveredValue16 = recoveredValue15;
            ((com.spire.presentation.packages.spruse)(this)).spr_u322E__u20DE__u21C6_((java.io.OutputStream)(recoveredValue15), (int)(arg0), (byte[])(arg1));
            java.io.OutputStream recoveredValue17 = ((com.spire.presentation.packages.sprate)(this)).spr_u2031_;
            byte[] recoveredValue18 = ((java.io.ByteArrayOutputStream)(recoveredValue16)).toByteArray();
            ((com.spire.presentation.packages.spruse)(this)).spr_u322E__u20DE__u21C6_((java.io.OutputStream)(recoveredValue17), (int)(recoveredValue13), (byte[])(recoveredValue18));
            return;
         }
      }
   }

   public void spr_u322E__u20DE__u21C6_(java.io.OutputStream arg0, int arg1, byte[] arg2) throws java.io.IOException {
      ((java.io.OutputStream)(arg0)).write((int)(arg1));
      int recoveredValue0 = arg2.length;
      this.spr_u2557__u21C6_((java.io.OutputStream)(arg0), (int)(recoveredValue0));
      ((java.io.OutputStream)(arg0)).write((byte[])(arg2));
      return;
   }

   public void spr_u2504__u222B_/* $VF was: spr┄∫ */(OutputStream outputstream, int i, InputStream inputstream) throws IOException {
      this.spr_u322E__u20DE__u21C6_/* $VF was: spr㈮⃞⇆ */(outputstream, i, sprbsa.spr_u203C__u201D_/* $VF was: spr‼” */(inputstream));
   }

   public spruse(OutputStream outputstream) {
      super(outputstream);
   }

   public spruse(OutputStream outputstream, int i, boolean j) {
      super(outputstream);
      this.spr_u203C_ = true;
      this.spr_u201D_ = (boolean)j;
      this.spr_u2031_ = i;
   }

   private void spr_u2557__u21C6_(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
      if (arg1 <= 127) {
         byte recoveredValue0 = (byte)(arg1);
         ((java.io.OutputStream)(arg0)).write((int)(recoveredValue0));
         return;
      } else {
         int recoveredValue1 = 1;
         int recoveredValue2 = arg1;
         int recoveredValue3 = (int)(recoveredValue1);
         int recoveredValue4 = (int)(recoveredValue2);
         int recoveredValue5 = (int)(arg1);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = (recoveredValue5 >>> 8);
            int recoveredValue8 = recoveredValue7;
            if (recoveredValue7 == 0) {
               int recoveredValue9 = (recoveredValue3 | 128);
               byte recoveredValue10 = (byte)(recoveredValue9);
               ((java.io.OutputStream)(arg0)).write((int)(recoveredValue10));
               int recoveredValue11 = (recoveredValue3 - 1);
               int recoveredValue12 = (recoveredValue11 * 8);
               int recoveredValue13 = recoveredValue12;
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue12);
               looprecoveredValue16: while (true) {
                  if (recoveredValue15 < 0) {
                     return;
                  } else {
                     int recoveredValue17 = recoveredValue14 + (-8);
                     int recoveredValue18 = (arg1 >> recoveredValue14);
                     byte recoveredValue19 = (byte)(recoveredValue18);
                     ((java.io.OutputStream)(arg0)).write((int)(recoveredValue19));
                     int recoveredValue20 = (int)(recoveredValue17);
                     int recoveredValue21 = (int)(recoveredValue17);
                     recoveredValue14 = recoveredValue20;
                     recoveredValue15 = recoveredValue21;
                     continue looprecoveredValue16;
                  }
               }
            } else {
               int recoveredValue22 = recoveredValue3 + (1);
               int recoveredValue23 = (int)(recoveredValue22);
               int recoveredValue24 = (int)(recoveredValue8);
               int recoveredValue25 = (int)(recoveredValue8);
               recoveredValue3 = recoveredValue23;
               recoveredValue4 = recoveredValue24;
               recoveredValue5 = recoveredValue25;
               continue looprecoveredValue6;
            }
         }
      }
   }
}
