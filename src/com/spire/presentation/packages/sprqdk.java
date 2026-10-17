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
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;

public class sprqdk extends sprcqj {
   private AlgorithmParameters spr_u00AE_;
   private final sprrr spr_u00A9_ = new sprdki();
   private int spr_u2019_ = -1;
   private ByteArrayOutputStream spr_u00B6_ = new ByteArrayOutputStream();
   private final int spr_u201C_;
   private spryye spr_u2018_;
   private SecureRandom spr_u2020_;
   private sprvsk spr_u2026_;
   private sprcsh spr_u203C_;
   private boolean spr_u201D_;
   private spryye spr_u2031_;

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (j != 0) {
         this.spr_u00B6_.write(abyte, i, j);
      }

      byte[] abyte1 = this.spr_u00B6_.toByteArray();
      this.spr_u00B6_.reset();
      sprbj sprbj = new sprctk(
         this.spr_u203C_.spr_u2527__u2030_/* $VF was: spr┧‰ */(),
         this.spr_u203C_.spr_u2529__u2030_/* $VF was: spr┩‰ */(),
         this.spr_u203C_.spr_u2506__u2031_/* $VF was: spr┆‱ */(),
         this.spr_u203C_.spr_u2539__u2030_/* $VF was: spr┹‰ */()
      );
      if (this.spr_u203C_.spr_u2587__u2013_/* $VF was: spr▇– */() != null) {
         sprbj = new sprkpk(sprbj, this.spr_u203C_.spr_u2587__u2013_/* $VF was: spr▇– */());
      }

