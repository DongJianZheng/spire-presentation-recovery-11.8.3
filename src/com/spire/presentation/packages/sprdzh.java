package com.spire.presentation.packages;

import java.io.IOException;
import java.security.Principal;
import java.util.Hashtable;
import java.util.Vector;

/** @deprecated */
public class sprdzh extends sprjii implements Principal {
   public sprdzh(byte[] abyte) throws IOException {
      super(spr_u2513__u233E_/* $VF was: spr┓⌾ */(new sprrzm(abyte)));
   }

   public sprdzh(Vector vector, Hashtable hashtable) {
      super(vector, hashtable);
   }

   public sprdzh(sprjii sprjii) {
      super((sprszm)sprjii.spr_u201C_/* $VF was: spr“ */());
   }

   public sprdzh(boolean i, Hashtable hashtable, String s) {
      super((boolean)i, hashtable, s);
   }

   public sprdzh(sprnbm sprnbm) {
      super((sprszm)sprnbm.spr_u201C_/* $VF was: spr“ */());
   }

   public sprdzh(Hashtable hashtable) {
      super(hashtable);
   }

   public sprdzh(boolean i, String s) {
      super((boolean)i, s);
   }

   public sprdzh(Vector vector, Vector vector1) {
      super(vector, vector1);
   }

   @Override
   public String getName() {
      return this.toString();
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      try {
         return this.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(ioexception.toString());
      }
   }

   public sprdzh(String s) {
      super(s);
   }


    private static  sprszm spr_u2513__u233E_(sprrzm arg0) throws IOException {
        try {
            return sprszm.spr_u2531__u201C_(arg0.spr_u2500__uFEFF__u2014_());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new IOException(new StringBuilder().insert(0, sprdoha.spr_u2156__u201C_("\u000eM\u0014\u0002\u0001L@c3lN\u0013@q\u0005S\u0015G\u000eA\u0005\u0018@")).append(illegalArgumentException).toString());
        }
    }
}
