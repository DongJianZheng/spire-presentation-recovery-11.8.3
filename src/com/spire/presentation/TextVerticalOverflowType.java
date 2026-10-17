package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprdrda;
import com.spire.presentation.packages.sprvlh;

public enum TextVerticalOverflowType {
   NONE(sprvlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zvz|"), (byte)-1),
   OVERFLOW(sprvlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("[oqkru{n"), (byte)0),
   ELLIPSIS(sprvlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Quxpdj}j"), (byte)1),
   CLIP(sprvlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wu}i"), (byte)2);

   private byte spr_u203C_;
   private String spr_u201D_;

   static {
      TextVerticalOverflowType[] atextverticaloverflowtype = new TextVerticalOverflowType[4];
      boolean flag = true;
      atextverticaloverflowtype[0] = NONE;
      atextverticaloverflowtype[1] = OVERFLOW;
      atextverticaloverflowtype[2] = ELLIPSIS;
      atextverticaloverflowtype[3] = CLIP;
   }

   public static TextVerticalOverflowType getTextVerticalOverflowTypeFromValue(long i) {
      TextVerticalOverflowType[] atextverticaloverflowtype = values();

      int a;
      for (int k = a = 0; k < atextverticaloverflowtype.length; k = ++a) {
         if (i == atextverticaloverflowtype[a].getValue()) {
            return atextverticaloverflowtype[a];
         }
      }

      throw new sprdmia(sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'|I{\be\f3\u001d{\u0000`I`\u0010~\u000b|\u0005|\u000ej=j\u0019v"));
   }

   public String getName() {
      return this.spr_u201D_;
   }

   public byte getValue() {
      return this.spr_u203C_;
   }

   private TextVerticalOverflowType(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
