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

public class sprbnf extends CipherSpi {
   private final String spr_u2018_;
   private sprvlf spr_u2020_;
   private sprbmf spr_u2026_;
   private sprsbi spr_u203C_;
   private sprbcg spr_u201D_;
   private AlgorithmParameters spr_u2031_;

   @Override
   public int engineGetKeySize(Key key) {
      return 2048;
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      if (key.getEncoded() == null) {
         throw new InvalidKeyException(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dQ0^1D~G,Q.\u00105U'\u001c~^+\\2\u0010;^=_:Y0Wp"));
      }

      try {
         sprki sprki = this.spr_u201D_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(this.spr_u2026_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u203C_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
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
               .insert(0, sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u001cp\u0010}\u00171\u0006~Rv\u0017\u007f\u0017c\u0013e\u001719E!1\u0001t\u0011c\u0017eH1"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (DestroyFailedException destroyfailedexception) {
         throw new IllegalBlockSizeException(
            new StringBuilder()
               .insert(0, sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("E0Q<\\;\u0010*_~T;C*B1I~Y0D;B7]~F?\\+U-\n~"))
               .append(destroyfailedexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder().insert(0, sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1p\u001c\u007f\u001deRb\u0007a\u0002~\u0000eR|\u001du\u00171")).append(s).toString()
      );
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprbnf sprbnf;
      if (this.spr_u2031_ == null) {
         try {
            this.spr_u2031_ = AlgorithmParameters.getInstance(this.spr_u2018_, "BCPQC");
            this.spr_u2031_.init(this.spr_u203C_);
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(exception.toString(), exception);
         }

         sprbnf = this;
      } else {
         sprbnf = this;
      }

      return sprbnf.spr_u2031_;
   }

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~1D~C+@._,D;T~Y0\u0010?\u0010)B?@.Y0W~]1T;"));
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"p\u0016u\u001b\u007f\u00151"))
            .append(s)
            .append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+^5^1G0"))
            .toString()
      );
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      throw new IllegalStateException(
         sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<~\u00061\u0001d\u0002a\u001dc\u0006t\u00161\u001b\u007fRpRf\u0000p\u0002a\u001b\u007f\u00151\u001f~\u0016t")
      );
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new IllegalStateException(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~1D~C+@._,D;T~Y0\u0010?\u0010)B?@.Y0W~]1T;"));
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      int j;
      if (algorithmparameterspec == null) {
         j = i;
         this.spr_u203C_ = new sprsbi(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("P7B_Z%A"));
      } else {
         if (!(algorithmparameterspec instanceof sprsbi)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, this.spr_u2018_).append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~S?^~_0\\'\u0010?S=U.D~{\nc\u000eQ,Q3U*U,c.U=")).toString()
            );
         }

         this.spr_u203C_ = (sprsbi)algorithmparameterspec;
         j = i;
      }

      if (j == 3) {
         if (key instanceof sprbmf) {
            this.spr_u2026_ = (sprbmf)key;
            this.spr_u201D_ = new sprbcg(sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom));
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u001c}\u000b1\u00131"))
                  .append(this.spr_u2018_)
                  .append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010.E<\\7S~[;I~S?^~R;\u0010+C;T~V1B~G,Q.@7^9"))
                  .toString()
            );
         }
      } else if (i == 4) {
         if (key instanceof sprvlf) {
            this.spr_u2020_ = (sprvlf)key;
         } else {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u001c}\u000b1\u00131"))
                  .append(this.spr_u2018_)
                  .append(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~@,Y(Q*U~[;I~S?^~R;\u0010+C;T~V1B~E0G,Q.@7^9"))
                  .toString()
            );
         }
      } else {
         throw new InvalidParameterException(
            sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "R\u001ba\u001at\u00001\u001d\u007f\u001ehRg\u0013}\u001buRw\u001dcRf\u0000p\u0002a\u001b\u007f\u0015>\u0007\u007f\u0005c\u0013a\u0002x\u001cv"
            )
         );
      }
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new IllegalStateException(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~1D~C+@._,D;T~Y0\u0010?\u0010)B?@.Y0W~]1T;"));
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw sprvhf.spr_u250C__u222C_/* $VF was: spr┌∬ */(invalidalgorithmparameterexception.getMessage(), invalidalgorithmparameterexception);
      }
   }

   public sprbnf(String s) throws NoSuchAlgorithmException {
      this.spr_u2018_ = s;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprbnf sprbnf;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprsbi.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0013\u007fUeRy\u0013\u007f\u0016}\u00171\u0002p\u0000p\u001ft\u0006t\u00001"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }

         sprbnf = this;
      } else {
         sprbnf = this;
      }

      sprbnf.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      if (i != 3) {
         throw new InvalidKeyException(sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1^2I~c\u001bs\fu\no\u0015u\u0007\u0010-E.@1B*U:"));
      }

      try {
         spruyf spruyf = new spruyf(this.spr_u2020_.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
         byte[] abyte1 = spruyf.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, spruyf.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */()));
         spryy spryy = sprqye.spr_u224C__u222F_/* $VF was: spr≌∯ */(this.spr_u203C_.spr_u2593__u233C_/* $VF was: spr▓⌼ */());
         sprtpk sprtpk = new sprtpk(abyte1);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
         spryy.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtpk);
         byte[] abyte2 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, spruyf.spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */(), abyte.length);
         SecretKeySpec secretkeyspec = new SecretKeySpec(spryy.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte2, 0, abyte2.length), s);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
         return secretkeyspec;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u007f\u0013s\u001etRe\u001d1\u0017i\u0006c\u0013r\u000619E!1\u0001t\u0011c\u0017eH1"))
               .append(illegalargumentexception.getMessage())
               .toString()
         );
      } catch (sprull sprull) {
         throw new InvalidKeyException(
            new StringBuilder().insert(0, sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("E0Q<\\;\u0010*_~U&D,Q=D~{\nc~C;S,U*\n~")).append(sprull.getMessage()).toString()
         );
      }
   }
}
