package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhjea;
import com.spire.presentation.packages.sprndo;

public enum RectangleAlignment {
   NONE(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(" .\u0000$"), (byte)-1),
   TOP_LEFT(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(":.\u001e\u001e\"$\b5"), (byte)0),
   TOP("Top", (byte)1),
   TOP_RIGHT(sprndo.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\tQ9s\u000fF\u000eU"), (byte)2),
   LEFT("Left", (byte)3),
   CENTER(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("-$\u00005\u000b3"), (byte)4),
   RIGHT("Right", (byte)5),
   BOTTOM_LEFT(sprndo.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\tU\u0012N\u000b~*D\u0000U"), (byte)6),
   BOTTOM("Bottom", (byte)7),
   BOTTOM_RIGHT(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(",.\u001a5\u0001,1\u0013\u0007&\u00065"), (byte)8);

   private String spr_u203C_;
   private byte spr_u201D_;

   public byte getValue() {
      return this.spr_u201D_;
   }

   public static RectangleAlignment getRectangleAlignmentFromValue(long i) {
      RectangleAlignment[] arectanglealignment = values();

      int a;
      for (int k = a = 0; k < arectanglealignment.length; k = ++a) {
         if (i == arectanglealignment[a].getValue()) {
            return arectanglealignment[a];
         }
      }

      throw new sprdmia(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(" .N)\u000f7\u000ba\u001a)\u00072N2\u0017,\f.\u0002.\t8:8\u001e$"));
   }

   public String getName() {
      return this.spr_u203C_;
   }

   static {
      RectangleAlignment[] arectanglealignment = new RectangleAlignment[10];
      boolean flag = true;
      arectanglealignment[0] = NONE;
      arectanglealignment[1] = TOP_LEFT;
      arectanglealignment[2] = TOP;
      arectanglealignment[3] = TOP_RIGHT;
      arectanglealignment[4] = LEFT;
      arectanglealignment[5] = CENTER;
      arectanglealignment[6] = RIGHT;
      arectanglealignment[7] = BOTTOM_LEFT;
      arectanglealignment[8] = BOTTOM;
      arectanglealignment[9] = BOTTOM_RIGHT;
   }

   private RectangleAlignment(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
