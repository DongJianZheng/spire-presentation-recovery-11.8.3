package com.spire.presentation.packages;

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

public class sprvad extends sprknc {
   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof DHPublicKeySpec ? new sprksc((DHPublicKeySpec)keyspec) : super.engineGeneratePublic(keyspec);
   }

   @Override
   public PublicKey spr_u233B_/* $VF was: spr⌻ */(sprdce sprdce) throws IOException {
      sprtzd sprtzd;
      if ((sprtzd = sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprm.spr_u2504_)) {
         return new sprksc(sprdce);
      } else if (sprtzd.equals(sprtk.spr_uFE3C_)) {
         return new sprksc(sprdce);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003I\u0005J\u0010L\u0016M\u000f\u0005\u000bA\u0007K\u0016L\u0004L\u0007WB"))
               .append(sprtzd)
               .append(sprwcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("76y\u007f|:n\u007fy0c\u007fe:t0p1~,r;"))
               .toString()
         );
      }
   }

   @Override
   public PrivateKey spr_u2328_/* $VF was: spr⌨ */(sprmke sprmke) throws IOException {
      sprtzd sprtzd;
      if ((sprtzd = sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprm.spr_u2504_)) {
         return new sprlyc(sprmke);
      } else if (sprtzd.equals(sprtk.spr_uFE3C_)) {
         return new sprlyc(sprmke);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003I\u0005J\u0010L\u0016M\u000f\u0005\u000bA\u0007K\u0016L\u0004L\u0007WB"))
               .append(sprtzd)
               .append(sprwcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("76y\u007f|:n\u007fy0c\u007fe:t0p1~,r;"))
               .toString()
         );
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
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof DHPublicKey) {
         return new sprksc((DHPublicKey)key);
      } else if (key instanceof DHPrivateKey) {
         return new sprlyc((DHPrivateKey)key);
      } else {
         throw new InvalidKeyException(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0007\\BQ\u001bU\u0007\u0005\u0017K\tK\rR\f"));
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof DHPrivateKeySpec ? new sprlyc((DHPrivateKeySpec)keyspec) : super.engineGeneratePrivate(keyspec);
   }
}
