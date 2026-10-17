package com.spire.presentation.packages;

@sprrsa
public class sprbzia extends sprwdda {
   private String spr_u2031_;

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u2031_;
   }

   public sprbzia(String s) {
      super(s);
   }

   public sprbzia(String s, String s1) {
      super(s);
      this.spr_u2031_ = s1;
   }

   @Override
   public String toString() {
      sprghha sprghhax;
      sprghha sprghhax__local23_15 = sprghhax = new sprghha("com.spire.presentation.packages.sprbzia");
      String s = sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000~AnG");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.getMessage();
      sprghhax__local23_15.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      if (this.spr_u2031_ != null) {
         s = sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */(";Y;\u0018+\u001e");
         aobject = new Object[1];
         flag = true;
         aobject[0] = this.spr_u2031_;
         sprghhax__local23_15.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      }

      if (this.getCause() != null) {
         s = sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u0017s\u0017s\u0004~AnG");
         aobject = new Object[1];
         flag = true;
         aobject[0] = this.getCause().getMessage();
         sprghhax__local23_15.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      }

      if (this.getStackTrace() != null) {
         StackTraceElement[] astacktraceelement;
         int i = (astacktraceelement = this.getStackTrace()).length;

         int j;
         for (int k = j = 0; k < i; k = j) {
            StackTraceElement stacktraceelement = astacktraceelement[j];
            sprghhax__local23_15.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2026_);
            j++;
            sprghhax__local23_15.spr_u253F__u2523_/* $VF was: spr┿┣ */(stacktraceelement.toString());
         }
      }

      return sprghhax__local23_15.toString();
   }

   public sprbzia() {
      super(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\fn\u000f\u007fCu\foCw\fz\u0007;\u0017s\u0006;\u0010k\u0006x\n}\n~\u0007;\u0005r\u000f~M"));
   }

   public sprbzia(String s, String s1, Throwable throwable) {
      super(s, throwable);
      this.spr_u2031_ = s1;
   }

   public sprbzia(String s, Throwable throwable) {
      super(s, throwable);
   }
}
