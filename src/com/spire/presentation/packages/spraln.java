package com.spire.presentation.packages;

import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

@sprtea
public class spraln extends Structure {
   public int reserved4;
   public int reserved5;
   public int reserved8;
   public int reserved1;
   public int reserved6;
   public int reserved7;
   public int reserved2;
   public int reserved9;
   public int descender;
   public int line_gap;
   public int reserved3;
   public int ascender;

   public spraln() {
   }

   public int getDescender() {
      return this.descender;
   }

   public void setLineGap(int i) {
      this.line_gap = i;
   }

   public void setAscender(int i) {
      this.ascender = i;
   }

   public int getAscender() {
      return this.ascender;
   }

   public List<String> getFieldOrder() {
      String[] astring = new String[12];
      boolean flag = true;
      astring[0] = "ascender";
      astring[1] = "descender";
      astring[2] = "line_gap";
      astring[3] = "reserved9";
      astring[4] = "reserved8";
      astring[5] = "reserved7";
      astring[6] = "reserved6";
      astring[7] = "reserved5";
      astring[8] = "reserved4";
      astring[9] = "reserved3";
      astring[10] = "reserved2";
      astring[11] = "reserved1";
      return Arrays.asList(astring);
   }

   public spraln(Pointer pointer) {
      super(pointer);
      this.read();
   }

   public void setDescender(int i) {
      this.descender = i;
   }

   public int getLineGap() {
      return this.line_gap;
   }
}
