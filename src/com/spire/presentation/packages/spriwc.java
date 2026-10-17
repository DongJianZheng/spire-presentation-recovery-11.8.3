package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPrivateKeySpec;
import java.security.spec.DSAPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;

public class spriwc extends sprknc {
   @Override
   public PrivateKey spr_u2328_/* $VF was: spr⌨ */(sprmke sprmke) throws IOException {
      sprtzd sprtzd;
      if (sprtbd.spr_u00AC__u2022_/* $VF was: spr¬• */(sprtzd = sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())) {
         return new sprfxc(sprmke);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000#\u0006 \u0013&\u0015'\fo\b+\u0004!\u0015&\u0007&\u0004=A"))
               .append(sprtzd)
               .append(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m;#r&74r#=9r?7.=*<$!(6"))
               .toString()
         );
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(DSAPublicKeySpec.class) && key instanceof DSAPublicKey) {
         DSAPublicKey dsapublickey = (DSAPublicKey)key;
         return new DSAPublicKeySpec(dsapublickey.getY(), dsapublickey.getParams().getP(), dsapublickey.getParams().getQ(), dsapublickey.getParams().getG());
      } else if (oclass.isAssignableFrom(DSAPrivateKeySpec.class) && key instanceof DSAPrivateKey) {
         DSAPrivateKey dsaprivatekey = (DSAPrivateKey)key;
         return new DSAPrivateKeySpec(
            dsaprivatekey.getX(), dsaprivatekey.getParams().getP(), dsaprivatekey.getParams().getQ(), dsaprivatekey.getParams().getG()
         );
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof DSAPublicKey) {
         return new sprtzc((DSAPublicKey)key);
      } else if (key instanceof DSAPrivateKey) {
         return new sprfxc((DSAPrivateKey)key);
      } else {
         throw new InvalidKeyException(sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u00046A;\u0018?\u0004o\u0014!\n!\u000e8\u000f"));
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof DSAPublicKeySpec ? new sprtzc((DSAPublicKeySpec)keyspec) : super.engineGeneratePublic(keyspec);
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof DSAPrivateKeySpec ? new sprfxc((DSAPrivateKeySpec)keyspec) : super.engineGeneratePrivate(keyspec);
   }

   @Override
   public PublicKey spr_u233B_/* $VF was: spr⌻ */(sprdce sprdce) throws IOException {
      sprtzd sprtzd;
      if (sprtbd.spr_u00AC__u2022_/* $VF was: spr¬• */(sprtzd = sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())) {
         return new sprtzc(sprdce);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3!5\" $&%?m;)7#&$4$7?r"))
               .append(sprtzd)
               .append(sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\b!A$\u00046A!\u000e;A=\u0004,\u000e(\u000f&\u0012*\u0005"))
               .toString()
         );
      }
   }
}
