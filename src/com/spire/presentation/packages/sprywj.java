package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.DHParameterSpec;

public class sprywj extends AlgorithmParametersSpi {
   public DHParameterSpec spr_u2031_;

   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != DHParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" Z>Z:C;\u0014%U'U8Q!Q'\u0014&D0WuD4G&Q1\u0014![up\u001d\u0014%U'U8Q!Q'Gu[7^0W!\u001a")
         );
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */(":h\u0004h\u0000q\u0001&\u001fg\u001dg\u0002c\u001bc\u001d&\ti\u001dk\u000erO"))
               .append(s)
               .toString()
         );
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) ? this.engineGetEncoded() : null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 5 << 1;
      int l1 = 3 << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof DHParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "p\u001dd4F4Y0@0F\u0006D0WuF0E ]'Q1\u0014![u];]!]4X<G0\u00144\u0014\u0011]3R<Qx|0X9Y4ZuU9S:F<@=YuD4F4Y0@0F&\u0014:V?Q6@"
            )
         );
      }

      this.spr_u2031_ = (DHParameterSpec)algorithmparameterspec;
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sproom sproom;
         if ((sproom = com.spire.presentation.packages.sproom.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte)).spr_u2535__uFE3C_/* $VF was: spr┵︼ */() != null) {
            this.spr_u2031_ = new DHParameterSpec(
               sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */(), sproom.spr_u2535__uFE3C_/* $VF was: spr┵︼ */().intValue()
            );
         } else {
            this.spr_u2031_ = new DHParameterSpec(sproom.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sproom.spr_u2584__u2020_/* $VF was: spr▄† */());
         }
      } catch (ClassCastException classcastexception) {
         throw new IOException(spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0000rOgOp\u000ej\u0006bOB'&?g\u001dg\u0002c\u001bc\u001d&\nh\fi\u000bo\u0001aA"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b[!\u00144\u0014#U9]1\u0014\u0011|ud4F4Y0@0FuQ;W:P<Z2\u001a"));
      }
   }

   @Override
   public String engineToString() {
      return spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */("+o\t`\u0006cBN\nj\u0003k\u000ehOV\u000et\u000ek\nr\nt\u001c");
   }

   @Override
   public byte[] engineGetEncoded() {
      sproom sproom = new sproom(this.spr_u2031_.getP(), this.spr_u2031_.getG(), this.spr_u2031_.getL());

      try {
         return sproom.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("q'F:FuQ;W:P<Z2\u0014\u0011|\u0005U'U8Q!Q'G"));
      }
   }

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }

   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(
            spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000et\bs\u0002c\u0001rOr\u0000&\bc\u001bV\u000et\u000ek\nr\nt<v\neOk\u001au\u001b&\u0001i\u001b&\rcOh\u001aj\u0003"
            )
         );
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }
}
