package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprxcja;
import com.spire.presentation.packages.sprzna;

public enum TextUnderlineType {
   NONE(sprzna.spr_u2156__u201C_/* $VF was: spr⅖“ */("Efel"), (byte)0),
   WORDS("Words", (byte)1),
   SINGLE(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("R#o-m/"), (byte)2),
   DOUBLE(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("E%t(m/"), (byte)3),
   HEAVY(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002d+w3"), (byte)4),
   DOTTED(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("E%u>d."), (byte)5),
   HEAVY_DOTTED(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("I/`<x\u0015E%u>d."), (byte)6),
   DASHED(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("E+r\"d."), (byte)7),
   HEAVY_DASHED(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("I/`<x\u0015E+r\"d."), (byte)8),
   LONG_DASHED(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006n$f\u0015E+r\"d."), (byte)9),
   HEAVY_LONG_DASHED(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002d+w3^\u0006n$f\u0015E+r\"d."), (byte)10),
   DOT_DASH(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("E%u\u0015E+r\""), (byte)11),
   HEAVY_DOT_DASH(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("I/`<x\u0015E%u\u0015E+r\""), (byte)12),
   DOT_DOT_DASH(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("E%u\u0015E%u\u0015E+r\""), (byte)13),
   HEAVY_DOT_DOT_DASH(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("I/`<x\u0015E%u\u0015E%u\u0015E+r\""), (byte)14),
   WAVY(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("V+w3"), (byte)15),
   HEAVY_WAVY(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("I/`<x\u0015V+w3"), (byte)16),
   DOUBLE_WAVY(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000en?c&d\u0015V+w3"), (byte)17),
   UN_DEFINED(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("T$^\u000ed,h$d."), (byte)-1);

   private String spr_u203C_;
   private byte spr_u201D_;

   public static TextUnderlineType getTextUnderlineTypeFromValue(long i) {
      TextUnderlineType[] atextunderlinetype = values();

      int a;
      for (int k = a = 0; k < atextunderlinetype.length; k = ++a) {
         if (i == atextunderlinetype[a].getValue()) {
            return atextunderlinetype[a];
         }
      }

      throw new sprdmia(sprzna.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ef+aj\u007fn)\u007fabz+z\u007f{bglHg`lgfle}"));
   }

   public byte getValue() {
      return this.spr_u201D_;
   }

   public String getName() {
      return this.spr_u203C_;
   }

   static {
      TextUnderlineType[] atextunderlinetype = new TextUnderlineType[19];
      boolean flag = true;
      atextunderlinetype[0] = NONE;
      atextunderlinetype[1] = WORDS;
      atextunderlinetype[2] = SINGLE;
      atextunderlinetype[3] = DOUBLE;
      atextunderlinetype[4] = HEAVY;
      atextunderlinetype[5] = DOTTED;
      atextunderlinetype[6] = HEAVY_DOTTED;
      atextunderlinetype[7] = DASHED;
      atextunderlinetype[8] = HEAVY_DASHED;
      atextunderlinetype[9] = LONG_DASHED;
      atextunderlinetype[10] = HEAVY_LONG_DASHED;
      atextunderlinetype[11] = DOT_DASH;
      atextunderlinetype[12] = HEAVY_DOT_DASH;
      atextunderlinetype[13] = DOT_DOT_DASH;
      atextunderlinetype[14] = HEAVY_DOT_DOT_DASH;
      atextunderlinetype[15] = WAVY;
      atextunderlinetype[16] = HEAVY_WAVY;
      atextunderlinetype[17] = DOUBLE_WAVY;
      atextunderlinetype[18] = UN_DEFINED;
   }

   private TextUnderlineType(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
