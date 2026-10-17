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

public class sprjyj extends sprmkj {
   public boolean spr_u2019_;
   public sprqal spr_u00B6_ = new sprqal();
   public SecureRandom spr_u201C_;
   public int spr_u2018_;
   private static Hashtable spr_u2020_ = new Hashtable();
   public sprftk spr_u2026_;
   public Object spr_u203C_ = null;
   public sprqw spr_u201D_;
   public String spr_u2031_;

   static {
      spr_u2020_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192), new ECGenParameterSpec(spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f]fBj\u001e6\u001dy\u001e")));
      spr_u2020_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(239), new ECGenParameterSpec(sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("oEvZz\u0005,\u000ei\u0006")));
      spr_u2020_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256), new ECGenParameterSpec(spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f]fBj\u001d:\u0019y\u001e")));
      spr_u2020_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(224), new ECGenParameterSpec(sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("g2\u0005-\u0003")));
      spr_u2020_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(384), new ECGenParameterSpec(spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\"\u001c7\u001b")));
      spr_u2020_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(521), new ECGenParameterSpec(sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("g2\u0002-\u0006")));
   }

   public sprftk spr_u2551__u2440_/* $VF was: spr║⑀ */(sprhfm sprhfm, SecureRandom securerandom) {
      sprqxk sprqxk = new sprqxk(
         sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprhfm.spr_u2584__u2020_/* $VF was: spr▄† */(), sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
      );
      return new sprftk(sprqxk, securerandom);
   }

   public void spr_u2579__u2022_/* $VF was: spr╹• */(String s, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      sprhfm sprhfm = sprdbk.spr_u3004__u2440_/* $VF was: spr〄⑀ */(s, this.spr_u201D_);
      if (null == sprhfm) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("zAdA`Xa\u000flZ}Yj\u000faNbJ5\u000f")).append(s).toString()
         );
      }

      Object object = null;
      this.spr_u203C_ = new sprxvh(
         s,
         sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
         sprhfm.spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
         sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
         (byte[])object
      );
      this.spr_u2026_ = this.spr_u2551__u2440_/* $VF was: spr║⑀ */(sprhfm, securerandom);
   }

   public sprftk spr_u252F__u2022_/* $VF was: spr┯• */(ECParameterSpec ecparameterspec, SecureRandom securerandom) {
      if (ecparameterspec instanceof sprxvh) {
         sprhfm sprhfm = sprdbk.spr_u3004__u2440_/* $VF was: spr〄⑀ */(((sprxvh)ecparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), this.spr_u201D_);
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

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2018_ = i;
      this.spr_u201C_ = securerandom;
      ECGenParameterSpec ecgenparameterspec;
      if ((ecgenparameterspec = (ECGenParameterSpec)spr_u2020_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i))) == null) {
         throw new InvalidParameterException(sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("Bq\\qXhY?\\zN?DvMz\u0019"));
      }

      try {
         this.initialize(ecgenparameterspec, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("dJv\u000f|FuJ/A`[/L`AiFhZ}NmCj\u0001"));
      }
   }

   public sprjyj() {
      super("EC");
      this.spr_u2018_ = 239;
      this.spr_u201C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2019_ = false;
      this.spr_u2031_ = "EC";
      this.spr_u201D_ = sprsci.spr_u203B_;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2019_) {
         this.initialize(this.spr_u2018_, new SecureRandom());
      }

      sprsil sprsil;
      sprnzk sprnzk = (sprnzk)(sprsil = this.spr_u00B6_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprzuk sprzuk = (sprzuk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      if (this.spr_u203C_ instanceof sprrxh) {
         sprrxh sprrxh = (sprrxh)this.spr_u203C_;
         sproyj sproyj = new sproyj(this.spr_u2031_, sprnzk, sprrxh, this.spr_u201D_);
         return new KeyPair(sproyj, new sprtuj(this.spr_u2031_, sprzuk, sproyj, sprrxh, this.spr_u201D_));
      }

      if (this.spr_u203C_ == null) {
         return new KeyPair(new sproyj(this.spr_u2031_, sprnzk, this.spr_u201D_), new sprtuj(this.spr_u2031_, sprzuk, this.spr_u201D_));
      }

      ECParameterSpec ecparameterspec = (ECParameterSpec)this.spr_u203C_;
      sproyj sproyjx = new sproyj(this.spr_u2031_, sprnzk, ecparameterspec, this.spr_u201D_);
      return new KeyPair(sproyjx, new sprtuj(this.spr_u2031_, sprzuk, sproyjx, ecparameterspec, this.spr_u201D_));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      sprjyj sprjyj;
      if (algorithmparameterspec == null) {
         sprrxh sprrxh;
         if ((sprrxh = this.spr_u201D_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */()) == null) {
            throw new InvalidAlgorithmParameterException(sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yj[s\u0017oVmVrRkRm\u0017oVlDzS?UjC?Yp\u0017vZo[vTvC\\v?DzC"));
         }

         sprjyj = this;
         this.spr_u203C_ = null;
         this.spr_u2026_ = this.spr_u25A5__u2440_/* $VF was: spr▥⑀ */(sprrxh, securerandom);
      } else if (algorithmparameterspec instanceof sprrxh) {
         this.spr_u203C_ = algorithmparameterspec;
         this.spr_u2026_ = this.spr_u25A5__u2440_/* $VF was: spr▥⑀ */((sprrxh)algorithmparameterspec, securerandom);
         sprjyj = this;
      } else if (algorithmparameterspec instanceof ECParameterSpec) {
         this.spr_u203C_ = algorithmparameterspec;
         this.spr_u2026_ = this.spr_u252F__u2022_/* $VF was: spr┯• */((ECParameterSpec)algorithmparameterspec, securerandom);
         sprjyj = this;
      } else if (algorithmparameterspec instanceof ECGenParameterSpec) {
         this.spr_u2579__u2022_/* $VF was: spr╹• */(((ECGenParameterSpec)algorithmparameterspec).getName(), securerandom);
         sprjyj = this;
      } else if (algorithmparameterspec instanceof sprwvh) {
         this.spr_u2579__u2022_/* $VF was: spr╹• */(((sprwvh)algorithmparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), securerandom);
         sprjyj = this;
      } else {
         String s;
         if ((s = sprqpj.spr_u2502__u222F_/* $VF was: spr│∯ */(algorithmparameterspec)) == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("FaYnCfK/_n]nBj[j]\\_jL5\u000f")).append(algorithmparameterspec).toString()
            );
         }

         sprjyj = this;
         this.spr_u2579__u2022_/* $VF was: spr╹• */(s, securerandom);
      }

      sprjyj.spr_u00B6_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
      this.spr_u2019_ = true;
   }

   public sprjyj(String s, sprqw sprqw) {
      super(s);
      this.spr_u2018_ = 239;
      this.spr_u201C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2019_ = false;
      this.spr_u2031_ = s;
      this.spr_u201D_ = sprqw;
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
