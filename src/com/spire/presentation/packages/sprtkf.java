package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;

public class sprtkf extends Signature {
   private SecureRandom spr_u2020_;
   private sprgm spr_u2026_;
   private sprgf spr_u203C_;
   private sprlk spr_u201D_;
   private sprag spr_u2031_;

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = this.spr_u203B__uFE3C_/* $VF was: spr※︼ */();
      }

      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public sprtkf(String s, sprgf sprgf) {
      super(s);
      this.spr_u203C_ = sprgf;
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u2020_ = securerandom;
      this.engineInitSign(privatekey);
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017l\u0015k\u001cg!g\u0006R\u0013p\u0013o\u0017v\u0017pRw\u001cq\u0007r\u0002m\u0000v\u0017f")
      );
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = this.spr_u203B__uFE3C_/* $VF was: spr※︼ */();
      }

      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f}\u000ez\u0007v:v\u001dC\ba\b~\fg\faIf\u0007`\u001cc\u0019|\u001bg\fw"));
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      sprvcg sprvcg = this.spr_u2031_.spr_u2121__u2013_/* $VF was: spr℡– */(abyte);
      byte[] abyte1 = sprnkf.spr_u322E__u20DE__u222F_/* $VF was: spr㈮⃞∯ */(this.spr_u203C_);
      sprvcg.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      return this.spr_u2031_.spr_u224B__u2013_/* $VF was: spr≋– */(sprvcg);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017l\u0015k\u001cg!g\u0006R\u0013p\u0013o\u0017v\u0017pRw\u001cq\u0007r\u0002m\u0000v\u0017f")
      );
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = this.spr_u203B__uFE3C_/* $VF was: spr※︼ */();
      }

      try {
         byte[] abyte = this.spr_u201D_.spr_u2046__u2013_/* $VF was: spr⁆– */((sprvcg)this.spr_u203C_);
         this.spr_u203C_ = null;
         return abyte;
      } catch (Exception exception) {
         if (exception instanceof IllegalStateException) {
            throw new SignatureException(exception.getMessage(), exception);
         } else {
            throw new SignatureException(exception.toString(), exception);
         }
      }
   }

   public sprtkf(String s) {
      super(s);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprcrf) {
         this.spr_u201D_ = (sprlk)((sprcrf)privatekey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         if (this.spr_u201D_.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() == 0L) {
            throw new InvalidKeyException(sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u001bz\u001fr\u001dvIx\fjIv\u0011{\bf\u001ag\fw"));
         }

         this.spr_u203C_ = null;
      } else {
         throw new InvalidKeyException(
            sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u001ci\u001cm\u0005lRr\u0000k\u0004c\u0006gRi\u0017{Rr\u0013q\u0001g\u0016\"\u0006mRN?Q")
         );
      }
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprdpf) {
         this.spr_u203C_ = new spreml();
         this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2031_ = (sprag)((sprdpf)publickey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
      } else {
         throw new InvalidKeyException(
            sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0007x\u0007|\u001e}Ic\u001cq\u0005z\n3\u0002v\u00103\u0019r\u001a`\fwIg\u000631^:@")
         );
      }
   }

   private sprgf spr_u203B__uFE3C_() throws SignatureException {
      try {
         return this.spr_u201D_.spr_u06E9__u00AC_();
      } catch (sprjig var2) {
         throw new SignatureException(var2.getMessage(), var2);
      }
   }
}
