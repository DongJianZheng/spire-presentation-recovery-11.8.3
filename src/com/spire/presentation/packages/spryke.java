package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfSecurity;

public class spryke extends sprkra {
   public sprtae spr_u203C_;
   public sprbae spr_u201D_;
   public spryee spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(0, this.spr_u203C_));
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u201D_));
      }

      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 2, this.spr_u2031_));
      }

      return new sprpse(sprlre);
   }

   @Override
   public String toString() {
      String s = System.getProperty(PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u001e\t\u0012I\u0004\u0002\u0007\u0006\u0005\u0006\u0003\b\u0005"));
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013F$[%F5Z#F8A\u0007@>A#\u0015wt"));
      stringbuffer.append(s);
      if (this.spr_u203C_ != null) {
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(
            stringbuffer,
            s,
            PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u000e\u0004\u0013\u0005\u000e\u0015\u0012\u0003\u000e\u0018\t'\b\u001e\t\u0003"),
            this.spr_u203C_.toString()
         );
      }

      if (this.spr_u201D_ != null) {
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(stringbuffer, s, sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("]2N$@9\\"), this.spr_u201D_.toString());
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(stringbuffer, s, PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00145;.\u0004\u0014\u0002\u0002\u0005"), this.spr_u2031_.toString());
      }

      stringbuffer.append("]");
      stringbuffer.append(s);
      return stringbuffer.toString();
   }

   public static spryke spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof spryke) {
         return (spryke)object;
      } else if (object instanceof sprbne) {
         return new spryke((sprbne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("f9Y6C>Kwk>\\#]>M\"[>@9\u007f8F9[m\u000f"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public spryke(sprtae sprtae, sprbae sprbae, spryee spryee) {
      this.spr_u203C_ = sprtae;
      this.spr_u201D_ = sprbae;
      this.spr_u2031_ = spryee;
   }

   public spryee spr_u215F__u21A0_/* $VF was: spr⅟↠ */() {
      return this.spr_u2031_;
   }

   public static spryke spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprbae spr_u2526__u2030_/* $VF was: spr┦‰ */() {
      return this.spr_u201D_;
   }

   public spryke(sprbne sprbne) {
      super();
      int j = 0;

      for (int i = 0; j != sprbne.spr_u2339_/* $VF was: spr⌹ */(); j = ++i) {
         spryte spryte;
         switch ((spryte = com.spire.presentation.packages.spryte.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i))).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
            case 0:

               this.spr_u203C_ = sprtae.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, true);
               break;
            case 1:
               this.spr_u201D_ = new sprbae(sprmra.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false));
               break;
            case 2:
               this.spr_u2031_ = spryee.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
         }
      }
   }

   public sprtae spr_u3181__u21A0_/* $VF was: sprㆁ↠ */() {
      return this.spr_u203C_;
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
