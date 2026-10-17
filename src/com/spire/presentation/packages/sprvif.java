package com.spire.presentation.packages;

import java.io.IOException;

public final class sprvif extends sprlsf implements sprnl, sprjn {
   private final sprvjf spr_u2026_;
   private final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   private final int spr_u2031_;

   /** @deprecated */
   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      int i = this.spr_u2026_.spr_u3027__u222E_/* $VF was: spr〧∮ */();
      byte b0 = 4;
      int j = i;
      int k = i;
      int l = 0;
      byte[] abyte;
      byte[] abyte1;
      if (this.spr_u2031_ != 0) {
         abyte1 = new byte[b0 + j + k];
         boolean flag1 = true;
         abyte = abyte1;
         abyte1 = abyte;
         sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, l);
         l += b0;
      } else {
         abyte1 = new byte[j + k];
         boolean flag = true;
         abyte = abyte1;
      }

      sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte1, this.spr_u201D_, l);
      l += j;
      sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u203C_, l);
      return abyte;
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u21C7_/* $VF was: spr⇇ */();
   }

   public byte[] spr_u250F__u222F_/* $VF was: spr┏∯ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u203C_);
   }

   public byte[] spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u201D_);
   }

   public sprvjf spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2026_;
   }


   public sprvif(com.spire.presentation.packages.sprusf arg0, com.spire.presentation.packages.sprqqf arg1) {
      this((com.spire.presentation.packages.sprusf)(arg0));
      return;
   }

   private sprvif(com.spire.presentation.packages.sprusf arg0) {
      com.spire.presentation.packages.sprvjf recoveredValue0 = com.spire.presentation.packages.sprusf.spr_u201D__u222F_((com.spire.presentation.packages.sprusf)(arg0));
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprvjf)(recoveredValue0)).spr_u2579__uFEFF__u2014_();
      super((boolean)(((0 & 1) != 0)), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprvjf recoveredValue2 = com.spire.presentation.packages.sprusf.spr_u201D__u222F_((com.spire.presentation.packages.sprusf)(arg0));
      this.spr_u2026_ = recoveredValue2;
      com.spire.presentation.packages.sprvjf recoveredValue3 = ((com.spire.presentation.packages.sprvif)(this)).spr_u2026_;
      if (!(recoveredValue3 != null)) {
         java.lang.NullPointerException recoveredValue7 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprdty.spr_u2156__u201C_((java.lang.String)(("c\ta\t~\u001b3U.H}\u001d\u007f\u0004"))))));
         throw recoveredValue7;
      }
      com.spire.presentation.packages.sprvjf recoveredValue8 = ((com.spire.presentation.packages.sprvif)(this)).spr_u2026_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprvjf)(recoveredValue8)).spr_u3027__u222E_();
      int recoveredValue10 = recoveredValue9;
      byte[] recoveredValue11 = com.spire.presentation.packages.sprusf.spr_u2556__u222F_((com.spire.presentation.packages.sprusf)(arg0));
      byte[] recoveredValue12 = recoveredValue11;
      if (!(recoveredValue11 == null)) {
         int recoveredValue13 = 4;
         int recoveredValue14 = recoveredValue10;
         int recoveredValue15 = recoveredValue10;
         int recoveredValue16 = 0;
         int recoveredValue17 = recoveredValue12.length;
         int recoveredValue18 = (recoveredValue14 + recoveredValue15);
         if (!(recoveredValue17 != recoveredValue18)) {
            this.spr_u2031_ = 0;
            byte[] recoveredValue19 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue12), (int)(recoveredValue16), (int)(recoveredValue14));
            this.spr_u201D_ = recoveredValue19;
            int recoveredValue20 = (recoveredValue16 + recoveredValue14);
            int recoveredValue21 = recoveredValue20;
            byte[] recoveredValue22 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue12), (int)(recoveredValue20), (int)(recoveredValue15));
            this.spr_u203C_ = recoveredValue22;
            return;
         }
         int recoveredValue23 = recoveredValue12.length;
         int recoveredValue24 = (recoveredValue13 + recoveredValue14);
         int recoveredValue25 = (recoveredValue24 + recoveredValue15);
         if (!(recoveredValue23 != recoveredValue25)) {
            int recoveredValue26 = com.spire.presentation.packages.sprpxe.spr_u246B__u201D_((byte[])(recoveredValue12), (int)(0));
            this.spr_u2031_ = recoveredValue26;
            int recoveredValue27 = (recoveredValue16 + recoveredValue13);
            int recoveredValue28 = recoveredValue27;
            byte[] recoveredValue29 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue12), (int)(recoveredValue27), (int)(recoveredValue14));
            this.spr_u201D_ = recoveredValue29;
            int recoveredValue30 = (recoveredValue28 + recoveredValue14);
            int recoveredValue31 = recoveredValue30;
            byte[] recoveredValue32 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue12), (int)(recoveredValue30), (int)(recoveredValue15));
            this.spr_u203C_ = recoveredValue32;
            return;
         }
         java.lang.IllegalArgumentException recoveredValue36 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrnm.spr_u2156__u201C_((java.lang.String)(("hlzuqz8r}`8qyj8njvv~8jqc}"))))));
         throw recoveredValue36;
      }
      com.spire.presentation.packages.sprvjf recoveredValue37 = ((com.spire.presentation.packages.sprvif)(this)).spr_u2026_;
      com.spire.presentation.packages.sprxl recoveredValue38 = ((com.spire.presentation.packages.sprvjf)(recoveredValue37)).spr_u232B__u2013_();
      if (recoveredValue38 == null) {
         this.spr_u2031_ = 0;
         byte[] recoveredValue39 = com.spire.presentation.packages.sprusf.spr_u215C__u222F_((com.spire.presentation.packages.sprusf)(arg0));
         byte[] recoveredValue40 = recoveredValue39;
         if (recoveredValue39 == null) {
            byte[] recoveredValue41 = new byte[recoveredValue10];
            this.spr_u201D_ = recoveredValue41;
            byte[] recoveredValue42 = com.spire.presentation.packages.sprusf.spr_u222D__u222F_((com.spire.presentation.packages.sprusf)(arg0));
            byte[] recoveredValue43 = recoveredValue42;
            if (!(recoveredValue42 == null)) {
               int recoveredValue44 = recoveredValue43.length;
               if (!(recoveredValue44 == recoveredValue10)) {
                  java.lang.IllegalArgumentException recoveredValue48 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrnm.spr_u2156__u201C_((java.lang.String)(("u}w\u007fmp9w\u007f8im{tp{J}||9ulkm8{}9}hmxt9lv8u}w\u007fmp9w\u007f8}q~}jl"))))));
                  throw recoveredValue48;
               }
               this.spr_u203C_ = recoveredValue43;
               return;
            }
            byte[] recoveredValue49 = new byte[recoveredValue10];
            this.spr_u203C_ = recoveredValue49;
            return;
         } else {
            int recoveredValue50 = recoveredValue40.length;
            if (!(recoveredValue50 == recoveredValue10)) {
               java.lang.IllegalArgumentException recoveredValue54 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdty.spr_u2156__u201C_((java.lang.String)(("\u007f\r}\u000fg\u00003\u0007uHa\u0007|\u001c3\u0005f\u001bgHq\r3\rb\u001dr\u00043\u001c|H\u007f\r}\u000fg\u00003\u0007uHw\u0001t\r`\u001c"))))));
               throw recoveredValue54;
            }
            this.spr_u201D_ = recoveredValue40;
            byte[] recoveredValue55 = com.spire.presentation.packages.sprusf.spr_u222D__u222F_((com.spire.presentation.packages.sprusf)(arg0));
            byte[] recoveredValue56 = recoveredValue55;
            if (!(recoveredValue55 == null)) {
               int recoveredValue57 = recoveredValue56.length;
               if (!(recoveredValue57 == recoveredValue10)) {
                  java.lang.IllegalArgumentException recoveredValue61 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrnm.spr_u2156__u201C_((java.lang.String)(("u}w\u007fmp9w\u007f8im{tp{J}||9ulkm8{}9}hmxt9lv8u}w\u007fmp9w\u007f8}q~}jl"))))));
                  throw recoveredValue61;
               }
               this.spr_u203C_ = recoveredValue56;
               return;
            }
            byte[] recoveredValue62 = new byte[recoveredValue10];
            this.spr_u203C_ = recoveredValue62;
            return;
         }
      } else {
         com.spire.presentation.packages.sprvjf recoveredValue63 = ((com.spire.presentation.packages.sprvif)(this)).spr_u2026_;
         com.spire.presentation.packages.sprxl recoveredValue64 = ((com.spire.presentation.packages.sprvjf)(recoveredValue63)).spr_u232B__u2013_();
         int recoveredValue65 = ((com.spire.presentation.packages.sprxl)(recoveredValue64)).spr_u232B__u2013_();
         this.spr_u2031_ = recoveredValue65;
         byte[] recoveredValue66 = com.spire.presentation.packages.sprusf.spr_u215C__u222F_((com.spire.presentation.packages.sprusf)(arg0));
         byte[] recoveredValue67 = recoveredValue66;
         if (recoveredValue66 == null) {
            byte[] recoveredValue68 = new byte[recoveredValue10];
            this.spr_u201D_ = recoveredValue68;
            byte[] recoveredValue69 = com.spire.presentation.packages.sprusf.spr_u222D__u222F_((com.spire.presentation.packages.sprusf)(arg0));
            byte[] recoveredValue70 = recoveredValue69;
            if (!(recoveredValue69 == null)) {
               int recoveredValue71 = recoveredValue70.length;
               if (!(recoveredValue71 == recoveredValue10)) {
                  java.lang.IllegalArgumentException recoveredValue75 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrnm.spr_u2156__u201C_((java.lang.String)(("u}w\u007fmp9w\u007f8im{tp{J}||9ulkm8{}9}hmxt9lv8u}w\u007fmp9w\u007f8}q~}jl"))))));
                  throw recoveredValue75;
               }
               this.spr_u203C_ = recoveredValue70;
               return;
            }
            byte[] recoveredValue76 = new byte[recoveredValue10];
            this.spr_u203C_ = recoveredValue76;
            return;
         } else {
            int recoveredValue77 = recoveredValue67.length;
            if (!(recoveredValue77 == recoveredValue10)) {
               java.lang.IllegalArgumentException recoveredValue81 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdty.spr_u2156__u201C_((java.lang.String)(("\u007f\r}\u000fg\u00003\u0007uHa\u0007|\u001c3\u0005f\u001bgHq\r3\rb\u001dr\u00043\u001c|H\u007f\r}\u000fg\u00003\u0007uHw\u0001t\r`\u001c"))))));
               throw recoveredValue81;
            }
            this.spr_u201D_ = recoveredValue67;
            byte[] recoveredValue82 = com.spire.presentation.packages.sprusf.spr_u222D__u222F_((com.spire.presentation.packages.sprusf)(arg0));
            byte[] recoveredValue83 = recoveredValue82;
            if (!(recoveredValue82 == null)) {
               int recoveredValue84 = recoveredValue83.length;
               if (!(recoveredValue84 == recoveredValue10)) {
                  java.lang.IllegalArgumentException recoveredValue88 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrnm.spr_u2156__u201C_((java.lang.String)(("u}w\u007fmp9w\u007f8im{tp{J}||9ulkm8{}9}hmxt9lv8u}w\u007fmp9w\u007f8}q~}jl"))))));
                  throw recoveredValue88;
               }
               this.spr_u203C_ = recoveredValue83;
               return;
            }
            byte[] recoveredValue89 = new byte[recoveredValue10];
            this.spr_u203C_ = recoveredValue89;
            return;
         }
      }
   }
}
