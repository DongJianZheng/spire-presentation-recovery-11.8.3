package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprern;
import com.spire.presentation.packages.sprrfi;

public enum BlackWhiteMode {
   NONE(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("[}{w"), (byte)-1),
   COLOR("Color", (byte)0),
   AUTO(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0011T\u000b"), (byte)1),
   GRAY(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0016A\u001d"), (byte)2),
   LIGHT_GRAY(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\rG\fT;g\u0016A\u001d"), (byte)3),
   INVERSE_GRAY(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\nV\u0001R\u0017E;g\u0016A\u001d"), (byte)4),
   GRAY_WHITE(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0016A\u001d\u007f3H\rT\u0001"), (byte)5),
   BLACK_GRAY(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\bA\u0007K;g\u0016A\u001d"), (byte)6),
   BLACK_WHITE(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("&L\u0005C\u000f\u007f3H\rT\u0001"), (byte)7),
   BLACK(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("&L\u0005C\u000f"), (byte)8),
   WHITE(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("3H\rT\u0001"), (byte)9),
   HIDDEN("Hidden", (byte)10);

   private String spr_u201D_;
   private byte spr_u2031_;

   public byte getValue() {
      return this.spr_u2031_;
   }

   static {
      BlackWhiteMode[] ablackwhitemode = new BlackWhiteMode[12];
      boolean flag = true;
      ablackwhitemode[0] = NONE;
      ablackwhitemode[1] = COLOR;
      ablackwhitemode[2] = AUTO;
      ablackwhitemode[3] = GRAY;
      ablackwhitemode[4] = LIGHT_GRAY;
      ablackwhitemode[5] = INVERSE_GRAY;
      ablackwhitemode[6] = GRAY_WHITE;
      ablackwhitemode[7] = BLACK_GRAY;
      ablackwhitemode[8] = BLACK_WHITE;
      ablackwhitemode[9] = BLACK;
      ablackwhitemode[10] = WHITE;
      ablackwhitemode[11] = HIDDEN;
   }

   public String getName() {
      return this.spr_u201D_;
   }

   public static BlackWhiteMode getBlackWhiteModeFromValue(int i) {
      BlackWhiteMode[] ablackwhitemode = values();

      int a;
      for (int k = a = 0; k < ablackwhitemode.length; k = ++a) {
         if (i == ablackwhitemode[a].getValue()) {
            return ablackwhitemode[a];
         }
      }

      throw new sprdmia(sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u000b\u0000\fA\u0012EDT\fI\u0017\u0000\u0017T\u0016I\nG%L\rG\nM\u0001N\u0010"));
   }

   private BlackWhiteMode(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
