package com.spire.presentation.packages;

public final class sprbtha {
   private spravha spr_u203C_;
   private byte[] spr_u201D_;
   private static final sprusca spr_u2031_;

   public sprbtha(byte[] abyte) {
      this(new spravha("1.2.840.113549.1.7.1"), abyte);
   }

   public sprbtha(spravha spravha, byte[] abyte) {
      if (spravha == null) {
         throw new sprkyja(sprjzh.spr_u2156__u201C_/* $VF was: spr⅖“ */("X#S"));
      }

      if (abyte == null) {
         throw new sprkyja("content");
      }

      this.spr_u203C_ = spravha;
      this.spr_u201D_ = abyte;
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "1.2.840.113549.1.7.1";
      astring[1] = "1.2.840.113549.1.7.2";
      astring[2] = "1.2.840.113549.1.7.3";
      astring[3] = "1.2.840.113549.1.7.5";
      astring[4] = "1.2.840.113549.1.7.6";
      spr_u2031_ = new sprusca(astring);
   }

   public byte[] spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return (byte[])this.spr_u201D_.clone();
   }

   public spravha spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u203C_;
   }

   public static spravha spr_u21C7__u3027_/* $VF was: spr⇇〧 */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("algorithm");
      }

      try {
         sprbrda sprbrda = new sprbrda(abyte);
         switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprbrda.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */())) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
               return new spravha(sprbrda.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */());
            default:
               String s = sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u001ac[F(IJ'V'\u0012i\rf\u0017n\u001f'4N?'\\|Kz\\");
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = sprbrda.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */();
               throw new sprlcia(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }
      } catch (RuntimeException runtimeexception) {
         throw new sprlcia(sprjzh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bV.\u0017\u000bd\u0004\u0006j\u001aj^$A+[#SjD>E?T>B8R"), runtimeexception);
      }
   }
}
