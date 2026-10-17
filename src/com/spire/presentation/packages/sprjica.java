package com.spire.presentation.packages;

public enum sprjica {
   spr_u2026_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b\\#q\u000bv\u0014"), (byte)0),
   spr_u2018_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*l;P\u0001o\u0001`\u0010"), (byte)1),
   spr_u2021_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*l;Q\u000bw\u0005w\u0001"), (byte)2),
   spr_u201D_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b\\'k\u0005m\u0003f;B\u0017s\u0001`\u0010"), (byte)3),
   spr_u00A7_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*l;N\u000bu\u0001"), (byte)4),
   spr_u2020_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*l;Q\u0001p\ry\u0001"), (byte)5),
   spr_u00A9_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b\\!g\rw;S\u000bj\nw\u0017"), (byte)6),
   spr_u201C_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*l;B\u0000i\u0011p\u0010\\,b\ng\bf\u0017"), (byte)7),
   spr_u00B6_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b\\'k\u0005m\u0003f;B\u0016q\u000bt\ff\u0005g\u0017"), (byte)8),
   spr_u00AE_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b\\'k\u0005m\u0003f;P\fb\u0014f;W\u001ds\u0001"), (byte)9),
   spr_u203B_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b\\!g\rw;W\u0001{\u0010"), (byte)10),
   spr_u2122_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*l;@\u0016l\u0014"), (byte)11),
   spr_u2019_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b\\1m\u0003q\u000bv\u0014"), (byte)12),
   spr_u203C_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b\\ q\ro\bg\u000bt\n"), (byte)13),
   spr_uFE3B_(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!m\u0000\\2b\bv\u0001"), (byte)14);

   private byte spr_u2046_;
   private String spr_u2031_;

   public static sprjica spr_u322C__u20DD__u2156_/* $VF was: spr㈬⃝⅖ */(int i) {
      sprjica[] asprjica = values();

      int a;
      for (int k = a = 0; k < asprjica.length; k = ++a) {
         if (i == asprjica[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprjica[a];
         }
      }

      throw new sprdmia(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u000b#\fb\u0012fDw\fj\u0017#\u0017z\ta\u000bo\u000bd\u001dW\u001ds\u0001"));
   }

   static {
      sprjica[] asprjica = new sprjica[15];
      boolean flag = true;
      asprjica[0] = spr_u2026_;
      asprjica[1] = spr_u2018_;
      asprjica[2] = spr_u2021_;
      asprjica[3] = spr_u201D_;
      asprjica[4] = spr_u00A7_;
      asprjica[5] = spr_u2020_;
      asprjica[6] = spr_u00A9_;
      asprjica[7] = spr_u201C_;
      asprjica[8] = spr_u00B6_;
      asprjica[9] = spr_u00AE_;
      asprjica[10] = spr_u203B_;
      asprjica[11] = spr_u2122_;
      asprjica[12] = spr_u2019_;
      asprjica[13] = spr_u203C_;
      asprjica[14] = spr_uFE3B_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2046_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   private sprjica(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u2046_ = (byte)value;
   }
}
