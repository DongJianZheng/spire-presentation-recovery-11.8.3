package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.interfaces.DHKey;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;

public class sprtmc extends sprcqc {
   private sprokd spr_u201D_;
   private AlgorithmParameterSpec spr_u2031_;
   private AlgorithmParameters spr_u2026_;

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if ((s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0016H\u0018\\\u001dQ\u0017_"))) {
         this.spr_u201D_ = new sprokd(new spruid());
      } else if (s1.equals(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010}\u0003eqf\u0001r\u0004\u007f\u000eq"))) {
         this.spr_u201D_ = new sprokd(new sprpmd(new spruid()));
      } else if (s1.equals(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010K\u0016!n!o5hH\u0018\\\u001dQ\u0017_"))) {
         this.spr_u201D_ = new sprokd(new sprfkd(new spruid()));
      } else if (s1.equals(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0001s\u0010f\u0001r\u0004\u007f\u000eq"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(OAEPParameterSpec.DEFAULT);
      } else if (s1.equals(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0018]\tO\u0010L\u0011U\u001d-\u0018V\u001dU\u001e^hH\u0018\\\u001dQ\u0017_"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("MD5", sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rq\u0006\u0007"), new MGF1ParameterSpec("MD5"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016Y\u001cH\u000eQ\rP\nP\u0018)\u0018V\u001dU\u001e^hH\u0018\\\u001dQ\u0017_"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(OAEPParameterSpec.DEFAULT);
      } else if (s1.equals(
         sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fw\u0005f\u0017\u007f\u0014~\u0013~\u0001\u0004r\u0002\u0001x\u0004{\u0007pqf\u0001r\u0004\u007f\u000eq")
      )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-224", sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014_\u001f)"), new MGF1ParameterSpec("SHA-224"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(
         sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fw\u0005f\u0017\u007f\u0014~\u0013~\u0001\u0004u\u0000\u0001x\u0004{\u0007pqf\u0001r\u0004\u007f\u000eq")
      )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-256", sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014_\u001f)"), MGF1ParameterSpec.SHA256, PSpecified.DEFAULT)
         );
      } else if (s1.equals(
         sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fw\u0005f\u0017\u007f\u0014~\u0013~\u0001\u0005x\u0002\u0001x\u0004{\u0007pqf\u0001r\u0004\u007f\u000eq")
      )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-384", sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014_\u001f)"), MGF1ParameterSpec.SHA384, PSpecified.DEFAULT)
         );
      } else if (s1.equals(
         sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fw\u0005f\u0017\u007f\u0014~\u0013~\u0001\u0003q\u0004\u0001x\u0004{\u0007pqf\u0001r\u0004\u007f\u000eq")
      )) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-512", sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014_\u001f)"), MGF1ParameterSpec.SHA512, PSpecified.DEFAULT)
         );
      } else {
         throw new NoSuchPaddingException(
            new StringBuilder().insert(0, s).append(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("`C.W6W)Z!T,S`A)B(\u0016\u0005Z\u0007W-W,\u0018")).toString()
         );
      }
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u201D_.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte, i, j);
      return 0;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("#W.\u00114\u0016(W.R,S`F!D![%B%D3\u0016)X`s,q![!Z"));
   }

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof spryb) {
         spryb spryb;
         return (spryb = (spryb)key).spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength();
      } else if (key instanceof DHKey) {
         DHKey dhkey;
         return (dhkey = (DHKey)key).getParams().getP().bitLength();
      } else {
         throw new IllegalArgumentException(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("v6lyy78\u001ct\u001ey4y582} 9"));
      }
   }

   @Override
   public int engineGetOutputSize(int i) {
      return this.spr_u201D_.spr_u2502_/* $VF was: spr│ */();
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprtmc sprtmc;
      if (this.spr_u2026_ == null && this.spr_u2031_ != null) {
         try {
            this.spr_u2026_ = AlgorithmParameters.getInstance(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fw\u0005f"), "BC");
            this.spr_u2026_.init(this.spr_u2031_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprtmc = this;
      } else {
         sprtmc = this;
      }

      return sprtmc.spr_u2026_;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException {
      if (algorithmparameterspec != null) {
         throw new IllegalArgumentException(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("C.].Y7X`F!D![%B%D`B9F%\u0018"));
      }

      sprt sprt;
      SecureRandom securerandom1;
      if (key instanceof sprsb) {
         sprt = sprzqc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         securerandom1 = securerandom;
      } else {
         if (!(key instanceof sprkb)) {
            throw new InvalidKeyException(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */(",v2v6o782} 8-a)}yh8k*}=8-wy]5_8u8t"));
         }

         sprt = sprzqc.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         securerandom1 = securerandom;
      }

      if (securerandom1 != null) {
         sprt = new spraed(sprt, securerandom);
      }

      switch (i) {
         case 1:
         case 3:

            this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
            return;
         case 2:
         case 4:
            this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(false, sprt);
            return;
         default:
            throw new InvalidParameterException(
               new StringBuilder()
                  .insert(0, sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("m7s7w.vyw)u6|<8"))
                  .append(i)
                  .append(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("`F!E3S$\u00164Y`s,q![!Z"))
                  .toString()
            );
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      this.spr_u201D_.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte, i, j);

      try {
         return this.spr_u201D_.spr_u253F__u2046_/* $VF was: spr┿⁆ */();
      } catch (sprpjd sprpjd) {
         throw new BadPaddingException(sprpjd.getMessage());
      }
   }

   public sprtmc(sprh sprh) {
      this.spr_u201D_ = new sprokd(sprh);
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte, i, j);
      return null;
   }

   @Override
   public int engineGetBlockSize() {
      return this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */();
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      String s1;
      if (!(s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017W\u0017]"))
         && !s1.equals(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0003t"))) {
         throw new NoSuchAlgorithmException(new StringBuilder().insert(0, sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("{8v~lyk,h)w+lyu6|<8")).append(s).toString());
      }
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException {
      this.spr_u201D_.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte, i, j);

      byte[] abyte2;
      try {
         abyte2 = this.spr_u201D_.spr_u253F__u2046_/* $VF was: spr┿⁆ */();
      } catch (sprpjd sprpjd) {
         throw new BadPaddingException(sprpjd.getMessage());
      }

      int l;
      for (int i1 = l = 0; i1 != abyte2.length; i1 = l) {
         int j1 = k + l;
         byte b0 = abyte2[l];
         l++;
         abyte1[j1] = b0;
      }

      return abyte2.length;
   }


   private void spr_u2242__u2022_(javax.crypto.spec.OAEPParameterSpec arg0) throws javax.crypto.NoSuchPaddingException {
      java.security.spec.AlgorithmParameterSpec recoveredValue0 = ((javax.crypto.spec.OAEPParameterSpec)(arg0)).getMGFParameters();
      java.security.spec.MGF1ParameterSpec recoveredValue1 = (java.security.spec.MGF1ParameterSpec)((java.lang.Object)(recoveredValue0));
      java.security.spec.MGF1ParameterSpec recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = ((java.security.spec.MGF1ParameterSpec)(recoveredValue1)).getDigestAlgorithm();
      com.spire.presentation.packages.sprlc recoveredValue4 = com.spire.presentation.packages.sprflb.spr_u257B__u2022_((java.lang.String)(recoveredValue3));
      com.spire.presentation.packages.sprlc recoveredValue5 = recoveredValue4;
      if (!(recoveredValue4 != null)) {
         javax.crypto.NoSuchPaddingException recoveredValue15 = new javax.crypto.NoSuchPaddingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnhl.spr_u2156__u201C_((java.lang.String)(("v684y-{186vyW\u0018]\t8:w7k-j,{-w+8?w+8=q>}*lyy5\u007f6j0l1uc8"))))))))).append((java.lang.String)((((java.security.spec.MGF1ParameterSpec)(recoveredValue2)).getDigestAlgorithm())))))).toString())));
         throw recoveredValue15;
      }
      com.spire.presentation.packages.sprokd recoveredValue24 = new com.spire.presentation.packages.sprokd((com.spire.presentation.packages.sprh)((new com.spire.presentation.packages.spryid((com.spire.presentation.packages.sprh)((new com.spire.presentation.packages.spruid())), (com.spire.presentation.packages.sprlc)(recoveredValue5), (byte[])((((javax.crypto.spec.PSource.PSpecified)(((javax.crypto.spec.PSource.PSpecified)((java.lang.Object)((((javax.crypto.spec.OAEPParameterSpec)(arg0)).getPSource())))))).getValue()))))));
      ((com.spire.presentation.packages.sprtmc)(this)).spr_u201D_ = recoveredValue24;
      ((com.spire.presentation.packages.sprtmc)(this)).spr_u2031_ = arg0;
      return;
   }
}
