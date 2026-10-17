package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public abstract class sprkra implements spra {
   public static boolean spr_u257C__u2019_/* $VF was: spr╼’ */(Object object, int i) {
      return object instanceof byte[] && ((byte[])object)[0] == i;
   }

   @Override
   public int hashCode() {
      return this.spr_u201C_/* $VF was: spr“ */().hashCode();
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      new sprope(bytearrayoutputstream).spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(this);
      return bytearrayoutputstream.toByteArray();
   }

   @Override
   public abstract sprvva spr_u201C_/* $VF was: spr“ */();

   /** @deprecated */
   public sprvva spr_u222E__u201C_/* $VF was: spr∮“ */() {
      return this.spr_u201C_/* $VF was: spr“ */();
   }

   public static sprkra spr_u25D1__u2019_/* $VF was: spr◑’ */(byte[] abyte) throws Exception {
      try {
         return new sprgle(abyte).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      } catch (ClassCastException classcastexception) {
         throw new IOException(
            sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u00141\u0019>\u0018$W\"\u00123\u00187\u00199\u00045W?\u0015:\u00123\u0003p\u001e>W2\u000e$\u0012p\u0016\"\u00051\u000e"
            )
         );
      }
   }

   public byte[] spr_u2339__u201C_/* $VF was: spr⌹“ */(String s) throws IOException {
      if (s.equals("DER")) {
         ByteArrayOutputStream bytearrayoutputstream1 = new ByteArrayOutputStream();
         sprpve sprpve = new sprpve(bytearrayoutputstream1);
         sprpve.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(this);
         return bytearrayoutputstream1.toByteArray();
      } else if (s.equals("DL")) {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         sprrqe sprrqe = new sprrqe(bytearrayoutputstream);
         sprrqe.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(this);
         return bytearrayoutputstream.toByteArray();
      } else {
         return this.spr_u2018_/* $VF was: spr‘ */();
      }
   }

   public static sprkra spr_u21C7__u201C_/* $VF was: spr⇇“ */(spreen spreen) throws Exception {
      try {
         return new sprgle(spreen.spr_u2541__u2502_/* $VF was: spr╁│ */()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprrnr.spr_u2156__u201C_/* $VF was: spr⅖“ */("&O+@*Ze\\ M*I+G6KeA'D M1\u000e,@e]1\\ O("));
      }
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof spra)) {
         return false;
      }

      spra spra = (spra)object;
      return this.spr_u201C_/* $VF was: spr“ */().equals(spra.spr_u201C_/* $VF was: spr“ */());
   }
}
