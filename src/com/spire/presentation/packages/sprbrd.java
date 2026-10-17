package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprbrd implements sprvn {
   private char[] spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private SecureRandom spr_u203C_;
   private sprije spr_u201D_;
   private sprtzd spr_u2031_;

   public sprbrd(sprtzd sprtzd, char[] achar) {
      this(sprtzd, achar, spr_u251D_/* $VF was: spr┝ */(sprtzd), (Integer)sprivd.spr_u2031_.get(sprtzd));
   }

   @Override
   public sprnue spr_u2595__uFEFF__u2014_/* $VF was: spr▕﻿— */(spreya spreya) throws sprlqd {
      byte[] abyte5 = new byte[this.spr_u2018_];
      boolean flag1 = true;
      byte[] abyte = abyte5;
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new SecureRandom();
      }

      this.spr_u203C_.nextBytes(abyte);
      if (this.spr_u201D_ == null) {
         byte[] abyte4 = new byte[20];
         boolean flag = true;
         byte[] abyte1 = abyte4;
         this.spr_u203C_.nextBytes(abyte1);
         this.spr_u201D_ = new sprije(sprm.spr_u2510_, new sprkee(abyte1, 1024));
      }

      byte[] abyte2 = this.spr_u2528__uFEFF__u2014_/* $VF was: spr┨﻿— */(sprerd.spr_u21A0__u21A0_/* $VF was: spr↠↠ */(this.spr_u2020_, this.spr_u201C_), this.spr_u201D_, this.spr_u2026_);
      byte[] abyte3 = this.spr_u251C__u21A0_/* $VF was: spr├↠ */(new sprije(this.spr_u2031_, new sprlqe(abyte)), abyte2, spreya);
      sprlqe sprlqe = new sprlqe(abyte3);
      sprlre sprlrex;
      sprlre sprlrex__local40_14 = sprlrex = new sprlre();
      sprlrex__local40_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex__local40_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(abyte));
      sprije sprije = new sprije(sprm.spr_u233C_, new sprpse(sprlrex__local40_14));
      return new sprnue(new sprdqe(this.spr_u201D_, sprije, sprlqe));
   }

   public sprbrd(sprtzd sprtzd, char[] achar, int i, int j) {
      this.spr_u201C_ = achar;
      this.spr_u2020_ = 1;
      this.spr_u2031_ = sprtzd;
      this.spr_u2026_ = i;
      this.spr_u2018_ = j;
   }

   public sprbrd spr_u2533__u21A1_/* $VF was: spr┳↡ */(int i) {
      this.spr_u2020_ = i;
      return this;
   }

   public abstract byte[] spr_u251C__u21A0_/* $VF was: spr├↠ */(sprije sprije, byte[] abyte, spreya spreya) throws sprlqd;

   public sprbrd spr_u3004__u21A1_/* $VF was: spr〄↡ */(byte[] abyte, int i) {
      this.spr_u201D_ = new sprije(sprm.spr_u2510_, new sprkee(abyte, i));
      return this;
   }

   public sprbrd spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u203C_ = securerandom;
      return this;
   }

   public abstract byte[] spr_u2528__uFEFF__u2014_/* $VF was: spr┨﻿— */(byte[] abyte, sprije sprije, int i) throws sprlqd;


    private static  int spr_u251D_(sprtzd arg0) {
        Integer n = (Integer)sprivd.spr_u203C_.get(arg0);
        if (n == null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprbgp.spr_u2156__u201C_("/#\",#6l$%,(b''5b?+6'l$#0l# %#0%6$/vb")).append(arg0).toString());
        }
        return n;
    }
}
