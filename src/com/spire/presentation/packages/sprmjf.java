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

public class sprmjf extends CipherSpi {
   private AlgorithmParameters spr_u2018_;
   private spruof spr_u2020_;
   private sprsbi spr_u2026_;
   private sprejf spr_u203C_;
   private sprnhg spr_u201D_;
   private final String spr_u2031_;

   public sprmjf(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprmjf sprmjf;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprsbi.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */(">{3=):5{3~1\u007f}j<h<w8n8h}"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }

         sprmjf = this;
      } else {
         sprmjf = this;
      }

      sprmjf.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public int engineGetKeySize(Key key) {
      return 2048;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@ptuy\u007fw1"))
            .append(s)
            .append(sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */(":(t6t2m3"))
            .toString()
      );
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
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      if (i != 3) {
         throw new InvalidKeyException(sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("~~}i1CTSCUEOZUH0bea`~beuu"));
      }

      try {
         sprsgg sprsgg = new sprsgg(this.spr_u2020_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte1 = sprsgg.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, sprsgg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */()));
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u2026_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
         sprtpk sprtpk = new sprtpk(abyte1);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtpk);
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, sprsgg.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */(), abyte.length);
         SecretKeySpec secretkeyspec = new SecretKeySpec(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte2, 0, abyte2.length), s);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
         return secretkeyspec;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("o3{?v8:)u}\u007f%n/{>n}Q\tI}i8y/\u007f) }"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (sprull sprull) {
         throw new InvalidKeyException(
            new StringBuilder().insert(0, sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u007fqs|t0e\u007f1uidcqrd1[EC1ctscue*1")).append(sprull.getMessage()).toString()
         );
      }
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new IllegalStateException(sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("T2n}i(j-u/n8~}s3:<:*h<j-s3}}w2~8"));
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^~d1cd`a\u007fcdtt1y\u007f0p0fbp`ay\u007fw1}~tt"));
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u2026_ = new sprsbi(sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c_\u000e7\u0016M\r"));
      } else {
         if (!(algorithmparameterspec instanceof sprsbi)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, this.spr_u2031_).append(sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1sp~1\u007f\u007f|h0psruad1[ECAqcq|ueucCaur")).toString()
            );
         }

         this.spr_u2026_ = (sprsbi)algorithmparameterspec;
         j = i;
      }

      if (j == 3) {
         if (key instanceof sprejf) {
            this.spr_u203C_ = (sprejf)key;
            this.spr_u201D_ = new sprnhg(sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom));
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012t1c}{}"))
                  .append(this.spr_u2031_)
                  .append(sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0aes|xs1{ti1sp~1rt0dctt1v~b1gcqa`x~v"))
                  .toString()
            );
         }
      } else if (i == 4) {
         if (key instanceof spruof) {
            this.spr_u2020_ = (spruof)key;
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012t1c}{}"))
                  .append(this.spr_u2031_)
                  .append(sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1`cygqeu1{ti1sp~1rt0dctt1v~b1e\u007fgcqa`x~v"))
                  .toString()
            );
         }
      } else {
         throw new InvalidParameterException(sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001es-r8h}u3v$:+{1s9:;u/:*h<j-s3}ro3m/{-j4t:"));
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^~d1cd`a\u007fcdtt1y\u007f0p0fbp`ay\u007fw1}~tt"));
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      if (key.getEncoded() == null) {
         throw new InvalidKeyException(sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e{3t2n}m/{-:6\u007f$6}t(v1:8t>u9s3}s"));
      }

      try {
         sprki sprki = this.spr_u201D_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u203C_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u2026_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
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
               .insert(0, sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d~pr}u1d~0vu\u007fucqeu1[EC1ctscue*1"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (DestroyFailedException destroyfailedexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(0, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("o3{?v8:)u}~8i)h2c}s3n8h4w}l<v(\u007f. }"))
               .append(destroyfailedexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprmjf sprmjf;
      if (this.spr_u2018_ == null) {
         try {
            this.spr_u2018_ = AlgorithmParameters.getInstance(this.spr_u2031_, "BCPQC");
            this.spr_u2018_.init(this.spr_u2026_);
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(exception.toString(), exception);
         }

         sprmjf = this;
      } else {
         sprmjf = this;
      }

      return sprmjf.spr_u2018_;
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder().insert(0, sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Sp~\u007f\u007fe0bea`~be0|\u007fuu1")).append(s).toString()
      );
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new IllegalStateException(sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("T2n}i(j-u/n8~}s3:<:*h<j-s3}}w2~8"));
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }
}
