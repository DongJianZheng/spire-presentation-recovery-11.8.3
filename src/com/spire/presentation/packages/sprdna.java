package com.spire.presentation.packages;

import java.security.cert.CertPath;

public class sprdna extends sprgsa {
   private int spr_u201D_ = -1;
   private CertPath spr_u2031_ = null;

   public sprdna(spryvc spryvc, CertPath certpath, int i) {
      super(spryvc);
      if (certpath != null && i != -1) {
         if (i >= -1 && (certpath == null || i < certpath.getCertificates().size())) {
            this.spr_u2031_ = certpath;
            this.spr_u201D_ = i;
         } else {
            throw new IndexOutOfBoundsException();
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public sprdna(spryvc spryvc, Throwable throwable, CertPath certpath, int i) {
      super(spryvc, throwable);
      if (certpath != null && i != -1) {
         if (i >= -1 && (certpath == null || i < certpath.getCertificates().size())) {
            this.spr_u2031_ = certpath;
            this.spr_u201D_ = i;
         } else {
            throw new IndexOutOfBoundsException();
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public CertPath spr_u3027__u2019_/* $VF was: spr〧’ */() {
      return this.spr_u2031_;
   }

   public sprdna(spryvc spryvc, Throwable throwable) {
      super(spryvc, throwable);
   }

   public sprdna(spryvc spryvc) {
      super(spryvc);
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u201D_;
   }
}
