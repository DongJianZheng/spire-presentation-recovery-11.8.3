package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;

public class sprtye extends Signature implements sprzm {
   private sprlem spr_u2026_;
   private sprgf spr_u203C_;
   private sprrmf spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u2031_ = securerandom;
      this.engineInitSign(privatekey);
   }

   @Override
   public boolean spr_u2526__uFEFF__u2014_/* $VF was: spr┦﻿— */() {
      return this.spr_u2026_ != null && this.spr_u201D_.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() != 0L;
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprkcf) {
         sprbj sprbj = ((sprkcf)privatekey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         this.spr_u2026_ = ((sprkcf)privatekey).spr_u00A7__u222F_/* $VF was: spr§∯ */();
         if (this.spr_u2031_ != null) {
            sprbj = new sprbgk(sprbj, this.spr_u2031_);
         }

         this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      } else {
         throw new InvalidKeyException(sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\th\tl\u0010mGs\u0015j\u0011b\u0013fGh\u0002zGs\u0006p\u0014f\u0003#\u0013lG[*P4"));
      }
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0005\u0012\u0007\u0015\u000e\u00193\u0019\u0014,\u0001\u000e\u0001\u0011\u0005\b\u0005\u000e@\t\u000e\u000f\u0015\f\u0010\u0013\u0012\b\u0005\u0018"
         )
      );
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte1 = sprref.spr_u322E__u20DE__u222F_/* $VF was: spr㈮⃞∯ */(this.spr_u203C_);
      return this.spr_u201D_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte = sprref.spr_u322E__u20DE__u222F_/* $VF was: spr㈮⃞∯ */(this.spr_u203C_);

      try {
         return this.spr_u201D_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      } catch (Exception exception) {
         if (exception instanceof IllegalStateException) {
            throw new SignatureException(exception.getMessage(), exception);
         } else {
            throw new SignatureException(exception.toString(), exception);
         }
      }
   }

   public sprtye(String s, sprgf sprgf, sprrmf sprrmf) {
      super(s);
      this.spr_u203C_ = sprgf;
      this.spr_u201D_ = sprrmf;
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(
         sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\td\u000em\u0002P\u0002w7b\u0015b\nf\u0013f\u0015#\u0012m\u0014v\u0017s\bq\u0013f\u0003")
      );
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprsaf) {
         sprbj sprbj = ((sprsaf)publickey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         this.spr_u2026_ = null;
         this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
      } else {
         throw new InvalidKeyException(
            sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\t\u000e\u0017\u000e\u0013\u0017\u0012@\f\u0015\u001e\f\u0015\u0003\\\u000b\u0019\u0019\\\u0010\u001d\u0013\u000f\u0005\u0018@\b\u000f\\813/"
            )
         );
      }
   }

   @Override
   public PrivateKey spr_uFE3B__uFEFF__u2014_/* $VF was: spr︻﻿— */() {
      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(
            sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0014j\u0000m\u0006w\u0012q\u0002#\ba\rf\u0004wGm\bwGj\t#\u0006#\u0014j\u0000m\u000em\u0000#\u0014w\u0006w\u0002"
            )
         );
      }

      sprkcf sprkcf = new sprkcf(this.spr_u2026_, (spremf)this.spr_u201D_.spr_uFE3B__uFEFF__u2014_/* $VF was: spr︻﻿— */());
      this.spr_u2026_ = null;
      return sprkcf;
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0005\u0012\u0007\u0015\u000e\u00193\u0019\u0014,\u0001\u000e\u0001\u0011\u0005\b\u0005\u000e@\t\u000e\u000f\u0015\f\u0010\u0013\u0012\b\u0005\u0018"
         )
      );
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprtye(String s) {
      super(s);
   }
}
