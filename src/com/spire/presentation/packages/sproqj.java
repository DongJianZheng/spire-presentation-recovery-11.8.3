package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.Enumeration;

public class sproqj extends AlgorithmParametersSpi {
   public sprcsh spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 5;
      int l1 = (2 ^ 5) << 4;
      int i2 = 4 << 4 ^ 2 << 1;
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

   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != sprcsh.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7\f)\f-\u0015,B2\u00030\u0003/\u00076\u00070B1\u0012'\u0001b\u0012#\u00111\u0007&B6\rb'.%#\u000f#\u000eb\u0012#\u0010#\u000f'\u0016'\u00101B-\u0000(\u0007!\u0016l"
            )
         );
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public String engineToString() {
      return sprczx.spr_u2156__u201C_/* $VF was: spr⅖“ */("34)Q*\u0010\b\u0010\u0017\u0014\u000e\u0014\b\u0002");
   }

   @Override
   public byte[] engineGetEncoded() {
      try {
         sprrvm sprrvmx = new sprrvm();
         if (this.spr_u2031_.spr_u2527__u2030_/* $VF was: spr┧‰ */() != null) {
            sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, new sprfvg(this.spr_u2031_.spr_u2527__u2030_/* $VF was: spr┧‰ */())));
         }

         if (this.spr_u2031_.spr_u2529__u2030_/* $VF was: spr┩‰ */() != null) {
            sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, new sprfvg(this.spr_u2031_.spr_u2529__u2030_/* $VF was: spr┩‰ */())));
         }

         sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2031_.spr_u2506__u2031_/* $VF was: spr┆‱ */()));
         if (this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */() != null) {
            sprrvm sprrvmx__local75_20 = new sprrvm();
            sprrvmx__local75_20.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2031_.spr_u2539__u2030_/* $VF was: spr┹‰ */()));
            sprrvmx__local75_20.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */()));
            sprrvmx__local75_20.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvmx__local75_20));
         }

         sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_.spr_u252B__u233B_/* $VF was: spr┫⌻ */() ? sprbxm.spr_u2018_ : sprbxm.spr_u2031_);
         return new sprcen(sprrvmx).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("'0\u0010-\u0010b\u0007,\u0001-\u0006+\f%B\u000b'\u00112#\u0010#\u000f'\u0016'\u00101"));
      }
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprczx.spr_u2156__u201C_/* $VF was: spr⅖“ */(")TDJH"))) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\f)\f-\u0015,B2\u00030\u0003/\u00076\u00070B$\r0\u000f#\u0016b"))
               .append(s)
               .toString()
         );
      }

      this.engineInit(abyte);
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof sprcsh)) {
         throw new InvalidParameterSpecException(
            sprczx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8?\"*\u0010\b\u0010\u0017\u0014\u000e\u0014\b\"\n\u0014\u0019Q\b\u0014\u000b\u0004\u0013\u0003\u001f\u0015Z\u0005\u0015Q\u0013\u001f\u0013\u0005\u0013\u0010\u0016\u0018\t\u0014Z\u0010Z8?\"Z\u0010\u0016\u0016\u0015\u0003\u0013\u0005\u0012\u001cZ\u0001\u001b\u0003\u001b\u001c\u001f\u0005\u001f\u0003\tQ\u0015\u0013\u0010\u0014\u0019\u0005"
            )
         );
      }

      this.spr_u2031_ = (sprcsh)algorithmparameterspec;
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprszm sprszmx;
         if ((sprszmx = (sprszm)sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u2339_/* $VF was: spr⌹ */() > 5) {
            throw new IOException(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011'\u00137\u0007,\u0001'B6\r-B \u000b%"));
         }

         byte[] abyte1 = null;
         byte[] abyte2 = null;
         BigInteger biginteger = null;
         BigInteger biginteger1 = null;
         byte[] abyte3 = null;
         boolean flag = false;
         Enumeration enumeration = sprszmx.spr_u2532__u222B_/* $VF was: spr┲∫ */();

         while (enumeration.hasMoreElements()) {
            Object object;
            if ((object = enumeration.nextElement()) instanceof sprnvm) {
               sprnvm sprnvm;
               if ((sprnvm = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0) {
                  abyte1 = sproug.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               } else if (sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1) {
                  abyte2 = sproug.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               }
            } else if (object instanceof sprktm) {
               biginteger = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2540_/* $VF was: spr╀ */();
            } else if (object instanceof sprszm) {
               sprszm sprszmx__local143_23 = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
               biginteger1 = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszmx__local143_23.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u2540_/* $VF was: spr╀ */();
               abyte3 = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszmx__local143_23.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            } else if (object instanceof sprbxm) {
               flag = sprbxm.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2527__u222B_/* $VF was: spr┧∫ */();
            }
         }

         if (biginteger1 != null) {
            this.spr_u2031_ = new sprcsh(abyte1, abyte2, biginteger.intValue(), biginteger1.intValue(), abyte3, flag);
         } else {
            this.spr_u2031_ = new sprcsh(abyte1, abyte2, biginteger.intValue(), -1, null, flag);
         }
      } catch (ClassCastException classcastexception) {
         throw new IOException(
            sprczx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "?\u0015\u0005Z\u0010Z\u0007\u001b\u001d\u0013\u0015Z8?\"Z!\u001b\u0003\u001b\u001c\u001f\u0005\u001f\u0003Z\u0014\u0014\u0012\u0015\u0015\u0013\u001f\u001d_"
            )
         );
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(
            sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\r6B#B4\u0003.\u000b&B\u000b'\u0011B\u0012\u00030\u0003/\u00076\u00070B'\f!\r&\u000b,\u0005l")
         );
      }
   }

   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(
            sprczx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0010\b\u0016\u000f\u001c\u001f\u001f\u000eQ\u000e\u001eZ\u0016\u001f\u0005*\u0010\b\u0010\u0017\u0014\u000e\u0014\b\"\n\u0014\u0019Q\u0017\u0004\t\u0005Z\u001f\u0015\u0005Z\u0013\u001fQ\u0014\u0004\u0016\u001d"
            )
         );
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return !this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aLwR{")) ? null : this.engineGetEncoded();
   }

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }
}
