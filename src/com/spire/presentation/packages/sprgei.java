package com.spire.presentation.packages;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;

public class sprgei implements AlgorithmParameterSpec {
   private final PublicKey spr_u2026_;
   private final PublicKey spr_u203C_;
   private final byte[] spr_u201D_;
   private final PrivateKey spr_u2031_;

   public PublicKey spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */() {
      return this.spr_u203C_;
   }

   public sprgei(PrivateKey privatekey, PublicKey publickey, byte[] abyte) {
      this(null, privatekey, publickey, abyte);
   }

   public sprgei(PublicKey publickey, PrivateKey privatekey, PublicKey publickey1, byte[] abyte) {
      this.spr_u203C_ = publickey;
      this.spr_u2031_ = privatekey;
      this.spr_u2026_ = publickey1;
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public sprgei(KeyPair keypair, PublicKey publickey) {
      this(keypair.getPublic(), keypair.getPrivate(), publickey, null);
   }

   public PublicKey spr_u2109__u233C_/* $VF was: spr℉⌼ */() {
      return this.spr_u2026_;
   }

   public PrivateKey spr_u251D__uFEFF__u2014_/* $VF was: spr┝﻿— */() {
      return this.spr_u2031_;
   }

   public sprgei(PublicKey publickey, PrivateKey privatekey, PublicKey publickey1) {
      this(publickey, privatekey, publickey1, null);
   }

   public byte[] spr_u2578__u222B_/* $VF was: spr╸∫ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public sprgei(PrivateKey privatekey, PublicKey publickey) {
      this(null, privatekey, publickey, null);
   }

   public sprgei(KeyPair keypair, PublicKey publickey, byte[] abyte) {
      this(keypair.getPublic(), keypair.getPrivate(), publickey, abyte);
   }
}
