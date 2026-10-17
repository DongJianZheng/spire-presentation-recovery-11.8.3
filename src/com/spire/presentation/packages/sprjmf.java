package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;

public abstract class sprjmf extends KeyAgreementSpi {
   private static final Map<String, Integer> spr_u2019_ = new HashMap<>();
   public final String spr_u00B6_;
   private sprhei spr_u201C_;
   public final sprjs spr_u2018_;
   private static final Map<String, sprlem> spr_u2020_ = new HashMap<>();
   private static final Hashtable spr_u2026_ = new Hashtable();
   private static final Map<String, String> spr_u203C_ = new HashMap<>();
   private static final Hashtable spr_u201D_ = new Hashtable();
   public byte[] spr_u2031_;

   @Override
   public SecretKey engineGenerateSecret(String s) throws NoSuchAlgorithmException {
      String s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      String s2 = s;
      if (spr_u201D_.containsKey(s1)) {
         s2 = ((sprlem)spr_u201D_.get(s1)).spr_u2539__u2018_/* $VF was: spr┹‘ */();
      }

      int i = spr_u2501__u203B_/* $VF was: spr━※ */(s2);
      byte[] abyte = this.spr_u2506__u222F_/* $VF was: spr┆∯ */(this.spr_u21A0__u2242_/* $VF was: spr↠≂ */(), s2, i);
      String s3 = spr_u222E__u2242_/* $VF was: spr∮≂ */(s);
      if (spr_u2026_.containsKey(s3)) {
         sproal.spr_u2509__u2030_/* $VF was: spr┉‰ */(abyte);
      }

      return new SecretKeySpec(abyte, s3);
   }

   public sprjmf(String s, sprjs sprjs) {
      this.spr_u00B6_ = s;
      this.spr_u2018_ = sprjs;
   }

   @Override
   public void engineInit(Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.spr_u2326__u222F_/* $VF was: spr⌦∯ */(key, null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidKeyException(invalidalgorithmparameterexception.getMessage());
      }
   }

