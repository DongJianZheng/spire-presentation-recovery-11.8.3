package com.spire.presentation.packages;

@sprtea
public class sprjwm extends sprjxm {
   private sprson spr_u2031_;

   public sprjwm(sprson sprson) {
      if (sprson == null) {
         throw new NullPointerException("image");
      }

      this.spr_u2031_ = sprson;
   }

   public sprjwm(sprvyo sprvyo) {
      this(sprvyo, null, false);
   }

   public sprjwm(spreen spreen) throws Exception {
      if (spreen == null) {
         throw new NullPointerException("stream");
      }

      sprvyo sprvyo;
      (sprvyo = spr_u258B__u2506_/* $VF was: spr▋┆ */(spreen)).spr_u2550__u251A_/* $VF was: spr═┚ */(spreen, 7);
      byte[] abyte1 = new byte[(int)(spreen.spr_u2031__u2013_/* $VF was: spr‱– */() & 4294967295L)];
      boolean flag = true;
      byte[] abyte = abyte1;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length);
      sprson sprson = new sprson(new sprsuja(0.0F, 0.0F), new sprphja(sprvyo.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvyo.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), abyte);
      this.spr_u2031_ = sprson;
   }

   public sprjwm(sprvyo sprvyo, spray spray, boolean i) {
      super(sprvyo, spray, (boolean)i);
      byte[] abyte;
      if (i || sprvyo.spr_u2328__u2509_/* $VF was: spr⌨┉ */() == 6) {
         sprpdja sprpdja = new sprpdja();

         try {
            sprvyo.spr_u2550__u251A_/* $VF was: spr═┚ */(sprpdja, 6);
            abyte = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
         } finally {
            if (sprpdja != null) {
               sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else if (sprvyo.spr_u2328__u2509_/* $VF was: spr⌨┉ */() == 5) {
         sprpdja sprpdjaxx = new sprpdja();

         try {
            sprvyo.spr_u2550__u251A_/* $VF was: spr═┚ */(sprpdjaxx, 5);
            abyte = sprpdjaxx.spr_u2584__u222B_/* $VF was: spr▄∫ */();
         } finally {
            if (sprpdjaxx != null) {
               sprpdjaxx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else {
         sprpdja sprpdjax = new sprpdja();

         try {
            sprvyo.spr_u2550__u251A_/* $VF was: spr═┚ */(sprpdjax, 6);
            abyte = sprpdjax.spr_u2584__u222B_/* $VF was: spr▄∫ */();
         } finally {
            if (sprpdjax != null) {
               sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }

      sprson sprson = new sprson(new sprsuja(0.0F, 0.0F), new sprphja(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), abyte);
      this.spr_u2031_ = sprson;
   }

   @Override
   public Object spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return this.spr_u2031_;
   }

   public static sprvyo spr_u258B__u2506_/* $VF was: spr▋┆ */(spreen spreen) throws Exception {
      return new sprvyo(sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(spreen));
   }
}
