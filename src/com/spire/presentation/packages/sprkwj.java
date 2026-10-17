package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;

public class sprkwj extends KeyPairGenerator {
   public sprqal spr_u2018_;
   public boolean spr_u2020_;
   public Object spr_u2026_ = null;
   public sprftk spr_u203C_;
   public String spr_u201D_;
   public SecureRandom spr_u2031_;

   public sprkwj() {
      super("DSTU4145");
      this.spr_u2018_ = new sprqwk();
      this.spr_u201D_ = "DSTU4145";
      this.spr_u2031_ = null;
      this.spr_u2020_ = false;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2020_) {
         throw new IllegalStateException(spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("Pn@h4vqD4muTf\u001dSXzXf\\`Rf\u001dzR`\u001d}S}I}\\xTgXp"));
      }

      sprsil sprsil;
      sprnzk sprnzk = (sprnzk)(sprsil = this.spr_u2018_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprzuk sprzuk = (sprzuk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      if (this.spr_u2026_ instanceof sprrxh) {
         sprrxh sprrxh = (sprrxh)this.spr_u2026_;
         sprctj sprctj = new sprctj(this.spr_u201D_, sprnzk, sprrxh);
         return new KeyPair(sprctj, new sprqbk(this.spr_u201D_, sprzuk, sprctj, sprrxh));
      }

      if (this.spr_u2026_ == null) {
         return new KeyPair(new sprctj(this.spr_u201D_, sprnzk), new sprqbk(this.spr_u201D_, sprzuk));
      }

      ECParameterSpec ecparameterspec = (ECParameterSpec)this.spr_u2026_;
      sprctj sprctjx = new sprctj(this.spr_u201D_, sprnzk, ecparameterspec);
      return new KeyPair(sprctjx, new sprqbk(this.spr_u201D_, sprzuk, sprctjx, ecparameterspec));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof sprrxh) {
         sprrxh sprrxh = (sprrxh)algorithmparameterspec;
         this.spr_u2026_ = algorithmparameterspec;
         this.spr_u203C_ = new sprftk(
            new sprqxk(
               sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */(), sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            ),
            securerandom
         );
         this.spr_u2018_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2020_ = true;
      } else if (algorithmparameterspec instanceof ECParameterSpec) {
         ECParameterSpec ecparameterspec1;
         ECParameterSpec ecparameterspec2 = ecparameterspec1 = (ECParameterSpec)algorithmparameterspec;
         this.spr_u2026_ = algorithmparameterspec;
         sprgxh sprgxh;
         spreuh spreuh = sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(
            sprgxh = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec2.getCurve()), ecparameterspec1.getGenerator()
         );
         sprkwj sprkwj;
         if (ecparameterspec1 instanceof sprkki) {
            sprkki sprkki = (sprkki)ecparameterspec1;
            sprkwj = this;
            this.spr_u203C_ = new sprftk(
               new sprzsk(
                  new sprqxk(sprgxh, spreuh, ecparameterspec1.getOrder(), BigInteger.valueOf(ecparameterspec1.getCofactor())),
                  sprkki.spr_u250D__u21C6_/* $VF was: spr┍⇆ */()
               ),
               securerandom
            );
         } else {
            sprkwj = this;
            this.spr_u203C_ = new sprftk(new sprqxk(sprgxh, spreuh, ecparameterspec1.getOrder(), BigInteger.valueOf(ecparameterspec1.getCofactor())), securerandom);
         }

         sprkwj.spr_u2018_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2020_ = true;
      } else if (algorithmparameterspec instanceof ECGenParameterSpec || algorithmparameterspec instanceof sprwvh) {
         String s;
         if (algorithmparameterspec instanceof ECGenParameterSpec) {
            s = ((ECGenParameterSpec)algorithmparameterspec).getName();
         } else {
            s = ((sprwvh)algorithmparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         }

         sprqxk sprqxk;
         if ((sprqxk = sprwim.spr_u2510__u2449_/* $VF was: spr┐⑉ */(new sprlem(s))) == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, sprloia.spr_u2156__u201C_/* $VF was: spr⅖“ */(">i i$p%'(r9q.'%f&bq'")).append(s).toString()
            );
         }

         this.spr_u2026_ = new sprxvh(
            s,
            sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
            sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */(),
            sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
            sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         ECParameterSpec ecparameterspec;
         sprgxh sprgxhx;
         spreuh spreuhx = sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(
            sprgxhx = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */((ecparameterspec = (ECParameterSpec)this.spr_u2026_).getCurve()), ecparameterspec.getGenerator()
         );
         this.spr_u203C_ = new sprftk(new sprqxk(sprgxhx, spreuhx, ecparameterspec.getOrder(), BigInteger.valueOf(ecparameterspec.getCofactor())), securerandom);
         this.spr_u2018_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2020_ = true;
      } else if (algorithmparameterspec == null && sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() != null) {
         sprrxh sprrxhx = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         this.spr_u2026_ = algorithmparameterspec;
         this.spr_u203C_ = new sprftk(
            new sprqxk(
               sprrxhx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               sprrxhx.spr_u2584__u2020_/* $VF was: spr▄† */(),
               sprrxhx.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprrxhx.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            ),
            securerandom
         );
         this.spr_u2018_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2020_ = true;
      } else if (algorithmparameterspec == null && sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() == null) {
         throw new InvalidAlgorithmParameterException(spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("zHxQ4MuOuPqIqO4MuNgXp\u001dvH`\u001dzR4TyMxTwT`~U\u001dgX`"));
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprloia.spr_u2156__u201C_/* $VF was: spr⅖“ */(";f9f&b?b9'$e!b(ski$skfkB\bW*u*j.s.u\u0018w.dq'"))
               .append(algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
      if (this.spr_u2026_ != null) {
         try {
            this.initialize((ECGenParameterSpec)this.spr_u2026_, securerandom);
         } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
            throw new InvalidParameterException(spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("VqD4N}Gq\u001dzR`\u001dwRz[}ZaOu_xX:"));
         }
      } else {
         throw new InvalidParameterException(sprloia.spr_u2156__u201C_/* $VF was: spr⅖“ */("r%l%h<ikl.~kt\"}.)"));
      }
   }
}
