package com.spire.presentation.packages;


import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhor;
import com.spire.presentation.packages.sprlar;
import com.spire.presentation.packages.sprmpr;
import com.spire.presentation.packages.sprpvaa;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtvq;
import com.spire.presentation.packages.spryqr;
import java.util.Iterator;
import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;

public class sproir extends spryqr {
   private sprtvq spr_u201D_;
   private sproir spr_u2031_;

   @Override
   public void spr_u2518__u253D_/* $VF was: spr┘┽ */(sprhor sprhor, sprmpr sprmpr) {
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u201D_.spr_u2018_)) {
         if (this.spr_u2243__u253D_/* $VF was: spr≃┽ */() != null) {
            this.spr_u2243__u253D_/* $VF was: spr≃┽ */().spr_u2518__u253D_/* $VF was: spr┘┽ */(sprhor, sprmpr);
            return;
         }
      } else {
         for (Object __recoveredObject28 : sprmpr.spr_u222B__u253E_/* $VF was: spr∫┾ */(this.spr_u2523__u2022_/* $VF was: spr┣• */(), true)) { sprmpr sprmprx = (sprmpr)__recoveredObject28;
            for (Object __recoveredObject29 : this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */()) { spryqr spryqr = (spryqr)__recoveredObject29;
               try {
                  spryqr.spr_u2518__u253D_/* $VF was: spr┘┽ */(sprhor, sprmprx);
               } catch (InvocationTargetException invocationtargetexception) {
                  invocationtargetexception.printStackTrace();
               } catch (InstantiationException instantiationexception) {
                  instantiationexception.printStackTrace();
               } catch (sprpvaa sprpvaa) {
                  sprpvaa.printStackTrace();
               } catch (IllegalAccessException illegalaccessexception) {
                  illegalaccessexception.printStackTrace();
               } catch (DocumentEditException documenteditexception) {
                  documenteditexception.printStackTrace();
               }
            }
         }
      }
   }

   public sproir(sprtvq sprtvq) {
      this.spr_u201D_ = sprtvq;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_.spr_u2026_;
   }

   public sprlar spr_u2523__u2022_/* $VF was: spr┣• */() {
      return this.spr_u201D_;
   }

   private /* synthetic */ sproir spr_u2243__u253D_() {
        if (this.spr_u201D_.spr_u2018_ != null && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)this.spr_u201D_.spr_u2018_, (String)"") && this.spr_u2031_ == null) {
            sproir sproir2 = this;
            this.spr_u2031_ = (sproir)((Object)spresca.spr_u2527__u2158_((Object)sproir2.spr_u251B__u253C_((spryqr)sproir2.spr_u2594__u253C_().spr_u2501__u253D_(), this.spr_u201D_.spr_u2018_), sproir.class));
        }
        return this.spr_u2031_;
    }
}
