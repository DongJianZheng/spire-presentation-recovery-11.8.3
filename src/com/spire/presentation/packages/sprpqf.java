package com.spire.presentation.packages;

import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Set;

public abstract class sprpqf extends KeyFactorySpi implements sprcn {
   private final Set<sprlem> spr_u201D_;
   private final sprlem spr_u2031_;

   public sprpqf(sprlem sprlem) {
      this.spr_u2031_ = sprlem;
      this.spr_u201D_ = null;
   }

   public sprpqf(Set<sprlem> set) {
      this.spr_u2031_ = null;
      this.spr_u201D_ = set;
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         byte[] abyte = ((PKCS8EncodedKeySpec)keyspec).getEncoded();

         try {
            sprcom sprcomx;
            sprcom sprcomx__local33_20 = sprcomx = sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
            this.spr_u00AC__u222F_/* $VF was: spr¬∯ */(sprcomx__local33_20.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */());
            return this.spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcomx__local33_20);
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(
                  0,
                  sprmuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "-P\u000bK\bN\u0017L\f[\u001c\u001e\u0013[\u0001\u001e\u000bN\u001d]\u0011X\u0011]\u0019J\u0011Q\u0016\u0004X"
                  )
               )
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof X509EncodedKeySpec) {
         byte[] abyte = ((X509EncodedKeySpec)keyspec).getEncoded();

         try {
            sprvhm sprvhmx;
            sprvhm sprvhmx__local62_20 = sprvhmx = sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
            this.spr_u00AC__u222F_/* $VF was: spr¬∯ */(sprvhmx__local62_20.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */());
            return this.spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhmx__local62_20);
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder().insert(0, sprojn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e-0-445c0&\"c(3> 2%2 :72,5y{")).append(keyspec).append(".").toString()
         );
      }
   }

   private void spr_u00AC__u222F_(sprlem arg0) throws InvalidKeySpecException {
      if (this.spr_u2031_ != null) {
         if (!this.spr_u2031_.spr_u2327__u222E_(arg0)) {
            throw new InvalidKeySpecException((new StringBuilder()).insert(0, sprmuaa.spr_u2156__u201C_("\u0011P\u001bQ\nL\u001d]\f\u001e\u0019R\u001fQ\nW\fV\u0015\u001e7w<\u001e\u001eQ\n\u001e\u0013[\u0001\u0004X")).append(arg0).toString());
         }
      } else if (!this.spr_u201D_.contains(arg0)) {
         throw new InvalidKeySpecException((new StringBuilder()).insert(0, sprojn.spr_u2156__u201C_("2-8,)1> /c:/<,)*/+6c\u0014\n\u001fc=,)c0&\"y{")).append(arg0).toString());
      }

   }
}
