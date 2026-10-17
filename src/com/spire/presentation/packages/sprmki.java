package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public abstract class sprmki extends CipherSpi implements sprjy {
   public int spr_u232D_;
   private byte[] spr_u222E_;
   private final sprrr spr_u232C_;
   public spryy spr_u224B_;
   public int spr_uFE34_;
   private sprfai spr_u2042_;
   private int spr_u2030_;
   public int spr_uFE3C_;
   public int spr_u2023_;
   public AlgorithmParameters spr_u203C_;
   private boolean spr_u201D_;
   private Class[] spr_u2031_;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
      if (this.spr_u2042_ == null) {
         throw new IllegalStateException(sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K9QvV#U&J$Q3AvL8\u00057\u0005!W7U&L8BvH9A3"));
      }

      this.spr_u2042_.write(abyte, i, j);

      int l;
      try {
         byte[] abyte2;
         int i1;
         if (this.spr_u201D_) {
            try {
               abyte2 = this.spr_u224B_.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(this.spr_u2042_.spr_u322B__u20E1__u232C_/* $VF was: spr㈫⃡⌬ */(), 0, this.spr_u2042_.size());
            } catch (Exception exception) {
               throw new IllegalBlockSizeException(exception.getMessage());
            }

            i1 = k;
         } else {
            try {
               abyte2 = this.spr_u224B_.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(this.spr_u2042_.spr_u322B__u20E1__u232C_/* $VF was: spr㈫⃡⌬ */(), 0, this.spr_u2042_.size());
            } catch (sprull sprull) {
               throw new BadPaddingException(sprull.getMessage());
            }

            i1 = k;
         }

         if (i1 + abyte2.length > abyte1.length) {
            throw new ShortBufferException(
               sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u000eN\u0015K\u0014OAY\u0014]\u0007^\u0013\u001b\u0015T\u000e\u001b\u0012S\u000eI\u0015\u001b\u0007T\u0013\u001b\bU\u0011N\u0015\u0015"
               )
            );
         }

         System.arraycopy(abyte2, 0, abyte1, k, abyte2.length);
         l = abyte2.length;
      } catch (Throwable throwable) {
         this.spr_u2042_.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
         throw throwable;
      }

      this.spr_u2042_.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
      return l;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (this.spr_u2042_ == null) {
         throw new IllegalStateException(sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K9QvV#U&J$Q3AvL8\u00057\u0005!W7U&L8BvH9A3"));
      }

      if (abyte != null) {
         this.spr_u2042_.write(abyte, i, j);
      }

      byte[] abyte1;
      label52: {
         try {
            if (this.spr_u201D_) {
               try {
                  abyte1 = this.spr_u224B_.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(this.spr_u2042_.spr_u322B__u20E1__u232C_/* $VF was: spr㈫⃡⌬ */(), 0, this.spr_u2042_.size());
                  break label52;
               } catch (Exception exception) {
                  throw new IllegalBlockSizeException(exception.getMessage());
               }
            }

            try {
               abyte1 = this.spr_u224B_.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(this.spr_u2042_.spr_u322B__u20E1__u232C_/* $VF was: spr㈫⃡⌬ */(), 0, this.spr_u2042_.size());
            } catch (sprull sprull) {
               throw new BadPaddingException(sprull.getMessage());
            }
         } catch (Throwable throwable) {
            this.spr_u2042_.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
            throw throwable;
         }

         this.spr_u2042_.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
         return abyte1;
      }

      this.spr_u2042_.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
      return abyte1;
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      byte[] abyte;
      if ((abyte = key.getEncoded()) == null) {
         throw new InvalidKeyException(
            sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0000U\u000fT\u0015\u001b\u0016I\u0000KAP\u0004BM\u001b\u000fN\rWA^\u000fX\u000e_\bU\u0006\u0015")
         );
      }

      try {
         return this.spr_u224B_ == null ? this.engineDoFinal(abyte, 0, abyte.length) : this.spr_u224B_.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte, 0, abyte.length);
      } catch (BadPaddingException badpaddingexception) {
         throw new IllegalBlockSizeException(badpaddingexception.getMessage());
      }
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      if (this.spr_u2042_ == null) {
         throw new IllegalStateException(sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K9QvV#U&J$Q3AvL8\u00057\u0005!W7U&L8BvH9A3"));
      }

      this.spr_u2042_.write(abyte, i, j);
      return 0;
   }

   @Override
   public int engineGetKeySize(Key key) {
      return key.getEncoded().length * 8;
   }

   @Override
   public byte[] engineGetIV() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u222E_);
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null && (algorithmparameterspec = sprmfi.spr_u258B__u233C_/* $VF was: spr▋⌼ */(algorithmparameters, this.spr_u2031_)) == null) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0000UFOAS\u0000U\u0005W\u0004\u001b\u0011Z\u0013Z\f^\u0015^\u0013\u001b"))
               .append(algorithmparameters.toString())
               .toString()
         );
      }

      this.spr_u203C_ = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(
         new StringBuilder().insert(0, sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("5D8\u0002\"\u0005%P&U9W\"\u0005;J2@v")).append(s).toString()
      );
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      sprbj sprbj;
      if (key instanceof sprgbi) {
         sprgbi sprgbi = (sprgbi)key;
         if (algorithmparameterspec instanceof PBEParameterSpec) {
            sprbj = sprjdi.spr_u21A1__u233E_/* $VF was: spr↡⌾ */(sprgbi, algorithmparameterspec, this.spr_u224B_.spr_u2589_/* $VF was: spr▉ */());
         } else {
            if (sprgbi.spr_u2544__u2022_/* $VF was: spr╄• */() == null) {
               throw new InvalidAlgorithmParameterException(
                  sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "1y$\u001b\u0013^\u0010N\bI\u0004HAk#~AK\u0000I\u0000V\u0004O\u0004I\u0012\u001b\u0015TAY\u0004\u001b\u0012^\u0015\u0015"
                  )
               );
            }

            sprbj = sprgbi.spr_u2544__u2022_/* $VF was: spr╄• */();
         }
      } else {
         sprbj = new sprtpk(key.getEncoded());
      }

      if (algorithmparameterspec instanceof IvParameterSpec) {
         IvParameterSpec ivparameterspec = (IvParameterSpec)algorithmparameterspec;
         this.spr_u222E_ = ivparameterspec.getIV();
         sprbj = new sprkpk(sprbj, this.spr_u222E_);
      }

      if (algorithmparameterspec instanceof sprwci) {
         byte[] abyte;
         sprwci sprwci;
         if ((abyte = (sprwci = (sprwci)algorithmparameterspec).spr_u251D__uFE34_/* $VF was: spr┝︴ */()) != null) {
            sprbj = new sprjlk(sprbj, abyte);
         }

         sprbj = new sprknk(sprbj, sprwci.spr_u250A__u233E_/* $VF was: spr┊⌾ */());
      }

      if (sprbj instanceof sprtpk && this.spr_u2030_ != 0 && (i == 3 || i == 1)) {
         byte[] abyte1 = new byte[this.spr_u2030_];
         boolean flag = true;
         this.spr_u222E_ = abyte1;
         securerandom.nextBytes(this.spr_u222E_);
         sprbj = new sprkpk(sprbj, this.spr_u222E_);
      }

      if (securerandom != null) {
         sprbj = new sprbgk(sprbj, securerandom);
      }

      try {
         switch (i) {
            case 1:

               this.spr_u224B_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
               this.spr_u2042_ = new sprfai();
               this.spr_u201D_ = true;
               return;
            case 2:
               this.spr_u224B_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
               this.spr_u2042_ = new sprfai();
               this.spr_u201D_ = false;
               return;
            case 3:
               this.spr_u224B_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
               this.spr_u2042_ = null;
               this.spr_u201D_ = true;
               return;
            case 4:
               this.spr_u224B_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
               this.spr_u2042_ = null;
               this.spr_u201D_ = false;
               return;
            default:
               throw new InvalidParameterException(sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("p8N8J!KvH9A3\u0005&D$D;@\"@$\u0005&D%V3AvQ9\u0005?K?Qx"));
         }
      } catch (Exception exception) {
         throw new sprshi(exception.getMessage(), exception);
      }
   }

   public sprmki(spryy spryy) {
      this(spryy, 0);
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprshi(invalidalgorithmparameterexception.getMessage(), invalidalgorithmparameterexception);
      }
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      byte[] abyte1;
      try {
         if (this.spr_u224B_ == null) {
            abyte1 = this.engineDoFinal(abyte, 0, abyte.length);
         } else {
            abyte1 = this.spr_u224B_.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte, 0, abyte.length);
         }
      } catch (sprull sprull) {
         throw new InvalidKeyException(sprull.getMessage());
      } catch (BadPaddingException badpaddingexception) {
         throw new InvalidKeyException(badpaddingexception.getMessage());
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new InvalidKeyException(illegalblocksizeexception.getMessage());
      }

      if (i == 3) {
         return new SecretKeySpec(abyte1, s);
      }

      if (s.equals("") && i == 2) {
         try {
            PrivateKey privatekey;
            sprcom sprcom;
            if ((privatekey = sprsci.spr_u2590__u222F_/* $VF was: spr▐∯ */(sprcom = com.spire.presentation.packages.sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1))) != null) {
               return privatekey;
            } else {
               throw new InvalidKeyException(
                  new StringBuilder()
                     .insert(0, sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000W\u0006T\u0013R\u0015S\f\u001b"))
                     .append(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())
                     .append(sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00058J\"\u0005%P&U9W\"@2"))
                     .toString()
               );
            }
         } catch (Exception exception) {
            throw new InvalidKeyException(sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u000fM\u0000W\b_AP\u0004BA^\u000fX\u000e_\bU\u0006\u0015"));
         }
      } else {
         try {
            KeyFactory keyfactory = this.spr_u232C_.spr_u2158_/* $VF was: spr⅘ */(s);
            if (i == 1) {
               return keyfactory.generatePublic(new X509EncodedKeySpec(abyte1));
            }

            if (i == 2) {
               return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(abyte1));
            }
         } catch (NoSuchProviderException nosuchproviderexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003K=K9R8\u0005=@/\u0005\"\\&@v"))
                  .append(nosuchproviderexception.getMessage())
                  .toString()
            );
         } catch (InvalidKeySpecException invalidkeyspecexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u000fP\u000fT\u0016UAP\u0004BAO\u0018K\u0004\u001b"))
                  .append(invalidkeyspecexception.getMessage())
                  .toString()
            );
         }

         throw new InvalidKeyException(
            new StringBuilder().insert(0, sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003K=K9R8\u0005=@/\u0005\"\\&@v")).append(i).toString()
         );
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprmki sprmki;
      if (this.spr_u203C_ == null && this.spr_u222E_ != null) {
         String s;
         if ((s = this.spr_u224B_.spr_u2589_/* $VF was: spr▉ */()).indexOf(47) >= 0) {
            s = s.substring(0, s.indexOf(47));
         }

         try {
            this.spr_u203C_ = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(s);
            this.spr_u203C_.init(new IvParameterSpec(this.spr_u222E_));
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprmki = this;
      } else {
         sprmki = this;
      }

      return sprmki.spr_u203C_;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("1Z\u0005_\bU\u0006\u001b"))
            .append(s)
            .append(sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("vP8N8J!Kx"))
            .toString()
      );
   }

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   public sprmki() {
      Class[] aclass = new Class[5];
      boolean flag = true;
      aclass[0] = sprwci.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      aclass[4] = IvParameterSpec.class;
      this.spr_u2031_ = aclass;
      this.spr_u232D_ = 2;
      this.spr_u2023_ = 1;
      this.spr_u203C_ = null;
      this.spr_u224B_ = null;
      this.spr_u2042_ = null;
      this.spr_u232C_ = new sprdki();
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      if (this.spr_u2042_ == null) {
         throw new IllegalStateException(
            sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fT\u0015\u001b\u0012N\u0011K\u000eI\u0015^\u0005\u001b\bUAZAL\u0013Z\u0011K\bU\u0006\u001b\fT\u0005^")
         );
      }

      this.spr_u2042_.write(abyte, i, j);
      return null;
   }

   public final AlgorithmParameters spr_u2157__u233C_/* $VF was: spr⅗⌼ */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return this.spr_u232C_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
   }

   public sprmki(spryy spryy, int i) {
      Class[] aclass = new Class[5];
      boolean flag = true;
      aclass[0] = sprwci.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      aclass[4] = IvParameterSpec.class;
      this.spr_u2031_ = aclass;
      this.spr_u232D_ = 2;
      this.spr_u2023_ = 1;
      this.spr_u203C_ = null;
      this.spr_u224B_ = null;
      this.spr_u2042_ = null;
      this.spr_u232C_ = new sprdki();
      this.spr_u224B_ = spryy;
      this.spr_u2030_ = i;
   }
}
