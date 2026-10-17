package com.spire.presentation.packages;

import com.spire.presentation.ShapeAlignmentEnum;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprmld implements sprtn {
   private boolean spr_u201C_;
   private boolean spr_u2018_;
   private sprfld spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(1L);
   private SecureRandom spr_u203C_;
   private boolean spr_u201D_;
   private sprib spr_u2031_;

   public sprt spr_u2103__uFE3B_/* $VF was: spr℃︻ */(byte[] abyte, int i) {
      return this.spr_u2504__uFEFF__u2014_/* $VF was: spr┄﻿— */(abyte, 0, abyte.length, i);
   }

   public spreb spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprelb();
   }

   public sprmld(sprib sprib, SecureRandom securerandom) {
      this.spr_u2031_ = sprib;
      this.spr_u203C_ = securerandom;
      this.spr_u2018_ = false;
      this.spr_u201C_ = false;
      this.spr_u201D_ = false;
   }

   @Override
   public sprt spr_u2504__uFEFF__u2014_/* $VF was: spr┄﻿— */(byte[] abyte, int i, int j, int k) throws IllegalArgumentException {
      if (!(this.spr_u2020_ instanceof spreed)) {
         throw new IllegalArgumentException(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("g3^7V5Ra\\$NaE$F4^3R%\u0017'X3\u0017$Y\"E8G5^.Y"));
      }

      spreed spreed;
      sprqid sprqid = (spreed = (spreed)this.spr_u2020_).spr_u25D1_/* $VF was: spr◑ */();
      sprpib sprpib = sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      BigInteger biginteger = sprqid.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      BigInteger biginteger1 = sprqid.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
      byte[] abyte5 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte5;
      System.arraycopy(abyte, i, abyte1, 0, j);
      sprrlb sprrlb = sprpib.spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(abyte1);
      if (this.spr_u2018_ || this.spr_u201C_) {
         sprrlb = sprrlb.spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger1);
      }

      BigInteger biginteger2 = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      if (this.spr_u2018_) {
         biginteger2 = biginteger2.multiply(biginteger1.modInverse(biginteger)).mod(biginteger);
      }

      byte[] abyte2 = sprrlb.spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger2).spr_u253D__u203C_/* $VF was: spr┽‼ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2018_/* $VF was: spr‘ */();
      byte[] abyte3 = this.spr_u201D_ ? sprzra.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte1, abyte2) : abyte2;
      this.spr_u2031_.spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(new sprxed(abyte3, null));
      byte[] abyte6 = new byte[k];
      boolean flag1 = true;
      byte[] abyte4 = abyte6;
      this.spr_u2031_.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte4, 0, abyte4.length);
      return new sprnld(abyte4);
   }

   public sprt spr_u25CF__uFE3B_/* $VF was: spr●︻ */(byte[] abyte, int i) {
      return this.spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(abyte, 0, i);
   }

   public sprmld(sprib sprib, SecureRandom securerandom, boolean i, boolean j, boolean k) {
      this.spr_u2031_ = sprib;
      this.spr_u203C_ = securerandom;
      this.spr_u2018_ = (boolean)i;
      this.spr_u201C_ = (boolean)j;
      this.spr_u201D_ = (boolean)k;
   }

   @Override
   public sprt spr_u253A__uFEFF__u2014_/* $VF was: spr┺﻿— */(byte[] abyte, int i, int j) throws IllegalArgumentException {
      if (!(this.spr_u2020_ instanceof sprwmd)) {
         throw new IllegalArgumentException(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("f~Tg_h\u0016`Sr\u0016ySzCbDnR+PdD+SeUyO{BbYe"));
      }

      sprwmd sprwmd;
      sprqid sprqid;
      sprqid sprqidx = sprqid = (sprwmd = (sprwmd)this.spr_u2020_).spr_u25D1_/* $VF was: spr◑ */();
      sprpib sprpib = sprqidx.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      BigInteger biginteger = sprqidx.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      BigInteger biginteger1 = sprqidx.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
      BigInteger biginteger2 = sprvpa.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u2026_, biginteger, this.spr_u203C_);
      BigInteger biginteger3 = this.spr_u2018_ ? biginteger2.multiply(biginteger1).mod(biginteger) : biginteger2;
      spreb spreb = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();
      sprrlb[] asprrlb1 = new sprrlb[2];
      boolean flag = true;
      asprrlb1[0] = spreb.spr_u253C_/* $VF was: spr┼ */(sprqid.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger2);
      asprrlb1[1] = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger3);
      sprrlb[] asprrlb = asprrlb1;
      sprpib.spr_u222B__u203C_/* $VF was: spr∫‼ */(asprrlb);
      sprrlb sprrlb = asprrlb[0];
      sprrlb sprrlbx = asprrlb[1];
      byte[] abyte1;
      System.arraycopy(abyte1 = sprrlb.spr_u2018_/* $VF was: spr‘ */(), 0, abyte, i, abyte1.length);
      byte[] abyte2 = sprrlbx.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2018_/* $VF was: spr‘ */();
      byte[] abyte3 = this.spr_u201D_ ? sprzra.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte1, abyte2) : abyte2;
      this.spr_u2031_.spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(new sprxed(abyte3, null));
      byte[] abyte5 = new byte[j];
      boolean flag1 = true;
      byte[] abyte4 = abyte5;
      this.spr_u2031_.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte4, 0, abyte4.length);
      return new sprnld(abyte4);
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) throws IllegalArgumentException {
      if (!(sprt instanceof sprfld)) {
         throw new IllegalArgumentException(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0002\u0017*R8\u00173R0B(E$S"));
      }

      this.spr_u2020_ = (sprfld)sprt;
   }
}
