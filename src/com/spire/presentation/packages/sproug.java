package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public abstract class sproug extends sprxgf implements sprme {
   public static final sprqbn spr_u203C_ = new sprwdn(sproug.class, 4);
   public static final byte[] spr_u201D_;
   public byte[] spr_u2031_;

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u201D_ = abyte;
   }

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() {
      return this.spr_u201C_/* $VF was: spr“ */();
   }

   public sproug(byte[] abyte) {
      if (abyte == null) {
         throw new NullPointerException(sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0001v\u0000k\u001ceU\"\u0011c\u001cl\u001dvR`\u0017\"\u001cw\u001en"));
      }

      this.spr_u2031_ = abyte;
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, "#").append(sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(sprfqe.spr_u251C__u201D_/* $VF was: spr├” */(this.spr_u2031_))).toString();
   }

   public static sproug spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sproug)spr_u203C_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public static sproug spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sproug)) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sproug) {
               return (sproug)sprxgf;
            }
         } else if (object instanceof byte[]) {
            try {
               return (sproug)spr_u203C_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("k_dRhZ-Jb\u001enQcMyLx]y\u001eB}Y{Y\u001e^j_wCy-X\u007fQ`\u001eoGy[Vc7\u001e"))
                     .append(ioexception.getMessage())
                     .toString()
               );
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u001en\u0017e\u0013nRm\u0010h\u0017a\u0006\"\u001blRe\u0017v;l\u0001v\u0013l\u0011gH\""))
               .append(object.getClass().getName())
               .toString()
         );
      } else {
         return (sproug)object;
      }
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return new sprfvg(this.spr_u2031_);
   }

   @Override
   public InputStream spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */() {
      return new ByteArrayInputStream(this.spr_u2031_);
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return this.spr_u2031_;
   }

   public static sproug spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprfvg(abyte);
   }

   public sprme spr_u2515__u222B_/* $VF was: spr┕∫ */() {
      return this;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sproug)) {
         return false;
      }

      sproug sproug = (sproug)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sproug.spr_u2031_);
   }

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return new sprfvg(this.spr_u2031_);
   }
}
