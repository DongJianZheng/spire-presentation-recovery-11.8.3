package com.spire.presentation.packages;

import java.security.cert.CertPath;

public class sprbre extends sprqte {
   private CertPath spr_u201D_;
   private int spr_u2031_ = -1;

   public sprbre(sprulk sprulk, CertPath certpath, int i) {
      super(sprulk);
      this.spr_u201D_ = null;
      if (certpath == null || i == -1) {
         throw new IllegalArgumentException();
      }

      if (i >= -1 && i < certpath.getCertificates().size()) {
         this.spr_u201D_ = certpath;
         this.spr_u2031_ = i;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public sprbre(sprulk sprulk) {
      super(sprulk);
      this.spr_u201D_ = null;
   }

   public sprbre(sprulk sprulk, Throwable throwable) {
      super(sprulk, throwable);
      this.spr_u201D_ = null;
   }

   public sprbre(sprulk sprulk, Throwable throwable, CertPath certpath, int i) {
      super(sprulk, throwable);
      this.spr_u201D_ = null;
      if (certpath == null || i == -1) {
         throw new IllegalArgumentException();
      }

      if (i >= -1 && i < certpath.getCertificates().size()) {
         this.spr_u201D_ = certpath;
         this.spr_u2031_ = i;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2031_;
   }

   public CertPath spr_u3027__u2019_/* $VF was: spr〧’ */() {
      return this.spr_u201D_;
   }
}