      sprwsk sprwsk = ((sprztk)this.spr_u2031_).spr_u25D1_/* $VF was: spr◑ */();
      if (this.spr_u2018_ == null) {
         if (this.spr_u2019_ == 1 || this.spr_u2019_ == 3) {
            sprrrk sprrrk = new sprrrk();
            sprrrk.spr_u253A_/* $VF was: spr┺ */(new sprpqk(this.spr_u2020_, sprwsk));
            sprpyk sprpyk = new sprpyk(sprrrk, new sprfyj(this));

            try {
               this.spr_u2026_.spr_u2521__u244A_/* $VF was: spr┡⑊ */(this.spr_u2031_, sprbj, sprpyk);
               return this.spr_u2026_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (Exception exception) {
               throw new sprazh(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("`dthyo5~z*exzipyf*wfzi~"), exception);
            }
         } else {
            if (this.spr_u2019_ != 2 && this.spr_u2019_ != 4) {
               throw new IllegalStateException(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\OFI|z}og*{ea*|d|~|kycfoq"));
            }

            try {
               this.spr_u2026_.spr_u246B__u2449_/* $VF was: spr⑫⑉ */(this.spr_u2031_, sprbj, new sprwpk(((sprztk)this.spr_u2031_).spr_u25D1_/* $VF was: spr◑ */()));
               return this.spr_u2026_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (sprull sprull) {
               throw new sprazh(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("rmfakf'wh#wqh`bpt#eoh`l"), sprull);
            }
         }
      } else {
         try {
            sprqdk sprqdk;
            if (this.spr_u2019_ != 1 && this.spr_u2019_ != 3) {
               sprqdk = this;
               this.spr_u2026_.spr_u2506__u244A_/* $VF was: spr┆⑊ */(false, this.spr_u2031_, this.spr_u2018_, sprbj);
            } else {
               sprqdk = this;
               this.spr_u2026_.spr_u2506__u244A_/* $VF was: spr┆⑊ */(true, this.spr_u2018_, this.spr_u2031_, sprbj);
            }

            return sprqdk.spr_u2026_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
         } catch (Exception exception1) {
            throw new sprazh(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("rmfakf'wh#wqh`bpt#eoh`l"), exception1);
         }
      }
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u00B6_.write(abyte, i, j);
      return null;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("dbimhw'kfmcob#tvwskjbg'sfqfnbwbq'pwfd9'"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString()
         );
      }
   }

   public sprqdk(sprvsk sprvsk) {
      this.spr_u00AE_ = null;
      this.spr_u203C_ = null;
      this.spr_u201D_ = false;
      this.spr_u2018_ = null;
      this.spr_u2026_ = sprvsk;
      this.spr_u201C_ = 0;
   }

   @Override
   public int engineGetBlockSize() {
      return this.spr_u2026_.spr_u2531_/* $VF was: spr┱ */() != null ? this.spr_u2026_.spr_u2531_/* $VF was: spr┱ */().spr_u257C_/* $VF was: spr╼ */() : 0;
   }

   @Override
   public byte[] engineGetIV() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2587__u2013_/* $VF was: spr▇– */() : null;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u00B6_.write(abyte, i, j);
      return 0;
   }

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof DHKey) {
         return ((DHKey)key).getParams().getP().bitLength();
      } else {
         throw new IllegalArgumentException(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("dz~5k5N]*~ol"));
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      String s1;
      if ((s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("MHMB"))) {
         this.spr_u201D_ = false;
      } else if (s1.equals(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("QBTOF"))) {
         this.spr_u201D_ = true;
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("dbi$s#tvwshqs#jlcf'")).append(s).toString());
      }
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if (!(s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("[EEKQN\\DR"))) {
         if (!s1.equals(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("SL@T6WBCGNM@"))) {
            if (!s1.equals(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z^IF=EKQN\\DR"))) {
               throw new NoSuchPaddingException(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("sfgcjid'mhw'bqbnofakf'tnwo#NFT@nsofu"));
            }
         }
      }
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      byte[] abyte2;
      System.arraycopy(abyte2 = this.engineDoFinal(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   @Override
   public int engineGetOutputSize(int i) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("i|z}og*{ea*|d|~|kycfoq"));
      }

      int j = this.spr_u2026_.spr_u2444_/* $VF was: spr⑄ */().spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      int k;
      sprqdk sprqdk;
      if (this.spr_u2018_ == null) {
         k = 1 + 2 * (((sprztk)this.spr_u2031_).spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() + 7) / 8;
         sprqdk = this;
      } else {
         k = 0;
         sprqdk = this;
      }

      int l;
      if (sprqdk.spr_u2026_.spr_u2531_/* $VF was: spr┱ */() == null) {
         l = i;
         sprqdk = this;
      } else if (this.spr_u2019_ != 1 && this.spr_u2019_ != 3) {
         if (this.spr_u2019_ != 2 && this.spr_u2019_ != 4) {
            throw new IllegalStateException(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("`nsofu#ils#nmnwnbkjtfc"));
         }

         sprqdk = this;
         l = this.spr_u2026_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i - j - k);
      } else {
         sprqdk = this;
         l = this.spr_u2026_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
      }

      if (sprqdk.spr_u2019_ == 1 || this.spr_u2019_ == 3) {
         return this.spr_u00B6_.size() + j + k + l;
      } else if (this.spr_u2019_ != 2 && this.spr_u2019_ != 4) {
         throw new IllegalStateException(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\OFI|z}og*{ea*|d|~|kycfoq"));
      } else {
         return this.spr_u00B6_.size() - j - k + l;
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprqdk sprqdk;
      if (this.spr_u00AE_ == null && this.spr_u203C_ != null) {
         try {
            this.spr_u00AE_ = this.spr_u00A9_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("NFT"));
            this.spr_u00AE_.init(this.spr_u203C_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprqdk = this;
      } else {
         sprqdk = this;
      }

      return sprqdk.spr_u00AE_;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
      if (!(algorithmparameterspec instanceof sprcsh)) {
         throw new InvalidAlgorithmParameterException(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u007ff~5hp*ekfypn5CPY5ztxtgp~pxf"));
      }

      this.spr_u203C_ = (sprcsh)algorithmparameterspec;
      byte[] abyte = this.spr_u203C_.spr_u2587__u2013_/* $VF was: spr▇– */();
      if (this.spr_u201C_ == 0 || abyte != null && abyte.length == this.spr_u201C_) {
         sprqdk sprqdk;
         if (i != 1 && i != 3) {
            if (i != 2 && i != 4) {
               throw new InvalidKeyException(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("jvtw'ab#wbtpbg'FD#lf~"));
            }

            if (key instanceof DHPrivateKey) {
               this.spr_u2031_ = sprjrj.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
               sprqdk = this;
            } else {
               if (!(key instanceof sprnn)) {
                  throw new InvalidKeyException(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("g`ya*wo5ztyfoq*govcecpda-f*ex||t~p*QB5aps5lzx5npigse~|e{"));
               }

               sprnn sprnnx;
               sprnn sprnnx__local265_22 = sprnnx = (sprnn)key;
               sprqdk = this;
               this.spr_u2018_ = sprjrj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprnnx__local265_22.spr_u2155_/* $VF was: spr⅕ */());
               this.spr_u2031_ = sprjrj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprnnx__local265_22.spr_u252B_/* $VF was: spr┫ */());
            }
         } else if (key instanceof DHPublicKey) {
            this.spr_u2031_ = sprjrj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
            sprqdk = this;
         } else {
            if (!(key instanceof sprnn)) {
               throw new InvalidKeyException(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("jvtw'ab#wbtpbg'qb`nsnfiw p'srakjd#CK'hbz'ehq'fi`uzwwnli"));
            }

            sprnn sprnnxxx;
            sprnn sprnnx = sprnnxxx = (sprnn)key;
            sprqdk = this;
            this.spr_u2031_ = sprjrj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprnnxxx.spr_u2155_/* $VF was: spr⅕ */());
            this.spr_u2018_ = sprjrj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprnnx.spr_u252B_/* $VF was: spr┫ */());
         }

         sprqdk.spr_u2020_ = securerandom;
         this.spr_u2019_ = i;
         this.spr_u00B6_.reset();
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("MHMDF'ji#NFT#Wbubjfsfup'mbfcp'wh#ef'"))
               .append(this.spr_u201C_)
               .append(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("5hl~py5fzdr"))
               .toString()
         );
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprqdk sprqdk;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprcsh.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("vk{dz~5xpizm{cfo5ztxtgp~pxf05")).append(exception.toString()).toString()
            );
         }

         sprqdk = this;
      } else {
         sprqdk = this;
      }

      sprqdk.spr_u00AE_ = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   public sprqdk(sprvsk sprvsk, int i) {
      this.spr_u00AE_ = null;
      this.spr_u203C_ = null;
      this.spr_u201D_ = false;
      this.spr_u2018_ = null;
      this.spr_u2026_ = sprvsk;
      this.spr_u201C_ = i;
   }
}
