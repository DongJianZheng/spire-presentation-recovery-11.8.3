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

public class sprdvj extends sprclj {
   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof DSAPrivateKeySpec) {
         return new sprsbk((DSAPrivateKeySpec)keyspec);
      }

      if (keyspec instanceof sprubi) {
         spryye spryye;
         if ((spryye = sprmpk.spr_u2528__u2444_/* $VF was: spr┨⑄ */(((sprubi)keyspec).getEncoded())) instanceof sprusk) {
            return this.engineGeneratePrivate(
               new DSAPrivateKeySpec(
                  ((sprusk)spryye).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                  ((sprusk)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
                  ((sprusk)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
                  ((sprusk)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */()
               )
            );
         } else {
            throw new IllegalArgumentException(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("(j\"t4i/:7h.l&n\":,\u007f>:.igt(ng~4{gj5s1{5\u007fgq\"c"));
         }
      } else {
         return super.engineGeneratePrivate(keyspec);
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof DSAPublicKey) {
         return new sprgbk((DSAPublicKey)key);
      } else if (key instanceof DSAPrivateKey) {
         return new sprsbk((DSAPrivateKey)key);
      } else {
         throw new InvalidKeyException(sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("PZB\u001fOFKZ\u001bJUTUPLQ"));
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem;
      if (sprkck.spr_u2509__u2444_/* $VF was: spr┉⑄ */(sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())) {
         return new sprgbk(sprvhm);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("{+}(h.n/wgs#\u007f)n.|.\u007f5:"))
               .append(sprlem)
               .append(sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bVU\u001fPZB\u001fUPO\u001fIZXP\\QRL^["))
               .toString()
         );
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof DSAPublicKeySpec) {
         try {
            return new sprgbk((DSAPublicKeySpec)keyspec);
         } catch (Exception exception) {
            throw new sprvtj(this, sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("s)l&v.~gQ\"c\u0014j\"y}:") + exception.getMessage(), exception);
         }
      } else if (keyspec instanceof sprkzh) {
         spryye spryye;
         if ((spryye = sprxjk.spr_u2587__u2446_/* $VF was: spr▇⑆ */(((sprkzh)keyspec).getEncoded())) instanceof sprytk) {
            return this.engineGeneratePublic(
               new DSAPublicKeySpec(
                  ((sprytk)spryye).spr_u3181_(),
                  ((sprytk)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
                  ((sprytk)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
                  ((sprytk)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */()
               )
            );
         } else {
            throw new IllegalArgumentException(
               sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("TO^QHLS\u001fKJYSR\\\u001bT^F\u001bVH\u001fUPO\u001f_LZ\u001fKJYSR\\\u001bT^F")
            );
         }
      } else {
         return super.engineGeneratePublic(keyspec);
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(DSAPublicKeySpec.class) && key instanceof DSAPublicKey) {
         DSAPublicKey dsapublickey1 = (DSAPublicKey)key;
         return new DSAPublicKeySpec(dsapublickey1.getY(), dsapublickey1.getParams().getP(), dsapublickey1.getParams().getQ(), dsapublickey1.getParams().getG());
      }

      if (oclass.isAssignableFrom(DSAPrivateKeySpec.class) && key instanceof DSAPrivateKey) {
         DSAPrivateKey dsaprivatekey1 = (DSAPrivateKey)key;
         return new DSAPrivateKeySpec(
            dsaprivatekey1.getX(), dsaprivatekey1.getParams().getP(), dsaprivatekey1.getParams().getQ(), dsaprivatekey1.getParams().getG()
         );
      }

      if (oclass.isAssignableFrom(sprkzh.class) && key instanceof DSAPublicKey) {
         DSAPublicKey dsapublickey = (DSAPublicKey)key;

         try {
            return new sprkzh(
               sprxjk.spr_u2526__u2446_/* $VF was: spr┦⑆ */(
                  new sprytk(dsapublickey.getY(), new sprmqk(dsapublickey.getParams().getP(), dsapublickey.getParams().getQ(), dsapublickey.getParams().getG()))
               )
            );
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("2t&x+\u007fgn(:7h(~2y\":\"t$u#s)}}:"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else if (oclass.isAssignableFrom(sprubi.class) && key instanceof DSAPrivateKey) {
         DSAPrivateKey dsaprivatekey = (DSAPrivateKey)key;

         try {
            return new sprubi(
               sprmpk.spr_u252C__u2446_/* $VF was: spr┬⑆ */(
                  new sprusk(
                     dsaprivatekey.getX(), new sprmqk(dsaprivatekey.getParams().getP(), dsaprivatekey.getParams().getQ(), dsaprivatekey.getParams().getG())
                  )
               )
            );
         } catch (IOException ioexception1) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("NQZ]WZ\u001bKT\u001fKMT[N\\^\u001f^QXP_VUX\u0001\u001f"))
                  .append(ioexception1.getMessage())
                  .toString()
            );
         }
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem;
      if (sprkck.spr_u2509__u2444_/* $VF was: spr┉⑄ */(sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())) {
         return new sprsbk(sprcom);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("{+}(h.n/wgs#\u007f)n.|.\u007f5:"))
               .append(sprlem)
               .append(sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bVU\u001fPZB\u001fUPO\u001fIZXP\\QRL^["))
               .toString()
         );
      }
   }
}
