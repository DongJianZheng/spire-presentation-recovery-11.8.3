package com.spire.presentation.packages;

import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.Certificate;

/** @deprecated */
public interface sprzm {
   String getAlgorithm();

   byte[] sign() throws SignatureException;

   int sign(byte[] abyte, int i, int j) throws SignatureException;

   boolean verify(byte[] abyte, int i, int j) throws SignatureException;

   boolean spr_u2526__uFEFF__u2014_/* $VF was: spr┦﻿— */();

   void update(byte[] abyte) throws SignatureException;

   void initSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException;

   boolean verify(byte[] abyte) throws SignatureException;

   void initVerify(Certificate certificate) throws InvalidKeyException;

   void update(ByteBuffer bytebuffer) throws SignatureException;

   void update(byte[] abyte, int i, int j) throws SignatureException;

   void update(byte b0) throws SignatureException;

   void initVerify(PublicKey publickey) throws InvalidKeyException;

   PrivateKey spr_uFE3B__uFEFF__u2014_/* $VF was: spr︻﻿— */();

   void initSign(PrivateKey privatekey) throws InvalidKeyException;
}
