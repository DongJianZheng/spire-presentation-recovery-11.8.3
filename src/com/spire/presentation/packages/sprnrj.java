package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class sprnrj extends AlgorithmParametersSpi {
   public spryxh spr_u2031_;

   @Override
   public String engineToString() {
      return sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000es\u001ahz\bx\fil(N(Q,H,N:");
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = 1 << 3 ^ 1;
      int i2 = 5 << 3 ^ 2;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof spryxh)) {
         throw new InvalidParameterSpecException(
            sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "hd|\u007f\u001c\u001f\u001e\u001b\u007fJ]JBN[N]x_NL\u000b]N^^FYJO\u000f_@\u000bFEF_FJCB\\N\u000fJ\u000fl`x{\u0018\u001b\u001a\u001f\u000bNGHD]B[CB\u000b_J]JBN[N]X\u000fDMAJH["
            )
         );
      }

      this.spr_u2031_ = (spryxh)algorithmparameterspec;
   }

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0012|\fp"))) {
         throw new IOException(
            new StringBuilder().insert(0, sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zEDE@\\A\u000b_J]JBN[N]\u000bID]FN_\u000f")).append(s).toString()
         );
      }

      this.engineInit(abyte);
   }

   @Override
   public byte[] engineGetEncoded() {
      sprxum sprxum = new sprxum(
         new sprlem(this.spr_u2031_.spr_u3180__uFEFF__u2014_/* $VF was: sprㆀ﻿— */()),
         new sprlem(this.spr_u2031_.spr_u2539_/* $VF was: spr┹ */()),
         new sprlem(this.spr_u2031_.spr_u2543__uFEFF__u2014_/* $VF was: spr╃﻿— */())
      );

      try {
         return sprxum.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fN;S;\u001c,R*S-U'[i{\u0006o\u001d\u000f}\ryl(N(Q,H,N:"));
      }
   }

   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != sprmsh.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "^A@ADXE\u000f[NYNFJ_JY\u000fX_NL\u000b_J\\XJO\u000f_@\u000bhd|\u007f\u001c\u001f\u001e\u001b\u000f[NYNFJ_JY\\\u000b@IENL_\u0001"
            )
         );
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("(N.I$Y'HiH&\u001c.Y=l(N(Q,H,N\u001aL,_iQ<O=\u001c'S=\u001c+YiR<P%"));
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return !this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0005\u001a\u001b\u0016"))
         ? null
         : this.engineGetEncoded();
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprszm sprszm = (sprszm)sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
         this.spr_u2031_ = spryxh.spr_u257F__u233B_/* $VF was: spr╿⌻ */(sprxum.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm));
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("r&Hi]iJ(P Xi{\u0006o\u001d\u000f}\ry\u001c\u0019];]$Y=Y;\u001c,R*S-U'[g"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(
            sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e@_\u000fJ\u000f]NGFO\u000fl`x{\u0018\u001b\u001a\u001f\u000b\u007fJ]JBN[N]\u000bJELDKBAL\u0001")
         );
      }
   }
}
