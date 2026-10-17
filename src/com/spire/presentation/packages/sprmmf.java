package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprmmf extends KeyPairGenerator {
   private sprgye spr_u2020_;
   private boolean spr_u2026_;
   private SecureRandom spr_u203C_;
   private sprlem spr_u201D_;
   private sprii spr_u2031_ = new spraxf();

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("W-G~c2E1P7V6O\u000eC,C3G*G,q.G="));
   }

   public sprmmf() {
      super(sprwlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*o5"));
      this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2026_ = false;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2026_) {
         this.spr_u2020_ = new sprtcg(new sprztf(sprgzf.spr_u2030_, sprsuf.spr_u2023_), this.spr_u203C_);
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2020_);
         this.spr_u2026_ = true;
      }

      sprsil sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */();
      if (this.spr_u2031_ instanceof spraxf) {
         sprbxf sprbxf = (sprbxf)sprsil.spr_u2155_/* $VF was: spr⅕ */();
         spriyf spriyf = (spriyf)sprsil.spr_u252B_/* $VF was: spr┫ */();
         return new KeyPair(new sprdpf(sprbxf), new sprcrf(spriyf));
      } else {
         sprldg sprldg = (sprldg)sprsil.spr_u2155_/* $VF was: spr⅕ */();
         sprceg sprceg = (sprceg)sprsil.spr_u252B_/* $VF was: spr┫ */();
         return new KeyPair(new sprdpf(sprldg), new sprcrf(sprceg));
      }
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      sprmmf sprmmf;
      if (algorithmparameterspec instanceof sprsef) {
         sprsef sprsef = (sprsef)algorithmparameterspec;
         sprmmf = this;
         this.spr_u2020_ = new sprtcg(new sprztf(sprsef.spr_u258E__u222F_/* $VF was: spr▎∯ */(), sprsef.spr_u257B__u222F_/* $VF was: spr╻∯ */()), securerandom);
         this.spr_u2031_ = new spraxf();
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2020_);
      } else if (algorithmparameterspec instanceof spryaf) {
         sprsef[] asprsef;
         sprztf[] asprztf2 = new sprztf[(asprsef = ((spryaf)algorithmparameterspec).spr_u2242__u2242_/* $VF was: spr≂≂ */()).length];
         boolean flag1 = true;
         sprztf[] asprztf = asprztf2;

         int i;
         for (int k = i = 0; k != asprsef.length; k = i) {
            int j1 = i;
            sprztf sprztfx = new sprztf(asprsef[i].spr_u258E__u222F_/* $VF was: spr▎∯ */(), asprsef[i].spr_u257B__u222F_/* $VF was: spr╻∯ */());
            i++;
            asprztf[j1] = sprztfx;
         }

         sprmmf = this;
         this.spr_u2020_ = new sprgwf(asprztf, securerandom);
         this.spr_u2031_ = new sprxtf();
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2020_);
      } else if (algorithmparameterspec instanceof sprwbf) {
         sprwbf sprwbf = (sprwbf)algorithmparameterspec;
         sprmmf = this;
         this.spr_u2020_ = new sprtcg(new sprztf(sprwbf.spr_u258E__u222F_/* $VF was: spr▎∯ */(), sprwbf.spr_u257B__u222F_/* $VF was: spr╻∯ */()), securerandom);
         this.spr_u2031_ = new spraxf();
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2020_);
      } else {
         if (!(algorithmparameterspec instanceof spruwe)) {
            throw new InvalidAlgorithmParameterException(
               sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */(".C,C3G*G,\u00021@4G=V~L1V~C~n\u0013q\u000eC,C3G*G,q.G=\r\u0012o\rj\rq\u000eC,C3G*G,q.G=")
            );
         }

         sprwbf[] asprwbf;
         sprztf[] asprztf3 = new sprztf[(asprwbf = ((spruwe)algorithmparameterspec).spr_u2242__u2242_/* $VF was: spr≂≂ */()).length];
         boolean flag = true;
         sprztf[] asprztf1 = asprztf3;

         int j;
         for (int l = j = 0; l != asprwbf.length; l = j) {
            int i1 = j;
            sprztf sprztf = new sprztf(asprwbf[j].spr_u258E__u222F_/* $VF was: spr▎∯ */(), asprwbf[j].spr_u257B__u222F_/* $VF was: spr╻∯ */());
            j++;
            asprztf1[i1] = sprztf;
         }

         sprmmf = this;
         this.spr_u2020_ = new sprgwf(asprztf1, securerandom);
         this.spr_u2031_ = new sprxtf();
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2020_);
      }

      sprmmf.spr_u2026_ = true;
   }
}
