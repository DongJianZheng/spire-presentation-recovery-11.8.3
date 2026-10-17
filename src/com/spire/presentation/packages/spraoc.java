package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;

public class spraoc extends CipherSpi {
   private ByteArrayOutputStream spr_u00A9_;
   private sprhgb spr_u2019_;
   private sprhgb spr_u00B6_;
   private AlgorithmParameters spr_u201C_;
   private sprhfd spr_u2018_;
   private sprpmb spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_ = -1;
   private int spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public byte[] engineGetIV() {
      return null;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(
            sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u00023D)C5\u00023\u00071\u0006}\u0010(\u0013-\u000f4\u00069C-\u0002/\u00020\u0006)\u0006/C.\u00138\u0000")
         );
      }
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      byte[] abyte2;
      System.arraycopy(abyte2 = this.engineDoFinal(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      String s1;
      if ((s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\t\\\u0003"))) {
         this.spr_u2026_ = false;
      } else if (s1.equals(sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0015\"\u00180"))) {
         this.spr_u2026_ = true;
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("%s(5225g6b)`22+}\"wf")).append(s).toString());
      }
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if (!(s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u00123\u001c'\u0019*\u0013$"))) {
         if (!s1.equals(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\rQ\u0015'\u0016S\u0002V\u000f\\\u0001"))) {
            if (!s1.equals(sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r(\u001e0j3\u001c'\u0019*\u0013$"))) {
               throw new NoSuchPaddingException(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("b'v\"{(uf|)ffs0s/~'p*wfe/f.2\u000fW\u0015Q/b.w4"));
            }
         }
      }
   }

   @Override
   public int engineGetBlockSize() {
      return this.spr_u2018_.spr_u2531_/* $VF was: spr┱ */() != null ? this.spr_u2018_.spr_u2531_/* $VF was: spr┱ */().spr_u257C_/* $VF was: spr╼ */() : 0;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
      this.spr_u2019_ = null;
      spraoc spraoc;
      if (algorithmparameterspec == null) {
         spraoc = this;
         this.spr_u2020_ = sprlqc.spr_u25A6__u2031_/* $VF was: spr▦‱ */(this.spr_u2018_);
      } else {
         if (!(algorithmparameterspec instanceof sprpmb)) {
            throw new InvalidAlgorithmParameterException(
               sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e(\u0010)C?\u0006}\u0013<\u0010.\u00069C\u0014&\u000eC-\u0002/\u00020\u0006)\u0006/\u0010")
            );
         }

         this.spr_u2020_ = (sprpmb)algorithmparameterspec;
         spraoc = this;
      }

      byte[] abyte;
      if ((abyte = spraoc.spr_u2020_.spr_u2587__u2013_/* $VF was: spr▇– */()) != null) {
         if (this.spr_u201D_ == 0) {
            throw new InvalidAlgorithmParameterException(
               sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\t\\\u0005Wfb4w5w(ff{(2\u000fW\u00152\u0016s4s+w2w4afe.w(2(}(wf`#c3{4w\"")
            );
         }

         if (abyte.length != this.spr_u201D_) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013,\u0013 \u0018C4\r}*\u00180}3<\u0011<\u000e8\u00178\u0011.C3\u00068\u0007.C)\f}\u00018C"))
                  .append(this.spr_u201D_)
                  .append(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("fp?f#af~)|!"))
                  .toString()
            );
         }
      }

      if (i != 1 && i != 3) {
         if (i != 2 && i != 4) {
            throw new InvalidKeyException(sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e(\u0010)C?\u0006}\u0013<\u0010.\u00069C\u0018 }\b8\u001a"));
         }

         if (key instanceof sprab) {
            this.spr_u00B6_ = sprjkc.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
            spraoc = this;
         } else {
            if (!(key instanceof sprob)) {
               throw new InvalidKeyException(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f3a22$wfb'a5w\"24w%{6{#|25526`/d'f#2\u0003Qfy#kft)`fv#q4k6f/}("));
            }

            sprob sprobxx;
            sprob sprobx = sprobxx = (sprob)key;
            spraoc = this;
            this.spr_u2019_ = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprobxx.spr_u2155_/* $VF was: spr⅕ */());
            this.spr_u00B6_ = sprjkc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprobx.spr_u252B_/* $VF was: spr┫ */());
         }
      } else if (key instanceof sprvb) {
         this.spr_u00B6_ = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         spraoc = this;
      } else {
         if (!(key instanceof sprob)) {
            throw new InvalidKeyException(
               sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u000e(\u0010)C?\u0006}\u0013<\u0010.\u00069C/\u0006>\n-\n8\r)D.C-\u0016?\u000f4\u0000}&\u001eC6\u0006$C;\f/C8\r>\u0011$\u0013)\n2\r"
               )
            );
         }

         sprob sprobxxx;
         sprob sprobx = sprobxxx = (sprob)key;
         spraoc = this;
         this.spr_u00B6_ = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprobxxx.spr_u2155_/* $VF was: spr⅕ */());
         this.spr_u2019_ = sprjkc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprobx.spr_u252B_/* $VF was: spr┫ */());
      }

      spraoc.spr_u2031_ = securerandom;
      this.spr_u203C_ = i;
      this.spr_u00A9_.reset();
   }

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof sprjb) {
         return ((sprjb)key).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */();
      } else {
         throw new IllegalArgumentException(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("(}22'|fW\u00052-w?"));
      }
   }

   @Override
   public int engineGetOutputSize(int i) {
      int j = this.spr_u2018_.spr_u2444_/* $VF was: spr⑄ */().spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      if (this.spr_u00B6_ == null) {
         throw new IllegalStateException(sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\n-\u000b8\u0011}\r2\u0017}\n3\n)\n<\u000f4\u00108\u0007"));
      }

      int k = 1 + 2 * (((sprjb)this.spr_u00B6_).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */() + 7) / 8;
      int l;
      spraoc spraoc;
      if (this.spr_u2018_.spr_u2531_/* $VF was: spr┱ */() == null) {
         l = i;
         spraoc = this;
      } else if (this.spr_u203C_ != 1 && this.spr_u203C_ != 3) {
         if (this.spr_u203C_ != 2 && this.spr_u203C_ != 4) {
            throw new IllegalStateException(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("q/b.w42(}22/|/f/s*{5w\""));
         }

         spraoc = this;
         l = this.spr_u2018_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i - j - k);
      } else {
         spraoc = this;
         l = this.spr_u2018_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
      }

      if (spraoc.spr_u203C_ == 1 || this.spr_u203C_ == 3) {
         return this.spr_u00A9_.size() + j + k + l;
      } else if (this.spr_u203C_ != 2 && this.spr_u203C_ != 4) {
         throw new IllegalStateException(sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\n-\u000b8\u0011}\r2\u0017}\n3\n)\n<\u000f4\u00108\u0007"));
      } else {
         return this.spr_u00A9_.size() - j - k + l;
      }
   }

   public spraoc(sprhfd sprhfd) {
      this.spr_u00A9_ = new ByteArrayOutputStream();
      this.spr_u201C_ = null;
      this.spr_u2020_ = null;
      this.spr_u2026_ = false;
      this.spr_u2019_ = null;
      this.spr_u2018_ = sprhfd;
      this.spr_u201D_ = 0;
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (j != 0) {
         this.spr_u00A9_.write(abyte, i, j);
      }

      byte[] abyte1 = this.spr_u00A9_.toByteArray();
      this.spr_u00A9_.reset();
      sprt sprt = new sprxcd(
         this.spr_u2020_.spr_u2527__u2030_/* $VF was: spr┧‰ */(),
         this.spr_u2020_.spr_u2529__u2030_/* $VF was: spr┩‰ */(),
         this.spr_u2020_.spr_u2506__u2031_/* $VF was: spr┆‱ */(),
         this.spr_u2020_.spr_u2539__u2030_/* $VF was: spr┹‰ */()
      );
      if (this.spr_u2020_.spr_u2587__u2013_/* $VF was: spr▇– */() != null) {
         sprt = new sprnjd(sprt, this.spr_u2020_.spr_u2587__u2013_/* $VF was: spr▇– */());
      }

      sprqid sprqid = ((sprfld)this.spr_u00B6_).spr_u25D1_/* $VF was: spr◑ */();
      if (this.spr_u2019_ == null) {
         if (this.spr_u203C_ == 1 || this.spr_u203C_ == 3) {
            sprmdd sprmdd = new sprmdd();
            sprmdd.spr_u250D_/* $VF was: spr┍ */(new sprdld(sprqid, this.spr_u2031_));
            sprejd sprejd = new sprejd(sprmdd, new sprolc(this));

            try {
               this.spr_u2018_.spr_u2593__uFE3C_/* $VF was: spr▓︼ */(this.spr_u00B6_, sprt, sprejd);
               return this.spr_u2018_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (Exception exception) {
               throw new BadPaddingException(exception.getMessage());
            }
         } else {
            if (this.spr_u203C_ != 2 && this.spr_u203C_ != 4) {
               throw new IllegalStateException(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("q/b.w42(}22/|/f/s*{5w\""));
            }

            try {
               this.spr_u2018_.spr_u3028__uFE3C_/* $VF was: spr〨︼ */(this.spr_u00B6_, sprt, new sprqvc(sprqid));
               return this.spr_u2018_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (sprpjd sprpjd) {
               throw new BadPaddingException(sprpjd.getMessage());
            }
         }
      } else {
         try {
            spraoc spraoc;
            if (this.spr_u203C_ != 1 && this.spr_u203C_ != 3) {
               spraoc = this;
               this.spr_u2018_.spr_u2536__uFE3C_/* $VF was: spr┶︼ */(false, this.spr_u00B6_, this.spr_u2019_, sprt);
            } else {
               spraoc = this;
               this.spr_u2018_.spr_u2536__uFE3C_/* $VF was: spr┶︼ */(true, this.spr_u2019_, this.spr_u00B6_, sprt);
            }

            return spraoc.spr_u2018_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
         } catch (Exception exception1) {
            throw new BadPaddingException(exception1.getMessage());
         }
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      spraoc spraoc;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprpmb.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000<\r3\f)C/\u0006>\f:\r4\u00108C-\u0002/\u00020\u0006)\u0006/\u0010gC"))
                  .append(exception.toString())
                  .toString()
            );
         }

         spraoc = this;
      } else {
         spraoc = this;
      }

      spraoc.spr_u201C_ = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   public spraoc(sprhfd sprhfd, int i) {
      this.spr_u00A9_ = new ByteArrayOutputStream();
      this.spr_u201C_ = null;
      this.spr_u2020_ = null;
      this.spr_u2026_ = false;
      this.spr_u2019_ = null;
      this.spr_u2018_ = sprhfd;
      this.spr_u201D_ = i;
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      spraoc spraoc;
      if (this.spr_u201C_ == null && this.spr_u2020_ != null) {
         try {
            this.spr_u201C_ = AlgorithmParameters.getInstance(sprwsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fW\u0015"), "BC");
            this.spr_u201C_.init(this.spr_u2020_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         spraoc = this;
      } else {
         spraoc = this;
      }

      return spraoc.spr_u201C_;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u00A9_.write(abyte, i, j);
      return null;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u00A9_.write(abyte, i, j);
      return 0;
   }
}
