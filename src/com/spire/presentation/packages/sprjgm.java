package com.spire.presentation.packages;

public class sprjgm extends sprqqe {
   public sprhhm spr_u203C_;
   public spraem spr_u201D_;
   public sprxfm spr_u2031_;

   @Override
   public String toString() {
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014n#s\"n2r$n?i\u0000h9i$=p\\"));
      stringbuffer.append(s);
      if (this.spr_u203C_ != null) {
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(stringbuffer, s, sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("n y=x h<~ e'Z&c'~"), this.spr_u203C_.toString());
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(stringbuffer, s, sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("u5f#h>t"), this.spr_u2031_.toString());
      }

      if (this.spr_u201D_ != null) {
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(stringbuffer, s, sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u001bF\u0000y:\u007f,x"), this.spr_u201D_.toString());
      }

      stringbuffer.append("]");
      stringbuffer.append(s);
      return stringbuffer.toString();
   }

   public sprjgm(sprhhm sprhhm, sprxfm sprxfm, spraem spraem) {
      this.spr_u203C_ = sprhhm;
      this.spr_u2031_ = sprxfm;
      this.spr_u201D_ = spraem;
   }

   public spraem spr_u215F__u21A0_/* $VF was: spr⅟↠ */() {
      return this.spr_u201D_;
   }

   public sprjgm(sprszm sprszm) {
      super();
      int j = 0;

      for (int i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = ++i) {
         sprnvm sprnvm;
         switch ((sprnvm = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i))).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
            case 0:

               this.spr_u203C_ = sprhhm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, true);
               break;
            case 1:
               this.spr_u2031_ = new sprxfm(sprgbf.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false));
               break;
            case 2:
               this.spr_u201D_ = spraem.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
               break;
            default:
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005i;i?p>'$f7'5i3h%i$b\"b4'9ipt$u%d$r\"bj'"))
                     .append(sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */())
                     .toString()
               );
         }
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(0, this.spr_u203C_));
      }

      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, this.spr_u2031_));
      }

      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 2, this.spr_u201D_));
      }

      return new sprcen(sprrvm);
   }

   public static sprjgm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public sprxfm spr_u2526__u2030_/* $VF was: spr┦‰ */() {
      return this.spr_u2031_;
   }

   public sprhhm spr_u3181__u21A0_/* $VF was: sprㆁ↠ */() {
      return this.spr_u203C_;
   }

   public static sprjgm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprjgm) {
         return (sprjgm)object;
      } else if (object instanceof sprszm) {
         return new sprjgm((sprszm)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("C'|(f niN y=x h<~ e'Z&c'~s*")).append(object.getClass().getName()).toString()
         );
      }
   }

   private void spr_u2046__u21AE_(StringBuffer arg0, String arg1, String arg2, String arg3) {
      String var5 = "    ";
      arg0.append(var5);
      arg0.append(arg2);
      arg0.append(":");
      arg0.append(arg1);
      arg0.append(var5);
      arg0.append(var5);
      arg0.append(arg3);
      arg0.append(arg1);
   }
}
