package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;

public class sprbyj extends sprclj implements sprcn {
   public sprqw spr_u201D_;
   public String spr_u2031_;

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u21C6_)) {
         return new sproyj(this.spr_u2031_, sprvhm, this.spr_u201D_);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2$4'!!' >h:,6&'!5!6:s"))
               .append(sprlem)
               .append(spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("U7\u001b~\u001e;\f~\u001b1\u0001~\u0007;\u00161\u00120\u001c-\u0010:"))
               .toString()
         );
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if ((oclass.isAssignableFrom(KeySpec.class) || oclass.isAssignableFrom(ECPublicKeySpec.class)) && key instanceof ECPublicKey) {
         ECPublicKey ecpublickey1;
         if ((ecpublickey1 = (ECPublicKey)key).getParams() != null) {
            return new ECPublicKeySpec(ecpublickey1.getW(), ecpublickey1.getParams());
         }

         sprrxh sprrxh = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new ECPublicKeySpec(
            ecpublickey1.getW(),
            sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */()), sprrxh)
         );
      } else if ((oclass.isAssignableFrom(KeySpec.class) || oclass.isAssignableFrom(ECPrivateKeySpec.class)) && key instanceof ECPrivateKey) {
         ECPrivateKey ecprivatekey1;
         if ((ecprivatekey1 = (ECPrivateKey)key).getParams() != null) {
            return new ECPrivateKeySpec(ecprivatekey1.getS(), ecprivatekey1.getParams());
         }

         sprrxh sprrxhx = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new ECPrivateKeySpec(
            ecprivatekey1.getS(),
            sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(
               sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxhx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxhx.spr_u222E__u2031_/* $VF was: spr∮‱ */()), sprrxhx
            )
         );
      } else if (oclass.isAssignableFrom(sprnsh.class) && key instanceof ECPublicKey) {
         ECPublicKey ecpublickey;
         if ((ecpublickey = (ECPublicKey)key).getParams() != null) {
            return new sprnsh(
               sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(ecpublickey.getParams(), ecpublickey.getW()), sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(ecpublickey.getParams())
            );
         }

         sprrxh sprrxhxx = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new sprnsh(sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(ecpublickey.getParams(), ecpublickey.getW()), sprrxhxx);
      } else if (oclass.isAssignableFrom(sprguh.class) && key instanceof ECPrivateKey) {
         ECPrivateKey ecprivatekey;
         if ((ecprivatekey = (ECPrivateKey)key).getParams() != null) {
            return new sprguh(ecprivatekey.getS(), sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(ecprivatekey.getParams()));
         }

         sprrxh sprrxhxxx = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new sprguh(ecprivatekey.getS(), sprrxhxxx);
      } else if (oclass.isAssignableFrom(sprkzh.class) && key instanceof ECPublicKey) {
         if (key instanceof sproyj) {
            sproyj sproyj;
            sprrxh sprrxhxxxx = (sproyj = (sproyj)key).spr_u25D1_/* $VF was: spr◑ */();

            try {
               return new sprkzh(
                  sprxjk.spr_u2526__u2446_/* $VF was: spr┦⑆ */(
                     new sprnzk(
                        sproyj.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
                        new sprqxk(
                           sprrxhxxxx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                           sprrxhxxxx.spr_u2584__u2020_/* $VF was: spr▄† */(),
                           sprrxhxxxx.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                           sprrxhxxxx.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
                           sprrxhxxxx.spr_u222E__u2031_/* $VF was: spr∮‱ */()
                        )
                     )
                  )
               );
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  new StringBuilder().insert(0, sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("==)1$6h''s8!'7=0-s-=+<,:&4rs")).append(ioexception.getMessage()).toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c0\u0003?\u00197\u0011~\u001e;\f~\u0001'\u0005;O~"))
                  .append(key.getClass().getName())
                  .toString()
            );
         }
      } else {
         if (!oclass.isAssignableFrom(sprubi.class) || !(key instanceof ECPrivateKey)) {
            return super.engineGetKeySpec(key, oclass);
         }

         if (key instanceof sprtuj) {
            try {
               return new sprubi(
                  sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(key.getEncoded()).spr_u2518__u21C7_/* $VF was: spr┘⇇ */().spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */()
               );
            } catch (IOException ioexception1) {
               throw new IllegalArgumentException(
                  new StringBuilder().insert(0, sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+2&=''h6&0'7-7h8-*rs")).append(ioexception1.getMessage()).toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c0\u0003?\u00197\u0011~\u001e;\f~\u0001'\u0005;O~"))
                  .append(key.getClass().getName())
                  .toString()
            );
         }
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprguh) {
         return new sprtuj(this.spr_u2031_, (sprguh)keyspec, this.spr_u201D_);
      }

      if (keyspec instanceof ECPrivateKeySpec) {
         return new sprtuj(this.spr_u2031_, (ECPrivateKeySpec)keyspec, this.spr_u201D_);
      }

      if (keyspec instanceof sprubi) {
         spridm spridm = com.spire.presentation.packages.spridm.spr_u2531__u201C_/* $VF was: spr┱“ */(((sprubi)keyspec).getEncoded());

         try {
            return new sprtuj(this.spr_u2031_, new sprcom(new sprddm(sprbr.spr_u21C6_, spridm.spr_u2242__u2501_/* $VF was: spr≂━ */()), spridm), this.spr_u201D_);
         } catch (IOException ioexception) {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("*2,s-=+<,:&4rs")).append(ioexception.getMessage()).toString()
            );
         }
      } else {
         return super.engineGeneratePrivate(keyspec);
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u21C6_)) {
         return new sprtuj(this.spr_u2031_, sprcom, this.spr_u201D_);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u00199\u001a,\u001c*\u001d3U7\u0011;\u001b*\u001c8\u001c;\u0007~"))
               .append(sprlem)
               .append(sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("h:&s#61s&<<s:6+</=! -7"))
               .toString()
         );
      }
   }

   public sprbyj(String s, sprqw sprqw) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = sprqw;
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof ECPublicKey) {
         return new sproyj((ECPublicKey)key, this.spr_u201D_);
      } else if (key instanceof ECPrivateKey) {
         return new sprtuj((ECPrivateKey)key, this.spr_u201D_);
      } else {
         throw new InvalidKeyException(spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e;\f~\u0001'\u0005;U+\u001b5\u001b1\u00020"));
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      try {
         if (keyspec instanceof sprnsh) {
            return new sproyj(this.spr_u2031_, (sprnsh)keyspec, this.spr_u201D_);
         }

         if (keyspec instanceof ECPublicKeySpec) {
            return new sproyj(this.spr_u2031_, (ECPublicKeySpec)keyspec, this.spr_u201D_);
         }

         if (keyspec instanceof sprkzh) {
            spryye spryye;
            if ((spryye = sprxjk.spr_u2587__u2446_/* $VF was: spr▇⑆ */(((sprkzh)keyspec).getEncoded())) instanceof sprnzk) {
               sprqxk sprqxk = ((sprnzk)spryye).spr_u25D1_/* $VF was: spr◑ */();
               return this.engineGeneratePublic(
                  new sprnsh(
                     ((sprnzk)spryye).spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
                     new sprrxh(
                        sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                        sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */(),
                        sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                        sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
                        sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */()
                     )
                  )
               );
            }

            throw new IllegalArgumentException(sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("'#-=;  s#61s! h=''h6+s8&*?!0h8-*"));
         }
      } catch (Exception exception) {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, spravz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u001b(\u00142\u001c:U\u0015\u0010'&.\u0010=O~"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return super.engineGeneratePublic(keyspec);
   }
}
