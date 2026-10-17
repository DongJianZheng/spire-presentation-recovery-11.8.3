package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;

public class sprchc extends sprcqc {
   private ByteArrayOutputStream spr_u2020_;
   private sprh spr_u2026_cipher;
   private AlgorithmParameterSpec spr_u203C_;
   private boolean spr_u201D_ = false;
   private boolean spr_u2031_ = false;
   private AlgorithmParameters spr_u2026_params;

   public sprchc(sprh sprh) {
      this.spr_u2020_ = new ByteArrayOutputStream();
      this.spr_u2026_cipher = sprh;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      this.spr_u2020_.write(abyte, i, j);
      if (this.spr_u2026_cipher instanceof sprrcd) {
         if (this.spr_u2020_.size() > this.spr_u2026_cipher.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(
               sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0007\u001c\u001cS\u001e\u0006\u0010\u001bS\u0017\u0012\u0007\u0012S\u0015\u001c\u0001S! 2S\u0011\u001f\u001c\u0010\u0018"
               )
            );
         }
      } else if (this.spr_u2020_.size() > this.spr_u2026_cipher.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("pCk\fiYgD$HeXe\fbCv\fV\u007fE\ff@kOo"));
      }

      return null;
   }

   @Override
   public int engineGetKeySize(Key key) {
      if (key instanceof RSAPrivateKey) {
         RSAPrivateKey rsaprivatekey;
         return (rsaprivatekey = (RSAPrivateKey)key).getModulus().bitLength();
      } else if (key instanceof RSAPublicKey) {
         RSAPublicKey rsapublickey;
         return (rsapublickey = (RSAPublicKey)key).getModulus().bitLength();
      } else {
         throw new IllegalArgumentException(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u001c\u0007S\u0012\u001dS! 2S\u0018\u0016\nR"));
      }
   }

   public sprchc(OAEPParameterSpec oaepparameterspec) {
      this.spr_u2020_ = new ByteArrayOutputStream();

      try {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(oaepparameterspec);
      } catch (NoSuchPaddingException nosuchpaddingexception) {
         throw new IllegalArgumentException(nosuchpaddingexception.getMessage());
      }
   }

   @Override
   public int engineGetBlockSize() {
      try {
         return this.spr_u2026_cipher.spr_u2507_/* $VF was: spr┇ */();
      } catch (NullPointerException nullpointerexception) {
         throw new IllegalStateException(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("~Wm$om\\lIv\fjCp\fmBmXmMhEwI`"));
      }
   }

   @Override
   public int engineGetOutputSize(int i) {
      try {
         return this.spr_u2026_cipher.spr_u2502_/* $VF was: spr│ */();
      } catch (NullPointerException nullpointerexception) {
         throw new IllegalStateException(
            sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "! 2S0\u001a\u0003\u001b\u0016\u0001S\u001d\u001c\u0007S\u001a\u001d\u001a\u0007\u001a\u0012\u001f\u001a\u0000\u0016\u0017"
            )
         );
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      sprchc sprchc;
      if (algorithmparameters != null) {
         try {
            algorithmparameterspec = algorithmparameters.getParameterSpec(OAEPParameterSpec.class);
         } catch (InvalidParameterSpecException invalidparameterspecexception) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("gMjBkX$^aOkKjEwI$\\e^eAaXa^w\u0016$"))
                  .append(invalidparameterspecexception.toString())
                  .toString(),
               invalidparameterspecexception
            );
         }

         sprchc = this;
      } else {
         sprchc = this;
      }

      sprchc.spr_u2026_params = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      String s1;
      if ((s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("=<#277:=4"))) {
         this.spr_u2026_cipher = new sprrcd();
      } else if (s1.equals(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("|OoW\u001dTm@hMbC"))) {
         this.spr_u2026_cipher = new sprpmd(new sprrcd());
      } else if (s1.equals(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(": <JDJE^B#277:=4"))) {
         this.spr_u2026_cipher = new sprfkd(new sprrcd());
      } else if (s1.equals(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("KmA|SePdIh1mJhIkB\u001dTm@hMbC"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("MD5", sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(">45B"), new MGF1ParameterSpec("MD5"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("KmA|Tm@hMbC"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(OAEPParameterSpec.DEFAULT);
      } else if (s1.equals(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("<26#$:'; ;2B2=7>45B#277:=4"))
         || s1.equals(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("KmA|SePdWdE\u00015mJhIkB\u001dTm@hMbC"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(OAEPParameterSpec.DEFAULT);
      } else if (s1.equals(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("<26#$:'; ;2AAG2=7>45B#277:=4"))
         || s1.equals(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("KmA|SePdWdE\u00016\u001e0mJhIkB\u001dTm@hMbC"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-224", sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(">45B"), new MGF1ParameterSpec("SHA-224"), PSpecified.DEFAULT)
         );
      } else if (s1.equals(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("cEiT{MxL\u007fLm6\u00192mJhIkB\u001dTm@hMbC"))
         || s1.equals(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("<26#$:'; ;2^AFE2=7>45B#277:=4"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-256", sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("aCj5"), MGF1ParameterSpec.SHA256, PSpecified.DEFAULT)
         );
      } else if (s1.equals(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("<26#$:'; ;2@KG2=7>45B#277:=4"))
         || s1.equals(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("KmA|SePdWdE\u00017\u00140mJhIkB\u001dTm@hMbC"))) {
         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-384", sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(">45B"), MGF1ParameterSpec.SHA384, PSpecified.DEFAULT)
         );
      } else {
         if (!s1.equals(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("cEiT{MxL\u007fLm1\u001d6mJhIkB\u001dTm@hMbC"))
            && !s1.equals(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("<26#$:'; ;2^FBA2=7>45B#277:=4"))) {
            throw new NoSuchPaddingException(
               new StringBuilder()
                  .insert(0, s)
                  .append(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0006\u001d\u0012\u0005\u0012\u001a\u001f\u0012\u0011\u001f\u0016S\u0004\u001a\u0007\u001bS! 2]"))
                  .toString()
            );
         }

         this.spr_u2242__u2022_/* $VF was: spr≂• */(
            new OAEPParameterSpec("SHA-512", sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("aCj5"), MGF1ParameterSpec.SHA512, PSpecified.DEFAULT)
         );
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      sprchc sprchc;
      if (this.spr_u2026_params == null && this.spr_u203C_ != null) {
         try {
            this.spr_u2026_params = AlgorithmParameters.getInstance(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("cEiT"), "BC");
            this.spr_u2026_params.init(this.spr_u203C_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         sprchc = this;
      } else {
         sprchc = this;
      }

      return sprchc.spr_u2026_params;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException {
      if (abyte != null) {
         this.spr_u2020_.write(abyte, i, j);
      }

      if (this.spr_u2026_cipher instanceof sprrcd) {
         if (this.spr_u2020_.size() > this.spr_u2026_cipher.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(
               sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0007\u001c\u001cS\u001e\u0006\u0010\u001bS\u0017\u0012\u0007\u0012S\u0015\u001c\u0001S! 2S\u0011\u001f\u001c\u0010\u0018"
               )
            );
         }
      } else if (this.spr_u2020_.size() > this.spr_u2026_cipher.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("pCk\fiYgD$HeXe\fbCv\fV\u007fE\ff@kOo"));
      }

      byte[] abyte2;
      try {
         try {
            byte[] abyte3 = this.spr_u2020_.toByteArray();
            abyte2 = this.spr_u2026_cipher.spr_u250A_/* $VF was: spr┊ */(abyte3, 0, abyte3.length);
         } catch (sprpjd sprpjd) {
            throw new BadPaddingException(sprpjd.getMessage());
         }
      } catch (Throwable throwable) {
         this.spr_u2020_.reset();
         throw throwable;
      }

      this.spr_u2020_.reset();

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
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0016\u0016\u0016\u0018RS"))
               .append(invalidalgorithmparameterexception.toString())
               .toString(),
            invalidalgorithmparameterexception
         );
      }
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      if (abyte != null) {
         this.spr_u2020_.write(abyte, i, j);
      }

      if (this.spr_u2026_cipher instanceof sprrcd) {
         if (this.spr_u2020_.size() > this.spr_u2026_cipher.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("pCk\fiYgD$HeXe\fbCv\fV\u007fE\ff@kOo"));
         }
      } else if (this.spr_u2020_.size() > this.spr_u2026_cipher.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(
            sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\u001c\u001cS\u001e\u0006\u0010\u001bS\u0017\u0012\u0007\u0012S\u0015\u001c\u0001S! 2S\u0011\u001f\u001c\u0010\u0018"
            )
         );
      }

      try {
         byte[] abyte1 = this.spr_u2020_.toByteArray();
         this.spr_u2020_.reset();
         return this.spr_u2026_cipher.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
      } catch (sprpjd sprpjd) {
         throw new BadPaddingException(sprpjd.getMessage());
      }
   }

   @Override
   public void engineInit(int arg0, java.security.Key arg1, java.security.spec.AlgorithmParameterSpec arg2, java.security.SecureRandom arg3) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      joinrecoveredValue0: {
if (arg2 == null) {
         
         break joinrecoveredValue0;
      } else {
         boolean recoveredValue2 = ((java.lang.Object)(arg2) instanceof javax.crypto.spec.OAEPParameterSpec);
         if ((recoveredValue2 ? 1 : 0) == 0) {
            java.security.InvalidAlgorithmParameterException recoveredValue13 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("YjGjCsB$\\e^eAaXa^$X}\\a\u0016$"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg2)).getClass()))).getName())))))).toString())));
            throw recoveredValue13;
         } else {
            
            break joinrecoveredValue0;
         }
      }
      }
      boolean recoveredValue15 = ((java.lang.Object)(arg1) instanceof java.security.interfaces.RSAPublicKey);
      com.spire.presentation.packages.sprmtc recoveredValue47;
      joinrecoveredValue16: {
if ((recoveredValue15 ? 1 : 0) == 0) {
         boolean recoveredValue17 = ((java.lang.Object)(arg1) instanceof java.security.interfaces.RSAPrivateKey);
         if ((recoveredValue17 ? 1 : 0) == 0) {
            java.security.InvalidKeyException recoveredValue21 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("YjGjCsB$GaU$X}\\a\ftMw_aH$Xk\fV\u007fE"))))));
            throw recoveredValue21;
         } else {
            boolean recoveredValue22 = ((com.spire.presentation.packages.sprchc)(this)).spr_u201D_;
            joinrecoveredValue23: {
      if ((recoveredValue22 ? 1 : 0) == 0) {
               
               break joinrecoveredValue23;
            } else {
               if (!(arg0 != 1)) {
                  java.security.InvalidKeyException recoveredValue28 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("\u001e\u001c\u0017\u0016SAS\u0001\u0016\u0002\u0006\u001a\u0001\u0016\u0000S! 2#\u0006\u0011\u001f\u001a\u00108\u0016\n"))))));
                  throw recoveredValue28;
               }
               
               break joinrecoveredValue23;
            }
            }
            java.security.interfaces.RSAPrivateKey recoveredValue30 = (java.security.interfaces.RSAPrivateKey)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprmtc recoveredValue31 = com.spire.presentation.packages.spremc.spr_u25D1__u2031_((java.security.interfaces.RSAPrivateKey)(recoveredValue30));
            com.spire.presentation.packages.sprmtc recoveredValue32 = recoveredValue31;
            recoveredValue47 = (com.spire.presentation.packages.sprmtc)(recoveredValue32);
            break joinrecoveredValue16;
         }
      } else {
         boolean recoveredValue34 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2031_;
         if ((recoveredValue34 ? 1 : 0) == 0) {
            java.security.interfaces.RSAPublicKey recoveredValue35 = (java.security.interfaces.RSAPublicKey)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprmtc recoveredValue36 = com.spire.presentation.packages.spremc.spr_u233A__u2022_((java.security.interfaces.RSAPublicKey)(recoveredValue35));
            com.spire.presentation.packages.sprmtc recoveredValue37 = recoveredValue36;
            recoveredValue47 = (com.spire.presentation.packages.sprmtc)(recoveredValue37);
            break joinrecoveredValue16;
         } else {
            if (!(arg0 != 1)) {
               java.security.InvalidKeyException recoveredValue42 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("iC`I$\u001d$^a]qEvIw\fV\u007fE|vErMpIOI}"))))));
               throw recoveredValue42;
            }
            java.security.interfaces.RSAPublicKey recoveredValue43 = (java.security.interfaces.RSAPublicKey)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprmtc recoveredValue44 = com.spire.presentation.packages.spremc.spr_u233A__u2022_((java.security.interfaces.RSAPublicKey)(recoveredValue43));
            com.spire.presentation.packages.sprmtc recoveredValue45 = recoveredValue44;
            recoveredValue47 = (com.spire.presentation.packages.sprmtc)(recoveredValue45);
            break joinrecoveredValue16;
         }
      }
      }
      if (arg2 == null) {
         com.spire.presentation.packages.sprh recoveredValue48 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2026_cipher;
         boolean recoveredValue49 = ((java.lang.Object)(recoveredValue48) instanceof com.spire.presentation.packages.sprrcd);
         java.lang.Object recoveredValue61;
         joinrecoveredValue50: {
   if ((recoveredValue49 ? 1 : 0) != 0) {
            recoveredValue61 = (java.lang.Object)(recoveredValue47);
            break joinrecoveredValue50;
         } else {
            if (arg3 == null) {
               com.spire.presentation.packages.spraed recoveredValue55 = new com.spire.presentation.packages.spraed((com.spire.presentation.packages.sprt)(recoveredValue47), (java.security.SecureRandom)((new java.security.SecureRandom())));
               com.spire.presentation.packages.spraed recoveredValue56 = recoveredValue55;
               recoveredValue61 = (java.lang.Object)(recoveredValue56);
               break joinrecoveredValue50;
            } else {
               com.spire.presentation.packages.spraed recoveredValue58 = new com.spire.presentation.packages.spraed((com.spire.presentation.packages.sprt)(recoveredValue47), (java.security.SecureRandom)(arg3));
               com.spire.presentation.packages.spraed recoveredValue59 = recoveredValue58;
               recoveredValue61 = (java.lang.Object)(recoveredValue59);
               break joinrecoveredValue50;
            }
         }
         }
         java.io.ByteArrayOutputStream recoveredValue62 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2020_;
         ((java.io.ByteArrayOutputStream)(recoveredValue62)).reset();
         switch ((int)(arg0)) {
            case 1: case 3: {
            com.spire.presentation.packages.sprchc recoveredValue63 = (com.spire.presentation.packages.sprchc)(this);
            looprecoveredValue64: while (true) {
               if (!(0 != 0)) {
                  com.spire.presentation.packages.sprh recoveredValue65 = ((com.spire.presentation.packages.sprchc)(recoveredValue63)).spr_u2026_cipher;
                  ((com.spire.presentation.packages.sprh)(recoveredValue65)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue61));
                  return;
               }
               com.spire.presentation.packages.sprchc recoveredValue66 = (com.spire.presentation.packages.sprchc)(recoveredValue63);
               recoveredValue63 = recoveredValue66;
               continue looprecoveredValue64;
            }
            }
            case 2: case 4: {
            com.spire.presentation.packages.sprh recoveredValue67 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2026_cipher;
            ((com.spire.presentation.packages.sprh)(recoveredValue67)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue61));
            return;
            }
            default: {
            java.security.InvalidParameterException recoveredValue79 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("\u0006\u001d\u0018\u001d\u001c\u0004\u001dS\u001c\u0003\u001e\u001c\u0017\u0016S"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("\ftMw_aH$Xk\fV\u007fE"))))))))).toString())));
            throw recoveredValue79;
            }
         }
      } else {
         javax.crypto.spec.OAEPParameterSpec recoveredValue80 = (javax.crypto.spec.OAEPParameterSpec)((java.lang.Object)(arg2));
         javax.crypto.spec.OAEPParameterSpec recoveredValue81 = recoveredValue80;
         ((com.spire.presentation.packages.sprchc)(this)).spr_u203C_ = arg2;
         java.lang.String recoveredValue82 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue80)).getMGFAlgorithm();
         java.lang.String recoveredValue83 = ">45B";
         java.lang.String recoveredValue84 = com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(recoveredValue83));
         boolean recoveredValue85 = ((java.lang.String)(recoveredValue82)).equalsIgnoreCase((java.lang.String)(recoveredValue84));
         if ((recoveredValue85 ? 1 : 0) != 0) {
            java.security.spec.AlgorithmParameterSpec recoveredValue86 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getMGFParameters();
            boolean recoveredValue87 = ((java.lang.Object)(recoveredValue86) instanceof java.security.spec.MGF1ParameterSpec);
            if (!((recoveredValue87 ? 1 : 0) != 0)) {
               java.security.InvalidAlgorithmParameterException recoveredValue91 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("\u0006\u001d\u0018\u001c\u0004\u001dS>45S\u0003\u0012\u0001\u0012\u001e\u0016\u0007\u0016\u0001\u0000"))))));
               throw recoveredValue91;
            }
            java.lang.String recoveredValue92 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getDigestAlgorithm();
            com.spire.presentation.packages.sprlc recoveredValue93 = com.spire.presentation.packages.sprflb.spr_u257B__u2022_((java.lang.String)(recoveredValue92));
            com.spire.presentation.packages.sprlc recoveredValue94 = recoveredValue93;
            if (!(recoveredValue93 != null)) {
               java.security.InvalidAlgorithmParameterException recoveredValue104 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("Bk\fiMpOl\fkB$HmKa_p\fe@cCvEpDi\u0016$"))))))))).append((java.lang.String)((((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getDigestAlgorithm())))))).toString())));
               throw recoveredValue104;
            }
            java.security.spec.AlgorithmParameterSpec recoveredValue105 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getMGFParameters();
            java.security.spec.MGF1ParameterSpec recoveredValue106 = (java.security.spec.MGF1ParameterSpec)((java.lang.Object)(recoveredValue105));
            java.security.spec.MGF1ParameterSpec recoveredValue107 = recoveredValue106;
            java.lang.String recoveredValue108 = ((java.security.spec.MGF1ParameterSpec)(recoveredValue106)).getDigestAlgorithm();
            com.spire.presentation.packages.sprlc recoveredValue109 = com.spire.presentation.packages.sprflb.spr_u257B__u2022_((java.lang.String)(recoveredValue108));
            com.spire.presentation.packages.sprlc recoveredValue110 = recoveredValue109;
            if (!(recoveredValue109 != null)) {
               java.security.InvalidAlgorithmParameterException recoveredValue120 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("\u001d\u001cS\u001e\u0012\u0007\u0010\u001bS\u001c\u001dS>45S\u0017\u001a\u0014\u0016\u0000\u0007S\u0012\u001f\u0014\u001c\u0001\u001a\u0007\u001b\u001eIS"))))))))).append((java.lang.String)((((java.security.spec.MGF1ParameterSpec)(recoveredValue107)).getDigestAlgorithm())))))).toString())));
               throw recoveredValue120;
            }
            com.spire.presentation.packages.spryid recoveredValue127 = new com.spire.presentation.packages.spryid((com.spire.presentation.packages.sprh)((new com.spire.presentation.packages.sprrcd())), (com.spire.presentation.packages.sprlc)(recoveredValue94), (com.spire.presentation.packages.sprlc)(recoveredValue110), (byte[])((((javax.crypto.spec.PSource.PSpecified)(((javax.crypto.spec.PSource.PSpecified)((java.lang.Object)((((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getPSource())))))).getValue())));
            ((com.spire.presentation.packages.sprchc)(this)).spr_u2026_cipher = recoveredValue127;
            com.spire.presentation.packages.sprh recoveredValue128 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2026_cipher;
            boolean recoveredValue129 = ((java.lang.Object)(recoveredValue128) instanceof com.spire.presentation.packages.sprrcd);
            java.lang.Object recoveredValue141;
            joinrecoveredValue130: {
      if ((recoveredValue129 ? 1 : 0) != 0) {
               recoveredValue141 = (java.lang.Object)(recoveredValue47);
               break joinrecoveredValue130;
            } else {
               if (arg3 == null) {
                  com.spire.presentation.packages.spraed recoveredValue135 = new com.spire.presentation.packages.spraed((com.spire.presentation.packages.sprt)(recoveredValue47), (java.security.SecureRandom)((new java.security.SecureRandom())));
                  com.spire.presentation.packages.spraed recoveredValue136 = recoveredValue135;
                  recoveredValue141 = (java.lang.Object)(recoveredValue136);
                  break joinrecoveredValue130;
               } else {
                  com.spire.presentation.packages.spraed recoveredValue138 = new com.spire.presentation.packages.spraed((com.spire.presentation.packages.sprt)(recoveredValue47), (java.security.SecureRandom)(arg3));
                  com.spire.presentation.packages.spraed recoveredValue139 = recoveredValue138;
                  recoveredValue141 = (java.lang.Object)(recoveredValue139);
                  break joinrecoveredValue130;
               }
            }
            }
            java.io.ByteArrayOutputStream recoveredValue142 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2020_;
            ((java.io.ByteArrayOutputStream)(recoveredValue142)).reset();
            switch ((int)(arg0)) {
               case 1: case 3: {
               com.spire.presentation.packages.sprchc recoveredValue143 = (com.spire.presentation.packages.sprchc)(this);
               looprecoveredValue144: while (true) {
                  if (!(0 != 0)) {
                     com.spire.presentation.packages.sprh recoveredValue145 = ((com.spire.presentation.packages.sprchc)(recoveredValue143)).spr_u2026_cipher;
                     ((com.spire.presentation.packages.sprh)(recoveredValue145)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue141));
                     return;
                  }
                  com.spire.presentation.packages.sprchc recoveredValue146 = (com.spire.presentation.packages.sprchc)(recoveredValue143);
                  recoveredValue143 = recoveredValue146;
                  continue looprecoveredValue144;
               }
               }
               case 2: case 4: {
               com.spire.presentation.packages.sprh recoveredValue147 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2026_cipher;
               ((com.spire.presentation.packages.sprh)(recoveredValue147)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue141));
               return;
               }
               default: {
               java.security.InvalidParameterException recoveredValue159 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("\u0006\u001d\u0018\u001d\u001c\u0004\u001dS\u001c\u0003\u001e\u001c\u0017\u0016S"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("\ftMw_aH$Xk\fV\u007fE"))))))))).toString())));
               throw recoveredValue159;
               }
            }
         } else {
            java.lang.String recoveredValue160 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getMGFAlgorithm();
            com.spire.presentation.packages.sprtzd recoveredValue161 = com.spire.presentation.packages.sprm.spr_u2521_;
            java.lang.String recoveredValue162 = ((com.spire.presentation.packages.sprtzd)(recoveredValue161)).spr_u2539__u2018_();
            boolean recoveredValue163 = ((java.lang.String)(recoveredValue160)).equals((java.lang.Object)(recoveredValue162));
            if (!((recoveredValue163 ? 1 : 0) != 0)) {
               java.security.InvalidAlgorithmParameterException recoveredValue167 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("YjGjCsB$Ae_o\fcIjIvMpEkB$JqBgXmCj\fw\\aOmJmI`"))))));
               throw recoveredValue167;
            }
            java.security.spec.AlgorithmParameterSpec recoveredValue168 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getMGFParameters();
            boolean recoveredValue169 = ((java.lang.Object)(recoveredValue168) instanceof java.security.spec.MGF1ParameterSpec);
            if (!((recoveredValue169 ? 1 : 0) != 0)) {
               java.security.InvalidAlgorithmParameterException recoveredValue173 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("\u0006\u001d\u0018\u001c\u0004\u001dS>45S\u0003\u0012\u0001\u0012\u001e\u0016\u0007\u0016\u0001\u0000"))))));
               throw recoveredValue173;
            }
            java.lang.String recoveredValue174 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getDigestAlgorithm();
            com.spire.presentation.packages.sprlc recoveredValue175 = com.spire.presentation.packages.sprflb.spr_u257B__u2022_((java.lang.String)(recoveredValue174));
            com.spire.presentation.packages.sprlc recoveredValue176 = recoveredValue175;
            if (!(recoveredValue175 != null)) {
               java.security.InvalidAlgorithmParameterException recoveredValue186 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("Bk\fiMpOl\fkB$HmKa_p\fe@cCvEpDi\u0016$"))))))))).append((java.lang.String)((((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getDigestAlgorithm())))))).toString())));
               throw recoveredValue186;
            }
            java.security.spec.AlgorithmParameterSpec recoveredValue187 = ((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getMGFParameters();
            java.security.spec.MGF1ParameterSpec recoveredValue188 = (java.security.spec.MGF1ParameterSpec)((java.lang.Object)(recoveredValue187));
            java.security.spec.MGF1ParameterSpec recoveredValue189 = recoveredValue188;
            java.lang.String recoveredValue190 = ((java.security.spec.MGF1ParameterSpec)(recoveredValue188)).getDigestAlgorithm();
            com.spire.presentation.packages.sprlc recoveredValue191 = com.spire.presentation.packages.sprflb.spr_u257B__u2022_((java.lang.String)(recoveredValue190));
            com.spire.presentation.packages.sprlc recoveredValue192 = recoveredValue191;
            if (!(recoveredValue191 != null)) {
               java.security.InvalidAlgorithmParameterException recoveredValue202 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("\u001d\u001cS\u001e\u0012\u0007\u0010\u001bS\u001c\u001dS>45S\u0017\u001a\u0014\u0016\u0000\u0007S\u0012\u001f\u0014\u001c\u0001\u001a\u0007\u001b\u001eIS"))))))))).append((java.lang.String)((((java.security.spec.MGF1ParameterSpec)(recoveredValue189)).getDigestAlgorithm())))))).toString())));
               throw recoveredValue202;
            }
            com.spire.presentation.packages.spryid recoveredValue209 = new com.spire.presentation.packages.spryid((com.spire.presentation.packages.sprh)((new com.spire.presentation.packages.sprrcd())), (com.spire.presentation.packages.sprlc)(recoveredValue176), (com.spire.presentation.packages.sprlc)(recoveredValue192), (byte[])((((javax.crypto.spec.PSource.PSpecified)(((javax.crypto.spec.PSource.PSpecified)((java.lang.Object)((((javax.crypto.spec.OAEPParameterSpec)(recoveredValue81)).getPSource())))))).getValue())));
            ((com.spire.presentation.packages.sprchc)(this)).spr_u2026_cipher = recoveredValue209;
            com.spire.presentation.packages.sprh recoveredValue210 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2026_cipher;
            boolean recoveredValue211 = ((java.lang.Object)(recoveredValue210) instanceof com.spire.presentation.packages.sprrcd);
            java.lang.Object recoveredValue223;
            joinrecoveredValue212: {
      if ((recoveredValue211 ? 1 : 0) != 0) {
               recoveredValue223 = (java.lang.Object)(recoveredValue47);
               break joinrecoveredValue212;
            } else {
               if (arg3 == null) {
                  com.spire.presentation.packages.spraed recoveredValue217 = new com.spire.presentation.packages.spraed((com.spire.presentation.packages.sprt)(recoveredValue47), (java.security.SecureRandom)((new java.security.SecureRandom())));
                  com.spire.presentation.packages.spraed recoveredValue218 = recoveredValue217;
                  recoveredValue223 = (java.lang.Object)(recoveredValue218);
                  break joinrecoveredValue212;
               } else {
                  com.spire.presentation.packages.spraed recoveredValue220 = new com.spire.presentation.packages.spraed((com.spire.presentation.packages.sprt)(recoveredValue47), (java.security.SecureRandom)(arg3));
                  com.spire.presentation.packages.spraed recoveredValue221 = recoveredValue220;
                  recoveredValue223 = (java.lang.Object)(recoveredValue221);
                  break joinrecoveredValue212;
               }
            }
            }
            java.io.ByteArrayOutputStream recoveredValue224 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2020_;
            ((java.io.ByteArrayOutputStream)(recoveredValue224)).reset();
            switch ((int)(arg0)) {
               case 1: case 3: {
               com.spire.presentation.packages.sprchc recoveredValue225 = (com.spire.presentation.packages.sprchc)(this);
               looprecoveredValue226: while (true) {
                  if (!(0 != 0)) {
                     com.spire.presentation.packages.sprh recoveredValue227 = ((com.spire.presentation.packages.sprchc)(recoveredValue225)).spr_u2026_cipher;
                     ((com.spire.presentation.packages.sprh)(recoveredValue227)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue223));
                     return;
                  }
                  com.spire.presentation.packages.sprchc recoveredValue228 = (com.spire.presentation.packages.sprchc)(recoveredValue225);
                  recoveredValue225 = recoveredValue228;
                  continue looprecoveredValue226;
               }
               }
               case 2: case 4: {
               com.spire.presentation.packages.sprh recoveredValue229 = ((com.spire.presentation.packages.sprchc)(this)).spr_u2026_cipher;
               ((com.spire.presentation.packages.sprh)(recoveredValue229)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue223));
               return;
               }
               default: {
               java.security.InvalidParameterException recoveredValue241 = new java.security.InvalidParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("\u0006\u001d\u0018\u001d\u001c\u0004\u001dS\u001c\u0003\u001e\u001c\u0017\u0016S"))))))))).append((int)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("\ftMw_aH$Xk\fV\u007fE"))))))))).toString())));
               throw recoveredValue241;
               }
            }
         }
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      String s1;
      if (!(s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s)).equals(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("=<=6")) && !s1.equals(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("AoF"))) {
         if (s1.equals("1")) {
            this.spr_u2031_ = true;
            this.spr_u201D_ = false;
         } else if (s1.equals(sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */("A"))) {
            this.spr_u2031_ = false;
            this.spr_u201D_ = true;
         } else {
            throw new NoSuchAlgorithmException(
               new StringBuilder().insert(0, sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("gMj\u000bp\fwYt\\k^p\fiC`I$")).append(s).toString()
            );
         }
      }
   }

   public sprchc(boolean i, boolean j, sprh sprh) {
      this.spr_u2020_ = new ByteArrayOutputStream();
      this.spr_u201D_ = (boolean)i;
      this.spr_u2031_ = (boolean)j;
      this.spr_u2026_cipher = sprh;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u2020_.write(abyte, i, j);
      if (this.spr_u2026_cipher instanceof sprrcd) {
         if (this.spr_u2020_.size() > this.spr_u2026_cipher.spr_u2507_/* $VF was: spr┇ */() + 1) {
            throw new ArrayIndexOutOfBoundsException(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("pCk\fiYgD$HeXe\fbCv\fV\u007fE\ff@kOo"));
         }
      } else if (this.spr_u2020_.size() > this.spr_u2026_cipher.spr_u2507_/* $VF was: spr┇ */()) {
         throw new ArrayIndexOutOfBoundsException(
            sprnjj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\u001c\u001cS\u001e\u0006\u0010\u001bS\u0017\u0012\u0007\u0012S\u0015\u001c\u0001S! 2S\u0011\u001f\u001c\u0010\u0018"
            )
         );
      }

      return 0;
   }


   private void spr_u2242__u2022_(javax.crypto.spec.OAEPParameterSpec arg0) throws javax.crypto.NoSuchPaddingException {
      java.security.spec.AlgorithmParameterSpec recoveredValue0 = ((javax.crypto.spec.OAEPParameterSpec)(arg0)).getMGFParameters();
      java.security.spec.MGF1ParameterSpec recoveredValue1 = (java.security.spec.MGF1ParameterSpec)((java.lang.Object)(recoveredValue0));
      java.security.spec.MGF1ParameterSpec recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = ((java.security.spec.MGF1ParameterSpec)(recoveredValue1)).getDigestAlgorithm();
      com.spire.presentation.packages.sprlc recoveredValue4 = com.spire.presentation.packages.sprflb.spr_u257B__u2022_((java.lang.String)(recoveredValue3));
      com.spire.presentation.packages.sprlc recoveredValue5 = recoveredValue4;
      if (!(recoveredValue4 != null)) {
         javax.crypto.NoSuchPaddingException recoveredValue15 = new javax.crypto.NoSuchPaddingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnjj.spr_u2156__u201C_((java.lang.String)(("\u001d\u001cS\u001e\u0012\u0007\u0010\u001bS\u001c\u001dS<26#S\u0010\u001c\u001d\u0000\u0007\u0001\u0006\u0010\u0007\u001c\u0001S\u0015\u001c\u0001S\u0017\u001a\u0014\u0016\u0000\u0007S\u0012\u001f\u0014\u001c\u0001\u001a\u0007\u001b\u001eIS"))))))))).append((java.lang.String)((((java.security.spec.MGF1ParameterSpec)(recoveredValue2)).getDigestAlgorithm())))))).toString())));
         throw recoveredValue15;
      }
      com.spire.presentation.packages.spryid recoveredValue22 = new com.spire.presentation.packages.spryid((com.spire.presentation.packages.sprh)((new com.spire.presentation.packages.sprrcd())), (com.spire.presentation.packages.sprlc)(recoveredValue5), (byte[])((((javax.crypto.spec.PSource.PSpecified)(((javax.crypto.spec.PSource.PSpecified)((java.lang.Object)((((javax.crypto.spec.OAEPParameterSpec)(arg0)).getPSource())))))).getValue())));
      ((com.spire.presentation.packages.sprchc)(this)).spr_u2026_cipher = recoveredValue22;
      ((com.spire.presentation.packages.sprchc)(this)).spr_u203C_ = arg0;
      return;
   }
}
