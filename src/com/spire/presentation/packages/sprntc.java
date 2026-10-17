package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class sprntc {
   public sprszd spr_u201D_;
   public Vector spr_u2031_;

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprntc sprntc;
      if (this.spr_u2031_ != null && !this.spr_u2031_.isEmpty()) {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

         int i;
         for (int j = i = 0; j < this.spr_u2031_.size(); j = i) {
            sprkae sprkae = (sprkae)this.spr_u2031_.elementAt(i);
            i++;
            sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(sprkae.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"), bytearrayoutputstream);
         }

         sprzsc.spr_u253C__u2023_/* $VF was: spr┼‣ */(bytearrayoutputstream.size());
         sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(bytearrayoutputstream.size(), outputstream);
         bytearrayoutputstream.writeTo(outputstream);
         sprntc = this;
      } else {
         sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(0, outputstream);
         sprntc = this;
      }

      if (sprntc.spr_u201D_ == null) {
         sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(0, outputstream);
      } else {
         byte[] abyte;
         sprzsc.spr_u253C__u2023_/* $VF was: spr┼‣ */((abyte = this.spr_u201D_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")).length);
         sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(abyte.length, outputstream);
         outputstream.write(abyte);
      }
   }

   public static sprntc spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      Vector vector = new Vector();
      int i;
      if ((i = sprzsc.spr_u2339__uFE34_/* $VF was: spr⌹︴ */(inputstream)) > 0) {
         byte[] abyte = sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(i, inputstream);
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);

         do {
            sprkae sprkae = com.spire.presentation.packages.sprkae.spr_u2531__u201C_/* $VF was: spr┱“ */(sprzsc.spr_u224B__uFE34_/* $VF was: spr≋︴ */(sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(bytearrayinputstream)));
            vector.addElement(sprkae);
         } while (bytearrayinputstream.available() > 0);
      }

      sprszd sprszd = null;
      int j;
      if ((j = sprzsc.spr_u2339__uFE34_/* $VF was: spr⌹︴ */(inputstream)) > 0) {
         sprszd = sprszd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprzsc.spr_u224B__uFE34_/* $VF was: spr≋︴ */(sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(j, inputstream)));
      }

      return new sprntc(vector, sprszd);
   }

   public Vector spr_u2446__uFE3B_/* $VF was: spr⑆︻ */() {
      return this.spr_u2031_;
   }

   public sprntc(Vector vector, sprszd sprszd) {
      this.spr_u2031_ = vector;
      this.spr_u201D_ = sprszd;
   }

   public sprszd spr_u2540__uFE3B_/* $VF was: spr╀︻ */() {
      return this.spr_u201D_;
   }
}
