package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprdjh extends InputStream {
   public int[] spr_u2026_;
   public InputStream spr_u203C_;
   public int spr_u201D_;
   private static final byte[] spr_u2031_;

   @Override
   public void close() throws IOException {
      this.spr_u203C_.close();
   }

   static {
      byte[] abyte = new byte[128];
      byte b0 = 1;
      spr_u2031_ = abyte;

      int i;
      for (int j = i = 65; j <= 90; j = i) {
         int k1 = i;
         b0 = (byte)(i - 65);
         i++;
         spr_u2031_[k1] = b0;
      }

      for (int k = i = 97; k <= 122; k = i) {
         int i1 = i;
         b0 = (byte)(i - 97 + 26);
         i++;
         spr_u2031_[i1] = b0;
      }

      for (int l = i = 48; l <= 57; l = i) {
         int j1 = i;
         b0 = (byte)(i - 48 + 52);
         i++;
         spr_u2031_[j1] = b0;
      }

      spr_u2031_[43] = 62;
      spr_u2031_[47] = 63;
   }

   @Override
   public int read() throws java.io.IOException {
      int recoveredValue0 = this.spr_u201D_;
      if (recoveredValue0 <= 2) {
         int[] recoveredValue1 = this.spr_u2026_;
         int recoveredValue2 = this.spr_u201D_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u201D_ = recoveredValue3;
         int recoveredValue4 = recoveredValue1[recoveredValue2];
         return (int)(recoveredValue4);
      } else {
         int recoveredValue5 = this.spr_u232B__u233A_();
         int recoveredValue6 = recoveredValue5;
         if (recoveredValue5 >= 0) {
            int recoveredValue7 = this.spr_u21C6__u233B_();
            int recoveredValue8 = recoveredValue7;
            int recoveredValue9 = this.spr_u21C6__u233B_();
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = this.spr_u21C6__u233B_();
            int recoveredValue12 = recoveredValue11;
            int[] recoveredValue13 = this.spr_u2026_;
            int recoveredValue14 = this.spr_u2589__u233A_((int)(recoveredValue6), (int)(recoveredValue8), (int)(recoveredValue10), (int)(recoveredValue12), (int[])(recoveredValue13));
            this.spr_u201D_ = recoveredValue14;
            int[] recoveredValue15 = this.spr_u2026_;
            int recoveredValue16 = this.spr_u201D_;
            int recoveredValue17 = (recoveredValue16 + 1);
            this.spr_u201D_ = recoveredValue17;
            int recoveredValue18 = recoveredValue15[recoveredValue16];
            return (int)(recoveredValue18);
         } else {
            return (int)(-1);
         }
      }
   }

   @Override
   public int available() throws IOException {
      return 0;
   }

   public sprdjh(InputStream inputstream) {
      int[] aint = new int[3];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u201D_ = 3;
      this.spr_u203C_ = inputstream;
   }

   private int spr_u21C6__u233B_() throws IOException {
      while(true) {
         int var1;
         switch (var1 = this.spr_u203C_.read()) {
            case 9:
            case 32:
               break;
            default:
               return var1;
         }
      }
   }

   private int spr_u2589__u233A_(int arg0, int arg1, int arg2, int arg3, int[] arg4) throws java.io.EOFException {
      if (!(arg3 >= 0)) {
         java.io.EOFException recoveredValue3 = new java.io.EOFException((java.lang.String)((com.spire.presentation.packages.sprcep.spr_u2156__u201C_((java.lang.String)(("aaqwdjw{qk4jzk4`r/rfxj4fz/u}y`fjp/g{fjub:"))))));
         throw recoveredValue3;
      }
      if (!(arg2 != 61)) {
         byte[] recoveredValue4 = com.spire.presentation.packages.sprdjh.spr_u2031_;
         byte recoveredValue5 = recoveredValue4[arg0];
         int recoveredValue6 = (recoveredValue5 & 255);
         int recoveredValue7 = recoveredValue6;
         byte[] recoveredValue8 = com.spire.presentation.packages.sprdjh.spr_u2031_;
         byte recoveredValue9 = recoveredValue8[arg1];
         int recoveredValue10 = (recoveredValue9 & 255);
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = (recoveredValue7 << 2);
         int recoveredValue13 = (recoveredValue11 >> 4);
         int recoveredValue14 = (recoveredValue12 | recoveredValue13);
         int recoveredValue15 = (recoveredValue14 & 255);
         arg4[2] = recoveredValue15;
         return (int)(2);
      }
      if (!(arg3 != 61)) {
         byte[] recoveredValue16 = com.spire.presentation.packages.sprdjh.spr_u2031_;
         byte recoveredValue17 = recoveredValue16[arg0];
         byte recoveredValue18 = recoveredValue17;
         byte[] recoveredValue19 = com.spire.presentation.packages.sprdjh.spr_u2031_;
         byte recoveredValue20 = recoveredValue19[arg1];
         byte recoveredValue21 = recoveredValue20;
         byte[] recoveredValue22 = com.spire.presentation.packages.sprdjh.spr_u2031_;
         byte recoveredValue23 = recoveredValue22[arg2];
         byte recoveredValue24 = recoveredValue23;
         int recoveredValue25 = (recoveredValue18 << 2);
         int recoveredValue26 = (recoveredValue21 >> 4);
         int recoveredValue27 = (recoveredValue25 | recoveredValue26);
         int recoveredValue28 = (recoveredValue27 & 255);
         arg4[1] = recoveredValue28;
         int recoveredValue29 = (recoveredValue21 << 4);
         int recoveredValue30 = (recoveredValue24 >> 2);
         int recoveredValue31 = (recoveredValue29 | recoveredValue30);
         int recoveredValue32 = (recoveredValue31 & 255);
         arg4[2] = recoveredValue32;
         return (int)(1);
      }
      byte[] recoveredValue33 = com.spire.presentation.packages.sprdjh.spr_u2031_;
      byte recoveredValue34 = recoveredValue33[arg0];
      byte recoveredValue35 = recoveredValue34;
      byte[] recoveredValue36 = com.spire.presentation.packages.sprdjh.spr_u2031_;
      byte recoveredValue37 = recoveredValue36[arg1];
      byte recoveredValue38 = recoveredValue37;
      byte[] recoveredValue39 = com.spire.presentation.packages.sprdjh.spr_u2031_;
      byte recoveredValue40 = recoveredValue39[arg2];
      byte recoveredValue41 = recoveredValue40;
      byte[] recoveredValue42 = com.spire.presentation.packages.sprdjh.spr_u2031_;
      byte recoveredValue43 = recoveredValue42[arg3];
      byte recoveredValue44 = recoveredValue43;
      int recoveredValue45 = (recoveredValue35 << 2);
      int recoveredValue46 = (recoveredValue38 >> 4);
      int recoveredValue47 = (recoveredValue45 | recoveredValue46);
      int recoveredValue48 = (recoveredValue47 & 255);
      arg4[0] = recoveredValue48;
      int recoveredValue49 = (recoveredValue38 << 4);
      int recoveredValue50 = (recoveredValue41 >> 2);
      int recoveredValue51 = (recoveredValue49 | recoveredValue50);
      int recoveredValue52 = (recoveredValue51 & 255);
      arg4[1] = recoveredValue52;
      int recoveredValue53 = (recoveredValue41 << 6);
      int recoveredValue54 = (recoveredValue53 | recoveredValue44);
      int recoveredValue55 = (recoveredValue54 & 255);
      arg4[2] = recoveredValue55;
      return (int)(0);
   }

   private int spr_u232B__u233A_() throws java.io.IOException {
      looprecoveredValue0: while (true) {
         java.io.InputStream recoveredValue1 = ((com.spire.presentation.packages.sprdjh)(this)).spr_u203C_;
         int recoveredValue2 = ((java.io.InputStream)(recoveredValue1)).read();
         int recoveredValue3 = recoveredValue2;
         switch (recoveredValue2) {
            case 9: case 10: case 13: case 32: {
            continue looprecoveredValue0;
            }
            default: {
            return (int)(recoveredValue3);
            }
         }
      }
   }
}
