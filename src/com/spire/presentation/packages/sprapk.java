package com.spire.presentation.packages;

import java.io.IOException;
import java.security.SecureRandom;

public class sprapk extends SecureRandom {
   private static byte[] spr_u2020_;
   private sprzkk spr_u2026_ = new sprzkk(null);
   private int spr_u203C_ = 0;
   private final SecureRandom spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u2158__u2444_/* $VF was: spr⅘⑄ */() {
      return this.spr_u2026_.toByteArray();
   }

   public sprapk() {
      this(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
   }

   public byte[] spr_u2476__u2446_/* $VF was: spr⑶⑆ */() {
      return this.spr_u203C_ == this.spr_u2031_.length ? this.spr_u2026_.toByteArray() : sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public final void nextBytes(byte[] arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprapk)(this)).spr_u203C_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprapk)(this)).spr_u2031_;
      int recoveredValue2 = recoveredValue1.length;
      if (recoveredValue0 < recoveredValue2) {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = arg0.length;
            if (recoveredValue5 == recoveredValue7) {
               int recoveredValue8 = arg0.length;
               joinrecoveredValue9: {
         if (recoveredValue4 == recoveredValue8) {
                  
                  break joinrecoveredValue9;
               } else {
                  int recoveredValue11 = arg0.length;
                  int recoveredValue12 = (recoveredValue11 - recoveredValue4);
                  byte[] recoveredValue13 = new byte[recoveredValue12];
                  byte[] recoveredValue14 = recoveredValue13;
                  java.security.SecureRandom recoveredValue15 = ((com.spire.presentation.packages.sprapk)(this)).spr_u201D_;
                  ((java.security.SecureRandom)(recoveredValue15)).nextBytes((byte[])(recoveredValue14));
                  int recoveredValue16 = recoveredValue14.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue4), (int)(recoveredValue16));
                  
                  break joinrecoveredValue9;
               }
               }
               try {
                  com.spire.presentation.packages.sprzkk recoveredValue18 = ((com.spire.presentation.packages.sprapk)(this)).spr_u2026_;
                  ((com.spire.presentation.packages.sprzkk)(recoveredValue18)).write((byte[])(arg0));
                  return;
               } catch (java.io.IOException recoveredValue19) {
                  java.lang.IllegalStateException recoveredValue29 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprniia.spr_u2156__u201C_((java.lang.String)(("Q\bE\u0004H\u0003\u0004\u0012KFV\u0003G\tV\u0002\u0004\u0012V\u0007J\u0015G\u0014M\u0016P\\\u0004"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue19)).getMessage())))))).toString())));
                  throw recoveredValue29;
               }
            } else {
               int recoveredValue30 = ((com.spire.presentation.packages.sprapk)(this)).spr_u203C_;
               byte[] recoveredValue31 = ((com.spire.presentation.packages.sprapk)(this)).spr_u2031_;
               int recoveredValue32 = recoveredValue31.length;
               if (recoveredValue30 >= recoveredValue32) {
                  int recoveredValue33 = arg0.length;
                  joinrecoveredValue34: {
            if (recoveredValue4 == recoveredValue33) {
                     
                     break joinrecoveredValue34;
                  } else {
                     int recoveredValue36 = arg0.length;
                     int recoveredValue37 = (recoveredValue36 - recoveredValue4);
                     byte[] recoveredValue38 = new byte[recoveredValue37];
                     byte[] recoveredValue39 = recoveredValue38;
                     java.security.SecureRandom recoveredValue40 = ((com.spire.presentation.packages.sprapk)(this)).spr_u201D_;
                     ((java.security.SecureRandom)(recoveredValue40)).nextBytes((byte[])(recoveredValue39));
                     int recoveredValue41 = recoveredValue39.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue39), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue4), (int)(recoveredValue41));
                     
                     break joinrecoveredValue34;
                  }
                  }
                  try {
                     com.spire.presentation.packages.sprzkk recoveredValue43 = ((com.spire.presentation.packages.sprapk)(this)).spr_u2026_;
                     ((com.spire.presentation.packages.sprzkk)(recoveredValue43)).write((byte[])(arg0));
                     return;
                  } catch (java.io.IOException recoveredValue44) {
                     java.lang.IllegalStateException recoveredValue54 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprniia.spr_u2156__u201C_((java.lang.String)(("Q\bE\u0004H\u0003\u0004\u0012KFV\u0003G\tV\u0002\u0004\u0012V\u0007J\u0015G\u0014M\u0016P\\\u0004"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue44)).getMessage())))))).toString())));
                     throw recoveredValue54;
                  }
               } else {
                  byte[] recoveredValue55 = ((com.spire.presentation.packages.sprapk)(this)).spr_u2031_;
                  int recoveredValue56 = ((com.spire.presentation.packages.sprapk)(this)).spr_u203C_;
                  int recoveredValue57 = (recoveredValue56 + 1);
                  ((com.spire.presentation.packages.sprapk)(this)).spr_u203C_ = recoveredValue57;
                  byte recoveredValue58 = recoveredValue55[recoveredValue56];
                  int recoveredValue59 = recoveredValue4 + (1);
                  arg0[recoveredValue4] = recoveredValue58;
                  int recoveredValue60 = (int)(recoveredValue59);
                  int recoveredValue61 = (int)(recoveredValue59);
                  recoveredValue4 = recoveredValue60;
                  recoveredValue5 = recoveredValue61;
                  continue looprecoveredValue6;
               }
            }
         }
      } else {
         java.security.SecureRandom recoveredValue62 = ((com.spire.presentation.packages.sprapk)(this)).spr_u201D_;
         ((java.security.SecureRandom)(recoveredValue62)).nextBytes((byte[])(arg0));
         try {
            com.spire.presentation.packages.sprzkk recoveredValue63 = ((com.spire.presentation.packages.sprapk)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprzkk)(recoveredValue63)).write((byte[])(arg0));
            return;
         } catch (java.io.IOException recoveredValue64) {
            java.lang.IllegalStateException recoveredValue74 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprniia.spr_u2156__u201C_((java.lang.String)(("Q\bE\u0004H\u0003\u0004\u0012KFV\u0003G\tV\u0002\u0004\u0012V\u0007J\u0015G\u0014M\u0016P\\\u0004"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue64)).getMessage())))))).toString())));
            throw recoveredValue74;
         }
      }
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u2020_ = abyte;
   }

   public sprapk(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      this.spr_u2031_ = spr_u2020_;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2031_, (byte)0);
      this.spr_u2026_.spr_u222D_/* $VF was: spr∭ */();
   }

   public sprapk(byte[] abyte, SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = 0;
      if (this.spr_u203C_ == this.spr_u2031_.length) {
         this.spr_u2031_ = this.spr_u2026_.toByteArray();
      }

      this.spr_u2026_.reset();
   }
}
