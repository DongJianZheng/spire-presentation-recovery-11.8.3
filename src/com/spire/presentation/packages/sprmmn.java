package com.spire.presentation.packages;

import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

@sprtea
public class sprmmn extends Structure {
   public int x_offset;
   public int x_advance;
   public int y_offset;
   public int var;
   public int y_advance;

   public List<String> getFieldOrder() {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "x_advance";
      astring[1] = "y_advance";
      astring[2] = "x_offset";
      astring[3] = "y_offset";
      astring[4] = "var";
      return Arrays.asList(astring);
   }

   public int getXOffset() {
      return this.x_offset;
   }

   public sprmmn(Pointer pointer) {
      super(pointer);
      this.read();
   }

   public int getYAdvance() {
      return this.y_advance;
   }

   public int getXAdvance() {
      return this.x_advance;
   }

   public void setXAdvance(int i) {
      this.x_advance = i;
   }

   public void setYOffset(int i) {
      this.y_offset = i;
   }

   public int getYOffset() {
      return this.y_offset;
   }

   public void setXOffset(int i) {
      this.x_offset = i;
   }

   public void setYAdvance(int i) {
      this.y_advance = i;
   }
}
