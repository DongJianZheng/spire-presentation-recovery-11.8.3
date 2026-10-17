package com.spire.presentation.packages;

@sprrsa
public class spreeja extends sprwdda {
   private String spr_u2031_;

   @Override
   public String getMessage() {
      if (super.getMessage() == null && this.spr_u2031_ != null) {
         sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */();
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = sprojn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018,./?c5,/c7,:'{%2/>c41{\"(0>.9/\"c|8k>|c41{,5&{,=");
         astring[1] = sprery.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rQYK\r\\HHHVI]C[D]^\u0016\rlE]\rKTKY]@\u0018NYCVBL\r^DVI\u0018YPH");
         astring[2] = sprojn.spr_u2156__u201C_/* $VF was: spr⅖“ */("c=*7&{0+&8*=*>'u");
         String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         Object[] aobject = new Object[1];
         boolean flag1 = true;
         aobject[0] = this.spr_u2031_;
         return sprraia.spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */(sprvfja, s, aobject);
      } else {
         return super.getMessage();
      }
   }

   public spreeja(String s, String s1) {
      super(s);
      this.spr_u2031_ = s1;
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u2031_;
   }

   public spreeja() {
      super(sprery.spr_u2156__u201C_/* $VF was: spr⅖“ */("mCYOTH\u0018YW\r^DVI\u0018YPH\u0018^HH[D^D]I\u0018KQA]\u0003"));
   }

   @Override
   public String toString() {
      sprghha sprghhax;
      sprghha sprghhax__local42_15 = sprghhax = new sprghha("com.spire.presentation.packages.spreeja");
      String s = sprojn.spr_u2156__u201C_/* $VF was: spr⅖“ */("ac s&");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.getMessage();
      sprghhax__local42_15.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      if (this.spr_u2031_ != null && this.spr_u2031_.length() > 0) {
         sprghhax__local42_15.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2026_);
         s = sprery.spr_u2156__u201C_/* $VF was: spr⅖“ */("~DTH\u0018CY@]\u0017\u0018\nC\u001dE\n");
         aobject = new Object[1];
         flag = true;
         aobject[0] = this.spr_u2031_;
         sprghhax__local42_15.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      }

      if (this.getCause() != null) {
         s = sprojn.spr_u2156__u201C_/* $VF was: spr⅖“ */("{nvnec s&");
         aobject = new Object[1];
         flag = true;
         aobject[0] = this.getCause().getMessage();
         sprghhax__local42_15.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      }

      if (this.getStackTrace() != null) {
         StackTraceElement[] astacktraceelement;
         int i = (astacktraceelement = this.getStackTrace()).length;

         int j;
         for (int k = j = 0; k < i; k = j) {
            StackTraceElement stacktraceelement = astacktraceelement[j];
            sprghhax__local42_15.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2026_);
            j++;
            sprghhax__local42_15.spr_u253F__u2523_/* $VF was: spr┿┣ */(stacktraceelement.toString());
         }
      }

      return sprghhax__local42_15.toString();
   }

   public spreeja(String s, Throwable throwable) {
      super(s, throwable);
   }

   public spreeja(String s, String s1, Throwable throwable) {
      super(s, throwable);
      this.spr_u2031_ = s1;
   }

   public spreeja(String s) {
      super(s);
   }
}
