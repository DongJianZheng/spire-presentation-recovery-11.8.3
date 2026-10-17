package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public abstract class sprxue extends sprvva implements sprwf {
   public byte[] spr_u2031_;

   @Override
   public InputStream spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */() {
      return new ByteArrayInputStream(this.spr_u2031_);
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprxue)) {
         return false;
      }

      sprxue sprxue = (sprxue)sprvva;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprxue.spr_u2031_);
   }

   public static sprxue spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprxue) ? sprnle.spr_uFE34__u21C6_/* $VF was: spr︴⇆ */(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva)) : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   @Override
   public abstract void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException;

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public sprwf spr_u2515__u222B_/* $VF was: spr┕∫ */() {
      return this;
   }

   public static sprxue spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprxue) {
         return (sprxue)object;
      }

      if (object instanceof byte[]) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprrgda.spr_u2156__u201C_/* $VF was: spr⅖“ */("m$b)n!+1deh*e6\u007f7~&\u007feD\u0006_\u0000_eX\u0011Y\fE\u0002+#y*fei<\u007f P\u00181e"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         sprvva sprvva;
         if (object instanceof spra && (sprvva = ((spra)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprxue) {
            return (sprxue)sprvva;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("^G[NPJ[\u000bXI]NT_\u0017BY\u000bPNCbYXCJYHR\u0011\u0017"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      }
   }

   @Override
   public sprvva spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return new sprlqe(this.spr_u2031_);
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u253C__u201D_/* $VF was: spr┼” */() {
      return new sprlqe(this.spr_u2031_);
   }

   public sprxue(byte[] abyte) {
      if (abyte == null) {
         throw new NullPointerException(sprrgda.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u007f7b+leh$e+d1+'nee0g)"));
      }

      this.spr_u2031_ = abyte;
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, "#").append(new String(sprmma.spr_u251C__u201D_/* $VF was: spr├” */(this.spr_u2031_))).toString();
   }

   @Override
   public sprvva spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() {
      return this.spr_u201C_/* $VF was: spr“ */();
   }
}
