package com.spire.presentation.packages;

public abstract class sprcxda implements sprxt {
   public int spr_u201D_;
   public sprfuha[] spr_u2031_;

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(false);
   }

   public abstract String spr_u25D0__u215B_/* $VF was: spr◐⅛ */();

   public abstract String spr_u2518__u203B_/* $VF was: spr┘※ */();

   public int spr_u251B__u2022_/* $VF was: spr┛• */() {
      return this.spr_u201D_;
   }

   @Override
   public String toString() {
      String s = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this)
         .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
         .substring(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().lastIndexOf(46) + 1);
      return new StringBuilder().insert(0, "System.Security.Cryptography.").append(s).toString();
   }

   public static sprcxda spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return (sprcxda)sprheia.spr_u224C__u222D__uFEFF__u2014_/* $VF was: spr≌∭﻿— */(s);
   }

   public abstract void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean flag);

   public abstract String spr_u2122__u215F_/* $VF was: spr™⅟ */(boolean flag);

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   public abstract void spr_u2517__u215E_/* $VF was: spr┗⅞ */(String s);

   public static sprcxda spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return spr_u252D__u215B_/* $VF was: spr┭⅛ */("System.Security.Cryptography.AsymmetricAlgorithm");
   }

   public static byte[] spr_u2578__u215E_/* $VF was: spr╸⅞ */(String s, String s1) {
      String s2 = new StringBuilder().insert(0, "<").append(s1).append(">").toString();
      int i;
      if ((i = s.indexOf(s2)) == -1) {
         return null;
      } else {
         String s3 = new StringBuilder().insert(0, sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e<")).append(s1).append(">").toString();
         int j;
         if ((j = s.indexOf(s3)) != -1 && j > i) {
            i += s2.length();
            return sprpkja.spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(s.substring(i, i + (j - i)));
         } else {
            return null;
         }
      }
   }

   public sprfuha[] spr_u2533__u215E_/* $VF was: spr┳⅞ */() {
      return this.spr_u2031_;
   }

   public void spr_u2339__u215F_/* $VF was: spr⌹⅟ */(int i) {
      if (!sprfuha.spr_u2538__u222E__uFEFF__u2014_/* $VF was: spr┸∮﻿— */(this.spr_u2031_, i)) {
         throw new sprlcia(
            sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(
               sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "'V\u0015\u0013\u001fZ\u0016VL]\u0003GL@\u0019C\u001c\\\u001eG\tWLQ\u0015\u0013\r_\u000b\\\u001eZ\u0018[\u0001\u001d"
               )
            )
         );
      }

      this.spr_u201D_ = i;
   }
}
