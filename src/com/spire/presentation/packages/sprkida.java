package com.spire.presentation.packages;


import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprmqda;
import com.spire.presentation.packages.sprofia;
import com.spire.presentation.packages.sprvub;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprxcja;
import com.spire.presentation.packages.sprxt;
public class sprkida implements sprxt {
   private String spr_u201C_;
   private sprgtja spr_u2018_ = new sprgtja();
   private boolean spr_u2020_;
   private static final int spr_u2026_ = 180;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private static final int spr_u2031_ = 180;

   public sprkida(String s, byte[] abyte) {
      this.spr_u201C_ = s;
      this.spr_u201D_ = abyte;
      this.spr_u25CD__u215D_/* $VF was: spr◍⅝ */();
   }

   @Override
   public void finalize() throws Throwable {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(false);
      super.finalize();
   }

   public String spr_u2122__uFE3B_/* $VF was: spr™︻ */() {
      return this.spr_u201C_;
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   public void spr_u2019__u215E_/* $VF was: spr’⅞ */(sprmqda sprmqda) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (sprmqda.spr_u215E__uFE34_/* $VF was: spr⅞︴ */() != null) {
         this.spr_u203C_ = spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprmqda.spr_u215E__uFE34_/* $VF was: spr⅞︴ */()).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), byte[].class
         );
      }
   }

   public boolean spr_u2586__u215D_/* $VF was: spr▆⅝ */() {
      return this.spr_u203C_ != null && sprgtja.spr_u2545__u2440__uFEFF__u2014_/* $VF was: spr╅⑀﻿— */(this.spr_u2018_, sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */());
   }

   public void spr_u21AE__u215C_/* $VF was: spr↮⅜ */(sprmqda sprmqda) {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (this.spr_u203C_ != null) {
         sprmqda.spr_u2026__uFE3B_/* $VF was: spr…︻ */(
            spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), byte[].class)
         );
      }
   }

   public byte[] spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u201D_;
   }

   public void spr_u25CD__u215D_/* $VF was: spr◍⅝ */() {
      this.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */().spr_u25A0__u233E__uFEFF__u2014_/* $VF was: spr■⌾﻿— */(spr_u2031_).spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2018_);
   }

   
       private /* synthetic */ void spr_u222C__u215C_() {
           if (this.spr_u2020_) {
               String string = sprvub.spr_u2156__u201C_((String)"(0\b9\u000eq\u00184\u0018\"\u0002>\u0005q\u0002?\r>\u0019<\n%\u0002>\u0005q\u001c4\u00194K5\u0002\"\u001b>\u00184\u000f\u007f");
               throw new sprofia(string);
           }
       }

   private /* synthetic */ void spr_u257A__u2502_(boolean arg0) {
        if (!this.spr_u2020_) {
            sprgtja.spr_u2042_.spr_u2328__u2440__uFEFF__u2014_(this.spr_u2018_);
            this.spr_u201C_ = null;
            this.spr_u201D_ = null;
            if (this.spr_u203C_ != null) {
                sprvvja.spr_u246B__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)this.spr_u203C_), (int)0, (int)this.spr_u203C_.length);
                this.spr_u203C_ = null;
            }
        }
        this.spr_u2020_ = true;
    }
}
