package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class sprutj implements PrivateKey {
   private final List<PrivateKey> spr_u2031_;

   @Override
   public String getFormat() {
      return sprrhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("QhBp\"\u001b");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else {
         return object instanceof sprutj ? this.spr_u2031_.equals(((sprutj)object).spr_u2031_) : false;
      }
   }

   public sprutj(PrivateKey... aprivatekey) {
      if (aprivatekey != null && aprivatekey.length != 0) {
         ArrayList arraylist = new ArrayList(aprivatekey.length);

         int i;
         for (int j = i = 0; j != aprivatekey.length; j = i) {
            arraylist.add(aprivatekey[i++]);
         }

         this.spr_u2031_ = Collections.unmodifiableList(arraylist);
      } else {
         throw new IllegalArgumentException(
            sprsdn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0016[WC\u0012N\u0004[W@\u0019JW_\u0002M\u001bF\u0014\u000f\u001cJ\u000e\u000f\u001aZ\u0004[WM\u0012\u000f\u0007]\u0018Y\u001eK\u0012K"
            )
         );
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   @Override
   public byte[] getEncoded() {
      sprrvm sprrvm = new sprrvm();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.size(); j = i) {
         PrivateKey privatekey = this.spr_u2031_.get(i);
         i++;
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded()));
      }

      try {
         return new sprcom(new sprddm(sprow.spr_u2019_), new sprcen(sprrvm)).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprrhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("tM`AmF!Wn\u0003dMbLeF!@nNqLrJuF!HdZ;\u0003"))
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public String getAlgorithm() {
      return sprsdn.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0018B\u0007@\u0004F\u0003J");
   }

   public List<PrivateKey> spr_u25A8__u2440_/* $VF was: spr▨⑀ */() {
      return this.spr_u2031_;
   }
}
