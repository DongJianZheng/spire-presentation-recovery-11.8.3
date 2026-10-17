package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprseca;

public enum GradientShapeType {
   LINEAR(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u001fz\u0013u\u0004"), (byte)0),
   RECTANGLE(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("$q\u0015`\u0017z\u0011x\u0013"), (byte)1),
   RADIAL(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0017p\u001fu\u001a"), (byte)2),
   PATH(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0017`\u001e"), (byte)3),
   NONE(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0019z\u0013"), (byte)-1);

   private String spr_u201D_;
   private byte spr_u2031_;

   public static GradientShapeType getGradientShapeTypeFromValue(int i) {
      GradientShapeType[] agradientshapetype = values();

      int a;
      for (int k = a = 0; k < agradientshapetype.length; k = ++a) {
         if (i == agradientshapetype[a].getValue()) {
            return agradientshapetype[a];
         }
      }

      throw new sprdmia(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u00194\u001eu\u0000qV`\u001e}\u00054\u0005`\u0004}\u0018s7x\u001fs\u0018y\u0013z\u0002"));
   }

   public byte getValue() {
      return this.spr_u2031_;
   }

   static {
      GradientShapeType[] agradientshapetype = new GradientShapeType[5];
      boolean flag = true;
      agradientshapetype[0] = LINEAR;
      agradientshapetype[1] = RECTANGLE;
      agradientshapetype[2] = RADIAL;
      agradientshapetype[3] = PATH;
      agradientshapetype[4] = NONE;
   }

   public String getName() {
      return this.spr_u201D_;
   }

   private GradientShapeType(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
