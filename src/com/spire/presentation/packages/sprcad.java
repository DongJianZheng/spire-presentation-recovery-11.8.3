package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class sprcad {
   public Vector spr_u201D_;
   public short spr_u2031_;

   public sprcad(short i, Vector vector) {
      if (!sprbad.spr_u2536__uFE34_/* $VF was: spr┶︴ */((short)i)) {
         throw new IllegalArgumentException(
            sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "FZ\u0018^\u0004\tAG\u0012\u000e\u000fA\u0015\u000e\u0000\u000e\u0017O\rG\u0005\u000e\"K\u0013Z\"F\u0000G\u000fz\u0018^\u0004\u000e\u0017O\r[\u0004"
            )
         );
      }

      if (vector != null && !vector.isEmpty()) {
         this.spr_u2031_ = (short)i;
         this.spr_u201D_ = vector;
      } else {
         throw new IllegalArgumentException(sprgpk.spr_u2156__u201C_/* $VF was: spr⅖“ */("c=6$\u0005& \u0000%;,\u0004-;0od%1;0h,)2-d$!&#<,hzht"));
      }
   }

   public short spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   public static sprcad spr_u232B__uFE34_/* $VF was: spr⌫︴ */(sprsc sprsc, InputStream inputstream) throws IOException {
      short short1;
      if (!sprbad.spr_u2536__uFE34_/* $VF was: spr┶︴ */(short1 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream))) {
         throw new spryad((short)50);
      }

      int i;
      if ((i = sprzsc.spr_u2339__uFE34_/* $VF was: spr⌹︴ */(inputstream)) < 1) {
         throw new spryad((short)50);
      }

      byte[] abyte = sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(i, inputstream);
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      Vector vector = new Vector();
      ByteArrayInputStream bytearrayinputstream1 = bytearrayinputstream;

      while (bytearrayinputstream1.available() > 0) {
         sprwwc sprwwc = com.spire.presentation.packages.sprwwc.spr_u232B__uFE34_/* $VF was: spr⌫︴ */(sprsc, bytearrayinputstream);
         bytearrayinputstream1 = bytearrayinputstream;
         vector.addElement(sprwwc);
      }

      return new sprcad(short1, vector);
   }

   public Vector spr_u253B__uFE34_/* $VF was: spr┻︴ */() {
      return this.spr_u201D_;
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprzsc.spr_u2159__u2023_/* $VF was: spr⅙‣ */(this.spr_u2031_, outputstream);
      spruyc spruyc = new spruyc(this);

      int i;
      for (int j = i = 0; j < this.spr_u201D_.size(); j = i) {
         Object object = this.spr_u201D_.elementAt(i);
         i++;
         ((sprwwc)object).spr_u251C__u2023_/* $VF was: spr├‣ */(spruyc);
      }

      spruyc.spr_u2556__uFE34_/* $VF was: spr╖︴ */(outputstream);
   }
}
