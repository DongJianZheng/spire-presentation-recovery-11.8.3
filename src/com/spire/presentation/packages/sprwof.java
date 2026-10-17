package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;

public class sprwof extends Signature {
   private sprvbg spr_u203C_;
   private sprgf spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      return this.spr_u203C_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprlmf) {
         sprybg sprybg = ((sprlmf)privatekey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprybg);
      } else {
         throw new InvalidKeyException(sprksz.spr_u2156__u201C_/* $VF was: spr⅖“ */("NpPpTiU>KlRhZj^>P{B>K\u007fHm^z\u001bjT>kwXpR}"));
      }
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001db\u001fe\u0016i+i\f\\\u0019~\u0019a\u001dx\u001d~Xy\u0016\u007f\r|\bc\nx\u001dh")
      );
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprksz.spr_u2156__u201C_/* $VF was: spr⅖“ */("^p\\wU{h{ONZlZs^j^l\u001bkUmNnKqIj^z"));
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprmlf) {
         sprtvf sprtvf = ((sprmlf)publickey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtvf);
      } else {
         throw new InvalidKeyException(
            sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0016g\u0016c\u000fbX|\rn\u0014e\u001b,\u0013i\u0001,\bm\u000b\u007f\u001dhXx\u0017,(e\u001bb\u0011o")
         );
      }
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u2031_ = securerandom;
      this.engineInitSign(privatekey);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte1 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         return this.spr_u203C_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   public sprwof(sprgf sprgf, sprvbg sprvbg) {
      super(sprksz.spr_u2156__u201C_/* $VF was: spr⅖“ */("kwXpR}"));
      this.spr_u201D_ = sprgf;
      this.spr_u203C_ = sprvbg;
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001db\u001fe\u0016i+i\f\\\u0019~\u0019a\u001dx\u001d~Xy\u0016\u007f\r|\bc\nx\u001dh")
      );
   }
}
