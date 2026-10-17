package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.SecureRandom;

public class sprfok implements sprjn, Serializable {
   private transient sprddm spr_u201D_;
   private transient sprapk spr_u2031_;

   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprfok spr_u2589__u2446_/* $VF was: spr▉⑆ */(InputStream inputstream, SecureRandom securerandom) throws IOException, ClassNotFoundException {
      if (inputstream == null) {
         throw new NullPointerException(sprbxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("m[lJ\u007fB>Iq]>CqNzFpH>Fm\u000fpZrC>Fp\u000fT@k]pNrJznrHq]w[vB"));
      }

      BufferedInputStream bufferedinputstream = new BufferedInputStream(inputstream);

      sprfok sprfok;
      try {
         sprfok = new sprfok(sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(bufferedinputstream), securerandom);
      } catch (Throwable throwable) {
         bufferedinputstream.close();
         throw throwable;
      }

      bufferedinputstream.close();
      return sprfok;
   }

   public void spr_u2536__u2444_/* $VF was: spr┶⑄ */(OutputStream outputstream) throws IOException {
      if (outputstream == null) {
         throw new NullPointerException(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j)q,p(%/q.`=h|c3w|v(j.d;`|l/%2p0i|l2%\u0016j)w2d0`8D0b3w5q4h"));
      }

      outputstream.write(this.spr_u2018_/* $VF was: spr‘ */());
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprfok spr_u2030__u2446_/* $VF was: spr‰⑆ */(File file1, SecureRandom securerandom) throws IOException, ClassNotFoundException {
      if (file1 == null) {
         throw new NullPointerException(sprbxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("XFrJ>Iq]>CqNzFpH>Fm\u000fpZrC>Fp\u000fT@k]pNrJznrHq]w[vB"));
      }

      BufferedInputStream bufferedinputstream = new BufferedInputStream(new FileInputStream(file1));

      sprfok sprfok;
      try {
         sprfok = new sprfok(sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(bufferedinputstream), securerandom);
      } catch (Throwable throwable) {
         bufferedinputstream.close();
         throw throwable;
      }

      bufferedinputstream.close();
      return sprfok;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2523__u2444_/* $VF was: spr┣⑄ */(File file1) throws IOException {
      if (file1 == null) {
         throw new NullPointerException(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":l0`|c3w|v(j.d;`|l/%2p0i|l2%\u0016j)w2d0`8D0b3w5q4h"));
      }

      FileOutputStream fileoutputstream = new FileOutputStream(file1);

      try {
         this.spr_u2536__u2444_/* $VF was: spr┶⑄ */(fileoutputstream);
      } catch (Throwable throwable) {
         fileoutputstream.close();
         throw throwable;
      }

      fileoutputstream.close();
   }

   public sprfok(byte[] abyte) {
      this(abyte, sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      sprrvm sprrvm;
      (sprrvm = new sprrvm()).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_.spr_u2476__u2446_/* $VF was: spr⑶⑆ */()));
      return new sprcen(sprrvm).spr_u2018_/* $VF was: spr‘ */();
   }

   public sprapk spr_u2021__u2446_/* $VF was: spr‡⑆ */() {
      return this.spr_u2031_;
   }

   public sprfok(sprddm sprddm, sprapk sprapk) {
      if (sprddm == null) {
         throw new NullPointerException(sprbxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("_Cy@lFjGsfzJp[wIwJl\u000fnNm\\{K>[q\u000fT@k]pNrJznrHq]w[vB>Fm\u000fpZrC"));
      }

      if (sprapk == null) {
         throw new NullPointerException(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("O3p.k=i5k;V9f)w9W=k8j1%,d/v9a|q3%\u0016j)w2d0`8D0b3w5q4h|l/%2p0i"));
      }

      this.spr_u2031_ = sprapk;
      this.spr_u201D_ = sprddm;
   }

   public sprfok(byte[] abyte, SecureRandom securerandom) {
      if (abyte == null) {
         throw new NullPointerException(sprbxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("JpLqKwAy\u000fnNm\\{K>[q\u000fT@k]pNrJznrHq]w[vB>Fm\u000fpZrC"));
      }

      if (securerandom == null) {
         throw new NullPointerException(sprqsfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w=k8j1%,d/v9a|q3%\u0016j)w2d0`8D0b3w5q4h|l/%2p0i"));
      }

      this.spr_uFEFF__u2014__u2446_/* $VF was: spr﻿—⑆ */(abyte, securerandom);
   }

   private void spr_uFEFF__u2014__u2446_(byte[] arg0, java.security.SecureRandom arg1) {
      com.spire.presentation.packages.sprszm recoveredValue0 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprszm recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(recoveredValue1)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprddm recoveredValue3 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      com.spire.presentation.packages.sprapk recoveredValue8 = new com.spire.presentation.packages.sprapk((byte[])((((com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)((((com.spire.presentation.packages.sprszm)(recoveredValue1)).spr_u2026__u222B_((int)(1)))))))).spr_u222D__u21C6_())), (java.security.SecureRandom)(arg1));
      this.spr_u2031_ = recoveredValue8;
      return;
   }
}
