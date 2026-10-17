package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprbil {
   private byte[] spr_u2020_ = null;
   private SecureRandom spr_u2026_;
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(1L);
   private boolean spr_u201D_;
   private sprprk spr_u2031_;

   public SecureRandom spr_u2539__uFE34_/* $VF was: spr┹︴ */(boolean i, SecureRandom securerandom) {
      return i ? sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom) : null;
   }

   public BigInteger spr_u2592__uFE3B_/* $VF was: spr▒︻ */(byte[] abyte, int i, int j) {
      if (j > this.spr_u2507_/* $VF was: spr┇ */() + 1) {
         throw new sprddl(
            sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0005\b\u001c\u0013\u0018F\u0018\t\u0003F\u0000\u0007\u001e\u0001\tF\n\t\u001eF/\u0014\r\u000b\t\u0014L5\u0004\t\u0019\u0016L\u0005\u0005\u0016\u0004\u0003\u001eH"
            )
         );
      }

      if (j == this.spr_u2507_/* $VF was: spr┇ */() + 1 && this.spr_u201D_) {
         throw new sprddl(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("?h&s\"&\"i9&:g$a3&0i$&\u0015t7k3tvU>i#vve?v>c$("));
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
      if ((biginteger = new BigInteger(1, abyte1)).compareTo(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */()) >= 0) {
         throw new sprddl(
            sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0005\b\u001c\u0013\u0018F\u0018\t\u0003F\u0000\u0007\u001e\u0001\tF\n\t\u001eF/\u0014\r\u000b\t\u0014L5\u0004\t\u0019\u0016L\u0005\u0005\u0016\u0004\u0003\u001eH"
            )
         );
      } else {
         return biginteger;
      }
   }

   public int spr_u2507_/* $VF was: spr┇ */() {
      int i = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength();
      return this.spr_u201D_ ? (i + 7) / 8 - 1 : (i + 7) / 8;
   }

   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      SecureRandom securerandom = null;
      sprbil sprbil;
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         this.spr_u2031_ = (sprprk)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
         securerandom = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         sprbil = this;
      } else {
         this.spr_u2031_ = (sprprk)sprbj;
         sprbil = this;
      }

      sprbil.spr_u2026_ = this.spr_u2539__uFE34_/* $VF was: spr┹︴ */((boolean)i, securerandom);
      this.spr_u201D_ = (boolean)i;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("E$g;c$U>i#v"),
            sprrkl.spr_u2446__u246B_/* $VF was: spr⑆⑫ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */()),
            this.spr_u2031_,
            sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)
         )
      );
   }

   public byte[] spr_u322E__u20DE__uFE3C_/* $VF was: spr㈮⃞︼ */(BigInteger biginteger) {
      byte[] abyte = biginteger.toByteArray();
      if (!this.spr_u201D_) {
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

   public sprall spr_u2242__u06E9_/* $VF was: spr≂۩ */(BigInteger biginteger) {
      sprall sprall = null;
      if (!this.spr_u2031_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */() && this.spr_u201D_ && this.spr_u2031_ instanceof sprbxk) {
         sprbxk sprbxkx;
         sprbxk sprbxkx__local115_17 = sprbxkx = (sprbxk)this.spr_u2031_;
         BigInteger biginteger1 = sprbxkx__local115_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */();
         BigInteger biginteger2 = sprbxkx__local115_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2120__u203C_/* $VF was: spr℠‼ */();
         BigInteger biginteger3 = sprbxkx__local115_17.spr_u25D1_/* $VF was: spr◑ */().spr_u25A1__u203C_/* $VF was: spr□‼ */();
         BigInteger biginteger4 = sprbxkx__local115_17.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
         if (!this.spr_u258D__u06E9_/* $VF was: spr▍۩ */(biginteger, biginteger1)) {
            return sprall;
         }

         BigInteger biginteger5 = this.spr_u2523__uFE3C_/* $VF was: spr┣︼ */(biginteger1, this.spr_u2026_);
         BigInteger biginteger6 = biginteger2.modPow(biginteger5, biginteger1);
         BigInteger biginteger7 = biginteger3.modPow(biginteger5, biginteger1);
         BigInteger biginteger9 = biginteger4.modPow(biginteger5, biginteger1).multiply(biginteger).mod(biginteger1);
         sprgf sprgf = sprbxkx__local115_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2507__u2046_/* $VF was: spr┇⁆ */();
         byte[] abyte = biginteger6.toByteArray();
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         byte[] abyte1 = biginteger7.toByteArray();
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         byte[] abyte2 = biginteger9.toByteArray();
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         if (this.spr_u2020_ != null) {
            byte[] abyte3 = this.spr_u2020_;
            sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
         }

         byte[] abyte5 = new byte[sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag = true;
         byte[] abyte4 = abyte5;
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
         BigInteger biginteger10 = new BigInteger(1, abyte4);
         BigInteger biginteger8 = sprbxkx__local115_17.spr_u2532__u00AC_/* $VF was: spr┲¬ */()
            .modPow(biginteger5, biginteger1)
            .multiply(sprbxkx__local115_17.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().modPow(biginteger5.multiply(biginteger10), biginteger1))
            .mod(biginteger1);
         sprall = new sprall(biginteger6, biginteger7, biginteger9, biginteger8);
      }

      return sprall;
   }

   public BigInteger spr_u2157__u2449_/* $VF was: spr⅗⑉ */(sprall sprall) throws sprfjl {
      Object object = null;
      if (this.spr_u2031_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */() && !this.spr_u201D_ && this.spr_u2031_ instanceof sprqtk) {
         sprqtk sprqtkx;
         sprqtk sprqtkx__local159_17 = sprqtkx = (sprqtk)this.spr_u2031_;
         BigInteger biginteger = sprqtkx__local159_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */();
         sprgf sprgf = sprqtkx__local159_17.spr_u25D1_/* $VF was: spr◑ */().spr_u2507__u2046_/* $VF was: spr┇⁆ */();
         byte[] abyte = sprall.spr_u2530__u06E9_/* $VF was: spr┰۩ */().toByteArray();
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         byte[] abyte1 = sprall.spr_u251F__u06E9_/* $VF was: spr┟۩ */().toByteArray();
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         byte[] abyte2 = sprall.spr_u253C__u00A9_/* $VF was: spr┼© */().toByteArray();
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         if (this.spr_u2020_ != null) {
            byte[] abyte3 = this.spr_u2020_;
            sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
         }

         byte[] abyte5 = new byte[sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag = true;
         byte[] abyte4 = abyte5;
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
         BigInteger biginteger1 = new BigInteger(1, abyte4);
         BigInteger biginteger2 = sprall.spr_u2031_
            .modPow(sprqtkx__local159_17.spr_u25A2__uFE3B_/* $VF was: spr▢︻ */().add(sprqtkx__local159_17.spr_u2528__uFE3C_/* $VF was: spr┨︼ */().multiply(biginteger1)), biginteger)
            .multiply(sprall.spr_u201D_.modPow(sprqtkx__local159_17.spr_u252B__uFE3C_/* $VF was: spr┫︼ */().add(sprqtkx__local159_17.spr_u2584__uFE3B_/* $VF was: spr▄︻ */().multiply(biginteger1)), biginteger))
            .mod(biginteger);
         if (sprall.spr_u203C_.equals(biginteger2)) {
            return sprall.spr_u2026_.multiply(sprall.spr_u2031_.modPow(sprqtkx__local159_17.spr_u253E__uFE3C_/* $VF was: spr┾︼ */(), biginteger).modInverse(biginteger)).mod(biginteger);
         } else {
            throw new sprfjl(
               sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "5\u0003\u0014\u001e\u001f@F\u0018\u000e\r\u0012L\u0005\u0005\u0016\u0004\u0003\u001e\u0012\t\u001e\u0018F\u0005\u0015L\b\u0003\u0012L\u0005\u0003\u0014\u001e\u0003\u000f\u0012"
               )
            );
         }
      } else {
         return (BigInteger)object;
      }
   }

   public void spr_u233E__u244A_/* $VF was: spr⌾⑊ */(boolean i, sprbj sprbj, String s) {
      this.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      this.spr_u2020_ = sprkoe.spr_u2026__u2021_/* $VF was: spr…‡ */(s);
   }

   public int spr_u2502_/* $VF was: spr│ */() {
      int i = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength();
      return this.spr_u201D_ ? (i + 7) / 8 : (i + 7) / 8 - 1;
   }

   private java.math.BigInteger spr_u2523__uFE3C_(java.math.BigInteger arg0, java.security.SecureRandom arg1) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprbil.spr_u203C_;
      java.math.BigInteger recoveredValue1 = com.spire.presentation.packages.sprbil.spr_u203C_;
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue1));
      java.math.BigInteger recoveredValue3 = com.spire.presentation.packages.sprhdf.spr_u2109__u201D_((java.math.BigInteger)(recoveredValue0), (java.math.BigInteger)(recoveredValue2), (java.security.SecureRandom)(arg1));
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
