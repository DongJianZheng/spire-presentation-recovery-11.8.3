package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class sprfrc {
   public short[] spr_u203C_;
   public Vector spr_u201D_;
   public Vector spr_u2031_;

   public Vector spr_u2102__uFE34_() {
      return this.spr_u2031_;
   }

   public static sprfrc spr_u232B__uFE34_/* $VF was: spr⌫︴ */(sprsc sprsc, InputStream inputstream) throws IOException {
      short short1;
      short[] ashort1 = new short[short1 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream)];
      short short2 = 1;
      short[] ashort = ashort1;

      int i;
      for (int j = i = 0; j < short1; j = i) {
         int k = i;
         short2 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream);
         i++;
         ashort[k] = short2;
      }

      Vector vector1 = null;
      if (sprzsc.spr_u2553__u2023_/* $VF was: spr╓‣ */(sprsc)) {
         vector1 = sprzsc.spr_u215F__u2022_/* $VF was: spr⅟• */(false, inputstream);
      }

      Vector vector = new Vector();
      byte[] abyte = sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(inputstream);
      ByteArrayInputStream bytearrayinputstream;
      ByteArrayInputStream bytearrayinputstream1 = bytearrayinputstream = new ByteArrayInputStream(abyte);

      while (bytearrayinputstream1.available() > 0) {
         bytearrayinputstream1 = bytearrayinputstream;
         sprvva sprvva = sprzsc.spr_u224B__uFE34_/* $VF was: spr≋︴ */(sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(bytearrayinputstream));
         vector.addElement(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva));
      }

      return new sprfrc(ashort, vector1, vector);
   }

   public Vector spr_u2513__uFE34_/* $VF was: spr┓︴ */() {
      return this.spr_u201D_;
   }

   public sprfrc(short[] ashort, Vector vector, Vector vector1) {
      this.spr_u203C_ = ashort;
      this.spr_u201D_ = vector;
      this.spr_u2031_ = vector1;
   }

   public short[] spr_u2512__uFE3B_/* $VF was: spr┒︻ */() {
      return this.spr_u203C_;
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprfrc sprfrc;
      if (this.spr_u203C_ != null && this.spr_u203C_.length != 0) {
         sprfrc = this;
         sprzsc.spr_u222B__uFE34_/* $VF was: spr∫︴ */(this.spr_u203C_, outputstream);
      } else {
         sprzsc.spr_u21C6__u2023_/* $VF was: spr⇆‣ */(0, outputstream);
         sprfrc = this;
      }

      if (sprfrc.spr_u201D_ != null) {
         sprzsc.spr_u2590__u2023_/* $VF was: spr▐‣ */(this.spr_u201D_, false, outputstream);
      }

      if (this.spr_u2031_ != null && !this.spr_u2031_.isEmpty()) {
         Vector vector = new Vector(this.spr_u2031_.size());
         int i = 0;

         int j;
         for (int k = j = 0; k < this.spr_u2031_.size(); k = j) {
            byte[] abyte = ((spruhe)this.spr_u2031_.elementAt(j)).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
            vector.addElement(abyte);
            int i1 = abyte.length;
            j++;
            i += i1 + 2;
         }

         sprzsc.spr_u253C__u2023_/* $VF was: spr┼‣ */(i);
         sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(i, outputstream);

         for (int l = j = 0; l < vector.size(); l = j) {
            byte[] abyte1 = (byte[])vector.elementAt(j);
            j++;
            sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(abyte1, outputstream);
         }
      } else {
         sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(0, outputstream);
      }
   }
}
