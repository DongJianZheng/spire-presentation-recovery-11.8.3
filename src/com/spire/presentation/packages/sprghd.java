package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprghd {
   private boolean spr_u2020_;
   private SecureRandom spr_u2026_;
   private sprzdd spr_u203C_;
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private String spr_u2031_ = null;

   public SecureRandom spr_u2539__uFE34_/* $VF was: spr┹︴ */(boolean i, SecureRandom securerandom) {
      if (!i) {
         return null;
      } else {
         return securerandom != null ? securerandom : new SecureRandom();
      }
   }

   public void spr_u2500__u06E9_/* $VF was: spr─۩ */(boolean i, sprt sprt, String s) {
      this.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      this.spr_u2031_ = s;
   }

   public int spr_u2502_/* $VF was: spr│ */() {
      int i = this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength();
      return this.spr_u2020_ ? (i + 7) / 8 : (i + 7) / 8 - 1;
   }

   public BigInteger spr_u2592__uFE3B_/* $VF was: spr▒︻ */(byte[] abyte, int i, int j) {
      if (j > this.spr_u2507_/* $VF was: spr┇ */() + 1) {
         throw new sprjkd(sprloia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"i;r?'?h$''f9`.'-h9'\bu*j.ukT#h>wkd\"w#b9)"));
      }

      if (j == this.spr_u2507_/* $VF was: spr┇ */() + 1 && this.spr_u2020_) {
         throw new sprjkd(sprzbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dj]qY$YkB$Ae_cH$Kk_$nvLiHv\rWEkXt\rgDtEa_*"));
      }

      byte[] abyte1;
      if (i == 0 && j == abyte.length) {
         abyte1 = abyte;
      } else {
         byte[] abyte2 = new byte[j];
         boolean flag = true;
         abyte1 = abyte2;
         System.arraycopy(abyte, i, abyte1, 0, j);
      }

      BigInteger biginteger;
      if ((biginteger = new BigInteger(1, abyte1)).compareTo(this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */()) >= 0) {
         throw new sprjkd(sprloia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"i;r?'?h$''f9`.'-h9'\bu*j.ukT#h>wkd\"w#b9)"));
      } else {
         return biginteger;
      }
   }

   public BigInteger spr_u00B6__u06E9_/* $VF was: spr¶۩ */(sprpfd sprpfd) throws sprmid {
      Object object = null;
      if (this.spr_u203C_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */() && !this.spr_u2020_ && this.spr_u203C_ instanceof sprbld) {
         sprbld sprbldx;
         sprbld sprbldx__local62_17 = sprbldx = (sprbld)this.spr_u203C_;
         BigInteger biginteger = sprbldx__local62_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */();
         sprlc sprlc = sprbldx__local62_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2507__u2046_/* $VF was: spr┇⁆ */();
         byte[] abyte = sprpfd.spr_u2530__u06E9_/* $VF was: spr┰۩ */().toByteArray();
         sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         byte[] abyte1 = sprpfd.spr_u251F__u06E9_/* $VF was: spr┟۩ */().toByteArray();
         sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         byte[] abyte2 = sprpfd.spr_u253C__u00A9_/* $VF was: spr┼© */().toByteArray();
         sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         if (this.spr_u2031_ != null) {
            byte[] abyte3 = this.spr_u2031_.getBytes();
            sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
         }

         byte[] abyte5 = new byte[sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag = true;
         byte[] abyte4 = abyte5;
         sprlc.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
         BigInteger biginteger1 = new BigInteger(1, abyte4);
         BigInteger biginteger2 = sprpfd.spr_u203C_
            .modPow(sprbldx__local62_17.spr_u25A2__uFE3B_/* $VF was: spr▢︻ */().add(sprbldx__local62_17.spr_u2528__uFE3C_/* $VF was: spr┨︼ */().multiply(biginteger1)), biginteger)
            .multiply(sprpfd.spr_u2031_.modPow(sprbldx__local62_17.spr_u252B__uFE3C_/* $VF was: spr┫︼ */().add(sprbldx__local62_17.spr_u2584__uFE3B_/* $VF was: spr▄︻ */().multiply(biginteger1)), biginteger))
            .mod(biginteger);
         if (sprpfd.spr_u201D_.equals(biginteger2)) {
            return sprpfd.spr_u2026_.multiply(sprpfd.spr_u203C_.modPow(sprbldx__local62_17.spr_u253E__uFE3C_/* $VF was: spr┾︼ */(), biginteger).modInverse(biginteger)).mod(biginteger);
         } else {
            throw new sprmid(sprzbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("WBv_}\u0001$YlLp\rgDtEa_pH|Y$Dw\rjBp\rgBv_aNp"));
         }
      } else {
         return (BigInteger)object;
      }
   }

   public int spr_u2507_/* $VF was: spr┇ */() {
      int i = this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength();
      return this.spr_u2020_ ? (i + 7) / 8 - 1 : (i + 7) / 8;
   }

   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      SecureRandom securerandom = null;
      sprghd sprghd;
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         this.spr_u203C_ = (sprzdd)spraed.spr_u25D1_/* $VF was: spr◑ */();
         securerandom = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         sprghd = this;
      } else {
         this.spr_u203C_ = (sprzdd)sprt;
         sprghd = this;
      }

      sprghd.spr_u2026_ = this.spr_u2539__uFE34_/* $VF was: spr┹︴ */((boolean)i, securerandom);
      this.spr_u2020_ = (boolean)i;
   }

   public byte[] spr_u322E__u20DE__uFE3C_/* $VF was: spr㈮⃞︼ */(BigInteger biginteger) {
      byte[] abyte = biginteger.toByteArray();
      if (!this.spr_u2020_) {
         if (abyte[0] == 0 && abyte.length > this.spr_u2502_/* $VF was: spr│ */()) {
            byte[] abyte4 = new byte[abyte.length - 1];
            boolean flag = true;
            byte[] abyte2 = abyte4;
            System.arraycopy(abyte, 1, abyte2, 0, abyte2.length);
            return abyte2;
         }

         if (abyte.length < this.spr_u2502_/* $VF was: spr│ */()) {
            byte[] abyte6 = new byte[this.spr_u2502_/* $VF was: spr│ */()];
            boolean flag2 = true;
            byte[] abyte1 = abyte6;
            System.arraycopy(abyte, 0, abyte1, abyte1.length - abyte.length, abyte.length);
            return abyte1;
         }
      } else if (abyte[0] == 0) {
         byte[] abyte5 = new byte[abyte.length - 1];
         boolean flag1 = true;
         byte[] abyte3 = abyte5;
         System.arraycopy(abyte, 1, abyte3, 0, abyte3.length);
         return abyte3;
      }

      return abyte;
   }

   public sprpfd spr_u2242__u06E9_/* $VF was: spr≂۩ */(BigInteger biginteger) {
      sprpfd sprpfd = null;
      if (!this.spr_u203C_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */() && this.spr_u2020_ && this.spr_u203C_ instanceof sprijd) {
         sprijd sprijdx;
         sprijd sprijdx__local150_17 = sprijdx = (sprijd)this.spr_u203C_;
         BigInteger biginteger1 = sprijdx__local150_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */();
         BigInteger biginteger2 = sprijdx__local150_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2120__u203C_/* $VF was: spr℠‼ */();
         BigInteger biginteger3 = sprijdx__local150_17.spr_u25D1_/* $VF was: spr◑ */().spr_u25A1__u203C_/* $VF was: spr□‼ */();
         BigInteger biginteger4 = sprijdx__local150_17.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
         if (!this.spr_u258D__u06E9_/* $VF was: spr▍۩ */(biginteger, biginteger1)) {
            return sprpfd;
         }

         BigInteger biginteger5 = this.spr_u2523__uFE3C_/* $VF was: spr┣︼ */(biginteger1, this.spr_u2026_);
         BigInteger biginteger6 = biginteger2.modPow(biginteger5, biginteger1);
         BigInteger biginteger7 = biginteger3.modPow(biginteger5, biginteger1);
         BigInteger biginteger9 = biginteger4.modPow(biginteger5, biginteger1).multiply(biginteger).mod(biginteger1);
         sprlc sprlc = sprijdx__local150_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2507__u2046_/* $VF was: spr┇⁆ */();
         byte[] abyte = biginteger6.toByteArray();
         sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         byte[] abyte1 = biginteger7.toByteArray();
         sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         byte[] abyte2 = biginteger9.toByteArray();
         sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         if (this.spr_u2031_ != null) {
            byte[] abyte3 = this.spr_u2031_.getBytes();
            sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
         }

         byte[] abyte5 = new byte[sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag = true;
         byte[] abyte4 = abyte5;
         sprlc.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
         BigInteger biginteger10 = new BigInteger(1, abyte4);
         BigInteger biginteger8 = sprijdx__local150_17.spr_u2532__u00AC_/* $VF was: spr┲¬ */()
            .modPow(biginteger5, biginteger1)
            .multiply(sprijdx__local150_17.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().modPow(biginteger5.multiply(biginteger10), biginteger1))
            .mod(biginteger1);
         sprpfd = new sprpfd(biginteger6, biginteger7, biginteger9, biginteger8);
      }

      return sprpfd;
   }

   private java.math.BigInteger spr_u2523__uFE3C_(java.math.BigInteger arg0, java.security.SecureRandom arg1) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprghd.spr_u201D_;
      java.math.BigInteger recoveredValue1 = com.spire.presentation.packages.sprghd.spr_u201D_;
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue1));
      java.math.BigInteger recoveredValue3 = com.spire.presentation.packages.sprvpa.spr_u2109__u201D_((java.math.BigInteger)(recoveredValue0), (java.math.BigInteger)(recoveredValue2), (java.security.SecureRandom)(arg1));
      return recoveredValue3;
   }

   private boolean spr_u258D__u06E9_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      int recoveredValue0 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(arg1));
      if (recoveredValue0 >= 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }
}
