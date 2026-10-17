package com.spire.presentation.packages;

import java.security.Permission;
import java.security.spec.ECParameterSpec;
import javax.crypto.spec.DHParameterSpec;

public class sprupb implements sprwc {
   private volatile Object spr_u00B6_;
   private static Permission spr_u201C_ = new spreqc("BC", "ecImplicitlyCa");
   private volatile sprlpb spr_u2018_;
   private ThreadLocal spr_u2020_ = new ThreadLocal();
   private static Permission spr_u2026_ = new spreqc("BC", "threadLocalDhDefaultParams");
   private ThreadLocal spr_u203C_ = new ThreadLocal();
   private static Permission spr_u201D_ = new spreqc("BC", "threadLocalEcImplicitlyCa");
   private static Permission spr_u2031_ = new spreqc("BC", "DhDefaultParams");

   @Override
   public DHParameterSpec spr_u222F__uFEFF__u2014_/* $VF was: spr∯﻿— */(int i) {
      Object object;
      if ((object = this.spr_u203C_.get()) == null) {
         object = this.spr_u00B6_;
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

      return null;
   }

   @Override
   public sprlpb spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() {
      sprlpb sprlpb;
      return (sprlpb = (sprlpb)this.spr_u2020_.get()) != null ? sprlpb : this.spr_u2018_;
   }

   public void spr_u246B_/* $VF was: spr⑫ */(String s, Object object) {
      SecurityManager securitymanager = System.getSecurityManager();
      if (s.equals("threadLocalEcImplicitlyCa")) {
         if (securitymanager != null) {
            securitymanager.checkPermission(spr_u201D_);
         }

         sprlpb sprlpb;
         if ((
               !(object instanceof sprlpb) && object != null
                  ? (sprlpb = sprijc.spr_u252B__u2022_/* $VF was: spr┫• */((ECParameterSpec)object, false))
                  : (sprlpb = (sprlpb)object)
            )
            == null) {
            this.spr_u2020_.remove();
         } else {
            this.spr_u2020_.set(sprlpb);
         }
      } else if (s.equals("ecImplicitlyCa")) {
         if (securitymanager != null) {
            securitymanager.checkPermission(spr_u201C_);
         }

         if (!(object instanceof sprlpb) && object != null) {
            this.spr_u2018_ = sprijc.spr_u252B__u2022_/* $VF was: spr┫• */((ECParameterSpec)object, false);
         } else {
            this.spr_u2018_ = (sprlpb)object;
         }
      } else if (s.equals("threadLocalDhDefaultParams")) {
         if (securitymanager != null) {
            securitymanager.checkPermission(spr_u2026_);
         }

         if (!(object instanceof DHParameterSpec) && !(object instanceof DHParameterSpec[]) && object != null) {
            throw new IllegalArgumentException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("9$#k6k!*;\"3k\u0013\u0003\u0007*%*:.#.%\u0018'.4"));
         }

         Object object1 = object;
         if (object == null) {
            this.spr_u203C_.remove();
         } else {
            this.spr_u203C_.set(object1);
         }
      } else if (s.equals("DhDefaultParams")) {
         if (securitymanager != null) {
            securitymanager.checkPermission(spr_u2031_);
         }

         if (!(object instanceof DHParameterSpec) && !(object instanceof DHParameterSpec[]) && object != null) {
            throw new IllegalArgumentException(sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("#|93,3;r!z)3\t[\u001dr?r v9v?@=v.3\"amW\u0005C,a,~(g(a\u001ec(p\u0016N"));
         }

         this.spr_u00B6_ = object;
      }
   }
}
