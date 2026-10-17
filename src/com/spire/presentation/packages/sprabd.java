package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class sprabd {
   public Vector spr_u2031_;

   public Vector spr_u257C__uFE34_/* $VF was: spr╼︴ */() {
      return this.spr_u2031_;
   }

   public static sprabd spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      int i;
      if ((i = sprzsc.spr_u2339__uFE34_/* $VF was: spr⌹︴ */(inputstream)) < 1) {
         throw new spryad((short)50);
      }

      byte[] abyte = sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(i, inputstream);
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      Vector vector = new Vector();
      ByteArrayInputStream bytearrayinputstream1 = bytearrayinputstream;

      while (bytearrayinputstream1.available() > 0) {
         bytearrayinputstream1 = bytearrayinputstream;
         spreuc spreuc = com.spire.presentation.packages.spreuc.spr_u2592__uFE34_/* $VF was: spr▒︴ */(bytearrayinputstream);
         vector.addElement(spreuc);
      }

      return new sprabd(vector);
   }

   public sprabd(Vector vector) {
      if (vector != null && !vector.isEmpty()) {
         this.spr_u2031_ = vector;
      } else {
         throw new IllegalArgumentException(
            sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\r\u0001O\u0000\\\u0017X<K\u001fO>C\u0001^U\n\u001f_\u0001^RD\u001d^RH\u0017\n\u001c_\u001eFRE\u0000\n\u0017G\u0002^\u000b"
            )
         );
      }
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = i) {
         Object object = this.spr_u2031_.elementAt(i);
         i++;
         ((spreuc)object).spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
      }

      sprzsc.spr_u253C__u2023_/* $VF was: spr┼‣ */(bytearrayoutputstream.size());
      sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(bytearrayoutputstream.size(), outputstream);
      bytearrayoutputstream.writeTo(outputstream);
   }
}
