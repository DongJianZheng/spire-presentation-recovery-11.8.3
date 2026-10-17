package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdsa;
import com.spire.presentation.packages.sprjeq;
import com.spire.presentation.packages.sprmxga;
import com.spire.presentation.packages.sprpkha;
import com.spire.presentation.packages.sprqpja;
import com.spire.presentation.packages.sprraha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.spruzy;
import com.spire.presentation.packages.sprzzga;
public class sprbhha extends sprpkha {
   public String spr_u201D_;
   public int spr_u2031_;

   @Override
   public void spr_u2539__u21A0__uFEFF__u2014_/* $VF was: spr┹↠﻿— */(String[] astring, String[] astring1, int[] aint, sprdsa sprdsa) {
      astring[0] = this.spr_u201D_;
      astring1[0] = null;
      aint[0] = this.spr_u2031_;
   }

   public sprbhha(int i) {
      super(i);
      this.spr_u2031_ = ((sprpkha)this).spr_u2031_.spr_u2586__u2122_/* $VF was: spr▆™ */();
   }

   @Override
   public String toString() {
      String s = spr_u2243_/* $VF was: spr≃ */(this.spr_u2031_);
      if (this.spr_u2031_ == 7 && this.spr_u201D_ != null) {
         String[] astring1 = new String[3];
         boolean flag1 = true;
         astring1[0] = sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eP");
         astring1[1] = this.spr_u201D_;
         astring1[2] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\"");
         s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1));
      } else {
         s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e^"));
      }

      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = ((sprpkha)this).spr_u2031_.toString();
      astring[1] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("_1");
      astring[2] = s;
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public sprbhha(sprbhha sprbhha, int i) {
      super(i);
      this.spr_u2031_ = sprbhha.spr_u2031_;
      this.spr_u201D_ = sprbhha.spr_u201D_;
   }

   @Override
   public boolean spr_u2518__u21A1__uFEFF__u2014_/* $VF was: spr┘↡﻿— */(sprdsa sprdsa, sprzzga sprzzga) {
      int i = sprzzga.spr_u2586__u2122_/* $VF was: spr▆™ */();
      switch (this.spr_u2031_) {
         case 4:

            switch (i) {
               case 4:
               case 5:
               case 6:

                  return true;
               default:
                  return false;
            }
         case 7:
            if (i != 7) {
               return false;
            } else {
               if (this.spr_u201D_ != null && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprzzga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), this.spr_u201D_)) {
                  return false;
               }

               return true;
            }
         case 9:
            return true;
         default:
            return this.spr_u2031_ == i;
      }
   }

   public sprbhha(int i, int j) {
      super(i);
      this.spr_u2031_ = j;
   }

   public sprbhha(int i, int j, String s) {
      super(i);
      this.spr_u2031_ = j;
      this.spr_u201D_ = s;
      if (s != null && j != 7) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0018\u0006\u0016T\u0010S\u001aC\u0019RWG\u001bJ\u0018Q\u0012BW@\u0018TW");
         astring[1] = spr_u2243_/* $VF was: spr≃ */(j);
         astring[2] = spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#L+\u0011n\u0016\u007f");
         throw new sprmxga(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }
   }

   private static /* synthetic */ String spr_u2243_(int arg0) {
        switch (arg0) {
            case 8: {
                return "comment";
            }
            case 4: {
                return "text";
            }
            case 7: {
                return sprqpja.spr_u2156__u201C_((String)"V\u0005I\u0014C\u0004U\u001eH\u0010\u000b\u001eH\u0004R\u0005S\u0014R\u001eI\u0019");
            }
            case 1: 
            case 2: 
            case 3: 
            case 9: {
                return "node";
            }
        }
        String[] stringArray = new String[3];
        stringArray[0] = spruzy.spr_u2156__u201C_((String)"e\no\u0000&\u0011r\u0015nEP");
        stringArray[1] = sprjeq.spr_u253B__u252F_(sprraha.class, (long)arg0);
        stringArray[2] = "]";
        return sprraia.spr_u2553__u222B__uFEFF__u2014_((String[])stringArray);
    }
}
