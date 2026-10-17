package com.spire.presentation.packages;

public class sprnpia {
   private int spr_u203C_;
   private sprdyia spr_u201D_;
   private sprdyia spr_u2031_;

      public sprnpia(com.spire.presentation.packages.sprdyia arg0, int arg1) {
      super();
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("group")));
         throw recoveredValue2;
      }
      if (arg1 < 0) {
         com.spire.presentation.packages.sprawja recoveredValue6 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprlny.spr_u2156__u201C_((java.lang.String)((")\u00014\n2\t!\f%&.\u000b%\u0017"))))));
         throw recoveredValue6;
      } else {
         if (!(arg1 <= 16777215)) {
            com.spire.presentation.packages.sprawja recoveredValue10 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprlny.spr_u2156__u201C_((java.lang.String)((")\u00014\n2\t!\f%&.\u000b%\u0017"))))));
            throw recoveredValue10;
         }
         this.spr_u201D_ = arg0;
         this.spr_u203C_ = arg1;
         return;
      }
   }


   public void spr_u222E__u2247__uFEFF__u2014_/* $VF was: spr∮≇﻿— */(sprdyia sprdyia) {
      this.spr_u201D_ = sprdyia;
   }

      public sprnpia(com.spire.presentation.packages.sprdyia arg0, com.spire.presentation.packages.sprdyia arg1) {
      super();
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("group")));
         throw recoveredValue2;
      }
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue6 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprnlaa.spr_u2156__u201C_((java.lang.String)(("~\u0004z\tg"))))));
         throw recoveredValue6;
      }
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }


   public int spr_u2505__u224C__uFEFF__u2014_/* $VF was: spr┅≌﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u2155__u224C__uFEFF__u2014_/* $VF was: spr⅕≌﻿— */(int i) {
      if (i >= 0 && i <= 16777215) {
         this.spr_u203C_ = i;
         this.spr_u2031_ = null;
      } else {
         throw new sprawja("value");
      }
   }

   public sprdyia spr_u00A9__u2122_/* $VF was: spr©™ */() {
      return this.spr_u2031_;
   }

   public sprdyia spr_u2555__u201C_/* $VF was: spr╕“ */() {
      return this.spr_u201D_;
   }

   public void spr_u253B__u224C__uFEFF__u2014_/* $VF was: spr┻≌﻿— */(sprdyia sprdyia) {
      this.spr_u2031_ = sprdyia;
      this.spr_u203C_ = 0;
   }

      public sprnpia(com.spire.presentation.packages.sprdyia arg0) {
      com.spire.presentation.packages.sprdyia recoveredValue0 = com.spire.presentation.packages.sprdyia.spr_u2031_;
      this((com.spire.presentation.packages.sprdyia)(arg0), (com.spire.presentation.packages.sprdyia)(recoveredValue0));
      return;
   }

}
