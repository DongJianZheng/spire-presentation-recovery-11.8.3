package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprekj;
import com.spire.presentation.packages.spriel;
import com.spire.presentation.packages.sprjmf;
import com.spire.presentation.packages.sprjs;
import com.spire.presentation.packages.sprknk;
import com.spire.presentation.packages.sprkqa;
import com.spire.presentation.packages.sprobi;
import com.spire.presentation.packages.sprqpj;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprsnj;
import com.spire.presentation.packages.sprtpia;
import com.spire.presentation.packages.sprxo;
import com.spire.presentation.packages.sprxz;
import com.spire.presentation.packages.spryye;
import com.spire.presentation.packages.sprzuk;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class spryrj extends sprjmf {
   private spriel spr_u2026_;
   private String spr_u00B6_;
   private sprqxk spr_u203C_;
   private byte[] spr_u201D_;

   public spryrj(String s, spriel spriel, sprjs sprjs) {
      super(s, sprjs);
      this.spr_u00B6_ = s;
      this.spr_u2026_ = spriel;
   }

   @Override
   public Key engineDoPhase(Key key, boolean i) throws InvalidKeyException, IllegalStateException {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u00B6_).append(sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fhPr\u001foQoKo^jVuZb\u0011")).toString()
         );
      }

      if (!i) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u00B6_)
               .append(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("FX\u0007UFT\bW\u001f\u001b\u0004^FY\u0003O\u0011^\u0003UFO\u0011TFK\u0007I\u0012R\u0003HH"))
               .toString()
         );
      }

      if (!(key instanceof PublicKey)) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, this.spr_u00B6_)
               .append(sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("&TcF&^aMcZkZhK&McNsVtZu\u001f"))
               .append(spr_u2046__u2022_/* $VF was: spr⁆• */(sprxz.class))
               .append(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0000T\u0014\u001b\u0002T6S\u0007H\u0003"))
               .toString()
         );
      }

      spryye spryye = spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);

      try {
         this.spr_u201D_ = this.spr_u2026_.spr_u2531__u2013_/* $VF was: spr┱– */(spryye);
         return null;
      } catch (Exception exception) {
         throw new sprsnj(this, sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("e^j\\sSgKoPh\u001f`^oSc[<\u001f") + exception.getMessage(), exception);
      }
   }

   @Override
   public byte[] spr_u257D__u222F_/* $VF was: spr╽∯ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2326__u222F_/* $VF was: spr⌦∯ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (!(key instanceof PrivateKey)) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, this.spr_u00B6_)
               .append(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\r^\u001f\u001b\u0007\\\u0014^\u0003V\u0003U\u0012\u001b\u0014^\u0017N\u000fI\u0003HF"))
               .append(spr_u2046__u2022_/* $VF was: spr⁆• */(sprxo.class))
               .append(sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f`Pt\u001foQoKo^jVu^rViQ"))
               .toString()
         );
      }

      if (algorithmparameterspec != null && !(algorithmparameterspec instanceof sprobi)) {
         throw new InvalidAlgorithmParameterException(
            sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(TFZ\n\\\tI\u000fO\u000eVFK\u0007I\u0007V\u0003O\u0003I\u0015\u001b\u0015N\u0016K\tI\u0012^\u0002")
         );
      }

      sprzuk sprzuk = (sprzuk)sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
      this.spr_u203C_ = sprzuk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2031_ = algorithmparameterspec instanceof sprobi ? ((sprobi)algorithmparameterspec).spr_u2578__u222B_/* $VF was: spr╸∫ */() : null;
      this.spr_u2026_.spr_u2547__u2013_/* $VF was: spr╇– */(new sprknk(sprzuk, this.spr_u2031_));
   }

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      return publickey instanceof sprekj ? ((sprekj)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */() : sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
   }

   private static /* synthetic */ String spr_u2046__u2022_(Class arg0) {
        String string = arg0.getName();
        return string.substring(string.lastIndexOf(46) + 1);
    }
}
