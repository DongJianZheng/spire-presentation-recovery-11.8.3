package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class spryor extends spryqr {
   private sprvrx<sprznr> spr_u2026_;
   private sprznr spr_u203C_;
   private sprkjr spr_u201D_;
   private sprvrx<sprlgr> spr_u2031_;

   public void spr_u2536__u253D_/* $VF was: spr┶┽ */(String s) {
      if (this.spr_u203C_ != null) {
         sprgpja.spr_u25CD__u250A_/* $VF was: spr◍┊ */(new StringBuilder().insert(0, s).append(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u000bNJdXm\u000bjYiEkC")).toString());

         Iterator a;
         for (Iterator iterator1 = a = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = a) {
            spryqr ax = (spryqr)a.next();
         }
      }
   }

   public spryor(sproqr sproqr, sprkjr sprkjr) throws sprecr {
      this.spr_u201D_ = sprkjr;
      this.spr_u2026_ = new sprvrx<>();
      this.spr_u2031_ = new sprvrx<>();
      Object[] a;
      int i = (a = sprkjr.spr_u2550__u253A_/* $VF was: spr═┺ */()).length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         Object object = a[ax];
         sprznr sprznr = new sprznr();

         for (Object __recoveredObject36 : ((sprbgr)object).spr_u203C_) { sprbgr sprbgr = (sprbgr)__recoveredObject36;
            spryqr axx;
            if ((axx = spr_u2511__u253D_/* $VF was: spr┑┽ */(sproqr, sprbgr, this)) != null) {
               sprznr.spr_u253E__u253C_/* $VF was: spr┾┼ */(axx);
            }
         }

         this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */((sprlgr)object);
         ax++;
         this.spr_u2026_.add(sprznr);
      }

      this.spr_u203C_ = new sprznr();

      for (Object __recoveredObject50 : sprkjr.spr_u203B__u253D_/* $VF was: spr※┽ */().spr_u203C_) { sprbgr sprbgr = (sprbgr)__recoveredObject50;
         spryqr spryqr;
         if ((spryqr = spr_u2511__u253D_/* $VF was: spr┑┽ */(sproqr, sprbgr, this)) != null) {
            this.spr_u203C_.spr_u253E__u253C_/* $VF was: spr┾┼ */(spryqr);
         }
      }
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_.spr_u203C_;
   }

   @Override
   public void spr_u2518__u253D_/* $VF was: spr┘┽ */(sprhor sprhor, sprmpr sprmpr) {
      sprznr a;
      if ((a = this.spr_u2556__u253D_/* $VF was: spr╖┽ */(sprmpr)) != null) {
         for (Object __recoveredObject67 : a) { spryqr spryqr = (spryqr)__recoveredObject67;
            try {
               spryqr.spr_u2518__u253D_/* $VF was: spr┘┽ */(sprhor, sprmpr);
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

   public sprznr spr_u2556__u253D_/* $VF was: spr╖┽ */(sprmpr sprmpr) {
      int a;
      for (int j = a = 0; j < this.spr_u2026_.size(); j = ++a) {
         try {
            if (this.spr_u2031_.get(a).spr_u2585__u253B_/* $VF was: spr▅┻ */(sprmpr)) {
               return this.spr_u2026_.get(a);
            }
         } catch (sprecr sprecr) {
            sprecr.printStackTrace();
         }
      }

      return this.spr_u203C_;
   }
}
