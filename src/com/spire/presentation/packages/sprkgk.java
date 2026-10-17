package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprck;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprftk;
import com.spire.presentation.packages.sprgye;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprjp;
import com.spire.presentation.packages.sprmuk;
import com.spire.presentation.packages.sprmvh;
import com.spire.presentation.packages.sprnzk;
import com.spire.presentation.packages.sprqad;
import com.spire.presentation.packages.sprqal;
import com.spire.presentation.packages.sprsil;
import com.spire.presentation.packages.sprsmk;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.sprzuk;
import com.spire.presentation.ShapeAlignmentEnum;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprkgk implements sprjp {
   private SecureRandom spr_u203C_;
   private sprmuk spr_u201D_;
   private boolean spr_u2031_;

   public byte[] spr_u201D__u2446_/* $VF was: spr”⑆ */(BigInteger biginteger, BigInteger biginteger1) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(
            sprqad.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\bPGM\tM\u0013M\u0006H\u000eW\u0002@GB\bVGR\u0002V\u000eB\u001eM\tCHV\u0002G\bR\u0002V\u001e")
         );
      }

      BigInteger biginteger2;
      return (biginteger2 = this.spr_u257A__u2446_/* $VF was: spr╺⑆ */((sprnzk)this.spr_u201D_, biginteger, biginteger1)) != null
         ? sprhdf.spr_u2508__u201D_/* $VF was: spr┈” */(biginteger2)
         : null;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (this.spr_u2031_ = (boolean)i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgkx;
            sprbgk sprbgkx__local30_20 = sprbgkx = (sprbgk)sprbj;
            this.spr_u203C_ = sprbgkx__local30_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u201D_ = (sprzuk)sprbgkx__local30_20.spr_u25D1_/* $VF was: spr◑ */();
         } else {
            this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            this.spr_u201D_ = (sprzuk)sprbj;
         }
      } else {
         this.spr_u201D_ = (sprnzk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u215A__u2444_/* $VF was: spr⅚⑄ */(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("sHxY"), this.spr_u201D_, (boolean)i));
   }

   @Override
   public BigInteger spr_u252D__u2013_/* $VF was: spr┭– */() {
      return this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
   }

   @Override
   public boolean spr_u252E_/* $VF was: spr┮ */(byte[] abyte, BigInteger biginteger, BigInteger biginteger1) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(
            sprqad.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\tK\u0013\u0004\u000eJ\u000eP\u000eE\u000bM\u0014A\u0003\u0004\u0001K\u0015\u0004\u0011A\u0015M\u0001]\u000eJ\u0000"
            )
         );
      }

      sprnzk sprnzk;
      BigInteger biginteger2;
      int i = (biginteger2 = (sprnzk = (sprnzk)this.spr_u201D_).spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */()).bitLength();
      BigInteger biginteger3;
      if ((biginteger3 = new BigInteger(1, abyte)).bitLength() > i) {
         throw new sprddl(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("bX{C\u007f\u0016\u007fYd\u0016gWyQn\u0016mYy\u0016NuEd+]nO%"));
      }

      BigInteger biginteger4;
      return (biginteger4 = this.spr_u257A__u2446_/* $VF was: spr╺⑆ */(sprnzk, biginteger, biginteger1)) != null && biginteger4.equals(biginteger3.mod(biginteger2));
   }

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(
            sprqad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tK\u0013\u0004\u000eJ\u000eP\u000eE\u000bM\u0014A\u0003\u0004\u0001K\u0015\u0004\u0014M\u0000J\u000eJ\u0000")
         );
      }

      BigInteger biginteger = this.spr_u252D__u2013_/* $VF was: spr┭– */();
      BigInteger biginteger1 = new BigInteger(1, abyte);
      sprzuk sprzuk = (sprzuk)this.spr_u201D_;
      if (biginteger1.compareTo(biginteger) >= 0) {
         throw new sprddl(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("_eF~B+BdY+ZjDlS+PdD+sHxY\u0016`Sr"));
      }

      BigInteger biginteger2 = null;
      Object object = null;

      sprsil sprsil;
      sprqal sprqal;
      do {
         sprqal = new sprqal();
         sprqal.spr_u253A_/* $VF was: spr┺ */(new sprftk(sprzuk.spr_u25D1_/* $VF was: spr◑ */(), this.spr_u203C_));
      } while (
         (biginteger2 = ((sprnzk)(sprsil = sprqal.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */())
               .spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()
               .spr_u25A8__u203B_/* $VF was: spr▨※ */()
               .spr_u2158__u203C_/* $VF was: spr⅘‼ */()
               .add(biginteger1)
               .mod(biginteger))
            .equals(sprck.spr_u2020_)
      );

      BigInteger biginteger3 = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      object = ((sprzuk)sprsil.spr_u252B_/* $VF was: spr┫ */()).spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().subtract(biginteger2.multiply(biginteger3)).mod(biginteger);
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      BigInteger[] abiginteger = abiginteger1;
      abiginteger[0] = biginteger2;
      abiginteger[1] = (BigInteger)object;
      return abiginteger;
   }

   private /* synthetic */ BigInteger spr_u257A__u2446_(sprnzk arg0, BigInteger arg1, BigInteger arg2) {
        spreuh spreuh2;
        BigInteger bigInteger = arg0.spr_u25D1_().spr_u2444__u00AC_();
        if (arg1.compareTo(sprck.spr_u2031_) < 0 || arg1.compareTo(bigInteger) >= 0) {
            return null;
        }
        if (arg2.compareTo(sprck.spr_u2020_) < 0 || arg2.compareTo(bigInteger) >= 0) {
            return null;
        }
        sprnzk sprnzk2 = arg0;
        spreuh spreuh3 = sprnzk2.spr_u25D1_().spr_u2584__u2020_();
        spreuh spreuh4 = sprmvh.spr_u2159__u233B_((spreuh)spreuh3, (BigInteger)arg2, (spreuh)(spreuh2 = sprnzk2.spr_u322C__u20DD_()), (BigInteger)arg1).spr_u253D__u203C_();
        if (spreuh4.spr_uFE3C__u203C_()) {
            return null;
        }
        BigInteger bigInteger2 = spreuh4.spr_u25A8__u203B_().spr_u2158__u203C_();
        return arg1.subtract(bigInteger2).mod(bigInteger);
    }
}
