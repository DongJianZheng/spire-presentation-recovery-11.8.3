package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;

public class sprnoj extends sprclj implements sprcn {
   public static final byte[] spr_u00AE_ = sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("oMn\u001coMlHlKlNn\u001fjHj\u0018lNnLlM"));
   private static final byte spr_u00A9_ = 111;
   private static final byte spr_u2019_ = 110;
   public static final byte[] spr_u00B6_ = sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("oMn\u001coMlHlKlNn\u001fjHkMlNnLlM"));
   public static final byte[] spr_u201C_ = sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A1F3A1B4B7B2@cD4DgB2A8B1"));
   public static final byte[] spr_u2018_ = sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A1F2A1B4B7B2@cD4E0B2A`B1"));
   private static final byte spr_u2020_ = 112;
   private static final byte spr_u2026_ = 113;
   public String spr_u203C_;
   private final boolean spr_u201D_;
   private final int spr_u2031_;

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(sprubi.class) && key instanceof sprcjj) {
         try {
            byte[] abyte1 = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(
                  sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(
                     sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(key.getEncoded()).spr_u2026__u222B_/* $VF was: spr…∫ */(2))
                        .spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
                  )
               )
               .spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            return new sprubi(sprmpk.spr_u252C__u2446_/* $VF was: spr┬⑆ */(new sprbyk(abyte1)));
         } catch (IOException ioexception) {
            throw new InvalidKeySpecException(ioexception.getMessage(), ioexception.getCause());
         }
      } else if (oclass.isAssignableFrom(sprkzh.class) && key instanceof sprxkj) {
         try {
            byte[] abyte = key.getEncoded();
            if (!sproze.spr_u21C7__u222D_/* $VF was: spr⇇∭ */(spr_u00B6_, 0, spr_u00B6_.length, abyte, 0, abyte.length - 32)) {
               throw new InvalidKeySpecException(
                  sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u001cw\u0013m\u001beRD\u00163G4C8Rq\u0007c\u001eh\u0011!\u0019d\u000b!\u0017o\u0011n\u0016h\u001cf")
               );
            }

            sprnuk sprnuk = new sprnuk(abyte, spr_u00B6_.length);
            return new sprkzh(sprxjk.spr_u2526__u2446_/* $VF was: spr┦⑆ */(sprnuk));
         } catch (IOException ioexception1) {
            throw new InvalidKeySpecException(ioexception1.getMessage(), ioexception1.getCause());
         }
      } else {
         if (oclass.isAssignableFrom(sprbdi.class)) {
            if (key instanceof sprvs) {
               return new sprbdi(((sprvs)key).spr_u215A__u2013_/* $VF was: spr⅚– */());
            }

            if (key instanceof sprqx) {
               return new sprbdi(((sprqx)key).spr_u3181__u2013_/* $VF was: sprㆁ– */());
            }
         }

         return super.engineGetKeySpec(key, oclass);
      }
   }

   public sprnoj(String s, boolean i, int j) {
      this.spr_u203C_ = s;
      this.spr_u201D_ = (boolean)i;
      this.spr_u2031_ = j;
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof X509EncodedKeySpec) {
         byte[] abyte1 = ((X509EncodedKeySpec)keyspec).getEncoded();
         if (this.spr_u2031_ == 0 || this.spr_u2031_ == abyte1[8]) {
            byte[] abyte2;
            if (abyte1[9] == 5 && abyte1[10] == 0) {
               sprvhm sprvhm = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1);
               sprvhm = new sprvhm(
                  new sprddm(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()), sprvhm.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */()
               );

               try {
                  abyte1 = sprvhm.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
               } catch (IOException ioexception) {
                  throw new InvalidKeySpecException(
                     new StringBuilder()
                        .insert(
                           0, sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c(\t9\u0010,\t|\t3].\u0018?\u00122\u000e(\u000f)\u001e(]7\u0018%]:\u001c5\u00119\u0019f]")
                        )
                        .append(ioexception.getMessage())
                        .toString()
                  );
               }

               abyte2 = abyte1;
            } else {
               abyte2 = abyte1;
            }

            switch (abyte2[8]) {
               case 110:
                  return new sprwpj(spr_u00AE_, abyte1);
               case 111:
                  return new sprwpj(spr_u201C_, abyte1);
               case 112:
                  return new sprxkj(spr_u00B6_, abyte1);
               case 113:
                  return new sprxkj(spr_u2018_, abyte1);
               default:
                  return super.engineGeneratePublic(keyspec);
            }
         }
      } else {
         if (keyspec instanceof sprbdi) {
            byte[] abyte = ((sprbdi)keyspec).getEncoded();
            switch (this.spr_u2031_) {
               case 110:
                  return new sprwpj(new sprwgk(abyte));
               case 111:
                  return new sprwpj(new sprlnk(abyte));
               case 112:
                  return new sprxkj(new sprnuk(abyte));
               case 113:
                  return new sprxkj(new sprpxk(abyte));
               default:
                  throw new InvalidKeySpecException(
                     sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0014`\u0011u\u001ds\u000b!\u001cn\u0006!\u0013!\u0001q\u0017b\u001bg\u001bbRu\u000bq\u0017-Rb\u0013o\u001cn\u0006!\u0000d\u0011n\u0015o\u001br\u0017!\u0000`\u0005!\u0017o\u0011n\u0016h\u001cf"
                     )
                  );
            }
         }

         if (keyspec instanceof sprkzh) {
            spryye spryye;
            if ((spryye = sprxjk.spr_u2587__u2446_/* $VF was: spr▇⑆ */(((sprkzh)keyspec).getEncoded())) instanceof sprnuk) {
               byte[] abyte3 = new byte[0];
               boolean flag = true;
               return new sprxkj(abyte3, ((sprnuk)spryye).spr_u2018_/* $VF was: spr‘ */());
            }

            throw new IllegalStateException(
               sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0012,\u00182\u000e/\u0015|\r)\u001f0\u0014?]7\u0018%]2\u0012(]\u0019\u0019nHiLe],\b>\u00115\u001e|\u00169\u0004"
               )
            );
         }
      }

      return super.engineGeneratePublic(keyspec);
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */();
      if (this.spr_u201D_) {
         if ((this.spr_u2031_ == 0 || this.spr_u2031_ == 111) && sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u2031_)) {
            return new sprwpj(sprvhm);
         }

         if ((this.spr_u2031_ == 0 || this.spr_u2031_ == 110) && sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u201D_)) {
            return new sprwpj(sprvhm);
         }
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u203C_) || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u2020_)) {
         if ((this.spr_u2031_ == 0 || this.spr_u2031_ == 113) && sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u203C_)) {
            return new sprxkj(sprvhm);
         }

         if ((this.spr_u2031_ == 0 || this.spr_u2031_ == 112) && sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u2020_)) {
            return new sprxkj(sprvhm);
         }
      }

      throw new IOException(
         new StringBuilder()
            .insert(0, sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001ef\u001ds\u001bu\u001alRh\u0016d\u001cu\u001bg\u001bd\u0000!"))
            .append(sprlem)
            .append(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u00142]7\u0018%]2\u0012(].\u0018?\u0012;\u00135\u00079\u0019"))
            .toString()
      );
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      throw new InvalidKeyException(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019d\u000b!\u0006x\u0002dRt\u001cj\u001cn\u0005o"));
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprubi) {
         spryye spryye;
         if ((spryye = sprmpk.spr_u2528__u2444_/* $VF was: spr┨⑄ */(((sprubi)keyspec).getEncoded())) instanceof sprbyk) {
            return new sprcjj((sprbyk)spryye);
         } else {
            throw new IllegalStateException(
               sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0012,\u00182\u000e/\u0015|\r.\u0014*\u001c(\u0018|\u00169\u0004|\u00133\t|88OiHmD|\r.\u0014*\u001c(\u0018|\u00169\u0004"
               )
            );
         }
      } else {
         return super.engineGeneratePrivate(keyspec);
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */();
      if (this.spr_u201D_) {
         if ((this.spr_u2031_ == 0 || this.spr_u2031_ == 111) && sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u2031_)) {
            return new sprrnj(sprcom);
         }

         if ((this.spr_u2031_ == 0 || this.spr_u2031_ == 110) && sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u201D_)) {
            return new sprrnj(sprcom);
         }
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u203C_) || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u2020_)) {
         if ((this.spr_u2031_ == 0 || this.spr_u2031_ == 113) && sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u203C_)) {
            return new sprcjj(sprcom);
         }

         if ((this.spr_u2031_ == 0 || this.spr_u2031_ == 112) && sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprtu.spr_u2020_)) {
            return new sprcjj(sprcom);
         }
      }

      throw new IOException(
         new StringBuilder()
            .insert(0, sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001ef\u001ds\u001bu\u001alRh\u0016d\u001cu\u001bg\u001bd\u0000!"))
            .append(sprlem)
            .append(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u00142]7\u0018%]2\u0012(].\u0018?\u0012;\u00135\u00079\u0019"))
            .toString()
      );
   }
}
