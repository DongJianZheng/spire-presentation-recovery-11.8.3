package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

public class sprxhj extends SignatureSpi {
   private PSSParameterSpec spr_u2122_;
   private AlgorithmParameters spr_u2021_;
   private sprfhk spr_u2022_;
   private boolean spr_u00AE_;
   private sprkik spr_u00A9_;
   private SecureRandom spr_u2019_;
   private sprgf spr_u00B6_;
   private sprwn spr_u201C_;
   private int spr_u2018_;
   private final sprrr spr_u2020_ = new sprdki();
   private PSSParameterSpec spr_u2026_;
   private sprgf spr_u203C_;
   private boolean spr_u201D_;
   private byte spr_u2031_;

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2022_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      this.spr_u00AE_ = false;
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprxhj sprxhj;
      if (this.spr_u2021_ == null && this.spr_u2122_ != null) {
         try {
            this.spr_u2021_ = this.spr_u2020_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("2v1"));
            this.spr_u2021_.init(this.spr_u2122_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprxhj = this;
      } else {
         sprxhj = this;
      }

      return sprxhj.spr_u2021_;
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (!(privatekey instanceof RSAPrivateKey)) {
         throw new InvalidKeyException(sprieba.spr_u2156__u201C_/* $VF was: spr⅖“ */("acBf^\u007fWr\u0012}Wo\u0012\u007fA6\\yF6S6`EsF@\u007fDwFsysK6[xAbSxQs"));
      }

      this.spr_u00A9_ = sprgij.spr_u25D1__u2031_/* $VF was: spr◑‱ */((RSAPrivateKey)privatekey);
      this.spr_u2022_ = new sprfhk(this.spr_u201C_, this.spr_u00B6_, this.spr_u203C_, this.spr_u2018_, this.spr_u2031_);
      sprxhj sprxhj;
      if (this.spr_u2019_ != null) {
         sprxhj = this;
         this.spr_u2022_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(this.spr_u00A9_, this.spr_u2019_));
      } else {
         sprxhj = this;
         this.spr_u2022_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u00A9_);
      }

      sprxhj.spr_u00AE_ = true;
   }

   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\fB\u000bK\u0007b\u0007Q2D\u0010D\u000f@\u0016@\u0010\u0005\u0017K\u0011P\u0012U\rW\u0016@\u0006")
      );
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprieba.spr_u2156__u201C_/* $VF was: spr⅖“ */("WxU\u007f\\sasFFSdS{WbWd\u0012c\\eGfBy@bWr"));
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (!(publickey instanceof RSAPublicKey)) {
         throw new InvalidKeyException(
            sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1P\u0012U\u000eL\u0007ABN\u0007\\BL\u0011\u0005\fJ\u0016\u0005\u0003\u00050v#u\u0017G\u000eL\u0001n\u0007\\BL\fV\u0016D\fF\u0007"
            )
         );
      }

      this.spr_u00A9_ = sprgij.spr_u233A__u2022_/* $VF was: spr⌺• */((RSAPublicKey)publickey);
      this.spr_u2022_ = new sprfhk(this.spr_u201C_, this.spr_u00B6_, this.spr_u203C_, this.spr_u2018_, this.spr_u2031_);
      this.spr_u2022_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u00A9_);
      this.spr_u00AE_ = true;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 4;
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = 4 << 4 ^ 3 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprxhj(sprwn sprwn, PSSParameterSpec pssparameterspec, boolean i) {
      this.spr_u00AE_ = true;
      this.spr_u201C_ = sprwn;
      this.spr_u2026_ = pssparameterspec;
      if (pssparameterspec == null) {
         this.spr_u2122_ = PSSParameterSpec.DEFAULT;
      } else {
         this.spr_u2122_ = pssparameterspec;
      }

      sprxhj sprxhj;
      if (sprieba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fQt'").equals(this.spr_u2122_.getMGFAlgorithm())) {
         sprxhj = this;
         this.spr_u203C_ = sprtji.spr_u257B__u2022_/* $VF was: spr╻• */(this.spr_u2122_.getDigestAlgorithm());
      } else {
         sprxhj = this;
         this.spr_u203C_ = sprtji.spr_u257B__u2022_/* $VF was: spr╻• */(this.spr_u2122_.getMGFAlgorithm());
      }

      sprxhj.spr_u2018_ = this.spr_u2122_.getSaltLength();
      this.spr_u2031_ = this.spr_u222B__u2022_/* $VF was: spr∫• */(this.spr_u2122_.getTrailerField());
      this.spr_u201D_ = (boolean)i;
      this.spr_u2328__u2022_/* $VF was: spr⌨• */();
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      this.spr_u00AE_ = true;
      return this.spr_u2022_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u2019_ = securerandom;
      this.engineInitSign(privatekey);
   }

   public sprxhj(sprwn sprwn, PSSParameterSpec pssparameterspec) {
      this(sprwn, pssparameterspec, false);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      this.spr_u00AE_ = true;

      try {
         return this.spr_u2022_.spr_u2511_/* $VF was: spr┑ */();
      } catch (sprmml sprmml) {
         throw new SignatureException(sprmml.getMessage());
      }
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2022_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      this.spr_u00AE_ = false;
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) throws InvalidAlgorithmParameterException {
      sprxhj sprxhj;
      if (algorithmparameterspec == null) {
         if (this.spr_u2026_ == null) {
            return;
         }

         sprxhj = this;
         algorithmparameterspec = this.spr_u2026_;
      } else {
         sprxhj = this;
      }

      if (!sprxhj.spr_u00AE_) {
         throw new ProviderException(
            sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "F\u0003K\fJ\u0016\u0005\u0001D\u000eIBV\u0007Q2D\u0010D\u000f@\u0016@\u0010\u0005\u000bKBQ\n@BH\u000bA\u0006I\u0007\u0005\rCBP\u0012A\u0003Q\u0007"
            )
         );
      }

      if (algorithmparameterspec instanceof PSSParameterSpec) {
         PSSParameterSpec pssparameterspec = (PSSParameterSpec)algorithmparameterspec;
         if (this.spr_u2026_ != null && !sprtji.spr_u2532__u2022_/* $VF was: spr┲• */(this.spr_u2026_.getDigestAlgorithm(), pssparameterspec.getDigestAlgorithm())) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprieba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Bw@w_sFs@6_cAb\u0012tW6Ge[xU6"))
                  .append(this.spr_u2026_.getDigestAlgorithm())
                  .toString()
            );
         }

         sprgf sprgfx;
         sprgf sprgfx__local231_16;
         if (!pssparameterspec.getMGFAlgorithm().equalsIgnoreCase(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("h%cS"))
            && !pssparameterspec.getMGFAlgorithm().equals(sprdl.spr_u21C6_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
            if (!pssparameterspec.getMGFAlgorithm().equals("SHAKE128") && !pssparameterspec.getMGFAlgorithm().equals("SHAKE256")) {
               throw new InvalidAlgorithmParameterException(
                  sprieba.spr_u2156__u201C_/* $VF was: spr⅖“ */("GxYx]a\\6_wA}\u0012qWxWdSb[y\\6Tc\\uF\u007f]x\u0012eBsQ\u007fT\u007fWr")
               );
            }

            sprgfx__local231_16 = sprgfx__local231_16 = sprtji.spr_u257B__u2022_/* $VF was: spr╻• */(pssparameterspec.getMGFAlgorithm());
         } else {
            if (!(pssparameterspec.getMGFParameters() instanceof MGF1ParameterSpec)) {
               throw new InvalidAlgorithmParameterException(sprieba.spr_u2156__u201C_/* $VF was: spr⅖“ */("GxYx]a\\6\u007fQt6Bw@w_sFs@e"));
            }

            MGF1ParameterSpec mgf1parameterspec;
            if (!sprtji.spr_u2532__u2022_/* $VF was: spr┲• */(
               (mgf1parameterspec = (MGF1ParameterSpec)pssparameterspec.getMGFParameters()).getDigestAlgorithm(), pssparameterspec.getDigestAlgorithm()
            )) {
               throw new InvalidAlgorithmParameterException(
                  sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "A\u000bB\u0007V\u0016\u0005\u0003I\u0005J\u0010L\u0016M\u000f\u0005\u0004J\u0010\u0005/b$\u0005\u0011M\rP\u000eABG\u0007\u0005\u0016M\u0007\u0005\u0011D\u000f@BD\u0011\u0005\u0004J\u0010\u00052v1\u0005\u0012D\u0010D\u000f@\u0016@\u0010VL"
                  )
               );
            }

            sprgfx__local231_16 = sprgfx__local231_16 = sprtji.spr_u257B__u2022_/* $VF was: spr╻• */(mgf1parameterspec.getDigestAlgorithm());
         }

         if (sprgfx__local231_16 == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fJBH\u0003Q\u0001MBJ\f\u0005/b$\u0005\u0003I\u0005J\u0010L\u0016M\u000f\u001fB"))
                  .append(pssparameterspec.getMGFAlgorithm())
                  .toString()
            );
         }

         this.spr_u2021_ = null;
         this.spr_u2122_ = pssparameterspec;
         this.spr_u203C_ = sprgfx__local231_16;
         this.spr_u2018_ = this.spr_u2122_.getSaltLength();
         this.spr_u2031_ = this.spr_u222B__u2022_/* $VF was: spr∫• */(this.spr_u2122_.getTrailerField());
         this.spr_u2328__u2022_/* $VF was: spr⌨• */();
         if (this.spr_u00A9_ != null) {
            this.spr_u2022_ = new sprfhk(this.spr_u201C_, this.spr_u00B6_, sprgfx__local231_16, this.spr_u2018_, this.spr_u2031_);
            if (this.spr_u00A9_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
               this.spr_u2022_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u00A9_);
            } else {
               this.spr_u2022_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u00A9_);
            }
         }
      } else {
         throw new InvalidAlgorithmParameterException(sprieba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\\zK6bEaFSdS{WbWdafWu\u0012eGfBy@bWr"));
      }
   }

   private byte spr_u222B__u2022_(int arg0) {
      if (arg0 == 1) {
         return -68;
      } else {
         throw new IllegalArgumentException(sprieba.spr_u2156__u201C_("c\\}\\yEx\u0012b@w[zWd\u0012p[s^r"));
      }
   }

   private void spr_u2328__u2022_() {
      this.spr_u00B6_ = sprtji.spr_u257B__u2022_(this.spr_u2122_.getDigestAlgorithm());
      if (this.spr_u201D_) {
         this.spr_u00B6_ = new sprrpj(this.spr_u00B6_);
      }

   }
}
