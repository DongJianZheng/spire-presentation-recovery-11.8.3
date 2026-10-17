package com.spire.presentation.packages;

public class sprmiha extends sprgoha {
   private int spr_u203C_;
   private int spr_u201D_;
   private char spr_u2031_;

   @Override
   public int spr_u257A__u21C6_/* $VF was: spr╺⇆ */() {
      return this.spr_u203C_ > 0 ? this.spr_u203C_ : 0;
   }

   @Override
   public char spr_u00B6__u2516_/* $VF was: spr¶┖ */() {
      return this.spr_u203C_-- > 0 ? this.spr_u2031_ : '\u0000';
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = -1;
   }

   @Override
   public boolean spr_u2102__u2515_/* $VF was: sprℂ┕ */() {
      if (this.spr_u203C_ >= 0) {
         this.spr_u203C_++;
      }

      return this.spr_u203C_ >= 0 && this.spr_u203C_ <= this.spr_u201D_;
   }

   @Override
   public boolean spr_u2243__u21C7__uFEFF__u2014_/* $VF was: spr≃⇇﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002j\u0014v\u0013F\u000ex\u000e|\u0017}"));
      }

      if (i < 0 || abyte.length < i) {
         throw new sprawja("index");
      }

      if (this.spr_u203C_ >= 0) {
         throw new sprquha(
            sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n\u0010\u0005\u0003f\u00014&>!47\u0017$=)3$2.\u001307#47\u007f\u00030)='0&:\u0018q\u00060+v1q-034e# 20#6834e7$=)3$2.\""
            )
         );
      }

      if (abyte.length != 1) {
         throw new sprquha(
            sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "H5G&$$v\u0003|\u0004v\u0012U\u0001\u007f\fq\u0001p\u000bQ\u0015u\u0006v\u0012=&r\f\u007f\u0002r\u0003x=3/}\fj@c\u000f`\u0013z\u0002\u007f\u00053\u0006r\f\u007f\u0002r\u0003x@p\u0001`\u00053\u0013{\u000ff\fw@q\u00053Q3\u0015}\u000b}\u000fd\u000e3\u0002j\u0014v"
            )
         );
      }

      this.spr_u2031_ = (char)(abyte[0] & 0xFF);
      if (this.spr_u2031_ == 0) {
         return false;
      }

      this.spr_u201D_ = this.spr_u203C_ = 1;
      return true;
   }

   private sprmiha() {
      super();
      this.spr_u2031_ = (char)0;
      this.spr_u203C_ = -1;
   }

   public sprmiha(com.spire.presentation.packages.sprikha arg0) {
      this();
   }
}
