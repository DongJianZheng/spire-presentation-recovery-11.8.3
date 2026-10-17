package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public abstract class sprqqe implements sprco, sprjn {
   public byte[] spr_u2339__u201C_/* $VF was: spr⌹“ */(String s) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u201C_/* $VF was: spr“ */().spr_u2512__u222D_/* $VF was: spr┒∭ */(bytearrayoutputstream, s);
      return bytearrayoutputstream.toByteArray();
   }

   public static boolean spr_u257C__u2019_/* $VF was: spr╼’ */(Object object, int i) {
      return object instanceof byte[] && ((byte[])object)[0] == i;
   }

   @Override
   public abstract sprxgf spr_u201C_/* $VF was: spr“ */();

   public void spr_u2512__u222D_/* $VF was: spr┒∭ */(OutputStream outputstream, String s) throws IOException {
      this.spr_u201C_/* $VF was: spr“ */().spr_u2512__u222D_/* $VF was: spr┒∭ */(outputstream, s);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprco)) {
         return false;
      }

      sprco sprco = (sprco)object;
      return this.spr_u201C_/* $VF was: spr“ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprco.spr_u201C_/* $VF was: spr“ */());
   }

   public void spr_u2556__uFE34_/* $VF was: spr╖︴ */(OutputStream outputstream) throws IOException {
      this.spr_u201C_/* $VF was: spr“ */().spr_u2556__uFE34_/* $VF was: spr╖︴ */(outputstream);
   }

   @Override
   public int hashCode() {
      return this.spr_u201C_/* $VF was: spr“ */().hashCode();
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u201C_/* $VF was: spr“ */().spr_u2556__uFE34_/* $VF was: spr╖︴ */(bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }
}
