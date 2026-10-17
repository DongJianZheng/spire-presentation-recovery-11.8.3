package com.spire.presentation.packages;


import com.spire.presentation.packages.sprazh;
import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprcqj;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.spreoj;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprgkl;
import com.spire.presentation.packages.sprhh;
import com.spire.presentation.packages.spriko;
import com.spire.presentation.packages.sprjcl;
import com.spire.presentation.packages.sprjej;
import com.spire.presentation.packages.sprjel;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprtel;
import com.spire.presentation.packages.sprtji;
import com.spire.presentation.packages.sprtrj;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprwn;
import com.spire.presentation.packages.spryye;
import javax.crypto.spec.PSource;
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
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;

public class sprhrj extends sprcqj {
   private spreoj spr_u203C_buffer = new spreoj();
   private sprwn spr_u201D_;
   private AlgorithmParameterSpec spr_u2031_;
   private AlgorithmParameters spr_u203C_;

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
      if (k + this.engineGetOutputSize(j) > abyte1.length) {
         throw new ShortBufferException(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("0n+k*o\u007fy*}9~-;+t0;,s0i+;9t-;6u/n+5"));
      }

      if (abyte != null) {
         this.spr_u203C_buffer.write(abyte, i, j);
      }

      if (this.spr_u201D_ instanceof sprtel) {
         if (this.spr_u203C_buffer.size() > this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("]HF\u0007DRJO\tCHSH\u0007OH[\u0007lKnFDFE\u0007KKFDB"));
         }
      } else if (this.spr_u203C_buffer.size() > this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("o0t\u007fv*x7;;z+z\u007f}0i\u007f^3\\>v>w\u007fy3t<p"));
      }

      byte[] abyte2 = this.spr_uFE3C__u21A1_/* $VF was: spr︼↡ */();

      int l;
      for (int i1 = l = 0; i1 != abyte2.length; i1 = l) {
         int j1 = k + l;
         byte b0 = abyte2[l];
         l++;
         abyte1[j1] = b0;
      }

      return abyte2.length;
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprhrj sprhrj;
      if (this.spr_u203C_ == null && this.spr_u2031_ != null) {
         try {
            this.spr_u203C_ = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("hhby"));
            this.spr_u203C_.init(this.spr_u2031_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprhrj = this;
      } else {
         sprhrj = this;
      }

      return sprhrj.spr_u203C_;
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (abyte != null) {
         this.spr_u203C_buffer.write(abyte, i, j);
      }

      if (this.spr_u201D_ instanceof sprtel) {
         if (this.spr_u203C_buffer.size() > this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("o0t\u007fv*x7;;z+z\u007f}0i\u007f^3\\>v>w\u007fy3t<p"));
         }
      } else if (this.spr_u203C_buffer.size() > this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("]HF\u0007DRJO\tCHSH\u0007OH[\u0007lKnFDFE\u0007KKFDB"));
      }

      return this.spr_uFE3C__u21A1_/* $VF was: spr︼↡ */();
   }

   @Override
   public int engineGetBlockSize() {
      return this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */();
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if ((s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0010K\u001e_\u001bR\u0011\\"))) {
         this.spr_u201D_ = new sprtel();
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("wbdz\u0016yfmc`in"))) {
         this.spr_u201D_ = new sprgkl(new sprtel());
      } else if (s1.equals(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016H\u0010\"h\"i6nK\u001e_\u001bR\u0011\\"))) {
         this.spr_u201D_ = new sprjcl(new sprtel());
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("fflwyfmc`in"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(OAEPParameterSpec.DEFAULT);
      } else if (s1.equals(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u001e^\u000fL\u0016O\u0017V\u001b.\u001eU\u001bV\u0018]nK\u001e_\u001bR\u0011\\"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("MD5", spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("jna\u0018"), new MGF1ParameterSpec("MD5"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010Z\u001aK\bR\u000bS\fS\u001e*\u001eU\u001bV\u0018]nK\u001e_\u001bR\u0011\\"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(OAEPParameterSpec.DEFAULT);
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("hhbyp`sataf\u001b\u0015\u001dfgcd`o\u0016yfmc`in"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-224", sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\\\u0019*"), new MGF1ParameterSpec("SHA-224"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("hhbyp`sataf\u001b\u0012\u001ffgcd`o\u0016yfmc`in"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-256", sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\\\u0019*"), MGF1ParameterSpec.SHA256, PSpecified.DEFAULT)
         );
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("hhbyp`sataf\u001a\u001f\u001dfgcd`o\u0016yfmc`in"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-384", sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\\\u0019*"), MGF1ParameterSpec.SHA384, PSpecified.DEFAULT)
         );
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("hhbyp`sataf\u001c\u0016\u001bfgcd`o\u0016yfmc`in"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-512", sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\\\u0019*"), MGF1ParameterSpec.SHA512, PSpecified.DEFAULT)
         );
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("hhbyp`sataf\u001a\n\u001b\u0015\u001dfgcd`o\u0016yfmc`in"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec(
               sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fS\u001e(r)m/"),
               spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("jna\u0018"),
               new MGF1ParameterSpec(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fS\u001e(r)m/")),
               PSpecified.DEFAULT
            )
         );
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("hhbyp`sataf\u001a\n\u001b\u0012\u001ffgcd`o\u0016yfmc`in"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA3-256", sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\\\u0019*"), new MGF1ParameterSpec("SHA3-256"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("hhbyp`sataf\u001a\n\u001a\u001f\u001dfgcd`o\u0016yfmc`in"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec(
               sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fS\u001e(r(g/"),
               spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("jna\u0018"),
               new MGF1ParameterSpec(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fS\u001e(r(g/")),
               PSpecified.DEFAULT
            )
         );
      } else if (s1.equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("hhbyp`sataf\u001a\n\u001c\u0016\u001bfgcd`o\u0016yfmc`in"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec(
               sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fS\u001e(r.n)"),
               spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("jna\u0018"),
               new MGF1ParameterSpec(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fS\u001e(r.n)")),
               PSpecified.DEFAULT
            )
         );
      } else {
         throw new NoSuchPaddingException(
            new StringBuilder().insert(0, s).append(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\\IHQHNEFKKL\u0007^N]O\tbE`HJHK\u0007")).toString()
         );
      }
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u203C_buffer.write(abyte, i, j);
      return null;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u203C_buffer.write(abyte, i, j);
      return 0;
   }

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof sprhh) {
         sprhh sprhh;
         return (sprhh = (sprhh)key).spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength();
      } else if (key instanceof DHKey) {
         DHKey dhkey;
         return (dhkey = (DHKey)key).getParams().getP().bitLength();
      } else {
         throw new IllegalArgumentException(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("u0o\u007fz1;\u001aw\u0018z2z3;4~&:"));
      }
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidKeyException(
            new StringBuilder().insert(0, spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("lBLBB\u0006\t")).append(invalidalgorithmparameterexception.toString()).toString(),
            invalidalgorithmparameterexception
         );
      }
   }

   public sprhrj(sprwn sprwn) {
      this.spr_u201D_ = sprwn;
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      String s1;
      if (!(s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("ifil"))
         && !s1.equals(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u001cY"))) {
         throw new NoSuchAlgorithmException(
            new StringBuilder().insert(0, spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("JFG\u0000]\u0007ZRYWFU]\u0007DHMB\t")).append(s).toString()
         );
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      sprbj sprbj;
      AlgorithmParameterSpec algorithmparameterspec1;
      if (key instanceof DHPublicKey) {
         sprbj = sprtrj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         algorithmparameterspec1 = algorithmparameterspec;
      } else {
         if (!(key instanceof DHPrivateKey)) {
            throw new InvalidKeyException(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("*u4u0l1;4~&;+b/~\u007fk>h,~;;+t\u007f^3\\>v>w"));
         }

         sprbj = sprtrj.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         algorithmparameterspec1 = algorithmparameterspec;
      }

      SecureRandom securerandom1;
      if (algorithmparameterspec1 instanceof OAEPParameterSpec) {
         OAEPParameterSpec oaepparameterspec;
         algorithmparameterspec1 = oaepparameterspec = (OAEPParameterSpec)algorithmparameterspec;
         this.spr_u2031_ = algorithmparameterspec;
         if (!oaepparameterspec.getMGFAlgorithm().equalsIgnoreCase(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("jna\u0018"))
            && !oaepparameterspec.getMGFAlgorithm().equals(sprdl.spr_u21C6_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
            throw new InvalidAlgorithmParameterException(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("*u4u0l1;2z,p\u007f|:u:i>o6t1;9n1x+r0u\u007fh/~<r9r:\u007f"));
         }

         if (!(oaepparameterspec.getMGFParameters() instanceof MGF1ParameterSpec)) {
            throw new InvalidAlgorithmParameterException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\IBH^I\tjna\tWHUHJLSLUZ"));
         }

         sprgf sprgfx;
         if ((sprgfx = sprtji.spr_u257B__u2022_/* $VF was: spr╻• */(oaepparameterspec.getDigestAlgorithm())) == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("1t\u007fv>o<s\u007ft1;;r8~,o\u007fz3|0i6o7ve;"))
                  .append(oaepparameterspec.getDigestAlgorithm())
                  .toString()
            );
         }

         MGF1ParameterSpec mgf1parameterspec;
         sprgf sprgfx__local266_16;
         if ((sprgfx__local266_16 = sprtji.spr_u257B__u2022_/* $VF was: spr╻• */((mgf1parameterspec = (MGF1ParameterSpec)oaepparameterspec.getMGFParameters()).getDigestAlgorithm()))
            == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("IF\u0007DF]DA\u0007FI\tjna\tC@@LT]\u0007HKNH[N]OD\u001d\t"))
                  .append(mgf1parameterspec.getDigestAlgorithm())
                  .toString()
            );
         }

         this.spr_u201D_ = new sprjel(new sprtel(), sprgfx__local266_16, sprgfx__local266_16, ((PSpecified)oaepparameterspec.getPSource()).getValue());
         securerandom1 = securerandom;
      } else {
         if (algorithmparameterspec != null) {
            throw new InvalidAlgorithmParameterException(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("n1p1t(u\u007fk>i>v:o:i\u007fo&k:5"));
         }

         securerandom1 = securerandom;
      }

      if (securerandom1 != null) {
         sprbj = new sprbgk(sprbj, securerandom);
      }

      switch (i) {
         case 1:
         case 3:

            this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
            return;
         case 2:
         case 4:
            this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
            return;
         default:
            throw new InvalidParameterException(
               new StringBuilder()
                  .insert(0, spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\IBIFPG\u0007FWDHMB\t"))
                  .append(i)
                  .append(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fk>h,~;;+t\u007f^3\\>v>w"))
                  .toString()
            );
      }
   }

   @Override
   public int engineGetOutputSize(int i) {
      return this.spr_u201D_.spr_u2502_/* $VF was: spr│ */();
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("DHI\u000eS\tOHIMKL\u0007YF[FDB]B[T\tNG\u0007lKnFDFE"));
   }


   private void spr_u2242__u2022_(OAEPParameterSpec arg0) throws NoSuchPaddingException {
      MGF1ParameterSpec var2;
      sprgf var3;
      if ((var3 = sprtji.spr_u257B__u2022_((var2 = (MGF1ParameterSpec)arg0.getMGFParameters()).getDigestAlgorithm())) == null) {
         throw new NoSuchPaddingException((new StringBuilder()).insert(0, sprjej.spr_u2156__u201C_("u0;2z+x7;0u\u007fT\u001e^\u000f;<t1h+i*x+t-;9t-;;r8~,o\u007fz3|0i6o7ve;")).append(var2.getDigestAlgorithm()).toString());
      } else {
         this.spr_u201D_ = new sprjel(new sprtel(), var3, ((PSource.PSpecified)arg0.getPSource()).getValue());
         this.spr_u2031_ = arg0;
      }
   }

   private /* synthetic */ byte[] spr_uFE3C__u21A1_() throws BadPaddingException {
        try {
            sprhrj sprhrj2 = this;
            byte[] byArray = sprhrj2.spr_u201D_.spr_u250A_(sprhrj2.spr_u203C_buffer.spr_u322B__u20E1__u232C_(), 0, this.spr_u203C_buffer.size());
            return byArray;
        }
        catch (sprull sprull2) {
            throw new sprazh(sprjej.spr_u2156__u201C_((String)"n1z=w:;+t\u007f\u007f:x-b/o\u007fy3t<p"), (Throwable)sprull2);
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            throw new sprazh(spriko.spr_u2156__u201C_((String)"\\IHEEB\tSF\u0007MBJUPW]\u0007KKFDB"), (Throwable)arrayIndexOutOfBoundsException);
        }
        finally {
            this.spr_u203C_buffer.spr_u2510__u232C_();
        }
    }
}
