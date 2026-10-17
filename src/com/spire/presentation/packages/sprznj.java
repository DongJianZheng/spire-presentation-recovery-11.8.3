package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdim;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprgij;
import com.spire.presentation.packages.sprkik;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqmk;
import com.spire.presentation.packages.sprwn;
import java.io.IOException;
import com.spire.presentation.charts.entity.ChartTextArea;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;

public class sprznj extends SignatureSpi {
   private sprddm spr_u203C_;
   private sprwn spr_u201D_;
   private sprgf spr_u2031_;

   public sprznj(sprgf sprgf, sprwn sprwn) {
      this.spr_u2031_ = sprgf;
      this.spr_u201D_ = sprwn;
      this.spr_u203C_ = null;
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (!(privatekey instanceof RSAPrivateKey)) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("gGDBX[QV\u0014YQK\u0014\u001a"))
               .append(this.spr_u233E__u2022_/* $VF was: spr⌾• */(privatekey))
               .append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\"\u0012q[l\u0014v[c[P(C+p\u0012t\u001av\u001eI\u001e{[k\u0015q\u000fc\u0015a\u001e"))
               .toString()
         );
      }

      sprkik sprkik = sprgij.spr_u25D1__u2031_/* $VF was: spr◑‱ */((RSAPrivateKey)privatekey);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkik);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      return null;
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\\S[ZWgW@bU@U_QFQ@\u0014GZAABD]FFQV"));
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      if (!(publickey instanceof RSAPublicKey)) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u000er\u000bn\u0012g\u001f\"\u0010g\u0002\"S"))
               .append(this.spr_u233E__u2022_/* $VF was: spr⌾• */(publickey))
               .append(sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0012]A\u0014\\[F\u0014S\u0014`gsdGV^]Q\u007fWM\u0012]\\GFU\\WW"))
               .toString()
         );
      }

      sprkik sprkik = sprgij.spr_u233A__u2022_/* $VF was: spr⌺• */((RSAPublicKey)publickey);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprkik);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte2;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         byte[] abyte1 = this.spr_u2519__u2022_/* $VF was: spr┙• */(abyte);
         return this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new SignatureException(
            ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u001e{[v\u0014m[q\u0016c\u0017n[d\u0014p[q\u0012e\u0015c\u000fw\tg[v\u0002r\u001e")
         );
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte4 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      byte[] abyte2;
      byte[] abyte3;
      try {
         abyte2 = this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
         abyte3 = this.spr_u2519__u2022_/* $VF was: spr┙• */(abyte1);
      } catch (Exception exception) {
         return false;
      }

      if (abyte2.length == abyte3.length) {
         return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, abyte3);
      }

      if (abyte2.length != abyte3.length - 2) {
         sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte3, abyte3);
         return false;
      }

      abyte3[1] = (byte)(abyte3[1] - 2);
      abyte3[3] = (byte)(abyte3[3] - 2);
      int i;
      int j = (i = 4 + abyte3[3]) + 2;
      int k = 0;

      int l;
      for (int j1 = l = 0; j1 < abyte3.length - j; j1 = l) {
         byte b0 = abyte2[i + l];
         byte b3 = abyte3[j + l];
         l++;
         k |= b0 ^ b3;
      }

      for (int i1 = l = 0; i1 < i; i1 = l) {
         byte b1 = abyte2[l];
         byte b2 = abyte3[l];
         l++;
         k |= b1 ^ b2;
      }

      return k == 0;
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\\S[ZWgW@bU@U_QFQ@\u0014GZAABD]FFQV"));
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 5;
      int i2 = 3 << 3;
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
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   public sprznj(sprlem sprlem, sprgf sprgf, sprwn sprwn) {
      this.spr_u2031_ = sprgf;
      this.spr_u201D_ = sprwn;
      this.spr_u203C_ = new sprddm(sprlem, sprpen.spr_u2031_);
   }

   private /* synthetic */ String spr_u233E__u2022_(Object arg0) {
        if (arg0 == null) {
            return null;
        }
        return arg0.getClass().getName();
    }

   private /* synthetic */ byte[] spr_u2519__u2022_(byte[] arg0) throws IOException {
        if (this.spr_u203C_ == null) {
            return arg0;
        }
        return new sprdim(this.spr_u203C_, arg0).spr_u2339__u201C_("DER");
    }
}
