package com.spire.presentation.packages;

import java.io.IOException;
import java.security.SecureRandom;

public class sprzxc implements sprmc {
   public sprff spr_u00B6_;
   public sprvsc spr_u201C_;
   public sprsc spr_u2018_;
   public sprff spr_u2020_;
   public boolean spr_u2026_;
   private boolean spr_u203C_;
   public byte[] spr_u201D_;
   public sprvsc spr_u2031_;

   public int spr_u2522__uFE3B_/* $VF was: spr┢︻ */(int i) {
      if (i == 0) {
         return 32;
      }

      int j = 0;

      for (int k = i; (k & 1) == 0; i = k) {
         k = i >> 1;
         j++;
      }

      return j;
   }

   public sprvsc spr_u2525__u2023_/* $VF was: spr┥‣ */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u215F_/* $VF was: spr⅟ */(long i, short j, byte[] abyte, int k, int l) {
      int i1 = this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */();
      int j1 = this.spr_u2031_.spr_u252F__u2013_/* $VF was: spr┯– */();
      sprpxc sprpxc = this.spr_u2018_.spr_u252D_/* $VF was: spr┭ */();
      int k1 = l;
      if (!this.spr_u203C_) {
         k1 += j1;
      }

      int l1 = i1 - 1 - k1 % i1;
      if (!sprpxc.spr_u322D__u20DF__uFE34_/* $VF was: spr㈭⃟︴ */() && !sprpxc.spr_u2154__uFE34_/* $VF was: spr⅔︴ */()) {
         int i2 = (255 - l1) / i1;
         int j2 = this.spr_u2551__u2023_/* $VF was: spr║‣ */(this.spr_u2018_.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), i2);
         l1 += j2 * i1;
      }

      int l2 = l + j1 + l1 + 1;
      if (this.spr_u2026_) {
         l2 += i1;
      }

      byte[] abyte5 = new byte[l2];
      byte b0 = 1;
      byte[] abyte3 = abyte5;
      int k2 = 0;
      if (this.spr_u2026_) {
         abyte5 = new byte[i1];
         b0 = 1;
         byte[] abyte1 = abyte5;
         this.spr_u2018_.spr_u2580_/* $VF was: spr▀ */().spr_u2120_/* $VF was: spr℠ */(abyte1);
         boolean flag = true;
         this.spr_u2020_.spr_u2510_/* $VF was: spr┐ */(true, new sprnjd(null, abyte1));
         System.arraycopy(abyte1, 0, abyte3, k2, i1);
         k2 += i1;
      }

      int i3 = k2;
      System.arraycopy(abyte, k, abyte3, k2, l);
      k2 += l;
      if (!this.spr_u203C_) {
         byte[] abyte2;
         System.arraycopy(abyte2 = this.spr_u2031_.spr_u2449__u2023_/* $VF was: spr⑉‣ */(i, (short)j, abyte, k, l), 0, abyte3, k2, abyte2.length);
         k2 += abyte2.length;
      }

      int j3;
      for (int k3 = j3 = 0; k3 <= l1; k3 = j3) {
         int i4 = k2;
         b0 = (byte)l1;
         k2++;
         j3++;
         abyte3[i4] = b0;
      }

      for (int l3 = j3 = i3; l3 < k2; l3 = j3) {
         this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(abyte3, j3, abyte3, j3);
         j3 += i1;
      }

      if (this.spr_u203C_) {
         byte[] abyte4;
         System.arraycopy(abyte4 = this.spr_u2031_.spr_u2449__u2023_/* $VF was: spr⑉‣ */(i, (short)j, abyte3, 0, k2), 0, abyte3, k2, abyte4.length);
         k2 += abyte4.length;
      }

