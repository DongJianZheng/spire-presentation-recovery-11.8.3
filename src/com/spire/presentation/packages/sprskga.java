package com.spire.presentation.packages;

public abstract class sprskga extends sprlvq {
   private String spr_u2031_;

   @Override
   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public void spr_u2514__u2030__uFEFF__u2014_/* $VF was: spr└‰﻿— */(int i, int j, String s) {
      if (i < 0 || i > this.spr_u2031_.length()) {
         throw new sprawja(
            "offset",
            sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*-\u0014,G:\u0002x\t7\tu\t=\u00009\u00131\u0011=G9\t<G5\u0012+\u0013x\t7\u0013x\u0005=G?\u0015=\u0006,\u0002*G,\u000f9\tx\u00130\u0002x\u000b=\t?\u00130G7\u0001x\u00130\u000e+G1\t+\u00139\t;\u0002v"
            )
         );
      }

      if (j < 0) {
         throw new sprawja("count", sprhxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("ybGc\u0014uQ7ZxZ:ZrSv@~Br\u001a"));
      }

      if (s == null) {
         throw new sprkyja(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0013*#9\u00139"), sprhxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("ybGc\u0014uQ7ZxZ:ZbX{\u001a"));
      }

      String s1 = this.spr_u2031_;
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(this.spr_u2031_, 0, i);
      astring[1] = s;
      String s2 = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
      if (i + j < this.spr_u2031_.length()) {
         s2 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s2, sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(this.spr_u2031_, i + j));
      }

      this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2339__u253B_/* $VF was: spr⌹┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s1, s2);
      this.spr_u2031_ = s2;
      this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2533__u253B_/* $VF was: spr┳┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s1, s2);
   }

   public void spr_u2242__u00B6__uFEFF__u2014_/* $VF was: spr≂¶﻿— */(String s) {
      String s1 = this.spr_u2031_;
      this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2339__u253B_/* $VF was: spr⌹┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s1, s);
      this.spr_u2031_ = s;
      this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2533__u253B_/* $VF was: spr┳┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s1, s);
   }

   public String spr_u224C__u2536_/* $VF was: spr≌┶ */(int i, int j) {
      return this.spr_u2031_.length() < i + j ? sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(this.spr_u2031_, i) : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(this.spr_u2031_, i, j);
   }

   public void spr_u2544__u2030__uFEFF__u2014_/* $VF was: spr╄‰﻿— */(int i, int j) {
      if (i < 0) {
         throw new sprawja(
            "offset",
            sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*-\u0014,G:\u0002x\t7\tu\t=\u00009\u00131\u0011=G9\t<G5\u0012+\u0013x\t7\u0013x\u0005=G?\u0015=\u0006,\u0002*G,\u000f9\tx\u00130\u0002x\u000b=\t?\u00130G7\u0001x\u00130\u000e+G1\t+\u00139\t;\u0002v"
            )
         );
      }

      int k = this.spr_u2031_.length() - i;
      if (i + j < this.spr_u2031_.length()) {
         k = j;
      }

      String s = this.spr_u2031_;
      String s1 = sprraia.spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(this.spr_u2031_, i, k);
      this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2339__u253B_/* $VF was: spr⌹┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s, s1);
      this.spr_u2031_ = s1;
      this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2533__u253B_/* $VF was: spr┳┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s, s1);
   }

   @Override
   public void spr_u2517__u253B_/* $VF was: spr┗┻ */(String s) {
      this.spr_u2242__u00B6__uFEFF__u2014_/* $VF was: spr≂¶﻿— */(s);
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.length() : 0;
   }

   @Override
   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) {
      this.spr_u2242__u00B6__uFEFF__u2014_/* $VF was: spr≂¶﻿— */(s);
   }

   public sprskga(String s, sprywq sprywq) {
      super(sprywq);
      if (s == null) {
         s = sprraia.spr_u201D_;
      }

      this.spr_u2031_ = s;
   }

   @Override
   public String spr_u201D__u253B_/* $VF was: spr”┻ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u25A8__u253B_/* $VF was: spr▨┻ */() {
      return 4;
   }

   public void spr_u2153__u203C__uFEFF__u2014_/* $VF was: spr⅓‼﻿— */(String s) {
      String s1 = this.spr_u2031_;
      String s2;
      String s3 = s2 = this.spr_u2031_ = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(this.spr_u2031_, s);
      this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2339__u253B_/* $VF was: spr⌹┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s1, s2);
      this.spr_u2031_ = s3;
      this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2533__u253B_/* $VF was: spr┳┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s1, s2);
   }

   public void spr_u2505__u2030__uFEFF__u2014_/* $VF was: spr┅‰﻿— */(int i, String s) {
      if (i >= 0 && i <= this.spr_u2031_.length()) {
         String s1 = this.spr_u2031_;
         String s2 = sprraia.spr_u2522__u222B__uFEFF__u2014_/* $VF was: spr┢∫﻿— */(this.spr_u2031_, i, s);
         this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2339__u253B_/* $VF was: spr⌹┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s1, s2);
         this.spr_u2031_ = s2;
         this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2533__u253B_/* $VF was: spr┳┻ */(this, this.spr_u00A9__u253B_/* $VF was: spr©┻ */(), s1, s2);
      } else {
         throw new sprawja(
            "offset",
            sprhxy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "ZAd@7Vr\u0014y[y\u0019yQpUc]aQ7UyP7YbGc\u0014y[c\u0014uQ7SeQv@rF7@\u007fUy\u0014c\\r\u0014{QySc\\7[q\u0014c\\~G7]yGcUyWr\u001a"
            )
         );
      }
   }

   public String spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }
}
