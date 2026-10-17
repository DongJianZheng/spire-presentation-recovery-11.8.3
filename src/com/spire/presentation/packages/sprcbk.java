package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.util.Hashtable;

public class sprcbk extends sprkvj {
   public String spr_u2019_;
   public boolean spr_u00B6_;
   public SecureRandom spr_u201C_;
   private static Hashtable spr_u2018_ = new Hashtable();
   public sprqal spr_u2020_ = new sprqal();
   public sprftk spr_u2026_;
   public sprqw spr_u203C_;
   public int spr_u201D_;
   public Object spr_u2031_ = null;

   static {
      spr_u2018_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192), new sprwvh(sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("AgXxT$\b'G$")));
      spr_u2018_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(239), new sprwvh(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&E?Z3\u0005e\u000e \u0006")));
      spr_u2018_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256), new sprwvh(sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("AgXxT'\u0004#G$")));
      spr_u2018_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(224), new sprwvh(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("g{\u0005d\u0003")));
      spr_u2018_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(384), new sprwvh(sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u001c&\t!")));
      spr_u2018_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(521), new sprwvh(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("g{\u0002d\u0006")));
   }

   public void spr_u2579__u2022_/* $VF was: spr╹• */(String s, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      sprhfm sprhfm = sprdbk.spr_u3004__u2440_/* $VF was: spr〄⑀ */(s, this.spr_u203C_);
      if (null == sprhfm) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("D{Z{^b_5R`CcT5_t\\p\u000b5")).append(s).toString()
         );
      }

      Object object = null;
      this.spr_u2031_ = new sprxvh(
         s,
         sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
         sprhfm.spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
         sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
         (byte[])object
      );
      this.spr_u2026_ = this.spr_u2551__u2440_/* $VF was: spr║⑀ */(sprhfm, securerandom);
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u201C_ = securerandom;
      sprwvh sprwvh;
      if ((sprwvh = (sprwvh)spr_u2018_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i))) == null) {
         throw new InvalidParameterException(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("B8\\8X!Yv\\3NvD?M3\u0019"));
      }

      try {
         this.initialize(sprwvh, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZpH5B|Kp\u0011{^a\u0011v^{W|V`CtSyT;"));
      }
   }

   public sprftk spr_u252F__u2022_/* $VF was: spr┯• */(ECParameterSpec ecparameterspec, SecureRandom securerandom) {
      if (ecparameterspec instanceof sprxvh) {
         sprhfm sprhfm = sprdbk.spr_u3004__u2440_/* $VF was: spr〄⑀ */(((sprxvh)ecparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), this.spr_u203C_);
         if (null != sprhfm) {
            return this.spr_u2551__u2440_/* $VF was: spr║⑀ */(sprhfm, securerandom);
         }
      }

      sprgxh sprgxh;
      spreuh spreuh = sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxh = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec.getCurve()), ecparameterspec.getGenerator());
      BigInteger biginteger = ecparameterspec.getOrder();
      BigInteger biginteger1 = BigInteger.valueOf(ecparameterspec.getCofactor());
      sprqxk sprqxk = new sprqxk(sprgxh, spreuh, biginteger, biginteger1);
      return new sprftk(sprqxk, securerandom);
   }

   public sprftk spr_u2551__u2440_/* $VF was: spr║⑀ */(sprhfm sprhfm, SecureRandom securerandom) {
      sprqxk sprqxk = new sprqxk(
         sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprhfm.spr_u2584__u2020_/* $VF was: spr▄† */(), sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
      );
      return new sprftk(sprqxk, securerandom);
   }

   public sprcbk(String s, sprqw sprqw) {
      super(s);
      this.spr_u201D_ = 239;
      this.spr_u201C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u00B6_ = false;
      this.spr_u2019_ = s;
      this.spr_u203C_ = sprqw;
   }

   public sprcbk() {
      super("EC");
      this.spr_u201D_ = 239;
      this.spr_u201C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u00B6_ = false;
      this.spr_u2019_ = "EC";
      this.spr_u203C_ = sprsci.spr_u203B_;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u00B6_) {
         this.initialize(this.spr_u201D_, new SecureRandom());
      }

      sprsil sprsil;
      sprnzk sprnzk = (sprnzk)(sprsil = this.spr_u2020_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprzuk sprzuk = (sprzuk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      if (this.spr_u2031_ instanceof sprrxh) {
         sprrxh sprrxh = (sprrxh)this.spr_u2031_;
         sproyj sproyj = new sproyj(this.spr_u2019_, sprnzk, sprrxh, this.spr_u203C_);
         return new KeyPair(sproyj, new sprtuj(this.spr_u2019_, sprzuk, sproyj, sprrxh, this.spr_u203C_));
      }

      if (this.spr_u2031_ == null) {
         return new KeyPair(new sproyj(this.spr_u2019_, sprnzk, this.spr_u203C_), new sprtuj(this.spr_u2019_, sprzuk, this.spr_u203C_));
      }

      ECParameterSpec ecparameterspec = (ECParameterSpec)this.spr_u2031_;
      sproyj sproyjx = new sproyj(this.spr_u2019_, sprnzk, ecparameterspec, this.spr_u203C_);
      return new KeyPair(sproyjx, new sprtuj(this.spr_u2019_, sprzuk, sproyjx, ecparameterspec, this.spr_u203C_));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      sprcbk sprcbk;
      if (algorithmparameterspec == null) {
         sprrxh sprrxh;
         if ((sprrxh = this.spr_u203C_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */()) == null) {
            throw new InvalidAlgorithmParameterException(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y#[:\u0017&V$V;R\"R$\u0017&V%D3SvU#CvY9\u0017?Z&[?T?C\u0015vvD3C"));
         }

         sprcbk = this;
         this.spr_u2031_ = null;
         this.spr_u2026_ = this.spr_u25A5__u2440_/* $VF was: spr▥⑀ */(sprrxh, securerandom);
      } else if (algorithmparameterspec instanceof sprrxh) {
         this.spr_u2031_ = algorithmparameterspec;
         this.spr_u2026_ = this.spr_u25A5__u2440_/* $VF was: spr▥⑀ */((sprrxh)algorithmparameterspec, securerandom);
         sprcbk = this;
      } else if (algorithmparameterspec instanceof ECParameterSpec) {
         this.spr_u2031_ = algorithmparameterspec;
         this.spr_u2026_ = this.spr_u252F__u2022_/* $VF was: spr┯• */((ECParameterSpec)algorithmparameterspec, securerandom);
         sprcbk = this;
      } else if (algorithmparameterspec instanceof ECGenParameterSpec) {
         this.spr_u2579__u2022_/* $VF was: spr╹• */(((ECGenParameterSpec)algorithmparameterspec).getName(), securerandom);
         sprcbk = this;
      } else if (algorithmparameterspec instanceof sprwvh) {
         this.spr_u2579__u2022_/* $VF was: spr╹• */(((sprwvh)algorithmparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), securerandom);
         sprcbk = this;
      } else {
         String s;
         if ((s = sprqpj.spr_u2502__u222F_/* $VF was: spr│∯ */(algorithmparameterspec)) == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("|_cPyXq\u0011ePgPxTaTgbeTv\u000b5")).append(algorithmparameterspec).toString()
            );
         }

         sprcbk = this;
         this.spr_u2579__u2022_/* $VF was: spr╹• */(s, securerandom);
      }

      sprcbk.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
      this.spr_u00B6_ = true;
   }

   public sprftk spr_u25A5__u2440_/* $VF was: spr▥⑀ */(sprrxh sprrxh, SecureRandom securerandom) {
      return new sprftk(
         new sprqxk(
            sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */(), sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
         ),
         securerandom
      );
   }
}
