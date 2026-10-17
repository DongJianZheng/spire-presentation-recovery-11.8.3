package com.spire.presentation.packages;

import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprzxd {
   public static final Map spr_u201C_ = new HashMap();
   public static final sprba spr_u2018_ = sprsya.spr_u201D_;
   private static final short[] spr_u2020_;
   private static final short[] spr_u2026_;
   private sprqf spr_u203C_;
   public static final Map spr_u201D_ = new HashMap();
   public static final Map spr_u2031_ = new HashMap();

   public Mac spr_u258A__u21A1_/* $VF was: spr▊↡ */(sprtzd sprtzd) throws sprlqd {
      try {
         String s;
         if ((s = (String)spr_u201C_.get(sprtzd)) != null) {
            try {
               return this.spr_u203C_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u203C_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("lXaW`M/Z}\\nMj\u0019bXl\u0003/"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprije spr_u2581__u2042_/* $VF was: spr▁⁂ */(sprtzd sprtzd, AlgorithmParameterSpec algorithmparameterspec) {
      if (algorithmparameterspec instanceof IvParameterSpec) {
         return new sprije(sprtzd, new sprlqe(((IvParameterSpec)algorithmparameterspec).getIV()));
      }

      if (algorithmparameterspec instanceof RC2ParameterSpec) {
         RC2ParameterSpec rc2parameterspec = (RC2ParameterSpec)algorithmparameterspec;
         int i;
         if ((i = ((RC2ParameterSpec)algorithmparameterspec).getEffectiveKeyBits()) != -1) {
            int j;
            if (i < 256) {
               j = spr_u2026_[i];
            } else {
               j = i;
            }

            return new sprije(sprtzd, new sprfhe(j, rc2parameterspec.getIV()));
         } else {
            return new sprije(sprtzd, new sprfhe(rc2parameterspec.getIV()));
         }
      } else {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("{9e9a `w~6|6c2z2|w}'k44w")).append(algorithmparameterspec).toString()
         );
      }
   }

   public AlgorithmParameterGenerator spr_u2553__u21A1_/* $VF was: spr╓↡ */(sprtzd sprtzd) throws GeneralSecurityException {
      String s;
      if ((s = (String)spr_u201D_.get(sprtzd)) != null) {
         try {
            return this.spr_u203C_.spr_u2122_/* $VF was: spr™ */(s);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      return this.spr_u203C_.spr_u2122_/* $VF was: spr™ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public String spr_u257A__u21A0_/* $VF was: spr╺↠ */(sprtzd sprtzd) {
      String s;
      return (s = (String)spr_u201D_.get(sprtzd)) == null ? sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */() : s;
   }

   public KeyAgreement spr_u222F__u21A0_/* $VF was: spr∯↠ */(sprtzd sprtzd) throws sprlqd {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprtzd)) != null) {
            try {
               return this.spr_u203C_.spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u203C_.spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZnWaV{\u0019lKjX{\\/Rj@/InP}\u0019h\\a\\}X{V}\u0003/"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public KeyGenerator spr_u251E__u21A0_/* $VF was: spr┞↠ */(sprtzd sprtzd) throws sprlqd {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprtzd)) != null) {
            try {
               return this.spr_u203C_.spr_u3181__uFEFF__u2014_/* $VF was: sprㆁ﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u203C_.spr_u3181__uFEFF__u2014_/* $VF was: sprㆁ﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("4o9`8zwm%k6z2.<k..0k9k%o#a%4w"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public Cipher spr_u257B__u21A0_/* $VF was: spr╻↠ */(sprtzd sprtzd) throws sprlqd {
      String s;
      if ((s = (String)spr_u201D_.get(sprtzd)) == null) {
         throw new sprlqd(new StringBuilder().insert(0, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("W`\u0019aXb\\/_`K/")).append(sprtzd).toString());
      }

      s = new StringBuilder().insert(0, s).append(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005H\u0014=e?fY%o'")).toString();

      try {
         return this.spr_u203C_.spr_u2121_/* $VF was: spr℡ */(s);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZnWaV{\u0019lKjX{\\/ZfIg\\}\u0003/"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public AlgorithmParameters spr_u2502__u21A0_/* $VF was: spr│↠ */(sprtzd sprtzd, SecretKey secretkey, SecureRandom securerandom) throws sprlqd {
      try {
         AlgorithmParameterGenerator algorithmparametergenerator = this.spr_u2553__u21A1_/* $VF was: spr╓↡ */(sprtzd);
         AlgorithmParameterGenerator algorithmparametergenerator1;
         if (sprtzd.equals(spripd.spr_u203C_)) {
            byte[] abyte1 = new byte[8];
            boolean flag = true;
            byte[] abyte = abyte1;
            securerandom.nextBytes(abyte);

            try {
               algorithmparametergenerator.init(new RC2ParameterSpec(secretkey.getEncoded().length * 8, abyte), securerandom);
            } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
               throw new sprlqd(
                  new StringBuilder()
                     .insert(0, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("'o%o:k#k%}wi2`2|6z>a9.2|%a%4w"))
                     .append(invalidalgorithmparameterexception)
                     .toString(),
                  invalidalgorithmparameterexception
               );
            }

            algorithmparametergenerator1 = algorithmparametergenerator;
         } else {
            algorithmparametergenerator1 = algorithmparametergenerator;
         }

         return algorithmparametergenerator1.generateParameters();
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         return null;
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\wZjI{P`W/Z}\\nMfWh\u0019nUhV}P{Qb\u0019\u007fX}Xb\\{\\}\u0019h\\a\\}X{V}\u0003/"))
               .append(generalsecurityexception)
               .toString(),
            generalsecurityexception
         );
      }
   }

   public KeyFactory spr_u00A7__u21A0_/* $VF was: spr§↠ */(sprtzd sprtzd) throws sprlqd {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprtzd)) != null) {
            try {
               return this.spr_u203C_.spr_u2158_/* $VF was: spr⅘ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u203C_.spr_u2158_/* $VF was: spr⅘ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("4o9`8zwm%k6z2.<k..1o4z8|.4w"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public Cipher spr_u25CF__u21A1_/* $VF was: spr●↡ */(sprtzd sprtzd) throws sprlqd {
      try {
         String s;
         if ((s = (String)spr_u2031_.get(sprtzd)) != null) {
            try {
               return this.spr_u203C_.spr_u2121_/* $VF was: spr℡ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u203C_.spr_u2121_/* $VF was: spr℡ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZnWaV{\u0019lKjX{\\/ZfIg\\}\u0003/"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprqhb spr_u2103_/* $VF was: spr℃ */(sprije sprije, SecretKey secretkey) {
      return this.spr_u203C_.spr_u2103_/* $VF was: spr℃ */(sprije, secretkey);
   }

   public sprlcb spr_u25CD_/* $VF was: spr◍ */(sprije sprije, PrivateKey privatekey) {
      return this.spr_u203C_.spr_u25CD_/* $VF was: spr◍ */(sprije, privatekey);
   }

   public Cipher spr_u222E__u21A0_/* $VF was: spr∮↠ */(Key key, sprije sprije) throws sprlqd {
      return (Cipher)spr_u2556__u21A0_/* $VF was: spr╖↠ */(new sprhod(this, sprije, key));
   }

   public Key spr_u2120__u21A1_/* $VF was: spr℠↡ */(sprtzd sprtzd, spreya spreya) {
      if (spreya.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof Key) {
         return (Key)spreya.spr_u2046__u203B_/* $VF was: spr⁆※ */();
      } else if (spreya.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof byte[]) {
         return new SecretKeySpec((byte[])spreya.spr_u2046__u203B_/* $VF was: spr⁆※ */(), this.spr_u257A__u21A0_/* $VF was: spr╺↠ */(sprtzd));
      } else {
         throw new IllegalArgumentException(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("{9e9a `wi2`2|>mwe2wwz.~2"));
      }
   }

   public sprije spr_u2544__u2042_/* $VF was: spr╄⁂ */(sprtzd sprtzd, AlgorithmParameters algorithmparameters) throws sprlqd {
      spra spra;
      if (algorithmparameters != null) {
         spra = sprwrd.spr_u25A2__u2031_/* $VF was: spr▢‱ */(algorithmparameters);
      } else {
         spra = sprume.spr_u201D_;
      }

      return new sprije(sprtzd, spra);
   }

   public Mac spr_u233B__u21A0_/* $VF was: spr⌻↠ */(Key key, sprije sprije) throws sprlqd {
      return (Mac)spr_u2556__u21A0_/* $VF was: spr╖↠ */(new sprbwd(this, sprije, key));
   }

   public sprzxd(sprqf sprqf) {
      this.spr_u203C_ = sprqf;
   }

   public Key spr_u2503__u2042_/* $VF was: spr┃⁂ */(spreya spreya) {
      if (spreya.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof Key) {
         return (Key)spreya.spr_u2046__u203B_/* $VF was: spr⁆※ */();
      } else if (spreya.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof byte[]) {
         return new SecretKeySpec((byte[])spreya.spr_u2046__u203B_/* $VF was: spr⁆※ */(), sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("JwL"));
      } else {
         throw new IllegalArgumentException(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("{9e9a `wi2`2|>mwe2wwz.~2"));
      }
   }

   public KeyPairGenerator spr_u215A__u21A1_/* $VF was: spr⅚↡ */(sprtzd sprtzd) throws sprlqd {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprtzd)) != null) {
            try {
               return this.spr_u203C_.spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u203C_.spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZnWaV{\u0019lKjX{\\/Rj@/InP}\u0019h\\a\\}X{V}\u0003/"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public static Object spr_u2556__u21A0_/* $VF was: spr╖↠ */(spram spram) throws sprlqd {
      try {
         return spram.spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */();
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprlqd(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("4o9)#.1g9jwo;i8|>z?cy"), nosuchalgorithmexception);
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprlqd(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\\v\u0019fWyXcPk\u0019fW/TjJ|Xh\\!"), invalidkeyexception);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprlqd(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("m6`pzwh>`3.'|8x>j2|y"), nosuchproviderexception);
      } catch (NoSuchPaddingException nosuchpaddingexception) {
         throw new sprlqd(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\\~LfKj]/In]kPa^/W`M/JzI\u007fV}Mj]!"), nosuchpaddingexception);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprlqd(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("6b0a%g#f:.'o%o:k#k%}wg9x6b>jy"), invalidalgorithmparameterexception);
      } catch (InvalidParameterSpecException invalidparameterspecexception) {
         throw new sprlqd(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("BxL\u0019nUhV}P{Qb\u0019\u007fX}Xb\\{\\}\u0019|IjZ/PaOnUf]!"), invalidparameterspecexception);
      }
   }

   public AlgorithmParameters spr_u253C__u21A0_/* $VF was: spr┼↠ */(sprtzd sprtzd) throws NoSuchAlgorithmException, NoSuchProviderException {
      String s;
      if ((s = (String)spr_u201D_.get(sprtzd)) != null) {
         try {
            return this.spr_u203C_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      return this.spr_u203C_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public void spr_u252F__u21A1_/* $VF was: spr┯↡ */(sprije sprije, Key key) throws sprlqd {
      int i;
      if ((i = spr_u2018_.spr_u250E_/* $VF was: spr┎ */(sprije)) > 0) {
         byte[] abyte = null;

         byte[] abyte1;
         label20: {
            try {
               abyte = key.getEncoded();
            } catch (Exception exception) {
               abyte1 = abyte;
               break label20;
            }

            abyte1 = abyte;
         }

         if (abyte1 != null && abyte.length * 8 != i) {
            throw new sprlqd(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012v'k4z2jwe2ww}>t2.1a%.6b0a%g#f:.\u0018G\u0013.9a#.1a\"`3.>`w|2m>~>k9zy"));
         }
      }
   }

   static {
      spr_u201D_.put(spripd.spr_u2026_, "DES");
      spr_u201D_.put(spripd.spr_uFEFF__u2014_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("}JjJ}J"));
      spr_u201D_.put(spripd.spr_uFE34_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016K\u0004"));
      spr_u201D_.put(spripd.spr_uFE3C_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("N|\\"));
      spr_u201D_.put(spripd.spr_u203B_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016K\u0004"));
      spr_u201D_.put(spripd.spr_u203C_, "RC2");
      spr_u201D_.put(spripd.spr_uFE3B_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lx\\m:"));
      spr_u201D_.put(spripd.spr_u00AC_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("M6c2b;g6"));
      spr_u201D_.put(spripd.spr_u2013_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("znTjUcPn"));
      spr_u201D_.put(spripd.spr_u2046_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("M6c2b;g6"));
      spr_u201D_.put(spripd.spr_u00A9_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("jJ|K"));
      spr_u201D_.put(sprm.spr_u224B_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005Mc"));
      spr_u2031_.put(spripd.spr_u2026_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("}Jj zMz iDz\\\f_Xk]fWh"));
      spr_u2031_.put(spripd.spr_u203C_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0014<xM\u0015Mx^\u001cM\u0004;\u0007o3j>`0"));
      spr_u2031_.put(spripd.spr_uFEFF__u2014_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("K|\\|K| zMz iDz\\\f_Xk]fWh"));
      spr_u2031_.put(spripd.spr_uFE34_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0012]xM\u0015Mx^\u001cM\u0004;\u0007o3j>`0"));
      spr_u2031_.put(spripd.spr_uFE3C_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("xJj zMz iDz\\\f_Xk]fWh"));
      spr_u2031_.put(spripd.spr_u203B_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0012]xM\u0015Mx^\u001cM\u0004;\u0007o3j>`0"));
      spr_u2031_.put(sprm.spr_u2523_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\\x |L{ iDz\\\b_Xk]fWh"));
      spr_u2031_.put(spripd.spr_uFE3B_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0016]\u0003;xM\u0015Mx^\u001cM\u0004;\u0007o3j>`0"));
      spr_u2031_.put(spripd.spr_u00AC_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("LXb\\cUfX zMz iDz\\\f_Xk]fWh"));
      spr_u2031_.put(spripd.spr_u2013_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014o:k;b>oxM\u0015Mx^\u001cM\u0004;\u0007o3j>`0"));
      spr_u2031_.put(spripd.spr_u2046_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("LXb\\cUfX zMz iDz\\\f_Xk]fWh"));
      spr_u2031_.put(spripd.spr_u00A9_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004K\u0012JxM\u0015Mx^\u001cM\u0004;\u0007o3j>`0"));
      spr_u2031_.put(sprm.spr_u224B_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("]z;"));
      spr_u201C_.put(spripd.spr_uFEFF__u2014_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013K\u0004K\u0013K\u001ao4"));
      spr_u201C_.put(spripd.spr_uFE34_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("xJjBXl"));
      spr_u201C_.put(spripd.spr_uFE3C_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0012]\u001ao4"));
      spr_u201C_.put(spripd.spr_u203B_, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("xJjBXl"));
      spr_u201C_.put(spripd.spr_u203C_, sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0014<\u001ao4"));
      short[] ashort = new short[256];
      boolean flag = true;
      ashort[0] = 189;
      ashort[1] = 86;
      ashort[2] = 234;
      ashort[3] = 242;
      ashort[4] = 162;
      ashort[5] = 241;
      ashort[6] = 172;
      ashort[7] = 42;
      ashort[8] = 176;
      ashort[9] = 147;
      ashort[10] = 209;
      ashort[11] = 156;
      ashort[12] = 27;
      ashort[13] = 51;
      ashort[14] = 253;
      ashort[15] = 208;
      ashort[16] = 48;
      ashort[17] = 4;
      ashort[18] = 182;
      ashort[19] = 220;
      ashort[20] = 125;
      ashort[21] = 223;
      ashort[22] = 50;
      ashort[23] = 75;
      ashort[24] = 247;
      ashort[25] = 203;
      ashort[26] = 69;
      ashort[27] = 155;
      ashort[28] = 49;
      ashort[29] = 187;
      ashort[30] = 33;
      ashort[31] = 90;
      ashort[32] = 65;
      ashort[33] = 159;
      ashort[34] = 225;
      ashort[35] = 217;
      ashort[36] = 74;
      ashort[37] = 77;
      ashort[38] = 158;
      ashort[39] = 218;
      ashort[40] = 160;
      ashort[41] = 104;
      ashort[42] = 44;
      ashort[43] = 195;
      ashort[44] = 39;
      ashort[45] = 95;
      ashort[46] = 128;
      ashort[47] = 54;
      ashort[48] = 62;
      ashort[49] = 238;
      ashort[50] = 251;
      ashort[51] = 149;
      ashort[52] = 26;
      ashort[53] = 254;
      ashort[54] = 206;
      ashort[55] = 168;
      ashort[56] = 52;
      ashort[57] = 169;
      ashort[58] = 19;
      ashort[59] = 240;
      ashort[60] = 166;
      ashort[61] = 63;
      ashort[62] = 216;
      ashort[63] = 12;
      ashort[64] = 120;
      ashort[65] = 36;
      ashort[66] = 175;
      ashort[67] = 35;
      ashort[68] = 82;
      ashort[69] = 193;
      ashort[70] = 103;
      ashort[71] = 23;
      ashort[72] = 245;
      ashort[73] = 102;
      ashort[74] = 144;
      ashort[75] = 231;
      ashort[76] = 232;
      ashort[77] = 7;
      ashort[78] = 184;
      ashort[79] = 96;
      ashort[80] = 72;
      ashort[81] = 230;
      ashort[82] = 30;
      ashort[83] = 83;
      ashort[84] = 243;
      ashort[85] = 146;
      ashort[86] = 164;
      ashort[87] = 114;
      ashort[88] = 140;
      ashort[89] = 8;
      ashort[90] = 21;
      ashort[91] = 110;
      ashort[92] = 134;
      ashort[93] = 0;
      ashort[94] = 132;
      ashort[95] = 250;
      ashort[96] = 244;
      ashort[97] = 127;
      ashort[98] = 138;
      ashort[99] = 66;
      ashort[100] = 25;
      ashort[101] = 246;
      ashort[102] = 219;
      ashort[103] = 205;
      ashort[104] = 20;
      ashort[105] = 141;
      ashort[106] = 80;
      ashort[107] = 18;
      ashort[108] = 186;
      ashort[109] = 60;
      ashort[110] = 6;
      ashort[111] = 78;
      ashort[112] = 236;
      ashort[113] = 179;
      ashort[114] = 53;
      ashort[115] = 17;
      ashort[116] = 161;
      ashort[117] = 136;
      ashort[118] = 142;
      ashort[119] = 43;
      ashort[120] = 148;
      ashort[121] = 153;
      ashort[122] = 183;
      ashort[123] = 113;
      ashort[124] = 116;
      ashort[125] = 211;
      ashort[126] = 228;
      ashort[127] = 191;
      ashort[128] = 58;
      ashort[129] = 222;
      ashort[130] = 150;
      ashort[131] = 14;
      ashort[132] = 188;
      ashort[133] = 10;
      ashort[134] = 237;
      ashort[135] = 119;
      ashort[136] = 252;
      ashort[137] = 55;
      ashort[138] = 107;
      ashort[139] = 3;
      ashort[140] = 121;
      ashort[141] = 137;
      ashort[142] = 98;
      ashort[143] = 198;
      ashort[144] = 215;
      ashort[145] = 192;
      ashort[146] = 210;
      ashort[147] = 124;
      ashort[148] = 106;
      ashort[149] = 139;
      ashort[150] = 34;
      ashort[151] = 163;
      ashort[152] = 91;
      ashort[153] = 5;
      ashort[154] = 93;
      ashort[155] = 2;
      ashort[156] = 117;
      ashort[157] = 213;
      ashort[158] = 97;
      ashort[159] = 227;
      ashort[160] = 24;
      ashort[161] = 143;
      ashort[162] = 85;
      ashort[163] = 81;
      ashort[164] = 173;
      ashort[165] = 31;
      ashort[166] = 11;
      ashort[167] = 94;
      ashort[168] = 133;
      ashort[169] = 229;
      ashort[170] = 194;
      ashort[171] = 87;
      ashort[172] = 99;
      ashort[173] = 202;
      ashort[174] = 61;
      ashort[175] = 108;
      ashort[176] = 180;
      ashort[177] = 197;
      ashort[178] = 204;
      ashort[179] = 112;
      ashort[180] = 178;
      ashort[181] = 145;
      ashort[182] = 89;
      ashort[183] = 13;
      ashort[184] = 71;
      ashort[185] = 32;
      ashort[186] = 200;
      ashort[187] = 79;
      ashort[188] = 88;
      ashort[189] = 224;
      ashort[190] = 1;
      ashort[191] = 226;
      ashort[192] = 22;
      ashort[193] = 56;
      ashort[194] = 196;
      ashort[195] = 111;
      ashort[196] = 59;
      ashort[197] = 15;
      ashort[198] = 101;
      ashort[199] = 70;
      ashort[200] = 190;
      ashort[201] = 126;
      ashort[202] = 45;
      ashort[203] = 123;
      ashort[204] = 130;
      ashort[205] = 249;
      ashort[206] = 64;
      ashort[207] = 181;
      ashort[208] = 29;
      ashort[209] = 115;
      ashort[210] = 248;
      ashort[211] = 235;
      ashort[212] = 38;
      ashort[213] = 199;
      ashort[214] = 135;
      ashort[215] = 151;
      ashort[216] = 37;
      ashort[217] = 84;
      ashort[218] = 177;
      ashort[219] = 40;
      ashort[220] = 170;
      ashort[221] = 152;
      ashort[222] = 157;
      ashort[223] = 165;
      ashort[224] = 100;
      ashort[225] = 109;
      ashort[226] = 122;
      ashort[227] = 212;
      ashort[228] = 16;
      ashort[229] = 129;
      ashort[230] = 68;
      ashort[231] = 239;
      ashort[232] = 73;
      ashort[233] = 214;
      ashort[234] = 174;
      ashort[235] = 46;
      ashort[236] = 221;
      ashort[237] = 118;
      ashort[238] = 92;
      ashort[239] = 47;
      ashort[240] = 167;
      ashort[241] = 28;
      ashort[242] = 201;
      ashort[243] = 9;
      ashort[244] = 105;
      ashort[245] = 154;
      ashort[246] = 131;
      ashort[247] = 207;
      ashort[248] = 41;
      ashort[249] = 57;
      ashort[250] = 185;
      ashort[251] = 233;
      ashort[252] = 76;
      ashort[253] = 255;
      ashort[254] = 67;
      ashort[255] = 171;
      spr_u2026_ = ashort;
      ashort = new short[256];
      flag = true;
      ashort[0] = 93;
      ashort[1] = 190;
      ashort[2] = 155;
      ashort[3] = 139;
      ashort[4] = 17;
      ashort[5] = 153;
      ashort[6] = 110;
      ashort[7] = 77;
      ashort[8] = 89;
      ashort[9] = 243;
      ashort[10] = 133;
      ashort[11] = 166;
      ashort[12] = 63;
      ashort[13] = 183;
      ashort[14] = 131;
      ashort[15] = 197;
      ashort[16] = 228;
      ashort[17] = 115;
      ashort[18] = 107;
      ashort[19] = 58;
      ashort[20] = 104;
      ashort[21] = 90;
      ashort[22] = 192;
      ashort[23] = 71;
      ashort[24] = 160;
      ashort[25] = 100;
      ashort[26] = 52;
      ashort[27] = 12;
      ashort[28] = 241;
      ashort[29] = 208;
      ashort[30] = 82;
      ashort[31] = 165;
      ashort[32] = 185;
      ashort[33] = 30;
      ashort[34] = 150;
      ashort[35] = 67;
      ashort[36] = 65;
      ashort[37] = 216;
      ashort[38] = 212;
      ashort[39] = 44;
      ashort[40] = 219;
      ashort[41] = 248;
      ashort[42] = 7;
      ashort[43] = 119;
      ashort[44] = 42;
      ashort[45] = 202;
      ashort[46] = 235;
      ashort[47] = 239;
      ashort[48] = 16;
      ashort[49] = 28;
      ashort[50] = 22;
      ashort[51] = 13;
      ashort[52] = 56;
      ashort[53] = 114;
      ashort[54] = 47;
      ashort[55] = 137;
      ashort[56] = 193;
      ashort[57] = 249;
      ashort[58] = 128;
      ashort[59] = 196;
      ashort[60] = 109;
      ashort[61] = 174;
      ashort[62] = 48;
      ashort[63] = 61;
      ashort[64] = 206;
      ashort[65] = 32;
      ashort[66] = 99;
      ashort[67] = 254;
      ashort[68] = 230;
      ashort[69] = 26;
      ashort[70] = 199;
      ashort[71] = 184;
      ashort[72] = 80;
      ashort[73] = 232;
      ashort[74] = 36;
      ashort[75] = 23;
      ashort[76] = 252;
      ashort[77] = 37;
      ashort[78] = 111;
      ashort[79] = 187;
      ashort[80] = 106;
      ashort[81] = 163;
      ashort[82] = 68;
      ashort[83] = 83;
      ashort[84] = 217;
      ashort[85] = 162;
      ashort[86] = 1;
      ashort[87] = 171;
      ashort[88] = 188;
      ashort[89] = 182;
      ashort[90] = 31;
      ashort[91] = 152;
      ashort[92] = 238;
      ashort[93] = 154;
      ashort[94] = 167;
      ashort[95] = 45;
      ashort[96] = 79;
      ashort[97] = 158;
      ashort[98] = 142;
      ashort[99] = 172;
      ashort[100] = 224;
      ashort[101] = 198;
      ashort[102] = 73;
      ashort[103] = 70;
      ashort[104] = 41;
      ashort[105] = 244;
      ashort[106] = 148;
      ashort[107] = 138;
      ashort[108] = 175;
      ashort[109] = 225;
      ashort[110] = 91;
      ashort[111] = 195;
      ashort[112] = 179;
      ashort[113] = 123;
      ashort[114] = 87;
      ashort[115] = 209;
      ashort[116] = 124;
      ashort[117] = 156;
      ashort[118] = 237;
      ashort[119] = 135;
      ashort[120] = 64;
      ashort[121] = 140;
      ashort[122] = 226;
      ashort[123] = 203;
      ashort[124] = 147;
      ashort[125] = 20;
      ashort[126] = 201;
      ashort[127] = 97;
      ashort[128] = 46;
      ashort[129] = 229;
      ashort[130] = 204;
      ashort[131] = 246;
      ashort[132] = 94;
      ashort[133] = 168;
      ashort[134] = 92;
      ashort[135] = 214;
      ashort[136] = 117;
      ashort[137] = 141;
      ashort[138] = 98;
      ashort[139] = 149;
      ashort[140] = 88;
      ashort[141] = 105;
      ashort[142] = 118;
      ashort[143] = 161;
      ashort[144] = 74;
      ashort[145] = 181;
      ashort[146] = 85;
      ashort[147] = 9;
      ashort[148] = 120;
      ashort[149] = 51;
      ashort[150] = 130;
      ashort[151] = 215;
      ashort[152] = 221;
      ashort[153] = 121;
      ashort[154] = 245;
      ashort[155] = 27;
      ashort[156] = 11;
      ashort[157] = 222;
      ashort[158] = 38;
      ashort[159] = 33;
      ashort[160] = 40;
      ashort[161] = 116;
      ashort[162] = 4;
      ashort[163] = 151;
      ashort[164] = 86;
      ashort[165] = 223;
      ashort[166] = 60;
      ashort[167] = 240;
      ashort[168] = 55;
      ashort[169] = 57;
      ashort[170] = 220;
      ashort[171] = 255;
      ashort[172] = 6;
      ashort[173] = 164;
      ashort[174] = 234;
      ashort[175] = 66;
      ashort[176] = 8;
      ashort[177] = 218;
      ashort[178] = 180;
      ashort[179] = 113;
      ashort[180] = 176;
      ashort[181] = 207;
      ashort[182] = 18;
      ashort[183] = 122;
      ashort[184] = 78;
      ashort[185] = 250;
      ashort[186] = 108;
      ashort[187] = 29;
      ashort[188] = 132;
      ashort[189] = 0;
      ashort[190] = 200;
      ashort[191] = 127;
      ashort[192] = 145;
      ashort[193] = 69;
      ashort[194] = 170;
      ashort[195] = 43;
      ashort[196] = 194;
      ashort[197] = 177;
      ashort[198] = 143;
      ashort[199] = 213;
      ashort[200] = 186;
      ashort[201] = 242;
      ashort[202] = 173;
      ashort[203] = 25;
      ashort[204] = 178;
      ashort[205] = 103;
      ashort[206] = 54;
      ashort[207] = 247;
      ashort[208] = 15;
      ashort[209] = 10;
      ashort[210] = 146;
      ashort[211] = 125;
      ashort[212] = 227;
      ashort[213] = 157;
      ashort[214] = 233;
      ashort[215] = 144;
      ashort[216] = 62;
      ashort[217] = 35;
      ashort[218] = 39;
      ashort[219] = 102;
      ashort[220] = 19;
      ashort[221] = 236;
      ashort[222] = 129;
      ashort[223] = 21;
      ashort[224] = 189;
      ashort[225] = 34;
      ashort[226] = 191;
      ashort[227] = 159;
      ashort[228] = 126;
      ashort[229] = 169;
      ashort[230] = 81;
      ashort[231] = 75;
      ashort[232] = 76;
      ashort[233] = 251;
      ashort[234] = 2;
      ashort[235] = 211;
      ashort[236] = 112;
      ashort[237] = 134;
      ashort[238] = 49;
      ashort[239] = 231;
      ashort[240] = 59;
      ashort[241] = 5;
      ashort[242] = 3;
      ashort[243] = 84;
      ashort[244] = 96;
      ashort[245] = 72;
      ashort[246] = 101;
      ashort[247] = 24;
      ashort[248] = 210;
      ashort[249] = 205;
      ashort[250] = 95;
      ashort[251] = 50;
      ashort[252] = 136;
      ashort[253] = 14;
      ashort[254] = 53;
      ashort[255] = 253;
      spr_u2020_ = ashort;
   }
}
