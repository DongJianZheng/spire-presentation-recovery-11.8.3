package com.spire.presentation.packages;

import com.spire.presentation.SaveToPdfOption;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHPrivateKeySpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprwlc extends sprknc {
   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof DHPublicKey) {
         return new sprnhc((DHPublicKey)key);
      } else if (key instanceof DHPrivateKey) {
         return new sprqgc((DHPrivateKey)key);
      } else if (key instanceof sprsb) {
         return new sprnhc((sprsb)key);
      } else if (key instanceof sprkb) {
         return new sprqgc((sprkb)key);
      } else {
         throw new InvalidKeyException(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u000b<N1\u00175\u000be\u001b+\u0005+\u00012\u0000"));
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(DHPrivateKeySpec.class) && key instanceof DHPrivateKey) {
         DHPrivateKey dhprivatekey = (DHPrivateKey)key;
         return new DHPrivateKeySpec(dhprivatekey.getX(), dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG());
      } else if (oclass.isAssignableFrom(DHPublicKeySpec.class) && key instanceof DHPublicKey) {
         DHPublicKey dhpublickey = (DHPublicKey)key;
         return new DHPublicKeySpec(dhpublickey.getY(), dhpublickey.getParams().getP(), dhpublickey.getParams().getG());
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprqsb) {
         return new sprqgc((sprqsb)keyspec);
      } else {
         return keyspec instanceof DHPrivateKeySpec ? new sprqgc((DHPrivateKeySpec)keyspec) : super.engineGeneratePrivate(keyspec);
      }
   }

   @Override
   public PrivateKey spr_u2328_/* $VF was: spr⌨ */(sprmke sprmke) throws IOException {
      sprtzd sprtzd;
      if ((sprtzd = sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprm.spr_u2504_)) {
         return new sprqgc(sprmke);
      } else if (sprtzd.equals(sprtk.spr_uFE3C_)) {
         return new sprqgc(sprmke);
      } else if (sprtzd.equals(sprdh.spr_u2018_)) {
         return new sprqgc(sprmke);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\f<\u000f)\t/\b6@2\u0004>\u000e/\t=\t>\u0012{"))
               .append(sprtzd)
               .append(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0007+N.\u000b<N+\u00011N7\u000b&\u0001\"\u0000,\u001d \n"))
               .toString()
         );
      }
   }

   @Override
   public PublicKey spr_u233B_/* $VF was: spr⌻ */(sprdce sprdce) throws IOException {
      sprtzd sprtzd;
      if ((sprtzd = sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprm.spr_u2504_)) {
         return new sprnhc(sprdce);
      } else if (sprtzd.equals(sprtk.spr_uFE3C_)) {
         return new sprnhc(sprdce);
      } else if (sprtzd.equals(sprdh.spr_u2018_)) {
         return new sprnhc(sprdce);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\f<\u000f)\t/\b6@2\u0004>\u000e/\t=\t>\u0012{"))
               .append(sprtzd)
               .append(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0007+N.\u000b<N+\u00011N7\u000b&\u0001\"\u0000,\u001d \n"))
               .toString()
         );
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprxtb) {
         return new sprnhc((sprxtb)keyspec);
      } else {
         return keyspec instanceof DHPublicKeySpec ? new sprnhc((DHPublicKeySpec)keyspec) : super.engineGeneratePublic(keyspec);
      }
   }
}
