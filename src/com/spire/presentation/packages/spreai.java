package com.spire.presentation.packages;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;

public class spreai implements AlgorithmParameterSpec {
   private final PublicKey spr_u2026_;
   private final PublicKey spr_u203C_;
   private final byte[] spr_u201D_;
   private final PrivateKey spr_u2031_;

   public spreai(PrivateKey privatekey, PublicKey publickey) {
      this(null, privatekey, publickey, null);
   }

   public PublicKey spr_u2109__u233C_/* $VF was: spr℉⌼ */() {
      return this.spr_u203C_;
   }

   public spreai(KeyPair keypair, PublicKey publickey, byte[] abyte) {
      this(keypair.getPublic(), keypair.getPrivate(), publickey, abyte);
   }

   public spreai(PrivateKey privatekey, PublicKey publickey, byte[] abyte) {
      this(null, privatekey, publickey, abyte);
   }

   public byte[] spr_u2578__u222B_/* $VF was: spr╸∫ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public PublicKey spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */() {
      return this.spr_u2026_;
   }

   public spreai(KeyPair keypair, PublicKey publickey) {
      this(keypair.getPublic(), keypair.getPrivate(), publickey, null);
   }

   public spreai(PublicKey publickey, PrivateKey privatekey, PublicKey publickey1, byte[] abyte) {
      if (privatekey == null) {
         throw new IllegalArgumentException(
            sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u001d}\bx\bg\fyMe\u001f|\u001bt\u0019pM~\blMv\f{\u0003z\u00195\u000fpM{\u0018y\u0001")
         );
      }

      if (publickey1 == null) {
         throw new IllegalArgumentException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("u'r6hsj2h'cs\u007f#r6w6h2vsq6csy2t=u':1\u007fst&v?"));
      }

      this.spr_u2026_ = publickey;
      this.spr_u2031_ = privatekey;
      this.spr_u203C_ = publickey1;
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public spreai(PublicKey publickey, PrivateKey privatekey, PublicKey publickey1) {
      this(publickey, privatekey, publickey1, null);
   }

   public PrivateKey spr_u251D__uFEFF__u2014_/* $VF was: spr┝﻿— */() {
      return this.spr_u2031_;
   }
}
