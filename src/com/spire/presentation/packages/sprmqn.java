package com.spire.presentation.packages;

import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

@sprtea
public class sprmqn extends Structure {
   public int cluster;
   public int codepoint;
   public int mask;
   public int var1;
   public int var2;

   public sprmqn(Pointer pointer) {
      super(pointer);
      this.read();
   }

   public String toString() {
      return new StringBuilder()
         .insert(0, "codepoint:[")
         .append(this.codepoint)
         .append("]")
         .append(",mask:[")
         .append(this.mask)
         .append("]")
         .append(",cluster:[")
         .append(this.cluster)
         .append("]")
         .append(",var1:[")
         .append(this.var1)
         .append("]")
         .append(",var2:[")
         .append(this.var2)
         .append("]")
         .toString();
   }

   public int getGlyphFlags() {
      Pointer pointer = this.getPointer();
      return sprfu.spr_u2031_.hb_glyph_info_get_glyph_flags(pointer);
   }

   public List<String> getFieldOrder() {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "codepoint";
      astring[1] = "mask";
      astring[2] = "cluster";
      astring[3] = "var1";
      astring[4] = "var2";
      return Arrays.asList(astring);
   }

   public void setCluster(int i) {
      this.cluster = i;
   }

   public int getCluster() {
      return this.cluster;
   }

   public void setCodepoint(int i) {
      this.codepoint = i;
   }

   public int getCodepoint() {
      return this.codepoint;
   }
}