   @Override
   public void engineInit(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof sprhei) {
         this.spr_u201C_ = (sprhei)algorithmparameterspec;
         this.spr_u2326__u222F_/* $VF was: spr⌦∯ */(key, this.spr_u201C_.spr_u25A9__u233C_/* $VF was: spr▩⌼ */(), securerandom);
      } else {
         this.spr_u201C_ = null;
         this.spr_u2326__u222F_/* $VF was: spr⌦∯ */(key, algorithmparameterspec, securerandom);
      }
   }

   static {
      Integer integer = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64);
      Integer integer1 = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128);
      Integer integer2 = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192);
      Integer integer3 = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256);
      spr_u2019_.put("DES", integer);
      spr_u2019_.put(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("nJyJnJ"), integer2);
      spr_u2019_.put(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("tByYpGeF"), integer1);
      spr_u2019_.put(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("No\\"), integer3);
      spr_u2019_.put(sprwr.spr_u2444_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2019_.put(sprwr.spr_u244A_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprwr.spr_u2500_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprwr.spr_uFE3C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2019_.put(sprwr.spr_u2503_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprwr.spr_u232D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprwr.spr_u2449_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2019_.put(sprwr.spr_u222E_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprwr.spr_u250C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprwr.spr_u222D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2019_.put(sprwr.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprwr.spr_u06E9_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprwr.spr_u250B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2019_.put(sprwr.spr_u224C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprwr.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprwr.spr_u232B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2019_.put(sprwr.spr_u2122_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprwr.spr_u2328_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprwr.spr_u2242_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2019_.put(sprwr.spr_u232C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprwr.spr_u21AE_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprsx.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2019_.put(sprsx.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprsx.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprgp.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer1);
      spr_u2019_.put(sprdl.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprdl.spr_u252F_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer2);
      spr_u2019_.put(sprgt.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer);
      spr_u2019_.put(sprqo.spr_u2021_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprqo.spr_u201C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprqo.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprdl.spr_u2526_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(160));
      spr_u2019_.put(sprdl.spr_u2247_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), integer3);
      spr_u2019_.put(sprdl.spr_u2503_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(384));
      spr_u2019_.put(sprdl.spr_u2585_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(512));
      spr_u2020_.put(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("rKeKrK"), sprdl.spr_u252F_);
      spr_u2020_.put(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("No\\"), sprwr.spr_u232D_);
      spr_u2020_.put(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("uO{KzB\u007fO"), sprsx.spr_u2031_);
      spr_u2020_.put(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("yJoK"), sprgp.spr_u2031_);
      spr_u2020_.put("DES", sprgt.spr_u203C_);
      spr_u203C_.put(sprow.spr_u2122_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mw]b;"));
      spr_u203C_.put(sprow.spr_u222E_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("cKoN"));
      spr_u203C_.put(sprow.spr_u222C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("tbYyPgEf"));
      spr_u203C_.put(sprow.spr_u21C6_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("hcExLfYg"));
      spr_u203C_.put(sprow.spr_u224C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("tbYyPgEf"));
      spr_u203C_.put(sprow.spr_u233A_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("hcExLfYg"));
      spr_u203C_.put(sprgt.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
      spr_u203C_.put(sprgt.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
      spr_u203C_.put(sprgt.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
      spr_u203C_.put(sprgt.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
      spr_u203C_.put(sprgt.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("rKekRk"));
      spr_u203C_.put(sprdl.spr_u252F_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("nJyjNj"));
      spr_u203C_.put(sprdl.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("rKekRk"));
      spr_u203C_.put(sprdl.spr_u2519_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "RC2");
      spr_u203C_.put(sprdl.spr_u2526_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("bbKlyGk>"));
      spr_u203C_.put(sprdl.spr_u250C__uFEFF__u2014_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("~cWmeFw<\u0004:"));
      spr_u203C_.put(sprdl.spr_u2247_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("bbKlyGk=\u001f9"));
      spr_u203C_.put(sprdl.spr_u2503_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("~cWmeFw=\u000e:"));
      spr_u203C_.put(sprdl.spr_u2585_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("bbKlyGk:\u001b="));
      spr_u203C_.put(sprsx.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("uo[kZb_o"));
      spr_u203C_.put(sprsx.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("inGjFcCn"));
      spr_u203C_.put(sprsx.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("uo[kZb_o"));
      spr_u203C_.put(sprsx.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("inGjFcCn"));
      spr_u203C_.put(sprsx.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("uo[kZb_o"));
      spr_u203C_.put(sprsx.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("inGjFcCn"));
      spr_u203C_.put(sprgp.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("eKsJ"));
      spr_u203C_.put(sprgp.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("yJoK"));
      spr_u203C_.put(sprgp.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("eKsJ"));
      spr_u203C_.put(sprqo.spr_u2021_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("He\\~=\u0012>\u001e8"));
      spr_u203C_.put(sprwr.spr_u250B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Os]"));
      spr_u203C_.put(sprwr.spr_u232B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("No\\"));
      spr_u203C_.put(sprwr.spr_u232B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Os]"));
      spr_u201D_.put(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("nJyJnJ"), sprdl.spr_u252F_);
      spr_u201D_.put(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Os]"), sprwr.spr_u232D_);
      spr_u201D_.put("DES", sprgt.spr_u203C_);
      spr_u2026_.put("DES", "DES");
      spr_u2026_.put(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("nJyJnJ"), "DES");
      spr_u2026_.put(sprgt.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
      spr_u2026_.put(sprdl.spr_u252F_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
      spr_u2026_.put(sprdl.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), "DES");
   }

   public static int spr_u2501__u203B_/* $VF was: spr━※ */(String s) {
      if (s.indexOf(91) > 0) {
         return Integer.parseInt(s.substring(s.indexOf(91) + 1, s.indexOf(93)));
      }

      String s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      return !spr_u2019_.containsKey(s1) ? -1 : spr_u2019_.get(s1);
   }

   public static String spr_u222E__u2242_/* $VF was: spr∮≂ */(String s) {
      if (s.indexOf(91) > 0) {
         return s.substring(0, s.indexOf(91));
      }

      if (s.startsWith(sprwr.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
         return sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Os]");
      }

      if (s.startsWith(sprxu.spr_uFEFF__u2014_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
         return sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\O}ZjD{");
      }

      String s1;
      return (s1 = spr_u203C_.get(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s))) != null ? s1 : s;
   }

   public abstract byte[] spr_u257D__u222F_/* $VF was: spr╽∯ */();

   public static byte[] spr_u2594__u222F_/* $VF was: spr▔∯ */(byte[] abyte) {
      if (abyte[0] != 0) {
         return abyte;
      }

      int i;
      int j = i = 0;

      while (j < abyte.length && abyte[i] == 0) {
         j = ++i;
      }

      byte[] abyte2 = new byte[abyte.length - i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, i, abyte1, 0, abyte1.length);
      return abyte1;
   }

   public abstract void spr_u2326__u222F_/* $VF was: spr⌦∯ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException;

   @Override
   public byte[] engineGenerateSecret() throws IllegalStateException {
      if (this.spr_u2018_ != null) {
         byte[] abyte = this.spr_u21A0__u2242_/* $VF was: spr↠≂ */();

         try {
            return this.spr_u2506__u222F_/* $VF was: spr┆∯ */(abyte, null, abyte.length * 8);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            throw new IllegalStateException(nosuchalgorithmexception.getMessage());
         }
      } else {
         return this.spr_u21A0__u2242_/* $VF was: spr↠≂ */();
      }
   }

   @Override
   public int engineGenerateSecret(byte[] abyte, int i) throws IllegalStateException, ShortBufferException {
      byte[] abyte1 = this.engineGenerateSecret();
      if (abyte.length - i < abyte1.length) {
         throw new ShortBufferException(
            new StringBuilder()
               .insert(0, this.spr_u00B6_)
               .append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".]kO.WiDkScS`B4\u0016`SkR."))
               .append(abyte1.length)
               .append(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nmS{O|"))
               .toString()
         );
      }

      System.arraycopy(abyte1, 0, abyte, i, abyte1.length);
      return abyte1.length;
   }

   private byte[] spr_u21A0__u2242_() {
      if (this.spr_u201C_ != null) {
         byte[] var10000 = this.spr_u257D__u222F_();
         byte[] var2 = sproze.spr_u2339__u2021_(var10000, this.spr_u201C_.spr_u2449__u2046_());
         sproze.spr_u2579__uFE3C_(var10000);
         return var2;
      } else {
         return this.spr_u257D__u222F_();
      }
   }

   private byte[] spr_u2506__u222F_(byte[] arg0, String arg1, int arg2) throws NoSuchAlgorithmException {
      if (this.spr_u2018_ != null) {
         if (arg2 < 0) {
            throw new NoSuchAlgorithmException((new StringBuilder()).insert(0, sprriq.spr_u2156__u201C_("{XeXaA`\u0016oZiY|_z^c\u0016kXmY{XzS|Sj\f.")).append(arg1).toString());
         } else {
            byte[] var10 = new byte[arg2 / 8];
            boolean var12 = true;
            byte[] var8 = var10;
            sprjmf var11;
            if (this.spr_u2018_ instanceof sprbgl) {
               if (arg1 == null) {
                  throw new NoSuchAlgorithmException(sprvsz.spr_u2156__u201C_("nFhE}C{Bb\n@cK\nfY/DzFc"));
               }

               sprlem var5;
               try {
                  var5 = new sprlem(arg1);
               } catch (IllegalArgumentException var7) {
                  throw new NoSuchAlgorithmException((new StringBuilder()).insert(0, sprriq.spr_u2156__u201C_("Xa\u0016A\u007fJ\u0016hY|\u0016oZiY|_z^c\f.")).append(arg1).toString());
               }

               sprwhl var6 = new sprwhl(var5, arg2, arg0, this.spr_u2031_);
               var11 = this;
               this.spr_u2018_.spr_u2590__u2013_(var6);
            } else {
               sprook var9 = new sprook(arg0, this.spr_u2031_);
               var11 = this;
               this.spr_u2018_.spr_u2590__u2013_(var9);
            }

            var11.spr_u2018_.spr_u2507__uFEFF__u2014_(var8, 0, var8.length);
            sproze.spr_u2579__uFE3C_(arg0);
            return var8;
         }
      } else if (arg2 > 0) {
         byte[] var10000 = new byte[arg2 / 8];
         boolean var10002 = true;
         byte[] var4 = var10000;
         System.arraycopy(arg0, 0, var4, 0, var4.length);
         sproze.spr_u2579__uFE3C_(arg0);
         return var4;
      } else {
         return arg0;
      }
   }
}
