package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class sprbbd {
   public sprcge[] spr_u201D_;
   public static final sprbbd spr_u2031_;

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_.length;
   }

   /** @deprecated */
   public sprcge[] spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      return this.spr_u2517__uFE3B_/* $VF was: spr┗︻ */();
   }

   public sprcge[] spr_u252B__uFE3B_/* $VF was: spr┫︻ */() {
      sprcge[] asprcge1 = new sprcge[this.spr_u201D_.length];
      boolean flag = true;
      sprcge[] asprcge = asprcge1;
      System.arraycopy(this.spr_u201D_, 0, asprcge, 0, asprcge.length);
      return asprcge;
   }

   public sprcge spr_u250A__uFE3B_/* $VF was: spr┊︻ */(int i) {
      return this.spr_u201D_[i];
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      Vector vector = new Vector(this.spr_u201D_.length);
      int i = 0;

      int j;
      for (int l = j = 0; l < this.spr_u201D_.length; l = j) {
         byte[] abyte = this.spr_u201D_[j].spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         vector.addElement(abyte);
         int i1 = abyte.length;
         j++;
         i += i1 + 3;
      }

      sprzsc.spr_u222B__u2023_/* $VF was: spr∫‣ */(i);
      sprzsc.spr_u322E__u20DE__u2023_/* $VF was: spr㈮⃞‣ */(i, outputstream);

      for (int k = j = 0; k < vector.size(); k = j) {
         byte[] abyte1 = (byte[])vector.elementAt(j);
         j++;
         sprzsc.spr_u2500__u2023_/* $VF was: spr─‣ */(abyte1, outputstream);
      }
   }

   public sprbbd(sprcge[] asprcge) {
      if (asprcge == null) {
         throw new IllegalArgumentException(
            DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "V\u0011\u0014\u0000\u0005\u001b\u0017\u001b\u0012\u0013\u0005\u0017=\u001b\u0002\u0006VR\u0012\u0013\u001f\u001c\u001e\u0006Q\u0010\u0014R\u001f\u0007\u001d\u001e"
            )
         );
      }

      this.spr_u201D_ = asprcge;
   }

   public sprcge[] spr_u2517__uFE3B_/* $VF was: spr┗︻ */() {
      return this.spr_u252B__uFE3B_/* $VF was: spr┫︻ */();
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.length == 0;
   }

   static {
      sprcge[] asprcge = new sprcge[0];
      boolean flag = true;
      spr_u2031_ = new sprbbd(asprcge);
   }

   public static sprbbd spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      int i;
      if ((i = sprzsc.spr_u21C6__uFE34_/* $VF was: spr⇆︴ */(inputstream)) == 0) {
         return spr_u2031_;
      }

      byte[] abyte = sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(i, inputstream);
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      Vector vector = new Vector();
      ByteArrayInputStream bytearrayinputstream1 = bytearrayinputstream;

      while (bytearrayinputstream1.available() > 0) {
         bytearrayinputstream1 = bytearrayinputstream;
         sprvva sprvva = sprzsc.spr_u224B__uFE34_/* $VF was: spr≋︴ */(sprzsc.spr_u2154__u2023_/* $VF was: spr⅔‣ */(bytearrayinputstream));
         vector.addElement(sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva));
      }

      sprcge[] asprcge1 = new sprcge[vector.size()];
      boolean flag = true;
      sprcge[] asprcge = asprcge1;

      int j;
      for (int k = j = 0; k < vector.size(); k = j) {
         int l = j;
         sprcge sprcge = (sprcge)vector.elementAt(j);
         j++;
         asprcge[l] = sprcge;
      }

      return new sprbbd(asprcge);
   }
}
