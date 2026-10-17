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

public class sprhyj extends sprcqj {
   private boolean spr_u00AE_;
   private AlgorithmParameters spr_u00A9_;
   private sprcsh spr_u2019_;
   private spryye spr_u00B6_;
   private final sprrr spr_u201C_ = new sprdki();
   private spryye spr_u2018_;
   private int spr_u2020_;
   private sprvsk spr_u2026_;
   private SecureRandom spr_u203C_;
   private ByteArrayOutputStream spr_u201D_;
   private int spr_u2031_ = -1;

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
      this.spr_u2018_ = null;
      if (!(algorithmparameterspec instanceof sprcsh)) {
         throw new InvalidAlgorithmParameterException(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("T)J(\u0019>\\|I=J/\\8\u0019\u0015|\u000f\u0019,X.X1\\(\\.J"));
      }

      this.spr_u2019_ = (sprcsh)algorithmparameterspec;
      byte[] abyte = this.spr_u2019_.spr_u2587__u2013_/* $VF was: spr▇– */();
      if (this.spr_u2020_ == 0 || abyte != null && abyte.length == this.spr_u2020_) {
         sprhyj sprhyj;
         if (i != 1 && i != 3) {
            if (i != 2 && i != 4) {
               throw new InvalidKeyException(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&%8$k2.p;18#.4k\u0015\bp 52"));
            }

            if (key instanceof PrivateKey) {
               this.spr_u00B6_ = sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
               sprhyj = this;
            } else {
               if (!(key instanceof sprnn)) {
                  throw new InvalidKeyException(
                     sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("1L/M|[9\u0019,X/J9]|K9Z5I5\\2M{J|I.P*X(\\||\u001f\u00197\\%\u0019:V.\u00198\\?K%I(P3W")
                  );
               }

               sprnn sprnnx;
               sprnn sprnnx__local58_22 = sprnnx = (sprnn)key;
               sprhyj = this;
               this.spr_u2018_ = sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprnnx__local58_22.spr_u2155_/* $VF was: spr⅕ */());
               this.spr_u00B6_ = sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprnnx__local58_22.spr_u252B_/* $VF was: spr┫ */());
            }
         } else if (key instanceof PublicKey) {
            this.spr_u00B6_ = sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
            sprhyj = this;
         } else {
            if (!(key instanceof sprnn)) {
               throw new InvalidKeyException(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&%8$k2.p;18#.4k\".3\" \"5%$l#k >2'9(p\u000e\u0013k;.)k6$\"k5%39);$\"?%"));
            }

            sprnn sprnnxxx;
            sprnn sprnnx = sprnnxxx = (sprnn)key;
            sprhyj = this;
            this.spr_u00B6_ = sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(sprnnxxx.spr_u2155_/* $VF was: spr⅕ */());
            this.spr_u2018_ = sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */(sprnnx.spr_u252B_/* $VF was: spr┫ */());
         }

         sprhyj.spr_u203C_ = securerandom;
         this.spr_u2031_ = i;
         this.spr_u201D_.reset();
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0004\u001e\b\u0015k9%p\u0002\u0015\u0018p\u001b191&5?59#k>.5/#k$$p)5k"))
               .append(this.spr_u2020_)
               .append(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019>@(\\/\u00190V2^"))
               .toString()
         );
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (j != 0) {
         this.spr_u201D_.write(abyte, i, j);
      }

      byte[] abyte1 = this.spr_u201D_.toByteArray();
      this.spr_u201D_.reset();
      sprbj sprbj = new sprctk(
         this.spr_u2019_.spr_u2527__u2030_/* $VF was: spr┧‰ */(),
         this.spr_u2019_.spr_u2529__u2030_/* $VF was: spr┩‰ */(),
         this.spr_u2019_.spr_u2506__u2031_/* $VF was: spr┆‱ */(),
         this.spr_u2019_.spr_u2539__u2030_/* $VF was: spr┹‰ */()
      );
      if (this.spr_u2019_.spr_u2587__u2013_/* $VF was: spr▇– */() != null) {
         sprbj = new sprkpk(sprbj, this.spr_u2019_.spr_u2587__u2013_/* $VF was: spr▇– */());
      }

      sprqxk sprqxk = ((sprmuk)this.spr_u00B6_).spr_u25D1_/* $VF was: spr◑ */();
      if (this.spr_u2018_ == null) {
         if (this.spr_u2031_ == 1 || this.spr_u2031_ == 3) {
            sprqal sprqal = new sprqal();
            sprqal.spr_u253A_/* $VF was: spr┺ */(new sprftk(sprqxk, this.spr_u203C_));
            boolean flag = this.spr_u2019_.spr_u252B__u233B_/* $VF was: spr┫⌻ */();
            sprpyk sprpyk = new sprpyk(sprqal, new sprjzj(this, flag));

            try {
               this.spr_u2026_.spr_u2521__u244A_/* $VF was: spr┡⑊ */(this.spr_u00B6_, sprbj, sprpyk);
               return this.spr_u2026_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (Exception exception) {
               throw new sprazh(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */(">>*2'5k$$p;\"$3.#8p)<$3 "), exception);
            }
         } else {
            if (this.spr_u2031_ != 2 && this.spr_u2031_ != 4) {
               throw new IllegalStateException(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\" #59p%??p\">\"$\"1'985/"));
            }

            try {
               this.spr_u2026_.spr_u246B__u2449_/* $VF was: spr⑫⑉ */(this.spr_u00B6_, sprbj, new sprtik(sprqxk));
               return this.spr_u2026_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (sprull sprull) {
               throw new sprazh(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("L2X>U9\u0019(V|I.V?\\/J|[0V?R"), sprull);
            }
         }
      } else {
         try {
            sprhyj sprhyj;
            if (this.spr_u2031_ != 1 && this.spr_u2031_ != 3) {
               sprhyj = this;
               this.spr_u2026_.spr_u2506__u244A_/* $VF was: spr┆⑊ */(false, this.spr_u00B6_, this.spr_u2018_, sprbj);
            } else {
               sprhyj = this;
               this.spr_u2026_.spr_u2506__u244A_/* $VF was: spr┆⑊ */(true, this.spr_u2018_, this.spr_u00B6_, sprbj);
            }

            return sprhyj.spr_u2026_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
         } catch (Exception exception1) {
            throw new sprazh(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("L2X>U9\u0019(V|I.V?\\/J|[0V?R"), exception1);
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
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u201D_.write(abyte, i, j);
      return 0;
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprhyj sprhyj;
      if (this.spr_u00A9_ == null && this.spr_u2019_ != null) {
         try {
            this.spr_u00A9_ = this.spr_u201C_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0019j"));
            this.spr_u00A9_.init(this.spr_u2019_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprhyj = this;
      } else {
         sprhyj = this;
      }

      return sprhyj.spr_u00A9_;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1%>$$k8*>/<.p8%; '9.4k *\"*=.$.\"k#;5(jk"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString()
         );
      }
   }

   public sprhyj(sprvsk sprvsk, int i) {
      this.spr_u201D_ = new ByteArrayOutputStream();
      this.spr_u00A9_ = null;
      this.spr_u2019_ = null;
      this.spr_u00AE_ = false;
      this.spr_u2018_ = null;
      this.spr_u2026_ = sprvsk;
      this.spr_u2020_ = i;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u201D_.write(abyte, i, j);
      return null;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if (!(s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0013i\u001d}\u0018p\u0012~"))) {
         if (!s1.equals(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0000\u0013\u0018e\u001b\u0011\u000f\u0014\u0002\u001e\f"))) {
            if (!s1.equals(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fr\u001fjki\u001d}\u0018p\u0012~"))) {
               throw new NoSuchPaddingException(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" *4/9%7k>$$k1=1\"<*2'5k'\"$#p\u0002\u0015\u0018\u0013\" #59"));
            }
         }
      }
   }

   public sprhyj(sprvsk sprvsk) {
      this.spr_u201D_ = new ByteArrayOutputStream();
      this.spr_u00A9_ = null;
      this.spr_u2019_ = null;
      this.spr_u00AE_ = false;
      this.spr_u2018_ = null;
      this.spr_u2026_ = sprvsk;
      this.spr_u2020_ = 0;
   }

   @Override
   public byte[] engineGetIV() {
      return this.spr_u2019_ != null ? this.spr_u2019_.spr_u2587__u2013_/* $VF was: spr▇– */() : null;
   }

   @Override
   public int engineGetOutputSize(int i) {
      if (this.spr_u00B6_ == null) {
         throw new IllegalStateException(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("?P,Q9K|W3M|P2P(P=U5J9]"));
      }

      int j = this.spr_u2026_.spr_u2444_/* $VF was: spr⑄ */().spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      int k;
      sprhyj sprhyj;
      if (this.spr_u2018_ == null) {
         sprgxh sprgxh = ((sprmuk)this.spr_u00B6_).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */();
         sprhyj = this;
         int i1 = (sprgxh.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
         k = 1 + 2 * i1;
      } else {
         k = 0;
         sprhyj = this;
      }

      int j1 = sprhyj.spr_u201D_.size() + i;
      int l;
      if (this.spr_u2026_.spr_u2531_/* $VF was: spr┱ */() == null) {
         if (this.spr_u2031_ != 2 && this.spr_u2031_ != 4) {
            l = j1;
            sprhyj = this;
         } else {
            l = j1 - j - k;
            sprhyj = this;
         }
      } else if (this.spr_u2031_ != 1 && this.spr_u2031_ != 3) {
         if (this.spr_u2031_ != 2 && this.spr_u2031_ != 4) {
            throw new IllegalStateException(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\" #59p%??p\">\"$\"1'985/"));
         }

         sprhyj = this;
         l = this.spr_u2026_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j1 - j - k);
      } else {
         sprhyj = this;
         l = this.spr_u2026_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j1);
      }

      if (sprhyj.spr_u2031_ == 1 || this.spr_u2031_ == 3) {
         return j + k + l;
      } else if (this.spr_u2031_ != 2 && this.spr_u2031_ != 4) {
         throw new IllegalStateException(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("?P,Q9K|W3M|P2P(P=U5J9]"));
      } else {
         return l;
      }
   }

   @Override
   public int engineGetBlockSize() {
      return this.spr_u2026_.spr_u2531_/* $VF was: spr┱ */() != null ? this.spr_u2026_.spr_u2531_/* $VF was: spr┱ */().spr_u257C_/* $VF was: spr╼ */() : 0;
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      String s1;
      if ((s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0004\u001e\u000e"))) {
         this.spr_u00AE_ = false;
      } else if (s1.equals(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0014x\u0019j"))) {
         this.spr_u00AE_ = true;
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1%w?p8%; $\"?p&?/5k")).append(s).toString());
      }
   }

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof sprzg) {
         return ((sprzg)key).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */();
      } else {
         throw new IllegalArgumentException(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("W3M|X2\u0019\u0019z|R9@"));
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprhyj sprhyj;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprcsh.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1%>$$k\".3$7%985k *\"*=.$.\"8jk")).append(exception.toString()).toString()
            );
         }

         sprhyj = this;
      } else {
         sprhyj = this;
      }

      sprhyj.spr_u00A9_ = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }
}
