package com.spire.presentation.packages;

import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathValidator;
import java.security.cert.CertStore;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import javax.crypto.Cipher;
import javax.crypto.ExemptionMechanism;
import javax.crypto.KeyAgreement;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;

public class sprxil implements sprrr {
   public final String spr_u2031_;

   @Override
   public CertificateFactory spr_u2587_/* $VF was: spr▇ */(String s) throws CertificateException, NoSuchProviderException {
      return CertificateFactory.getInstance(s, this.spr_u2031_);
   }

   @Override
   public KeyPairGenerator spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return KeyPairGenerator.getInstance(s, this.spr_u2031_);
   }

   @Override
   public CertStore spr_u233A__u00AC_/* $VF was: spr⌺¬ */(String s, CertStoreParameters certstoreparameters) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException, NoSuchProviderException {
      return CertStore.getInstance(s, certstoreparameters, this.spr_u2031_);
   }

   @Override
   public KeyAgreement spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return KeyAgreement.getInstance(s, this.spr_u2031_);
   }

   @Override
   public KeyFactory spr_u2158_/* $VF was: spr⅘ */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return KeyFactory.getInstance(s, this.spr_u2031_);
   }

   @Override
   public KeyGenerator spr_u3181__uFEFF__u2014_/* $VF was: sprㆁ﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return KeyGenerator.getInstance(s, this.spr_u2031_);
   }

   @Override
   public Signature spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return Signature.getInstance(s, this.spr_u2031_);
   }

   @Override
   public CertPathValidator spr_u253A__u2013_/* $VF was: spr┺– */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return CertPathValidator.getInstance(s, this.spr_u2031_);
   }

   @Override
   public KeyStore spr_u06E9__u2013_/* $VF was: spr۩– */(String s) throws KeyStoreException, NoSuchProviderException {
      return KeyStore.getInstance(s, this.spr_u2031_);
   }

   @Override
   public ExemptionMechanism spr_u2158__uFEFF__u2014_/* $VF was: spr⅘﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return ExemptionMechanism.getInstance(s, this.spr_u2031_);
   }

   @Override
   public SecureRandom spr_u2538__u2013_/* $VF was: spr┸– */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return SecureRandom.getInstance(s, this.spr_u2031_);
   }

   @Override
   public Mac spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return Mac.getInstance(s, this.spr_u2031_);
   }

   @Override
   public AlgorithmParameters spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return AlgorithmParameters.getInstance(s, this.spr_u2031_);
   }

   @Override
   public SecretKeyFactory spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return SecretKeyFactory.getInstance(s, this.spr_u2031_);
   }

   public sprxil(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public AlgorithmParameterGenerator spr_u2122_/* $VF was: spr™ */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return AlgorithmParameterGenerator.getInstance(s, this.spr_u2031_);
   }

   /** @deprecated */
   @Override
   public MessageDigest spr_u250B__uFEFF__u2014_/* $VF was: spr┋﻿— */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return MessageDigest.getInstance(s, this.spr_u2031_);
   }

   @Override
   public MessageDigest spr_u25A8__u2013_/* $VF was: spr▨– */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return MessageDigest.getInstance(s, this.spr_u2031_);
   }

   @Override
   public Cipher spr_u2121_/* $VF was: spr℡ */(String s) throws NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
      return Cipher.getInstance(s, this.spr_u2031_);
   }

   @Override
   public CertPathBuilder spr_uFEFF__u2014__u2013_/* $VF was: spr﻿—– */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return CertPathBuilder.getInstance(s, this.spr_u2031_);
   }
}
