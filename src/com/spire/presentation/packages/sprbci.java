package com.spire.presentation.packages;

import java.security.Permission;
import java.security.spec.DSAParameterSpec;
import java.security.spec.ECParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;

public class sprbci implements sprqw {
   private volatile Map spr_u2022_;
   private static Permission spr_u00AE_ = new spriij("BC", "threadLocalDhDefaultParams");
   private static Permission spr_u00A9_ = new spriij("BC", "ecImplicitlyCa");
   private volatile Set spr_u2019_;
   private volatile sprrxh spr_u00B6_;
   private ThreadLocal spr_u201C_;
   private static Permission spr_u2018_ = new spriij("BC", "additionalEcParameters");
   private static Permission spr_u2020_ = new spriij("BC", "DhDefaultParams");
   private volatile Object spr_u2026_;
   private ThreadLocal spr_u203C_ = new ThreadLocal();
   private static Permission spr_u201D_ = new spriij("BC", "acceptableEcCurves");
   private static Permission spr_u2031_ = new spriij("BC", "threadLocalEcImplicitlyCa");

   public sprbci() {
      this.spr_u201C_ = new ThreadLocal();
      this.spr_u2019_ = new HashSet();
      this.spr_u2022_ = new HashMap();
   }

   @Override
   public sprrxh spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() {
      sprrxh sprrxh;
      return (sprrxh = (sprrxh)this.spr_u203C_.get()) != null ? sprrxh : this.spr_u00B6_;
   }

   @Override
   public DSAParameterSpec spr_u21A1__u2013_/* $VF was: spr↡– */(int i) {
      sprmqk sprmqk;
      return (sprmqk = sprybl.spr_u2540__u244A_/* $VF was: spr╀⑊ */(sprrll.spr_u2020_, i)) != null
         ? new DSAParameterSpec(sprmqk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmqk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprmqk.spr_u2584__u2020_/* $VF was: spr▄† */())
         : null;
   }

   public void spr_u246B_/* $VF was: spr⑫ */(String s, Object object) {
      SecurityManager securitymanager = System.getSecurityManager();
      if (s.equals("threadLocalEcImplicitlyCa")) {
         if (securitymanager != null) {
            securitymanager.checkPermission(spr_u2031_);
         }

         sprrxh sprrxh;
         if ((!(object instanceof sprrxh) && object != null ? (sprrxh = sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */((ECParameterSpec)object)) : (sprrxh = (sprrxh)object))
            == null) {
            this.spr_u203C_.remove();
         } else {
            this.spr_u203C_.set(sprrxh);
         }
      } else if (s.equals("ecImplicitlyCa")) {
         if (securitymanager != null) {
            securitymanager.checkPermission(spr_u00A9_);
         }

         if (!(object instanceof sprrxh) && object != null) {
            this.spr_u00B6_ = sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */((ECParameterSpec)object);
         } else {
            this.spr_u00B6_ = (sprrxh)object;
         }
      } else if (s.equals("threadLocalDhDefaultParams")) {
         if (securitymanager != null) {
            securitymanager.checkPermission(spr_u00AE_);
         }

         if (!(object instanceof DHParameterSpec) && !(object instanceof DHParameterSpec[]) && object != null) {
            throw new IllegalArgumentException(sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\\@\u0013U\u0013BRXZP\u0013p{dRFRYV@VF`DVW"));
         }

         Object object1 = object;
         if (object == null) {
            this.spr_u201C_.remove();
         } else {
            this.spr_u201C_.set(object1);
         }
      } else if (s.equals("DhDefaultParams")) {
         if (securitymanager != null) {
            securitymanager.checkPermission(spr_u2020_);
         }

         if (!(object instanceof DHParameterSpec) && !(object instanceof DHParameterSpec[]) && object != null) {
            throw new IllegalArgumentException(
               sprbqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("=)'f2f%'?/7f\u0017\u000e\u0003'!'>#'#!\u0015##0f<4s\u0002\u001b\u0016242+6264\u000066%\b\u001b")
            );
         }

         this.spr_u2026_ = object;
      } else if (s.equals("acceptableEcCurves")) {
         if (securitymanager != null) {
            securitymanager.checkPermission(spr_u201D_);
         }

         this.spr_u2019_ = (Set)object;
      } else {
         if (s.equals("additionalEcParameters")) {
            if (securitymanager != null) {
               securitymanager.checkPermission(spr_u2018_);
            }

            this.spr_u2022_ = (Map)object;
         }
      }
   }

   @Override
   public Set spr_u2446__u00AC_/* $VF was: spr⑆¬ */() {
      return Collections.unmodifiableSet(this.spr_u2019_);
   }

   @Override
   public DHParameterSpec spr_u222F__uFEFF__u2014_/* $VF was: spr∯﻿— */(int i) {
      Object object;
      if ((object = this.spr_u201C_.get()) == null) {
         object = this.spr_u2026_;
      }

      if (object instanceof DHParameterSpec) {
         DHParameterSpec dhparameterspec;
         if ((dhparameterspec = (DHParameterSpec)object).getP().bitLength() == i) {
            return dhparameterspec;
         }
      } else if (object instanceof DHParameterSpec[]) {
         DHParameterSpec[] adhparameterspec = (DHParameterSpec[])object;

         int j;
         for (int k = j = 0; k != adhparameterspec.length; k = ++j) {
            if (adhparameterspec[j].getP().bitLength() == i) {
               return adhparameterspec[j];
            }
         }
      }

      sprwsk sprwsk;
      return (sprwsk = sprybl.spr_u2540__u244A_/* $VF was: spr╀⑊ */(sprrll.spr_u203C_, i)) != null ? new sprrhi(sprwsk) : null;
   }

   @Override
   public Map spr_u257C__u2013_/* $VF was: spr╼– */() {
      return Collections.unmodifiableMap(this.spr_u2022_);
   }
}
