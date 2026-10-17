package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;

public class sprbhf extends Signature {
   private ByteArrayOutputStream spr_u2026_;
   private sprdzf spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprivf spr_u2031_;

   public sprbhf(sprdzf sprdzf, sprivf sprivf) {
      super(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(sprivf.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
      this.spr_u2031_ = sprivf;
      this.spr_u2026_ = new ByteArrayOutputStream();
      this.spr_u203C_ = sprdzf;
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u201D_ = securerandom;
      this.engineInitSign(privatekey);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte1 = this.spr_u2026_.toByteArray();
      this.spr_u2026_.reset();
      return this.spr_u203C_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2026_.write(abyte, i, j);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(
         sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004@\u0006G\u000fK2K\u0015~\u0000\\\u0000C\u0004Z\u0004\\A[\u000f]\u0014^\u0011A\u0013Z\u0004J")
      );
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      try {
         byte[] abyte = this.spr_u2026_.toByteArray();
         this.spr_u2026_.reset();
         return this.spr_u203C_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprcpf) {
         sprcpf sprcpf;
         sprozf sprozf = (sprcpf = (sprcpf)privatekey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         String s;
         if (this.spr_u2031_ != null && !(s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).equals(sprcpf.getAlgorithm())) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aG\u000e@\bZ\u001c\\\f\u000e\nA\u0007H\u0000I\u001c\\\fJIH\u0006\\I"))
                  .append(s)
                  .toString()
            );
         }

         if (this.spr_u201D_ != null) {
            boolean flag = true;
            this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(sprozf, this.spr_u201D_));
         } else {
            this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprozf);
         }
      } else {
         throw new InvalidKeyException(
            sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "[\u000fE\u000fA\u0016@A^\u0013G\u0017O\u0015KAE\u0004WA^\u0000]\u0012K\u0005\u000e\u0015AA|\u0000G\u000fL\u000eY"
            )
         );
      }
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2026_.write(i);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0007I\u0000@\f}\fZ9O\u001bO\u0004K\u001dK\u001b\u000e\u001c@\u001a[\u0019^\u0006\\\u001dK\r")
      );
   }

   public sprbhf(sprdzf sprdzf) {
      super(sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("| g/l.y"));
      this.spr_u2026_ = new ByteArrayOutputStream();
      this.spr_u203C_ = sprdzf;
      this.spr_u2031_ = null;
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      PublicKey publickey1;
      if (!(publickey instanceof sprpmf)) {
         try {
            publickey = new sprpmf(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()));
         } catch (Exception exception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(
                     0,
                     sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "[\u0007E\u0007A\u001e@I^\u001cL\u0005G\n\u000e\u0002K\u0010\u000e\u0019O\u001a]\fJIZ\u0006\u000e;O\u0000@\u000bA\u001e\u0014I"
                     )
                  )
                  .append(exception.getMessage())
                  .toString(),
               exception
            );
         }

         publickey1 = publickey;
      } else {
         publickey1 = publickey;
      }

      sprpmf sprpmf = (sprpmf)publickey1;
      String s;
      if (this.spr_u2031_ != null && !(s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).equals(sprpmf.getAlgorithm())) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\bI\u000fO\u0015[\u0013KAM\u000e@\u0007G\u0006[\u0013K\u0005\u000e\u0007A\u0013\u000e"))
               .append(s)
               .toString()
         );
      }

      this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprpmf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0007I\u0000@\f}\fZ9O\u001bO\u0004K\u001dK\u001b\u000e\u001c@\u001a[\u0019^\u0006\\\u001dK\r")
      );
   }
}
