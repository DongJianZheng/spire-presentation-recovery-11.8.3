package com.spire.presentation.packages;

import java.io.IOException;
import java.security.Principal;
import java.util.Hashtable;
import java.util.Vector;

/** @deprecated */
public class sprfjb extends spruib implements Principal {
   public sprfjb(Vector vector, Vector vector1) {
      super(vector, vector1);
   }

   public sprfjb(spruhe spruhe) {
      super((sprbne)spruhe.spr_u201C_/* $VF was: spr“ */());
   }

   public sprfjb(boolean i, String s) {
      super((boolean)i, s);
   }

   public sprfjb(byte[] abyte) throws IOException {
      super(spr_u258A__u2030_/* $VF was: spr▊‰ */(new sprgle(abyte)));
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      try {
         return this.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(ioexception.toString());
      }
   }

   public sprfjb(String s) {
      super(s);
   }

   public sprfjb(Hashtable hashtable) {
      super(hashtable);
   }

   public sprfjb(Vector vector, Hashtable hashtable) {
      super(vector, hashtable);
   }

   @Override
   public String getName() {
      return this.toString();
   }

   public sprfjb(boolean i, Hashtable hashtable, String s) {
      super((boolean)i, hashtable, s);
   }

   public sprfjb(spruib spruib) {
      super((sprbne)spruib.spr_u201C_/* $VF was: spr“ */());
   }


    private static  sprbne spr_u258A__u2030_(sprgle arg0) throws IOException {
        try {
            return sprbne.spr_u2531__u201C_(arg0.spr_u2500__uFEFF__u2014_());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new IOException(new StringBuilder().insert(0, sprnkb.spr_u2156__u201C_("j\u0006pIe\u0007$(W'*X$:a\u0018q\fj\naS$")).append(illegalArgumentException).toString());
        }
    }
}
