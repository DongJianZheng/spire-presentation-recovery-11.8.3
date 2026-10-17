package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprrye extends SignatureSpi {
   private sprzuf spr_u2026_;
   private sprgf spr_u203C_;
   private SecureRandom spr_u201D_;
   private final sprlem spr_u2031_;

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      return this.spr_u2026_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("wuur|~A~fKsisvwowi2n|hgkbt`ow\u007f"));
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u00123\u0015:\u0019\u0007\u0019 ,5\u000e5\u00111\b1\u000et\t:\u000f!\f$\u0013&\b1\u0018")
      );
   }

   public sprrye(sprgf sprgf, sprlem sprlem, sprzuf sprzuf) {
      this.spr_u203C_ = sprgf;
      this.spr_u2031_ = sprlem;
      this.spr_u2026_ = sprzuf;
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte1 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         return this.spr_u2026_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprpze) {
         sprpze sprpze = (sprpze)publickey;
         if (!this.spr_u2031_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpze.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */())) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("HBS[UQH?)'-2h{||zfn`~2}}i2o`~w;vru~ao(;"))
                  .append(sprpze.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */())
                  .toString()
            );
         }

         sprbj sprbj = sprpze.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2026_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
      } else {
         throw new InvalidKeyException(
            sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0012?\u0012;\u000b:\\$\t6\u0010=\u001ft\u00171\u0005t\f5\u000f'\u00190\\ \u0013t/\u00044\u001d2\u0017/yNaJ")
         );
      }
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("wuur|~A~fKsisvwowi2n|hgkbt`ow\u007f"));
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u201D_ = securerandom;
      this.engineInitSign(privatekey);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprgcf) {
         sprgcf sprgcf = (sprgcf)privatekey;
         if (!this.spr_u2031_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprgcf.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */())) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(
                     0,
                     sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "/\u00044\u001d2\u0017/yNaJt\u000f=\u001b:\u001d \t&\u0019t\u001a;\u000et\b&\u00191\\0\u00153\u0019'\bn\\"
                     )
                  )
                  .append(sprgcf.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */())
                  .toString()
            );
         }

         sprbj sprbj = sprgcf.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2026_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      } else {
         throw new InvalidKeyException(sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("n|p|teu2k`rdzf~2pwb2ksha~v;ft2HBS[UQH?)'-"));
      }
   }
}
