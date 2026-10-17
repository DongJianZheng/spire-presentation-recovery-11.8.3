package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprlbm extends InputStream implements sprst {
   public InputStream spr_u2031_;

   @Override
   public int read() throws IOException {
      return this.spr_u2031_.read();
   }

   public sprlbm(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
   }

   public sprqbm spr_u2446__u2476_/* $VF was: spr⑆⑶ */() throws IOException {
      int i = this.read();
      int j = 0;
      boolean flag = false;
      if (i < 0) {
         return null;
      }

      sprlbm sprlbm;
      if (i < 192) {
         j = i;
         sprlbm = this;
      } else if (i <= 223) {
         j = (i - 192 << 8) + this.spr_u2031_.read() + 192;
         sprlbm = this;
      } else {
         if (i != 255) {
            throw new IOException(
               sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0010\u0001\u0017\n\u0006\u0000\u0002\u0001\f\u001c\u0000\u000bE\u0003\u0000\u0001\u0002\u001b\rO\u0017\n\u0004\u000b\f\u0001\u0002O\u0010\u001c\u0000\u001dE\u000e\u0011\u001b\u0017\u0006\u0007\u001a\u0011\nE\u001c\u0010\rE\u001f\u0004\f\u000e\n\u0011"
               )
            );
         }

         int i1 = this.spr_u2031_.read() << 24 | this.spr_u2031_.read() << 16 | this.spr_u2031_.read() << 8;
         sprlbm = this;
         j = i1 | this.spr_u2031_.read();
         flag = true;
      }

      int k;
      if ((k = sprlbm.spr_u2031_.read()) < 0) {
         throw new EOFException(
            sprfoo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0001G\u0011Q\u0004L\u0017]\u0011MTl;oT[\u0011H\u0010@\u001aNT\\\u0007L\u0006\t\u0015]\u0000[\u001dK\u0001]\u0011\t\u0007\\\u0016\t\u0004H\u0017B\u0011]"
            )
         );
      }

      byte[] abyte1 = new byte[j - 1];
      boolean flag1 = true;
      byte[] abyte = abyte1;
      this.spr_u2026__u2500_/* $VF was: spr…─ */(abyte, 0, abyte.length);
      int l = k;
      switch (k) {
         case 1:
            return new sprqcm(flag, abyte);
         default:
            return new sprqbm(l, flag, abyte);
      }
   }

   @Override
   public int available() throws IOException {
      return this.spr_u2031_.available();
   }

   private void spr_u2026__u2500_(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
      if (arg2 <= 0) {
         int recoveredValue0 = (int)(arg1);
         int recoveredValue1 = (int)(arg2);
         int recoveredValue2 = (int)(arg2);
         looprecoveredValue3: while (true) {
            if (recoveredValue2 <= 0) {
               return;
            } else {
               java.io.InputStream recoveredValue4 = ((com.spire.presentation.packages.sprlbm)(this)).spr_u2031_;
               int recoveredValue5 = ((java.io.InputStream)(recoveredValue4)).read((byte[])(arg0), (int)(recoveredValue0), (int)(recoveredValue1));
               int recoveredValue6 = recoveredValue5;
               if (recoveredValue5 >= 0) {
                  int recoveredValue7 = (recoveredValue0 + recoveredValue6);
                  int recoveredValue8 = recoveredValue7;
                  int recoveredValue9 = (recoveredValue1 - recoveredValue6);
                  int recoveredValue10 = recoveredValue9;
                  int recoveredValue11 = (int)(recoveredValue8);
                  int recoveredValue12 = (int)(recoveredValue10);
                  int recoveredValue13 = (int)(recoveredValue9);
                  recoveredValue0 = recoveredValue11;
                  recoveredValue1 = recoveredValue12;
                  recoveredValue2 = recoveredValue13;
                  continue looprecoveredValue3;
               } else {
                  java.io.EOFException recoveredValue15 = new java.io.EOFException();
                  throw recoveredValue15;
               }
            }
         }
      } else {
         int recoveredValue16 = ((com.spire.presentation.packages.sprlbm)(this)).read();
         int recoveredValue17 = recoveredValue16;
         if (recoveredValue16 >= 0) {
            byte recoveredValue18 = (byte)(recoveredValue17);
            int recoveredValue19 = arg1 + (1);
            arg0[arg1] = recoveredValue18;
            int recoveredValue20 = arg2 + (-1);
            int recoveredValue21 = (int)(recoveredValue19);
            int recoveredValue22 = (int)(recoveredValue20);
            int recoveredValue23 = (int)(recoveredValue20);
            looprecoveredValue24: while (true) {
               if (recoveredValue23 <= 0) {
                  return;
               } else {
                  java.io.InputStream recoveredValue25 = ((com.spire.presentation.packages.sprlbm)(this)).spr_u2031_;
                  int recoveredValue26 = ((java.io.InputStream)(recoveredValue25)).read((byte[])(arg0), (int)(recoveredValue21), (int)(recoveredValue22));
                  int recoveredValue27 = recoveredValue26;
                  if (recoveredValue26 >= 0) {
                     int recoveredValue28 = (recoveredValue21 + recoveredValue27);
                     int recoveredValue29 = recoveredValue28;
                     int recoveredValue30 = (recoveredValue22 - recoveredValue27);
                     int recoveredValue31 = recoveredValue30;
                     int recoveredValue32 = (int)(recoveredValue29);
                     int recoveredValue33 = (int)(recoveredValue31);
                     int recoveredValue34 = (int)(recoveredValue30);
                     recoveredValue21 = recoveredValue32;
                     recoveredValue22 = recoveredValue33;
                     recoveredValue23 = recoveredValue34;
                     continue looprecoveredValue24;
                  } else {
                     java.io.EOFException recoveredValue36 = new java.io.EOFException();
                     throw recoveredValue36;
                  }
               }
            }
         } else {
            java.io.EOFException recoveredValue38 = new java.io.EOFException();
            throw recoveredValue38;
         }
      }
   }
}