      return abyte3;
   }

   public sprvsc spr_u25A6__u2023_/* $VF was: spr▦‣ */() {
      return this.spr_u201C_;
   }

      public sprzxc(com.spire.presentation.packages.sprsc arg0, com.spire.presentation.packages.sprff arg1, com.spire.presentation.packages.sprff arg2, com.spire.presentation.packages.sprlc arg3, com.spire.presentation.packages.sprlc arg4, int arg5) throws java.io.IOException {
      super();
      this.spr_u2018_ = arg0;
      byte[] recoveredValue0 = new byte[256];
      this.spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.sprtj recoveredValue1 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u2580_();
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprtj)(recoveredValue1)).spr_u2120_((byte[])(recoveredValue2));
      boolean recoveredValue3 = com.spire.presentation.packages.sprzsc.spr_u252E__u2023_((com.spire.presentation.packages.sprsc)(arg0));
      this.spr_u2026_ = recoveredValue3;
      com.spire.presentation.packages.sprgbd recoveredValue4 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u21C7__uFEFF__u2014_();
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprgbd)(recoveredValue4)).spr_u2026_;
      this.spr_u203C_ = recoveredValue5;
      int recoveredValue6 = (2 * arg5);
      int recoveredValue7 = ((com.spire.presentation.packages.sprlc)(arg3)).spr_u2522__uFEFF__u2014_();
      int recoveredValue8 = (recoveredValue6 + recoveredValue7);
      int recoveredValue9 = ((com.spire.presentation.packages.sprlc)(arg4)).spr_u2522__uFEFF__u2014_();
      int recoveredValue10 = (recoveredValue8 + recoveredValue9);
      int recoveredValue11 = recoveredValue10;
      boolean recoveredValue12 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2026_;
      if ((recoveredValue12 ? 1 : 0) != 0) {
         byte[] recoveredValue13 = com.spire.presentation.packages.sprzsc.spr_u257A__u2023_((com.spire.presentation.packages.sprsc)(arg0), (int)(recoveredValue11));
         byte[] recoveredValue14 = recoveredValue13;
         int recoveredValue15 = 0;
         com.spire.presentation.packages.sprvsc recoveredValue18 = new com.spire.presentation.packages.sprvsc((com.spire.presentation.packages.sprsc)(arg0), (com.spire.presentation.packages.sprlc)(arg3), (byte[])(recoveredValue14), (int)(recoveredValue15), (int)((((com.spire.presentation.packages.sprlc)(arg3)).spr_u2522__uFEFF__u2014_())));
         com.spire.presentation.packages.sprvsc recoveredValue19 = recoveredValue18;
         int recoveredValue20 = ((com.spire.presentation.packages.sprlc)(arg3)).spr_u2522__uFEFF__u2014_();
         int recoveredValue21 = (recoveredValue15 + recoveredValue20);
         int recoveredValue22 = recoveredValue21;
         com.spire.presentation.packages.sprvsc recoveredValue25 = new com.spire.presentation.packages.sprvsc((com.spire.presentation.packages.sprsc)(arg0), (com.spire.presentation.packages.sprlc)(arg4), (byte[])(recoveredValue14), (int)(recoveredValue22), (int)((((com.spire.presentation.packages.sprlc)(arg4)).spr_u2522__uFEFF__u2014_())));
         com.spire.presentation.packages.sprvsc recoveredValue26 = recoveredValue25;
         int recoveredValue27 = ((com.spire.presentation.packages.sprlc)(arg4)).spr_u2522__uFEFF__u2014_();
         int recoveredValue28 = (recoveredValue22 + recoveredValue27);
         int recoveredValue29 = recoveredValue28;
         com.spire.presentation.packages.sprnld recoveredValue31 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue14), (int)(recoveredValue29), (int)(arg5));
         com.spire.presentation.packages.sprnld recoveredValue32 = recoveredValue31;
         int recoveredValue33 = (recoveredValue29 + arg5);
         int recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprnld recoveredValue36 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue14), (int)(recoveredValue34), (int)(arg5));
         com.spire.presentation.packages.sprnld recoveredValue37 = recoveredValue36;
         int recoveredValue38 = (recoveredValue34 + arg5);
         int recoveredValue39 = recoveredValue38;
         boolean recoveredValue40 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2026_;
         if ((recoveredValue40 ? 1 : 0) == 0) {
            int recoveredValue41 = ((com.spire.presentation.packages.sprff)(arg1)).spr_u257C_();
            int recoveredValue42 = (recoveredValue39 + recoveredValue41);
            byte[] recoveredValue43 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue14), (int)(recoveredValue39), (int)(recoveredValue42));
            byte[] recoveredValue44 = recoveredValue43;
            int recoveredValue45 = ((com.spire.presentation.packages.sprff)(arg1)).spr_u257C_();
            int recoveredValue46 = (recoveredValue39 + recoveredValue45);
            int recoveredValue47 = recoveredValue46;
            int recoveredValue48 = ((com.spire.presentation.packages.sprff)(arg2)).spr_u257C_();
            int recoveredValue49 = (recoveredValue46 + recoveredValue48);
            byte[] recoveredValue50 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue14), (int)(recoveredValue46), (int)(recoveredValue49));
            byte[] recoveredValue51 = recoveredValue50;
            int recoveredValue52 = ((com.spire.presentation.packages.sprff)(arg2)).spr_u257C_();
            int recoveredValue53 = (recoveredValue47 + recoveredValue52);
            int recoveredValue54 = recoveredValue53;
            if (!(recoveredValue53 == recoveredValue11)) {
               com.spire.presentation.packages.spryad recoveredValue56 = new com.spire.presentation.packages.spryad((short)((short)(80)));
               throw recoveredValue56;
            }
            boolean recoveredValue57 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u250F__uFEFF__u2014_();
            if ((recoveredValue57 ? 1 : 0) == 0) {
               this.spr_u2031_ = recoveredValue19;
               this.spr_u201C_ = recoveredValue26;
               this.spr_u2020_ = arg1;
               this.spr_u00B6_ = arg2;
               com.spire.presentation.packages.sprnjd recoveredValue59 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue32), (byte[])(recoveredValue44));
               com.spire.presentation.packages.sprnjd recoveredValue60 = recoveredValue59;
               com.spire.presentation.packages.sprnjd recoveredValue62 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue37), (byte[])(recoveredValue51));
               com.spire.presentation.packages.sprnjd recoveredValue63 = recoveredValue62;
               com.spire.presentation.packages.sprff recoveredValue64 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprff)(recoveredValue64)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue60));
               com.spire.presentation.packages.sprff recoveredValue65 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprff)(recoveredValue65)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue63));
               return;
            } else {
               this.spr_u2031_ = recoveredValue26;
               this.spr_u201C_ = recoveredValue19;
               this.spr_u2020_ = arg2;
               this.spr_u00B6_ = arg1;
               com.spire.presentation.packages.sprnjd recoveredValue67 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue37), (byte[])(recoveredValue51));
               com.spire.presentation.packages.sprnjd recoveredValue68 = recoveredValue67;
               com.spire.presentation.packages.sprnjd recoveredValue70 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue32), (byte[])(recoveredValue44));
               com.spire.presentation.packages.sprnjd recoveredValue71 = recoveredValue70;
               com.spire.presentation.packages.sprff recoveredValue72 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprff)(recoveredValue72)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue68));
               com.spire.presentation.packages.sprff recoveredValue73 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprff)(recoveredValue73)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue71));
               return;
            }
         } else {
            int recoveredValue74 = ((com.spire.presentation.packages.sprff)(arg1)).spr_u257C_();
            byte[] recoveredValue75 = new byte[recoveredValue74];
            byte[] recoveredValue76 = recoveredValue75;
            int recoveredValue77 = ((com.spire.presentation.packages.sprff)(arg2)).spr_u257C_();
            byte[] recoveredValue78 = new byte[recoveredValue77];
            byte[] recoveredValue79 = recoveredValue78;
            if (!(recoveredValue39 == recoveredValue11)) {
               com.spire.presentation.packages.spryad recoveredValue81 = new com.spire.presentation.packages.spryad((short)((short)(80)));
               throw recoveredValue81;
            }
            boolean recoveredValue82 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u250F__uFEFF__u2014_();
            if ((recoveredValue82 ? 1 : 0) == 0) {
               this.spr_u2031_ = recoveredValue19;
               this.spr_u201C_ = recoveredValue26;
               this.spr_u2020_ = arg1;
               this.spr_u00B6_ = arg2;
               com.spire.presentation.packages.sprnjd recoveredValue84 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue32), (byte[])(recoveredValue76));
               com.spire.presentation.packages.sprnjd recoveredValue85 = recoveredValue84;
               com.spire.presentation.packages.sprnjd recoveredValue87 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue37), (byte[])(recoveredValue79));
               com.spire.presentation.packages.sprnjd recoveredValue88 = recoveredValue87;
               com.spire.presentation.packages.sprff recoveredValue89 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprff)(recoveredValue89)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue85));
               com.spire.presentation.packages.sprff recoveredValue90 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprff)(recoveredValue90)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue88));
               return;
            } else {
               this.spr_u2031_ = recoveredValue26;
               this.spr_u201C_ = recoveredValue19;
               this.spr_u2020_ = arg2;
               this.spr_u00B6_ = arg1;
               com.spire.presentation.packages.sprnjd recoveredValue92 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue37), (byte[])(recoveredValue79));
               com.spire.presentation.packages.sprnjd recoveredValue93 = recoveredValue92;
               com.spire.presentation.packages.sprnjd recoveredValue95 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue32), (byte[])(recoveredValue76));
               com.spire.presentation.packages.sprnjd recoveredValue96 = recoveredValue95;
               com.spire.presentation.packages.sprff recoveredValue97 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprff)(recoveredValue97)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue93));
               com.spire.presentation.packages.sprff recoveredValue98 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprff)(recoveredValue98)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue96));
               return;
            }
         }
      } else {
         int recoveredValue99 = ((com.spire.presentation.packages.sprff)(arg1)).spr_u257C_();
         int recoveredValue100 = ((com.spire.presentation.packages.sprff)(arg2)).spr_u257C_();
         int recoveredValue101 = (recoveredValue99 + recoveredValue100);
         int recoveredValue102 = (recoveredValue11 + recoveredValue101);
         int recoveredValue103 = recoveredValue102;
         byte[] recoveredValue104 = com.spire.presentation.packages.sprzsc.spr_u257A__u2023_((com.spire.presentation.packages.sprsc)(arg0), (int)(recoveredValue103));
         byte[] recoveredValue105 = recoveredValue104;
         int recoveredValue106 = 0;
         com.spire.presentation.packages.sprvsc recoveredValue109 = new com.spire.presentation.packages.sprvsc((com.spire.presentation.packages.sprsc)(arg0), (com.spire.presentation.packages.sprlc)(arg3), (byte[])(recoveredValue105), (int)(recoveredValue106), (int)((((com.spire.presentation.packages.sprlc)(arg3)).spr_u2522__uFEFF__u2014_())));
         com.spire.presentation.packages.sprvsc recoveredValue110 = recoveredValue109;
         int recoveredValue111 = ((com.spire.presentation.packages.sprlc)(arg3)).spr_u2522__uFEFF__u2014_();
         int recoveredValue112 = (recoveredValue106 + recoveredValue111);
         int recoveredValue113 = recoveredValue112;
         com.spire.presentation.packages.sprvsc recoveredValue116 = new com.spire.presentation.packages.sprvsc((com.spire.presentation.packages.sprsc)(arg0), (com.spire.presentation.packages.sprlc)(arg4), (byte[])(recoveredValue105), (int)(recoveredValue113), (int)((((com.spire.presentation.packages.sprlc)(arg4)).spr_u2522__uFEFF__u2014_())));
         com.spire.presentation.packages.sprvsc recoveredValue117 = recoveredValue116;
         int recoveredValue118 = ((com.spire.presentation.packages.sprlc)(arg4)).spr_u2522__uFEFF__u2014_();
         int recoveredValue119 = (recoveredValue113 + recoveredValue118);
         int recoveredValue120 = recoveredValue119;
         com.spire.presentation.packages.sprnld recoveredValue122 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue105), (int)(recoveredValue120), (int)(arg5));
         com.spire.presentation.packages.sprnld recoveredValue123 = recoveredValue122;
         int recoveredValue124 = (recoveredValue120 + arg5);
         int recoveredValue125 = recoveredValue124;
         com.spire.presentation.packages.sprnld recoveredValue127 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue105), (int)(recoveredValue125), (int)(arg5));
         com.spire.presentation.packages.sprnld recoveredValue128 = recoveredValue127;
         int recoveredValue129 = (recoveredValue125 + arg5);
         int recoveredValue130 = recoveredValue129;
         boolean recoveredValue131 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2026_;
         if ((recoveredValue131 ? 1 : 0) == 0) {
            int recoveredValue132 = ((com.spire.presentation.packages.sprff)(arg1)).spr_u257C_();
            int recoveredValue133 = (recoveredValue130 + recoveredValue132);
            byte[] recoveredValue134 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue105), (int)(recoveredValue130), (int)(recoveredValue133));
            byte[] recoveredValue135 = recoveredValue134;
            int recoveredValue136 = ((com.spire.presentation.packages.sprff)(arg1)).spr_u257C_();
            int recoveredValue137 = (recoveredValue130 + recoveredValue136);
            int recoveredValue138 = recoveredValue137;
            int recoveredValue139 = ((com.spire.presentation.packages.sprff)(arg2)).spr_u257C_();
            int recoveredValue140 = (recoveredValue137 + recoveredValue139);
            byte[] recoveredValue141 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue105), (int)(recoveredValue137), (int)(recoveredValue140));
            byte[] recoveredValue142 = recoveredValue141;
            int recoveredValue143 = ((com.spire.presentation.packages.sprff)(arg2)).spr_u257C_();
            int recoveredValue144 = (recoveredValue138 + recoveredValue143);
            int recoveredValue145 = recoveredValue144;
            if (!(recoveredValue144 == recoveredValue103)) {
               com.spire.presentation.packages.spryad recoveredValue147 = new com.spire.presentation.packages.spryad((short)((short)(80)));
               throw recoveredValue147;
            }
            boolean recoveredValue148 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u250F__uFEFF__u2014_();
            if ((recoveredValue148 ? 1 : 0) == 0) {
               this.spr_u2031_ = recoveredValue110;
               this.spr_u201C_ = recoveredValue117;
               this.spr_u2020_ = arg1;
               this.spr_u00B6_ = arg2;
               com.spire.presentation.packages.sprnjd recoveredValue150 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue123), (byte[])(recoveredValue135));
               com.spire.presentation.packages.sprnjd recoveredValue151 = recoveredValue150;
               com.spire.presentation.packages.sprnjd recoveredValue153 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue128), (byte[])(recoveredValue142));
               com.spire.presentation.packages.sprnjd recoveredValue154 = recoveredValue153;
               com.spire.presentation.packages.sprff recoveredValue155 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprff)(recoveredValue155)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue151));
               com.spire.presentation.packages.sprff recoveredValue156 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprff)(recoveredValue156)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue154));
               return;
            } else {
               this.spr_u2031_ = recoveredValue117;
               this.spr_u201C_ = recoveredValue110;
               this.spr_u2020_ = arg2;
               this.spr_u00B6_ = arg1;
               com.spire.presentation.packages.sprnjd recoveredValue158 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue128), (byte[])(recoveredValue142));
               com.spire.presentation.packages.sprnjd recoveredValue159 = recoveredValue158;
               com.spire.presentation.packages.sprnjd recoveredValue161 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue123), (byte[])(recoveredValue135));
               com.spire.presentation.packages.sprnjd recoveredValue162 = recoveredValue161;
               com.spire.presentation.packages.sprff recoveredValue163 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprff)(recoveredValue163)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue159));
               com.spire.presentation.packages.sprff recoveredValue164 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprff)(recoveredValue164)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue162));
               return;
            }
         } else {
            int recoveredValue165 = ((com.spire.presentation.packages.sprff)(arg1)).spr_u257C_();
            byte[] recoveredValue166 = new byte[recoveredValue165];
            byte[] recoveredValue167 = recoveredValue166;
            int recoveredValue168 = ((com.spire.presentation.packages.sprff)(arg2)).spr_u257C_();
            byte[] recoveredValue169 = new byte[recoveredValue168];
            byte[] recoveredValue170 = recoveredValue169;
            if (!(recoveredValue130 == recoveredValue103)) {
               com.spire.presentation.packages.spryad recoveredValue172 = new com.spire.presentation.packages.spryad((short)((short)(80)));
               throw recoveredValue172;
            }
            boolean recoveredValue173 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u250F__uFEFF__u2014_();
            if ((recoveredValue173 ? 1 : 0) == 0) {
               this.spr_u2031_ = recoveredValue110;
               this.spr_u201C_ = recoveredValue117;
               this.spr_u2020_ = arg1;
               this.spr_u00B6_ = arg2;
               com.spire.presentation.packages.sprnjd recoveredValue175 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue123), (byte[])(recoveredValue167));
               com.spire.presentation.packages.sprnjd recoveredValue176 = recoveredValue175;
               com.spire.presentation.packages.sprnjd recoveredValue178 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue128), (byte[])(recoveredValue170));
               com.spire.presentation.packages.sprnjd recoveredValue179 = recoveredValue178;
               com.spire.presentation.packages.sprff recoveredValue180 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprff)(recoveredValue180)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue176));
               com.spire.presentation.packages.sprff recoveredValue181 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprff)(recoveredValue181)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue179));
               return;
            } else {
               this.spr_u2031_ = recoveredValue117;
               this.spr_u201C_ = recoveredValue110;
               this.spr_u2020_ = arg2;
               this.spr_u00B6_ = arg1;
               com.spire.presentation.packages.sprnjd recoveredValue183 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue128), (byte[])(recoveredValue170));
               com.spire.presentation.packages.sprnjd recoveredValue184 = recoveredValue183;
               com.spire.presentation.packages.sprnjd recoveredValue186 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue123), (byte[])(recoveredValue167));
               com.spire.presentation.packages.sprnjd recoveredValue187 = recoveredValue186;
               com.spire.presentation.packages.sprff recoveredValue188 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprff)(recoveredValue188)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue184));
               com.spire.presentation.packages.sprff recoveredValue189 = ((com.spire.presentation.packages.sprzxc)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprff)(recoveredValue189)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue187));
               return;
            }
         }
      }
   }


   public int spr_u2504__u2023_/* $VF was: spr┄‣ */(byte[] abyte, int i, int j, int k, int l) {
      int i1 = i + j;
      byte b0;
      int j1 = ((b0 = abyte[i1 - 1]) & 255) + 1;
      int k1 = 0;
      byte b1 = 0;
      sprzxc sprzxc;
      if ((!sprzsc.spr_u25A9__u2023_/* $VF was: spr▩‣ */(this.spr_u2018_) || j1 <= k) && l + j1 <= j) {
         int l1 = i1 - j1;

         do {
            int k2 = abyte[l1] ^ b0;
            l1++;
            b1 = (byte)(b1 | k2);
         } while (l1 < i1);

         k1 = j1;
         if (b1 != 0) {
            j1 = 0;
         }

         sprzxc = this;
      } else {
         j1 = 0;
         sprzxc = this;
      }

      byte[] abyte1 = sprzxc.spr_u201D_;

      for (int i2 = k1; i2 < 256; i2 = k1) {
         int j2 = abyte1[k1] ^ b0;
         k1++;
         b1 = (byte)(b1 | j2);
      }

      abyte1[0] ^= b1;
      return j1;
   }

   @Override
   public int spr_u2535__uFEFF__u2014_/* $VF was: spr┵﻿— */(int i) {
      int j = this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */();
      int k = this.spr_u2031_.spr_u252F__u2013_/* $VF was: spr┯– */();
      int l = i;
      if (this.spr_u2026_) {
         l -= j;
      }

      if (this.spr_u203C_) {
         int i1;
         int k1 = i1 = l - k;
         l = k1 - k1 % j;
      } else {
         int j1;
         l = (j1 = l - l % j) - k;
      }

      return l - 1;
   }

   public int spr_u2551__u2023_/* $VF was: spr║‣ */(SecureRandom securerandom, int i) {
      return Math.min(this.spr_u2522__uFE3B_/* $VF was: spr┢︻ */(securerandom.nextInt()), i);
   }

   @Override
   public byte[] spr_u2122__uFEFF__u2014_/* $VF was: spr™﻿— */(long i, short j, byte[] abyte, int k, int l) throws IOException {
      int i1 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */();
      int j1 = this.spr_u201C_.spr_u252F__u2013_/* $VF was: spr┯– */();
      int k1 = i1;
      sprzxc sprzxc;
      if (this.spr_u203C_) {
         k1 += j1;
         sprzxc = this;
      } else {
         k1 = Math.max(k1, j1 + 1);
         sprzxc = this;
      }

      if (sprzxc.spr_u2026_) {
         k1 += i1;
      }

      if (l < k1) {
         throw new spryad((short)50);
      }

      int l1 = l;
      if (this.spr_u203C_) {
         l1 -= j1;
      }

      if (l1 % i1 != 0) {
         throw new spryad((short)21);
      }

      if (this.spr_u203C_) {
         int i2 = k + l;
         byte[] abyte1 = sprzra.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i2 - j1, i2);
         boolean flag = !sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u201C_.spr_u2449__u2023_/* $VF was: spr⑉‣ */(i, (short)j, abyte, k, l - j1), abyte1);
         if (flag) {
            throw new spryad((short)20);
         }
      }

      if (this.spr_u2026_) {
         boolean flag2 = false;
         this.spr_u00B6_.spr_u2510_/* $VF was: spr┐ */(false, new sprnjd(null, abyte, k, i1));
         k += i1;
         l1 -= i1;
      }

      int k2;
      for (int j3 = k2 = 0; j3 < l1; j3 = k2) {
         this.spr_u00B6_.spr_u2543_/* $VF was: spr╃ */(abyte, k + k2, abyte, k + k2);
         k2 += i1;
      }

      k2 = this.spr_u2504__u2023_/* $VF was: spr┄‣ */(abyte, k, l1, i1, this.spr_u203C_ ? 0 : j1);
      int l2 = l1 - k2;
      if (!this.spr_u203C_) {
         int j2 = l2 -= j1;
         int i3 = k + j2;
         byte[] abyte2 = sprzra.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i3, i3 + j1);
         boolean flag1 = !sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u201C_.spr_u2019__u2023_/* $VF was: spr’‣ */(i, (short)j, abyte, k, j2, l1 - j1, this.spr_u201D_), abyte2);
         if (flag1 || k2 == 0) {
            throw new spryad((short)20);
         }
      }

      return sprzra.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, k, k + l2);
   }
}
