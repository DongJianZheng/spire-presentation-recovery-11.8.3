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

public class sprxjj extends sprcqj {
   private SecureRandom spr_u2022_;
   private spryye spr_u00AE_;
   private spryye spr_u00A9_;
   private int spr_u2019_;
   private ByteArrayOutputStream spr_u00B6_;
   private final sprrr spr_u201C_ = new sprdki();
   private int spr_u2018_ = -1;
   private boolean spr_u2020_;
   private AlgorithmParameters spr_u2026_;
   private sprvsk spr_u201D_;
   private sprcsh spr_u2031_;

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof sprdq) {
         String s = ((sprdq)key).getAlgorithm();
         if ("X25519".equalsIgnoreCase(s)) {
            return 256;
         } else if ("X448".equalsIgnoreCase(s)) {
            return 448;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("_@A@EYD\u000erjb\u000eAKS\u000eKBMAXG^FG\u000e")).append(s).toString()
            );
         }
      } else {
         throw new IllegalArgumentException(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("l)vfc(\"\u001eF\u000e\"-g?"));
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
      this.spr_u00A9_ = null;
      if (!(algorithmparameterspec instanceof sprcsh)) {
         throw new InvalidAlgorithmParameterException(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("C_]^\u000eHK\n^K]YKN\u000ecky\u000eZOXOGK^KX]"));
      }

      this.spr_u2031_ = (sprcsh)algorithmparameterspec;
      byte[] abyte = this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */();
      if (this.spr_u2019_ == 0 || abyte != null && abyte.length == this.spr_u2019_) {
         sprxjj sprxjj;
         if (i != 1 && i != 3) {
            if (i != 2 && i != 4) {
               throw new InvalidKeyException(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("o3q2\"$gfr'q5g\"\"\u001eF\u000e\"-g?"));
            }

            if (!(key instanceof PrivateKey)) {
               throw new InvalidKeyException(
                  sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("C_]^\u000eHK\n^K]YKN\u000eXKIGZGO@^\tY\u000eZ\\CXKZO\u000erjb\u000eAKS\u000eLAX\u000eNKI\\S^^GE@")
               );
            }

            this.spr_u00AE_ = sprnkj.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
            sprxjj = this;
         } else {
            if (!(key instanceof PublicKey)) {
               throw new InvalidKeyException(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("o3q2\"$gfr'q5g\"\"4g%k6k#l2%5\"6w$n/afZ\u0002Jfi#{fd)pfg(a4{6v/m("));
            }

            this.spr_u00AE_ = sprnkj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
            sprxjj = this;
         }

         sprxjj.spr_u2022_ = securerandom;
         this.spr_u2018_ = i;
         this.spr_u00B6_.reset();
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\tL\u0005Gfk(\"\u000fG\u0015\"\u0016c4c+g2g4qfl#g\"qfv)\"$gf"))
               .append(this.spr_u2019_)
               .append(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eHW^KY\u000eFADI"))
               .toString()
         );
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprxjj sprxjj;
      if (this.spr_u2026_ == null && this.spr_u2031_ != null) {
         try {
            this.spr_u2026_ = this.spr_u201C_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("go}"));
            this.spr_u2026_.init(this.spr_u2031_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprxjj = this;
      } else {
         sprxjj = this;
      }

      return sprxjj.spr_u2026_;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u00B6_.write(abyte, i, j);
      return 0;
   }

   public sprxjj(sprvsk sprvsk, int i) {
      this.spr_u00B6_ = new ByteArrayOutputStream();
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u2020_ = false;
      this.spr_u00A9_ = null;
      this.spr_u201D_ = sprvsk;
      this.spr_u2019_ = i;
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      byte[] abyte2;
      System.arraycopy(abyte2 = this.engineDoFinal(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   @Override
   public byte[] engineGetIV() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */() : null;
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      String s1;
      if ((s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\tL\u0003"))) {
         this.spr_u2020_ = false;
      } else if (s1.equals(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("jboo}"))) {
         this.spr_u2020_ = true;
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("%c(%2\"5w6r)p2\"+m\"gf")).append(s).toString());
      }
   }

   @Override
   public int engineGetBlockSize() {
      return this.spr_u201D_.spr_u2531_/* $VF was: spr┱ */() != null ? this.spr_u201D_.spr_u2531_/* $VF was: spr┱ */().spr_u257C_/* $VF was: spr╼ */() : 0;
   }

   @Override
   public int engineGetOutputSize(int i) {
      if (this.spr_u00AE_ == null) {
         throw new IllegalStateException(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("IGZFO\\\n@EZ\nGDG^GKBC]OJ"));
      }

      int j = this.spr_u201D_.spr_u2444_/* $VF was: spr⑄ */().spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      int k;
      sprxjj sprxjj;
      if (this.spr_u00A9_ == null) {
         sprgxh sprgxh = ((sprmuk)this.spr_u00AE_).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */();
         sprxjj = this;
         int i1 = (sprgxh.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
         k = 2 * i1;
      } else {
         k = 0;
         sprxjj = this;
      }

      int j1 = sprxjj.spr_u00B6_.size() + i;
      int l;
      if (this.spr_u201D_.spr_u2531_/* $VF was: spr┱ */() == null) {
         l = j1;
         sprxjj = this;
      } else if (this.spr_u2018_ != 1 && this.spr_u2018_ != 3) {
         if (this.spr_u2018_ != 2 && this.spr_u2018_ != 4) {
            throw new IllegalStateException(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("a/r.g4\"(m2\"/l/v/c*k5g\""));
         }

         sprxjj = this;
         l = this.spr_u201D_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j1 - j - k);
      } else {
         sprxjj = this;
         l = this.spr_u201D_.spr_u2531_/* $VF was: spr┱ */().spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j1);
      }

      if (sprxjj.spr_u2018_ == 1 || this.spr_u2018_ == 3) {
         return j + k + l;
      } else if (this.spr_u2018_ != 2 && this.spr_u2018_ != 4) {
         throw new IllegalStateException(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("IGZFO\\\n@EZ\nGDG^GKBC]OJ"));
      } else {
         return l;
      }
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if (!(s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bM\u0016C\u0002F\u000fL\u0001"))) {
         if (!s1.equals(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("zei}\u001f~kjngdi"))) {
            if (!s1.equals(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\rA\u00155\u0016C\u0002F\u000fL\u0001"))) {
               throw new NoSuchPaddingException(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZONJC@M\u000eDA^\u000eKXKGFOHBO\u000e]G^F\ngo}iGZFO\\"));
            }
         }
      }
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u00B6_.write(abyte, i, j);
      return null;
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprxjj sprxjj;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(sprcsh.class);
         } catch (Exception exception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("%c(l)vfp#a)e(k5gfr'p'o#v#p58f")).append(exception.toString()).toString()
            );
         }

         sprxjj = this;
      } else {
         sprxjj = this;
      }

      sprxjj.spr_u2026_ = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   public sprxjj(sprvsk sprvsk) {
      this.spr_u00B6_ = new ByteArrayOutputStream();
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u2020_ = false;
      this.spr_u00A9_ = null;
      this.spr_u201D_ = sprvsk;
      this.spr_u2019_ = 0;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("MK@DA^\u000eBODJFK\n]_^ZBCKN\u000eZOXOGK^KX\u000eY^OM\u0010\u000e"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (j != 0) {
         this.spr_u00B6_.write(abyte, i, j);
      }

      byte[] abyte1 = this.spr_u00B6_.toByteArray();
      this.spr_u00B6_.reset();
      sprbj sprbj = new sprctk(
         this.spr_u2031_.spr_u2527__u2030_/* $VF was: spr┧‰ */(),
         this.spr_u2031_.spr_u2529__u2030_/* $VF was: spr┩‰ */(),
         this.spr_u2031_.spr_u2506__u2031_/* $VF was: spr┆‱ */(),
         this.spr_u2031_.spr_u2539__u2030_/* $VF was: spr┹‰ */()
      );
      if (this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */() != null) {
         sprbj = new sprkpk(sprbj, this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */());
      }

      if (this.spr_u00A9_ != null) {
         try {
            sprxjj sprxjj;
            if (this.spr_u2018_ != 1 && this.spr_u2018_ != 3) {
               sprxjj = this;
               this.spr_u201D_.spr_u2506__u244A_/* $VF was: spr┆⑊ */(false, this.spr_u00AE_, this.spr_u00A9_, sprbj);
            } else {
               sprxjj = this;
               this.spr_u201D_.spr_u2506__u244A_/* $VF was: spr┆⑊ */(true, this.spr_u00A9_, this.spr_u00AE_, sprbj);
            }

            return sprxjj.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
         } catch (Exception exception1) {
            throw new sprazh(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("3l'`*gfv)\"6p)a#q5\"$n)a-"), exception1);
         }
      } else {
         boolean flag = this.spr_u00AE_ instanceof sprwgk || this.spr_u00AE_ instanceof spruek;
         int k = flag ? 256 : 448;
         if (this.spr_u2018_ != 1 && this.spr_u2018_ != 3) {
            if (this.spr_u2018_ != 2 && this.spr_u2018_ != 4) {
               throw new IllegalStateException(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("IGZFO\\\n@EZ\nGDG^GKBC]OJ"));
            }

            try {
               this.spr_u201D_.spr_u246B__u2449_/* $VF was: spr⑫⑉ */(this.spr_u00AE_, sprbj, new sprmhk(flag));
               return this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (sprull sprull) {
               throw new sprazh(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("3l'`*gfv)\"6p)a#q5\"$n)a-"), sprull);
            }
         } else {
            sprii sprii = flag ? new sprlzk() : new spryyk();
            sprii.spr_u253A_/* $VF was: spr┺ */(new sprgye(this.spr_u2022_, k));
            sprpyk sprpyk = new sprpyk(sprii, new sprgsj(this, flag));

            try {
               this.spr_u201D_.spr_u2521__u244A_/* $VF was: spr┡⑊ */(this.spr_u00AE_, sprbj, sprpyk);
               return this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
            } catch (Exception exception) {
               throw new sprazh(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("[DOHBO\u000e^A\n^XAIKY]\nLFAIE"), exception);
            }
         }
      }
   }
}
