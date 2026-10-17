package com.spire.presentation.packages;

@sprtea
public class sprwhp {
   private byte[] spr_u2018_;
   private boolean spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private sprwbp[] spr_u201D_;
   private int spr_u2031_;

   public byte[] spr_u252F__u2520_/* $VF was: spr┯┠ */() {
      return this.spr_u2026_;
   }

   public void spr_u25D1__u2527_/* $VF was: spr◑┧ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public void spr_u254B__u2520_/* $VF was: spr╋┠ */(byte[] abyte) {
      this.spr_u2018_ = abyte;
   }

   public sprwhp(byte[] abyte, byte[] abyte1, boolean i, int j, int k, sprwbp[] asprwbp) {
      this.spr_u2026_ = abyte;
      this.spr_u2018_ = abyte1;
      this.spr_u2020_ = (boolean)i;
      this.spr_u203C_ = j;
      this.spr_u2031_ = k;
      this.spr_u201D_ = asprwbp;
   }

   @sprtea
   public com.spire.presentation.packages.sprwhp spr_u258F__u2527_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u00B6__u2520_();
      if (recoveredValue0 != 0) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u00B6__u2520_();
         if (recoveredValue1 != 1) {
            int recoveredValue2 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u00B6__u2520_();
            if (recoveredValue2 != 3) {
               return (com.spire.presentation.packages.sprwhp)(this);
            } else {
               return (com.spire.presentation.packages.sprwhp)(this);
            }
         } else {
            com.spire.presentation.packages.sprwhp recoveredValue3 = this.spr_u2042__u2520_();
            return (com.spire.presentation.packages.sprwhp)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprwhp recoveredValue4 = this.spr_u2535__u2527_();
         return (com.spire.presentation.packages.sprwhp)(recoveredValue4);
      }
   }

   public sprwbp[] spr_u25A4__u250A_/* $VF was: spr▤┊ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public boolean spr_u2512__u2527_/* $VF was: spr┒┧ */() {
      switch (this.spr_u00B6__u2520_/* $VF was: spr¶┠ */()) {
         case 0:
         case 1:
         case 3:

            return true;
         case 2:
            return false;
         default:
            throw new IllegalArgumentException();
      }
   }

   public boolean spr_u258A__u2527_/* $VF was: spr▊┧ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public int spr_u233E__u250B_/* $VF was: spr⌾┋ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public int spr_u00B6__u2520_/* $VF was: spr¶┠ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u233E__u2520_/* $VF was: spr⌾┠ */() {
      return this.spr_u2018_;
   }

   private com.spire.presentation.packages.sprwhp spr_u2535__u2527_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = (recoveredValue1 / 3);
      int recoveredValue3 = (recoveredValue2 * 4);
      byte[] recoveredValue4 = new byte[recoveredValue3];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         byte[] recoveredValue10 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
         int recoveredValue11 = recoveredValue10.length;
         if (recoveredValue8 >= recoveredValue11) {
            com.spire.presentation.packages.sprwhp recoveredValue15 = new com.spire.presentation.packages.sprwhp((byte[])(recoveredValue5), (byte[])((((com.spire.presentation.packages.sprwhp)(this)).spr_u2018_)), (boolean)((((com.spire.presentation.packages.sprwhp)(this)).spr_u2020_)), (int)(3), (int)(8), (com.spire.presentation.packages.sprwbp[])(null));
            return (com.spire.presentation.packages.sprwhp)(recoveredValue15);
         } else {
            int recoveredValue16 = (recoveredValue7 / 3);
            int recoveredValue17 = (recoveredValue16 * 4);
            int recoveredValue18 = recoveredValue17;
            byte[] recoveredValue19 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
            byte recoveredValue20 = recoveredValue19[recoveredValue7];
            byte[] recoveredValue21 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
            int recoveredValue22 = (recoveredValue7 + 1);
            byte recoveredValue23 = recoveredValue21[recoveredValue22];
            byte[] recoveredValue24 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
            int recoveredValue25 = (recoveredValue7 + 2);
            byte recoveredValue26 = recoveredValue24[recoveredValue25];
            int recoveredValue27 = recoveredValue7 + (3);
            com.spire.presentation.packages.sprwhp.spr_u2505__u2520_((byte)(recoveredValue20), (byte)(recoveredValue23), (byte)(recoveredValue26), (byte[])(recoveredValue5), (int)(recoveredValue18));
            int recoveredValue28 = (int)(recoveredValue27);
            int recoveredValue29 = (int)(recoveredValue27);
            recoveredValue7 = recoveredValue28;
            recoveredValue8 = recoveredValue29;
            continue looprecoveredValue9;
         }
      }
   }

   private com.spire.presentation.packages.sprwhp spr_u2042__u2520_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = (recoveredValue1 * 4);
      byte[] recoveredValue3 = new byte[recoveredValue2];
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
         int recoveredValue10 = recoveredValue9.length;
         if (recoveredValue7 >= recoveredValue10) {
            com.spire.presentation.packages.sprwhp recoveredValue14 = new com.spire.presentation.packages.sprwhp((byte[])(recoveredValue4), (byte[])((((com.spire.presentation.packages.sprwhp)(this)).spr_u2018_)), (boolean)((((com.spire.presentation.packages.sprwhp)(this)).spr_u2020_)), (int)(3), (int)(8), (com.spire.presentation.packages.sprwbp[])(null));
            return (com.spire.presentation.packages.sprwhp)(recoveredValue14);
         } else {
            int recoveredValue15 = (recoveredValue6 * 4);
            int recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprwbp[] recoveredValue17 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u25A4__u250A_();
            byte[] recoveredValue18 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
            byte recoveredValue19 = recoveredValue18[recoveredValue6];
            int recoveredValue20 = (recoveredValue19 & 255);
            com.spire.presentation.packages.sprwbp recoveredValue21 = recoveredValue17[recoveredValue20];
            int recoveredValue22 = ((com.spire.presentation.packages.sprwbp)(recoveredValue21)).spr_u2557__uFE3C_();
            byte recoveredValue23 = (byte)(recoveredValue22);
            com.spire.presentation.packages.sprwbp[] recoveredValue24 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u25A4__u250A_();
            byte[] recoveredValue25 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
            byte recoveredValue26 = recoveredValue25[recoveredValue6];
            int recoveredValue27 = (recoveredValue26 & 255);
            com.spire.presentation.packages.sprwbp recoveredValue28 = recoveredValue24[recoveredValue27];
            int recoveredValue29 = ((com.spire.presentation.packages.sprwbp)(recoveredValue28)).spr_u2584__u2020_();
            byte recoveredValue30 = (byte)(recoveredValue29);
            com.spire.presentation.packages.sprwbp[] recoveredValue31 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u25A4__u250A_();
            byte[] recoveredValue32 = ((com.spire.presentation.packages.sprwhp)(this)).spr_u2026_;
            byte recoveredValue33 = recoveredValue32[recoveredValue6];
            int recoveredValue34 = (recoveredValue33 & 255);
            com.spire.presentation.packages.sprwbp recoveredValue35 = recoveredValue31[recoveredValue34];
            int recoveredValue36 = ((com.spire.presentation.packages.sprwbp)(recoveredValue35)).spr_u2512__u00AC_();
            byte recoveredValue37 = (byte)(recoveredValue36);
            int recoveredValue38 = recoveredValue6 + (1);
            com.spire.presentation.packages.sprwhp.spr_u2505__u2520_((byte)(recoveredValue23), (byte)(recoveredValue30), (byte)(recoveredValue37), (byte[])(recoveredValue4), (int)(recoveredValue16));
            int recoveredValue39 = (int)(recoveredValue38);
            int recoveredValue40 = (int)(recoveredValue38);
            recoveredValue6 = recoveredValue39;
            recoveredValue7 = recoveredValue40;
            continue looprecoveredValue8;
         }
      }
   }

   private static void spr_u2505__u2520_(byte arg0, byte arg1, byte arg2, byte[] arg3, int arg4) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprwbp.spr_u2013__u2521_((byte)(arg0), (byte)(arg1), (byte)(arg2));
      byte[] recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = recoveredValue1[0];
      arg3[arg4] = recoveredValue2;
      int recoveredValue3 = (arg4 + 1);
      byte recoveredValue4 = recoveredValue1[1];
      arg3[recoveredValue3] = recoveredValue4;
      int recoveredValue5 = (arg4 + 2);
      byte recoveredValue6 = recoveredValue1[2];
      arg3[recoveredValue5] = recoveredValue6;
      int recoveredValue7 = (arg4 + 3);
      byte recoveredValue8 = recoveredValue1[3];
      arg3[recoveredValue7] = recoveredValue8;
      return;
   }
}
