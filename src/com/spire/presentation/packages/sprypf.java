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

public class sprypf extends CipherSpi {
   private sprsbi spr_u2018_;
   private final String spr_u2020_;
   private spruhg spr_u2026_;
   private sprjjf spr_u203C_;
   private AlgorithmParameters spr_u201D_;
   private sprhtf spr_u2031_;

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      if (i != 3) {
         throw new InvalidKeyException(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fu\u000fbCH&X1^7D(^:;\u0010n\u0013k\fi\u0017~\u0007"));
      }

      try {
         sprpjg sprpjg = new sprpjg(this.spr_u203C_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte1 = sprpjg.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, sprpjg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */()));
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u2018_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
         sprtpk sprtpk = new sprtpk(abyte1);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtpk);
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, sprpjg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */(), abyte.length);
         SecretKeySpec secretkeyspec = new SecretKeySpec(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte2, 0, abyte2.length), s);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
         return secretkeyspec;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("I|]pPw\u001cfS2YjH`]qH2wFo2Ow_`Yf\u00062"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (sprull sprull) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\rz\u0001w\u0006;\u0017tC~\u001bo\u0011z\u0000oCP7HCh\u0006x\u0011~\u0017!C"))
               .append(sprull.getMessage())
               .toString()
         );
      }
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprypf sprypf;
      if (this.spr_u201D_ == null) {
         try {
            this.spr_u201D_ = AlgorithmParameters.getInstance(this.spr_u2020_, "BCPQC");
            this.spr_u201D_.init(this.spr_u2018_);
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(exception.toString(), exception);
         }

         sprypf = this;
      } else {
         sprypf = this;
      }

      return sprypf.spr_u201D_;
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("r}H2OgLbS`HwX2U|\u001cs\u001ceNsLbU|[2Q}Xw"));
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprypf sprypf;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprsbi.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000z\r<\u0017;\u000bz\r\u007f\u000f~Ck\u0002i\u0002v\u0006o\u0006iC"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }

         sprypf = this;
      } else {
         sprypf = this;
      }

      sprypf.engineInit(i, key, algorithmparameterspec, securerandom);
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
   public int engineGetKeySize(Key key) {
      return 2048;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("lsXvU|[2"))
            .append(s)
            .append(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u0016u\bu\fl\r"))
            .toString()
      );
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new IllegalStateException(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("r}H2OgLbS`HwX2U|\u001cs\u001ceNsLbU|[2Q}Xw"));
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      if (key.getEncoded() == null) {
         throw new InvalidKeyException(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(" z\ru\foCl\u0011z\u0013;\b~\u001a7Cu\u0016w\u000f;\u0006u\u0000t\u0007r\r|M"));
      }

      try {
         sprki sprki = this.spr_u2026_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u2031_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u2018_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
         sprtpk sprtpk = new sprtpk(sprki.spr_u2519__u2013_/* $VF was: spr┙– */());
         spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprtpk);
         byte[] abyte = sprki.spr_u2525__u2013_/* $VF was: spr┥– */();
         sprki.destroy();
         byte[] abyte1 = key.getEncoded();
         byte[] abyte2 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, spryy.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte1, 0, abyte1.length));
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         return abyte2;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(0, sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("gRs^~Y2H}\u001cuY|Y`]fY2wFo2Ow_`Yf\u00062"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (DestroyFailedException destroyfailedexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(0, sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\rz\u0001w\u0006;\u0017tC\u007f\u0006h\u0017i\fbCr\ro\u0006i\nvCm\u0002w\u0016~\u0010!C"))
               .append(destroyfailedexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder().insert(0, sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fsR|Sf\u001caIbL}Nf\u001c\u007fSvY2")).append(s).toString()
      );
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u2018_ = new sprsbi(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"^06(L3"));
      } else {
         if (!(algorithmparameterspec instanceof sprsbi)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, this.spr_u2020_).append(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("2_sR2S|Pk\u001cs_qYbH2wFoB]`]\u007fYfY`obYq")).toString()
            );
         }

         this.spr_u2018_ = (sprsbi)algorithmparameterspec;
         j = i;
      }

      if (j == 3) {
         if (key instanceof sprhtf) {
            this.spr_u2031_ = (sprhtf)key;
            this.spr_u2026_ = new spruhg(sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom));
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(",u\u000fbCzC"))
                  .append(this.spr_u2020_)
                  .append(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cbIpP{_2WwE2_sR2^w\u001cgOwX2Z}N2K`]bL{Ru"))
                  .toString()
            );
         }
      } else if (i == 4) {
         if (key instanceof sprjjf) {
            this.spr_u203C_ = (sprjjf)key;
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(",u\u000fbCzC"))
                  .append(this.spr_u2020_)
                  .append(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("2L`Ud]fY2WwE2_sR2^w\u001cgOwX2Z}N2I|K`]bL{Ru"))
                  .toString()
            );
         }
      } else {
         throw new InvalidParameterException(
            sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               " r\u0013s\u0006iCt\rw\u001a;\u0015z\u000fr\u0007;\u0005t\u0011;\u0014i\u0002k\u0013r\r|Ln\rl\u0011z\u0013k\nu\u0004"
            )
         );
      }
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   public sprypf(String s) throws NoSuchAlgorithmException {
      this.spr_u2020_ = s;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new IllegalStateException(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("r}H2OgLbS`HwX2U|\u001cs\u001ceNsLbU|[2Q}Xw"));
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\foCh\u0016k\u0013t\u0011o\u0006\u007fCr\r;\u0002;\u0014i\u0002k\u0013r\r|Cv\f\u007f\u0006")
      );
   }
}
