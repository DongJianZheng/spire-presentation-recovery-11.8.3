package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprzrg extends OutputStream {
   private final OutputStream spr_u201D_;
   private final sprqm spr_u2031_;

   @Override
   public void close() throws IOException {
      this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public void flush() throws IOException {
      this.spr_u201D_.flush();
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u201D_.write(abyte, i, j);
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u201D_.write(abyte);
   }

   public sprzrg(OutputStream outputstream, sprqm sprqm) {
      this.spr_u201D_ = outputstream;
      this.spr_u2031_ = sprqm;
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u201D_.write(i);
   }
}
