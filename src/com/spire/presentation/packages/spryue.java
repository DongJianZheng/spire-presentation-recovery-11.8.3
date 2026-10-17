package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.Set;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;

/** @deprecated */
public class spryue implements sprhd {
   private BigInteger spr_u201C_;
   private sprnne spr_u2018_;
   private Collection spr_u2020_ = new HashSet();
   private Collection spr_u2026_ = new HashSet();
   private sprbd spr_u203C_;
   private Date spr_u201D_;
   private sprbve spr_u2031_;

   public void spr_u2507__u222C_/* $VF was: spr┇∬ */(sprbd sprbd) {
      this.spr_u203C_ = sprbd;
   }

   public Date spr_u257E__u2019_/* $VF was: spr╾’ */() {
      return this.spr_u201D_ != null ? new Date(this.spr_u201D_.getTime()) : null;
   }

   public void spr_u21A1__u201C_/* $VF was: spr↡“ */(byte[] abyte) throws IOException {
      this.spr_u232E__u222D_/* $VF was: spr⌮∭ */(sprigm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)));
   }

   @Override
   public Object clone() {
      spryue spryue = new spryue();
      spryue.spr_u203C_ = this.spr_u203C_;
      spryue.spr_u201D_ = this.spr_u257E__u2019_/* $VF was: spr╾’ */();
      spryue.spr_u2018_ = this.spr_u2018_;
      spryue.spr_u2031_ = this.spr_u2031_;
      spryue.spr_u201C_ = this.spr_u201C_;
      spryue.spr_u2026_ = this.spr_u2247__u201C_/* $VF was: spr≇“ */();
      spryue.spr_u2020_ = this.spr_u251C__u201C_/* $VF was: spr├“ */();
      return spryue;
   }

   public void spr_u00A7__u201C_/* $VF was: spr§“ */(Collection collection) throws IOException {
      this.spr_u2020_ = this.spr_u322B__u20E1__u201C_/* $VF was: spr㈫⃡“ */(collection);
   }

   public Collection spr_u251C__u201C_/* $VF was: spr├“ */() {
      return Collections.unmodifiableCollection(this.spr_u2020_);
   }

   public sprbve spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_;
   }

   public sprnne spr_u00AE_/* $VF was: spr® */() {
      return this.spr_u2018_;
   }

   public void spr_u251B__u201C_/* $VF was: spr┛“ */(Collection collection) throws IOException {
      this.spr_u2026_ = this.spr_u322B__u20E1__u201C_/* $VF was: spr㈫⃡“ */(collection);
   }

   public void spr_u2511__u222D_/* $VF was: spr┑∭ */(sprigm sprigm) {
      this.spr_u2026_.add(sprigm);
   }

   public void spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      this.spr_u201C_ = biginteger;
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u201C_;
   }

   public void spr_u222C__u222D_/* $VF was: spr∬∭ */(sprnne sprnne) {
      this.spr_u2018_ = sprnne;
   }

   public void spr_u232E__u222D_/* $VF was: spr⌮∭ */(sprigm sprigm) {
      this.spr_u2020_.add(sprigm);
   }

   public void spr_u25A6__u222C_/* $VF was: spr▦∬ */(sprbve sprbve) {
      this.spr_u2031_ = sprbve;
   }

   public void spr_u21C6__u201C_/* $VF was: spr⇆“ */(Date date) {
      if (date != null) {
         this.spr_u201D_ = new Date(date.getTime());
      } else {
         this.spr_u201D_ = null;
      }
   }

   public Collection spr_u2247__u201C_/* $VF was: spr≇“ */() {
      return Collections.unmodifiableCollection(this.spr_u2026_);
   }

   public sprbd spr_u2582__u201C_/* $VF was: spr▂“ */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof sprbd)) {
         return false;
      }

      sprbd sprbd = (sprbd)object;
      if (this.spr_u203C_ != null && !this.spr_u203C_.equals(sprbd)) {
         return false;
      }

      if (this.spr_u201C_ != null && !sprbd.spr_u00AC_/* $VF was: spr¬ */().equals(this.spr_u201C_)) {
         return false;
      }

      if (this.spr_u2018_ != null && !sprbd.spr_u00AE_/* $VF was: spr® */().equals(this.spr_u2018_)) {
         return false;
      }

      if (this.spr_u2031_ != null && !sprbd.spr_u2022_/* $VF was: spr• */().equals(this.spr_u2031_)) {
         return false;
      }

      spryue spryue;
      if (this.spr_u201D_ != null) {
         try {
            sprbd.spr_uFE3B_/* $VF was: spr︻ */(this.spr_u201D_);
         } catch (CertificateExpiredException certificateexpiredexception) {
            return false;
         } catch (CertificateNotYetValidException certificatenotyetvalidexception) {
            return false;
         }

         spryue = this;
      } else {
         spryue = this;
      }

      byte[] abyte;
      if ((!spryue.spr_u2020_.isEmpty() || !this.spr_u2026_.isEmpty()) && (abyte = sprbd.getExtensionValue(sprrdm.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null) {
         sprbjm sprbjm;
         try {
            sprbjm = com.spire.presentation.packages.sprbjm.spr_u2531__u201C_/* $VF was: spr┱“ */(
               new sprrzm(((sprfvg)sprfvg.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()
            );
         } catch (IOException ioexception) {
            return false;
         } catch (IllegalArgumentException illegalargumentexception) {
            return false;
         }

         sprkem[] asprkem = sprbjm.spr_u258F__u21AE_/* $VF was: spr▏↮ */();
         if (!this.spr_u2020_.isEmpty()) {
            boolean flag = false;

            int i;
            for (int i1 = i = 0; i1 < asprkem.length; i1 = ++i) {
               sprkem sprkemx;
               sprijm[] asprijm = (sprkemx = asprkem[i]).spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int j;
               for (int j1 = j = 0; j1 < asprijm.length; j1 = ++j) {
                  if (this.spr_u2020_.contains(sprigm.spr_u2531__u201C_/* $VF was: spr┱“ */(asprijm[j].spr_u2536__u21AE_/* $VF was: spr┶↮ */()))) {
                     flag = true;
                     break;
                  }
               }
            }

            if (!flag) {
               return false;
            }
         }

         if (!this.spr_u2026_.isEmpty()) {
            boolean flag1 = false;

            int k;
            for (int k1 = k = 0; k1 < asprkem.length; k1 = ++k) {
               sprkem sprkem;
               sprijm[] asprijm1 = (sprkem = asprkem[k]).spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int l;
               for (int l1 = l = 0; l1 < asprijm1.length; l1 = ++l) {
                  if (this.spr_u2026_.contains(sprigm.spr_u2531__u201C_/* $VF was: spr┱“ */(asprijm1[l].spr_u222B__u21AE_/* $VF was: spr∫↮ */()))) {
                     flag1 = true;
                     break;
                  }
               }
            }

            if (!flag1) {
               return false;
            }
         }
      }

      return true;
   }

   public void spr_u2540__u201C_/* $VF was: spr╀“ */(byte[] abyte) throws IOException {
      this.spr_u2511__u222D_/* $VF was: spr┑∭ */(sprigm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)));
   }

   private Set spr_u322B__u20E1__u201C_(Collection arg0) throws IOException {
      if (arg0 != null && !arg0.isEmpty()) {
         HashSet var2 = new HashSet();
         Iterator var3 = arg0.iterator();

         while(var3.hasNext()) {
            Object var4;
            if ((var4 = var3.next()) instanceof sprigm) {
               var2.add(var4);
            } else {
               var2.add(sprigm.spr_u2531__u201C_(sprxgf.spr_u25D1__u2019_((byte[])var4)));
            }
         }

         return var2;
      } else {
         return new HashSet();
      }
   }
}
