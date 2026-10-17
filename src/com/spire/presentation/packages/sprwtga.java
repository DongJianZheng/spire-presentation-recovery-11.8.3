package com.spire.presentation.packages;

public class sprwtga extends sprlvq {
   private String spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_ = "UTF-8";

   @Override
   public String spr_u201D__u253B_/* $VF was: spr”┻ */() {
      return this.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public int spr_u2586__u2122_/* $VF was: spr▆™ */() {
      return 17;
   }

   public String spr_u2504__u203C__uFEFF__u2014_/* $VF was: spr┄‼﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public String spr_u25A7__u253B_/* $VF was: spr▧┻ */() {
      return "xml";
   }

   @Override
   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) {
      this.spr_u2500__u06E9__uFEFF__u2014_/* $VF was: spr─۩﻿— */(s);
   }

   public String spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }

   public sprwtga(String s, String s1, String s2, sprywq sprywq) {
      super(sprywq);
      if (s1 == null) {
         s1 = "";
      }

      if (s2 == null) {
         s2 = "";
      }

      this.spr_u201D_ = s;
      this.spr_u2031_ = s1;
      this.spr_u203C_ = s2;
   }

   public String spr_u2122__u00AE_/* $VF was: spr™® */() {
      return this.spr_u2031_;
   }

   public void spr_u201D__u00A7_/* $VF was: spr”§ */(String s) {
      this.spr_u2031_ = s == null ? sprraia.spr_u201D_ : s;
   }

   @Override
   public void spr_u2589__u253A_/* $VF was: spr▉┺ */(sprnmga sprnmga) {
      sprnmga.spr_u2023__u2508_/* $VF was: spr‣┈ */("xml", this.spr_u2540_/* $VF was: spr╀ */());
   }

   @Override
   public void spr_u2556__u253B_/* $VF was: spr╖┻ */(sprnmga sprnmga) {
   }

   @Override
   public void spr_u2517__u253B_/* $VF was: spr┗┻ */(String s) {
      this.spr_u2500__u06E9__uFEFF__u2014_/* $VF was: spr─۩﻿— */(s);
   }

   @Override
   public String spr_u2540_/* $VF was: spr╀ */() {
      String s = "";
      String s1 = "";
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_, sprraia.spr_u201D_)) {
         String s4 = sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("NS\u0000U\u0001R\u0007X\t\u000bLM^KL");
         Object[] aobject2 = new Object[1];
         boolean flag2 = true;
         aobject2[0] = this.spr_u2031_;
         s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s4, aobject2);
      }

      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u203C_, sprraia.spr_u201D_)) {
         String s2 = sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("U4\u0001&\u001b#\u0014+\u001a)\u0010zW<E:W");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = this.spr_u203C_;
         s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
      }

      String s3 = sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018S\u001cE\u0007Y\u0000\u000bLM^KLM_K\u0015\u0004\u0013");
      Object[] aobject1 = new Object[3];
      boolean flag1 = true;
      aobject1[0] = this.spr_u201D_/* $VF was: spr” */();
      aobject1[1] = s;
      aobject1[2] = s1;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject1);
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "xml";
   }

   public void spr_u2503__u06E9__uFEFF__u2014_/* $VF was: spr┃۩﻿— */(String s) {
      if (s == null) {
         this.spr_u203C_ = sprraia.spr_u201D_;
      } else {
         s = s.toLowerCase();
         this.spr_u203C_ = !sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\"\u0006").equals(s) && !sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0001").equals(s) ? sprraia.spr_u201D_ : s;
      }
   }

   @Override
   public sprkgr spr_u2242__u253B_/* $VF was: spr≂┻ */(boolean i) {
      return new sprwtga(this.spr_u201D_/* $VF was: spr” */(), this.spr_u2122__u00AE_/* $VF was: spr™® */(), this.spr_u203C_, this.spr_u25D0__u253A_/* $VF was: spr◐┺ */());
   }

   private void spr_u2500__u06E9__uFEFF__u2014_(String arg0) {
      int var2;
      if ((var2 = this.spr_u2120__u252B_(arg0, 0)) + 7 <= arg0.length() && "version".equals(arg0.substring(var2, var2 + 7))) {
         var2 = this.spr_u2120__u252B_(arg0, var2 + 7);
         if (arg0.charAt(var2) != '=') {
            throw new spryyga(sprdtr.spr_u2156__u201C_("\u007f\u0000@\u000fZ\u0007RN\u0011\u0018S\u001cE\u0007Y\u0000\u0011NE\u001eS\r_\b_\rW\u001a_\u0001X@"));
         } else {
            ++var2;
            char var3;
            if ((var3 = arg0.charAt(var2 = this.spr_u2120__u252B_(arg0, var2))) != '"' && var3 != '\'') {
               throw new spryyga(sprsfy.spr_u2156__u201C_("\u000e\u001b1\u0014+\u001c#U`\u0003\"\u00074\u001c(\u001b`U4\u0005\"\u0016.\u0013.\u0016&\u0001.\u001a)["));
            } else {
               ++var2;
               if (arg0.indexOf(var3, var2) >= 0 && "1.0".equals(arg0.substring(var2, var2 + 3))) {
                  var2 += 4;
                  if (var2 != arg0.length()) {
                     if (!sprazga.spr_u2538__u215C_(arg0.charAt(var2))) {
                        throw new spryyga(sprsfy.spr_u2156__u201C_("\u000e\u001b1\u0014+\u001c#U\u001f8\u000bU#\u0010$\u0019&\u0007&\u0001.\u001a)["));
                     } else if ((var2 = this.spr_u2120__u252B_(arg0, var2 + 1)) != arg0.length()) {
                        if (arg0.length() > var2 + 8 && "encoding".equals(arg0.substring(var2, var2 + 8))) {
                           if (arg0.charAt(var2 = this.spr_u2120__u252B_(arg0, var2 + 8)) != '=') {
                              throw new spryyga(sprdtr.spr_u2156__u201C_("\u007f\u0000@\u000fZ\u0007RN\u0011\u0018S\u001cE\u0007Y\u0000\u0011NE\u001eS\r_\b_\rW\u001a_\u0001X@"));
                           }

                           ++var2;
                           if ((var3 = arg0.charAt(var2 = this.spr_u2120__u252B_(arg0, var2))) != '"' && var3 != '\'') {
                              throw new spryyga(sprsfy.spr_u2156__u201C_("<)\u0003&\u0019.\u0011gR\"\u001b$\u001a#\u001c)\u0012`U4\u0005\"\u0016.\u0013.\u0016&\u0001.\u001a)["));
                           }

                           int var4;
                           if ((var4 = arg0.indexOf(var3, var2 + 1)) < 0) {
                              throw new spryyga(sprdtr.spr_u2156__u201C_("'X\u0018W\u0002_\n\u0016IS\u0000U\u0001R\u0007X\t\u0011NE\u001eS\r_\b_\rW\u001a_\u0001X@"));
                           }

                           this.spr_u201D__u00A7_(sprraia.spr_u2247__u222B__uFEFF__u2014_(arg0, var2 + 1, var4 - var2 - 1));
                           if ((var2 = var4 + 1) == arg0.length()) {
                              return;
                           }

                           if (!sprazga.spr_u2538__u215C_(arg0.charAt(var2))) {
                              throw new spryyga(sprsfy.spr_u2156__u201C_("\u000e\u001b1\u0014+\u001c#U\u001f8\u000bU#\u0010$\u0019&\u0007&\u0001.\u001a)["));
                           }

                           var2 = this.spr_u2120__u252B_(arg0, var2 + 1);
                        }

                        if (arg0.length() > var2 + 10 && sprdtr.spr_u2156__u201C_("E\u001aW\u0000R\u000fZ\u0001X\u000b").equals(arg0.substring(var2, var2 + 10))) {
                           if (arg0.charAt(var2 = this.spr_u2120__u252B_(arg0, var2 + 10)) != '=') {
                              throw new spryyga(sprsfy.spr_u2156__u201C_("\u000e\u001b1\u0014+\u001c#U`\u0003\"\u00074\u001c(\u001b`U4\u0005\"\u0016.\u0013.\u0016&\u0001.\u001a)["));
                           }

                           ++var2;
                           if ((var3 = arg0.charAt(var2 = this.spr_u2120__u252B_(arg0, var2))) != '"' && var3 != '\'') {
                              throw new spryyga(sprdtr.spr_u2156__u201C_("'X\u0018W\u0002_\n\u0016IE\u001aW\u0000R\u000fZ\u0001X\u000b\u0011NE\u001eS\r_\b_\rW\u001a_\u0001X@"));
                           }

                           int var21;
                           if ((var21 = arg0.indexOf(var3, var2 + 1)) < 0) {
                              throw new spryyga(sprsfy.spr_u2156__u201C_("<)\u0003&\u0019.\u0011gR4\u0001&\u001b#\u0014+\u001a)\u0010`U4\u0005\"\u0016.\u0013.\u0016&\u0001.\u001a)["));
                           }

                           String var5 = sprraia.spr_u2247__u222B__uFEFF__u2014_(arg0, var2 + 1, var21 - var2 - 1);
                           if (!sprdtr.spr_u2156__u201C_("\u0017S\u001d").equals(var5) && !sprsfy.spr_u2156__u201C_(")\u001a").equals(var5)) {
                              throw new spryyga(sprdtr.spr_u2156__u201C_("'X\u0018W\u0002_\n\u0016\u001dB\u000fX\nW\u0002Y\u0000SNE\u001eS\r_\b_\rW\u001a_\u0001X@"));
                           }

                           this.spr_u2503__u06E9__uFEFF__u2014_(var5);
                           var2 = this.spr_u2120__u252B_(arg0, var21 + 1);
                        }

                        if (var2 != arg0.length()) {
                           throw new spryyga(sprsfy.spr_u2156__u201C_("\u000e\u001b1\u0014+\u001c#U\u001f8\u000bU#\u0010$\u0019&\u0007&\u0001.\u001a)["));
                        }
                     }
                  }
               } else {
                  throw new spryyga(sprdtr.spr_u2156__u201C_("\u007f\u0000@\u000fZ\u0007RN\u0011\u0018S\u001cE\u0007Y\u0000\u0011NE\u001eS\r_\b_\rW\u001a_\u0001X@"));
               }
            }
         }
      } else {
         throw new spryyga(sprsfy.spr_u2156__u201C_("\n\u001c4\u0006.\u001b U`\u0003\"\u00074\u001c(\u001b`U4\u0005\"\u0016.\u0013.\u0016&\u0001.\u001a)["));
      }
   }

   private int spr_u2120__u252B_(String arg0, int arg1) {
      for(int var10000 = arg1; var10000 < arg0.length() && sprazga.spr_u2538__u215C_(arg0.charAt(arg1)); var10000 = arg1) {
         ++arg1;
      }

      return arg1;
   }
}
