package com.spire.presentation;

import com.spire.presentation.packages.sprvzy;

public enum ShapeElementStrokeSource {
   NO_STROKE(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("`lqPZqAhK"), (byte)0),
   SHAPE(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("}kOsK"), (byte)1),
   OWN_STROKE(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("LYmqPZqAhK"), (byte)2);

   private byte spr_u203C_;
   private String spr_u2031_;

   public String getName() {
      return this.spr_u2031_;
   }

   static {
      ShapeElementStrokeSource[] ashapeelementstrokesource = new ShapeElementStrokeSource[3];
      boolean flag = true;
      ashapeelementstrokesource[0] = NO_STROKE;
      ashapeelementstrokesource[1] = SHAPE;
      ashapeelementstrokesource[2] = OWN_STROKE;
   }

   public byte getValue() {
      return this.spr_u203C_;
   }

   private ShapeElementStrokeSource(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
