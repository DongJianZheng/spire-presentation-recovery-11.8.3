package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class sprwbk implements PublicKey {
   private final List<PublicKey> spr_u2031_;

   public sprwbk(PublicKey... apublickey) {
      if (apublickey != null && apublickey.length != 0) {
         ArrayList arraylist = new ArrayList(apublickey.length);

         int i;
         for (int j = i = 0; j != apublickey.length; j = i) {
            arraylist.add(apublickey[i++]);
         }

         this.spr_u2031_ = Collections.unmodifiableList(arraylist);
      } else {
         throw new IllegalArgumentException(sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("&kgs\"~4kgp)zgo2}+v$?,z>?*j4kg}\"?7m(i.{\"{"));
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else {
         return object instanceof sprwbk ? this.spr_u2031_.equals(((sprwbk)object).spr_u2031_) : false;
      }
   }

   public List<PublicKey> spr_u2339__u232B_/* $VF was: spr⌹⌫ */() {
      return this.spr_u2031_;
   }

   @Override
   public String getFormat() {
      return sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2S_MS");
   }

   @Override
   public byte[] getEncoded() {
      sprrvm sprrvm = new sprrvm();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.size(); j = i) {
         PublicKey publickey = this.spr_u2031_.get(i);
         i++;
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()));
      }

      try {
         return new sprvhm(new sprddm(sprow.spr_u2019_), new sprcen(sprrvm)).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2q&}+zgk(?\"q$p#zg|(r7p4v3zgt\"f}?")).append(ioexception.getMessage()).toString()
         );
      }
   }

   @Override
   public String getAlgorithm() {
      return sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0012\u0007\r\u0005\u000e\u0003\t\u000f");
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }
}
