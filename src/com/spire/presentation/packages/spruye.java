package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;

public class spruye extends Signature implements sprzm {
   private SecureRandom spr_u2026_;
   private sprlem spr_u203C_;
   private sprgf spr_u201D_;
   private sprqrf spr_u2031_;

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */(".q,v%z\u0018z?O*m*r.k.mkj%l>o;p9k.{"));
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte = sprref.spr_u322E__u20DE__u222F_/* $VF was: spr㈮⃞∯ */(this.spr_u201D_);

      try {
         return this.spr_u2031_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      } catch (Exception exception) {
         if (exception instanceof IllegalStateException) {
            throw new SignatureException(exception.getMessage(), exception);
         } else {
            throw new SignatureException(exception.toString());
         }
      }
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprjbf) {
         sprbj sprbj = ((sprjbf)privatekey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         this.spr_u203C_ = ((sprjbf)privatekey).spr_u00A7__u222F_/* $VF was: spr§∯ */();
         if (this.spr_u2026_ != null) {
            sprbj = new sprbgk(sprbj, this.spr_u2026_);
         }

         this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      } else {
         throw new InvalidKeyException(sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("~I`IdPe\u0007{UbQjSn\u0007`Br\u0007{FxTnC+Sd\u0007SjXtFs"));
      }
   }

   @Override
   public boolean spr_u2526__uFEFF__u2014_/* $VF was: spr┦﻿— */() {
      return this.spr_u203C_ != null && this.spr_u2031_.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() != 0L;
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */(".q,v%z\u0018z?O*m*r.k.mkj%l>o;p9k.{"));
   }

   public spruye(String s, sprgf sprgf, sprqrf sprqrf) {
      super(s);
      this.spr_u201D_ = sprgf;
      this.spr_u2031_ = sprqrf;
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u2026_ = securerandom;
      this.engineInitSign(privatekey);
   }

   @Override
   public PrivateKey spr_uFE3B__uFEFF__u2014_/* $VF was: spr︻﻿— */() {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tb@eF\u007fRyB+HiMnD\u007f\u0007eH\u007f\u0007bI+F+Tb@eNe@+T\u007fF\u007fB"));
      }

      sprjbf sprjbf = new sprjbf(this.spr_u203C_, (sprpof)this.spr_u2031_.spr_uFE3B__uFEFF__u2014_/* $VF was: spr︻﻿— */());
      this.spr_u203C_ = null;
      return sprjbf;
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */(".q,v%z\u0018z?O*m*r.k.mkj%l>o;p9k.{"));
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public spruye(String s) {
      super(s);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte1 = sprref.spr_u322E__u20DE__u222F_/* $VF was: spr㈮⃞∯ */(this.spr_u201D_);
      return this.spr_u2031_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprrxe) {
         sprbj sprbj = ((sprrxe)publickey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         this.spr_u203C_ = null;
         this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
      } else {
         throw new InvalidKeyException(sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("ReLeH|I+W~EgNh\u0007`Br\u0007{FxTnC+Sd\u0007SjXtFs"));
      }
   }
}
