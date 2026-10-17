package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spridr;
import com.spire.presentation.packages.spruuy;

public enum TextCapType {
   UN_DEFINED(spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001c:6\u0000\u0014\f\u001c\u0000\u0016"), (byte)-1),
   NONE(spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u001d\u000b\u0017"), (byte)0),
   SMALL(spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\b\u0013\t\u001e"), (byte)1),
   ALL(spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\t\u001e"), (byte)2);

   private byte spr_u203C_;
   private String spr_u201D_;

   static {
      TextCapType[] atextcaptype = new TextCapType[4];
      boolean flag = true;
      atextcaptype[0] = UN_DEFINED;
      atextcaptype[1] = NONE;
      atextcaptype[2] = SMALL;
      atextcaptype[3] = ALL;
   }

   public static TextCapType getTextCapTypeFromValue(long i) {
      TextCapType[] atextcaptype = values();

      int a;
      for (int k = a = 0; k < atextcaptype.length; k = ++a) {
         if (i == atextcaptype[a].getValue()) {
            return atextcaptype[a];
         }
      }

      throw new sprdmia(spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("$+J,\u000b2\u000fd\u001e,\u00037J7\u001e6\u0003*\r\u0005\u0006-\r*\u0007!\u00040"));
   }

   public String getName() {
      return this.spr_u201D_;
   }

   public byte getValue() {
      return this.spr_u203C_;
   }

   private TextCapType(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
