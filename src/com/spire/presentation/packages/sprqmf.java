package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;

public class sprqmf extends CipherSpi {
   private sprwuf spr_u201C_;
   private sprvei spr_u2018_;
   private sprsmg spr_u2020_;
   private AlgorithmParameters spr_u2026_;
   private sprosf spr_u203C_;
   private final String spr_u201D_;
   private sprcnf spr_u2031_;

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u2018_ = new sprsbi(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u001ehvp\fk"));
      } else {
         if (!(algorithmparameterspec instanceof sprvei)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, this.spr_u201D_)
                  .append(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0005;\bz\t4\n#F;\u00059\u0003*\u0012z-\u000e5\n\u0007(\u00077\u0003.\u0003(5*\u00039"))
                  .toString()
            );
         }

         this.spr_u2018_ = (sprvei)algorithmparameterspec;
         j = i;
      }

      sprqmf sprqmf;
      if (j == 3) {
         if (!(key instanceof sprcnf)) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("t5W\"\u001b:\u001b"))
                  .append(this.spr_u201D_)
                  .append(
                     spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("F*\u00138\n3\u0005z\r?\u001fz\u0005;\bz\u0004?F/\u0015?\u0002z\u00005\u0014z\u0011(\u0007*\u00163\b=")
                  )
                  .toString()
            );
         }

         this.spr_u2031_ = (sprcnf)key;
         sprqmf = this;
         this.spr_u2020_ = new sprsmg(sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom));
      } else {
         if (i != 4) {
            throw new InvalidParameterException(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("x2K3^)\u001b4U7B{M:W2_{]4I{L)Z+K2U<\u0014.U,I:K+R5\\"));
         }

         if (!(key instanceof sprosf)) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("t5W\"\u001b:\u001b"))
                  .append(this.spr_u201D_)
                  .append(
                     spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "z\u0016(\u000f,\u0007.\u0003z\r?\u001fz\u0005;\bz\u0004?F/\u0015?\u0002z\u00005\u0014z\u00134\u0011(\u0007*\u00163\b="
                     )
                  )
                  .toString()
            );
         }

         this.spr_u203C_ = (sprosf)key;
         sprqmf = this;
      }

      String s;
      if (sprqmf.spr_u201C_ != null && !(s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).equals(key.getAlgorithm())) {
         throw new InvalidKeyException(
            new StringBuilder().insert(0, spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u000f*\u000e?\u0014z\n5\u00051\u0003>F.\tz")).append(s).toString()
         );
      }
   }

   public sprqmf(sprwuf sprwuf) {
      this.spr_u201C_ = sprwuf;
      this.spr_u201D_ = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(sprwuf.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public int engineGetKeySize(Key key) {
      return 2048;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw sprvhf.spr_u250C__u222C_/* $VF was: spr┌∬ */(invalidalgorithmparameterexception.getMessage(), invalidalgorithmparameterexception);
      }
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      if (key.getEncoded() == null) {
         throw new InvalidKeyException(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("x:U5T/\u001b,I:K{P>Bw\u001b5N7W{^5X4_2U<\u0015"));
      }

      try {
         sprki sprki = this.spr_u2020_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u2031_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         spryy spryy = sprqye.spr_u2507__u222F_/* $VF was: spr┇∯ */(this.spr_u2018_, sprki.spr_u2519__u2013_/* $VF was: spr┙– */());
         byte[] abyte = sprki.spr_u2525__u2013_/* $VF was: spr┥– */();
         sprki.destroy();
         byte[] abyte1 = key.getEncoded();
         byte[] abyte2 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, spryy.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte1, 0, abyte1.length));
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return abyte2;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(0, spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\b;\u00046\u0003z\u00125F=\u00034\u0003(\u0007.\u0003z-\u000e5z\u0015?\u0005(\u0003.\\z"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (DestroyFailedException destroyfailedexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(0, sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */(".U:Y7^{O4\u001b?^(O)T\"\u001b2U/^)R6\u001b-Z7N>Ha\u001b"))
               .append(destroyfailedexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprqmf sprqmf;
      if (this.spr_u2026_ == null) {
         try {
            this.spr_u2026_ = AlgorithmParameters.getInstance(this.spr_u201D_, "BCPQC");
            this.spr_u2026_.init(this.spr_u2018_);
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(exception.toString(), exception);
         }

         sprqmf = this;
      } else {
         sprqmf = this;
      }

      return sprqmf.spr_u2026_;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new IllegalStateException(
         spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("(5\u0012z\u0015/\u0016*\t(\u0012?\u0002z\u000f4F;F-\u0014;\u0016*\u000f4\u0001z\u000b5\u0002?")
      );
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015T/\u001b(N+K4I/^?\u001b2U{Z{L)Z+K2U<\u001b6T?^"));
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      if (i != 3) {
         throw new InvalidKeyException(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\b6\u001fz5\u001f%\b#\u000e9\u0011#\u0003F)\u0013*\u00165\u0014.\u0003>"));
      }

      try {
         sprwjg sprwjg = new sprwjg(this.spr_u203C_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte1 = sprwjg.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, sprwjg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */()));
         spryy spryy = sprqye.spr_u2532__u222F_/* $VF was: spr┲∯ */(this.spr_u2018_, abyte1);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, sprwjg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */(), abyte.length);
         return new SecretKeySpec(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte2, 0, abyte2.length), s);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */(".U:Y7^{O4\u001b>C/I:X/\u001b\u0010o\b\u001b(^8I>Oa\u001b"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (sprull sprull) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00134\u00078\n?F.\tz\u0003\"\u0012(\u00079\u0012z-\u000e5z\u0015?\u0005(\u0003.\\z"))
               .append(sprull.getMessage())
               .toString()
         );
      }
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new IllegalStateException(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015T/\u001b(N+K4I/^?\u001b2U{Z{L)Z+K2U<\u001b6T?^"));
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder().insert(0, spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("%;\b4\t.F)\u0013*\u00165\u0014.F7\t>\u0003z")).append(s).toString()
      );
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bZ?_2U<\u001b"))
            .append(s)
            .append(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("F/\b1\b5\u00114"))
            .toString()
      );
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprqmf sprqmf;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprsbi.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("X:U|O{S:U?W>\u001b+Z)Z6^/^)\u001b"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }

         sprqmf = this;
      } else {
         sprqmf = this;
      }

      sprqmf.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("(5\u0012z\u0015/\u0016*\t(\u0012?\u0002z\u000f4F;F-\u0014;\u0016*\u000f4\u0001z\u000b5\u0002?")
      );
   }

   public sprqmf(String s) {
      this.spr_u201D_ = s;
      this.spr_u201C_ = null;
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }
}
