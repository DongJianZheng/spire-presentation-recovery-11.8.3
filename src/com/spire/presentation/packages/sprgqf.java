package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.ShortBufferException;

public class sprgqf extends sprjmf {
   private sprsvf spr_u2026_;
   private byte[] spr_u203C_;
   private sprkbg spr_u201D_;
   private sprqif spr_u2031_;

   @Override
   public byte[] engineGenerateSecret() throws IllegalStateException {
      byte[] abyte = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u203C_, (byte)0);
      return abyte;
   }

   public sprgqf() {
      super(spryvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0015"), null);
   }

   @Override
   public void spr_u2326__u222F_/* $VF was: spr⌦∯ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fk5F-~'.&a'}b`-zb|'\u007f7g0kb~#|#c'z'|1"));
   }

   @Override
   public void engineInit(Key key, SecureRandom securerandom) throws InvalidKeyException {
      if (key != null) {
         this.spr_u2026_ = new sprsvf();
         this.spr_u2026_.spr_u2547__u2013_/* $VF was: spr╇– */(((sprssf)key).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
      } else {
         this.spr_u201D_ = new sprkbg(securerandom);
      }
   }

   @Override
   public Key engineDoPhase(Key key, boolean i) throws InvalidKeyException, IllegalStateException {
      if (!i) {
         throw new IllegalStateException(spryvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("O8v\u0015n-d}b<o}n3m$!?d}c8u*d8o}u*n}q<s)h8rs"));
      } else {
         this.spr_u2031_ = (sprqif)key;
         if (this.spr_u201D_ != null) {
            sprjog sprjog = this.spr_u201D_.spr_u232D__u00AC_/* $VF was: spr⌭¬ */((spryye)this.spr_u2031_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
            this.spr_u203C_ = sprjog.spr_u2539__u2327_/* $VF was: spr┹⌧ */();
            return new sprqif((spryvf)sprjog.spr_u2157_/* $VF was: spr⅗ */());
         } else {
            this.spr_u203C_ = this.spr_u2026_.spr_u2531__u2013_/* $VF was: spr┱– */(this.spr_u2031_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
            return null;
         }
      }
   }

   @Override
   public int engineGenerateSecret(byte[] abyte, int i) throws IllegalStateException, ShortBufferException {
      System.arraycopy(this.spr_u203C_, 0, abyte, i, this.spr_u203C_.length);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u203C_, (byte)0);
      return this.spr_u203C_.length;
   }

   @Override
   public byte[] spr_u257D__u222F_/* $VF was: spr╽∯ */() {
      return this.engineGenerateSecret();
   }
}
