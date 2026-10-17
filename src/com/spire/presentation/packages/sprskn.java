package com.spire.presentation.packages;

import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

@sprtea
public class sprskn extends Structure {
   public int end;
   public int tag;
   public int val;
   public int start;

   public sprskn(Pointer pointer) {
      super(pointer);
      this.read();
   }

   public void setStart(int i) {
      this.start = i;
   }

   public void setTag(sprmjn sprmjn) {
      this.tag = sprmjn.spr_u21A0__u2506_/* $VF was: spr↠┆ */(sprmjn);
   }

   public int getEnd() {
      return this.end;
   }

   public sprmjn getTag() {
      return sprmjn.spr_u21C6__u21C6_/* $VF was: spr⇆⇆ */(this.tag);
   }

   public sprskn(sprmjn sprmjn) {
      this.tag = sprmjn.spr_u21A0__u2506_/* $VF was: spr↠┆ */(sprmjn);
   }

   public sprskn(sprmjn sprmjn, int i, int j, int k) {
      this.tag = sprmjn.spr_u21A0__u2506_/* $VF was: spr↠┆ */(sprmjn);
      this.val = i;
      this.start = j;
      this.end = k;
   }

   public sprskn() {
   }

   public List<String> getFieldOrder() {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "tag";
      astring[1] = "val";
      astring[2] = "start";
      astring[3] = "end";
      return Arrays.asList(astring);
   }

   public int getValue() {
      return this.val;
   }

   public int getStart() {
      return this.start;
   }

   public void setEnd(int i) {
      this.end = i;
   }

   public sprskn(sprmjn sprmjn, int i) {
      this.tag = sprmjn.spr_u21A0__u2506_/* $VF was: spr↠┆ */(sprmjn);
      this.val = i;
   }

   public void setValue(int i) {
      this.val = i;
   }
}
