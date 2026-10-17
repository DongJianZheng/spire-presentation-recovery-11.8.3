package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class spryzk implements sprxk {
   private boolean spr_u201C_;
   private static final BigInteger spr_u2018_ = BigInteger.valueOf(1L);
   private SecureRandom spr_u2020_;
   private sprjs spr_u2026_;
   private final int spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public spryzk(int i, sprjs sprjs, SecureRandom securerandom) {
      this.spr_u203C_ = i;
      this.spr_u2026_ = sprjs;
      this.spr_u2020_ = securerandom;
      this.spr_u201C_ = false;
      this.spr_u201D_ = false;
      this.spr_u2031_ = false;
   }

   public spryzk(int i, sprjs sprjs, SecureRandom securerandom, boolean j, boolean k, boolean l) {
      this.spr_u2026_ = sprjs;
      this.spr_u2020_ = securerandom;
      this.spr_u203C_ = i;
      this.spr_u201C_ = (boolean)j;
      spryzk spryzk;
      if (j) {
         spryzk = this;
         this.spr_u201D_ = false;
      } else {
         spryzk = this;
         this.spr_u201D_ = (boolean)k;
      }

      spryzk.spr_u2031_ = (boolean)l;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] spr_u25A7__u2447_/* $VF was: spr▧⑇ */(boolean i, sprjs sprjs, int j, byte[] abyte, byte[] abyte1) {
      byte[] abyte2 = abyte1;
      if (!i) {
         abyte2 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte1);
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte1, (byte)0);
      }

      byte[] abyte4;
      try {
         sprjs.spr_u2590__u2013_/* $VF was: spr▐– */(new sprook(abyte2, null));
         byte[] abyte5 = new byte[j];
         boolean flag = true;
         byte[] abyte3 = abyte5;
         sprjs.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte3, 0, abyte3.length);
         abyte4 = abyte3;
      } catch (Throwable throwable) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
         throw throwable;
      }

      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
      return abyte4;
   }

   @Override
   public sprki spr_u2247__u00AC_/* $VF was: spr≇¬ */(spryye spryye) {
      if (!(spryye instanceof sprmuk)) {
         throw new IllegalArgumentException(sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\\\u0017tRf\u0017mRnBvEzS"));
      }

      sprnzk sprnzk = (sprnzk)spryye;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("]!Q'K)}\u000f"),
            sprrkl.spr_u2587__u244A_/* $VF was: spr▇⑊ */(sprnzk.spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */()),
            spryye,
            spriil.spr_u201D_
         )
      );
      sprqxk sprqxkx;
      sprqxk sprqxkx__local83_14 = sprqxkx = sprnzk.spr_u25D1_/* $VF was: spr◑ */();
      sprgxh sprgxh = sprqxkx__local83_14.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      BigInteger biginteger = sprqxkx__local83_14.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      BigInteger biginteger1 = sprqxkx__local83_14.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
      BigInteger biginteger2 = sprhdf.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u2018_, biginteger, this.spr_u2020_);
      BigInteger biginteger3 = this.spr_u201D_ ? biginteger2.multiply(biginteger1).mod(biginteger) : biginteger2;
      sprfe sprfe = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();
      spreuh[] aspreuh1 = new spreuh[2];
      boolean flag = true;
      aspreuh1[0] = sprfe.spr_u2545__u2013_/* $VF was: spr╅– */(sprqxkx__local83_14.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger2);
      aspreuh1[1] = sprnzk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger3);
      spreuh[] aspreuh = aspreuh1;
      sprgxh.spr_u2120__u233B_/* $VF was: spr℠⌻ */(aspreuh);
      spreuh spreuhx = aspreuh[0];
      spreuh spreuhx__local97_14 = aspreuh[1];
      byte[] abyte;
      byte[] abyte3 = new byte[(abyte = spreuhx__local97_14.spr_u2593__u203B_/* $VF was: spr▓※ */(false)).length];
      flag = true;
      byte[] abyte1 = abyte3;
      System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      byte[] abyte2 = spreuhx__local97_14.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2018_/* $VF was: spr‘ */();
      return new sprbtk(spr_u25A7__u2447_/* $VF was: spr▧⑇ */(this.spr_u2031_, this.spr_u2026_, this.spr_u203C_, abyte, abyte2), abyte1);
   }

   private com.spire.presentation.packages.sprfe spr_u257D__uFE34_() {
      com.spire.presentation.packages.sprzph recoveredValue1 = new com.spire.presentation.packages.sprzph();
      return (com.spire.presentation.packages.sprfe)(recoveredValue1);
   }
}
