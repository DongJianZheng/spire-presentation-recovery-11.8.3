package com.spire.presentation.packages;

import java.security.cert.CertPath;

public class sprvig extends sprsog {
   private int spr_u201D_ = -1;
   private CertPath spr_u2031_ = null;

   public sprvig(sprxlg sprxlg) {
      super(sprxlg);
   }

   public CertPath spr_u3027__u2019_/* $VF was: spr〧’ */() {
      return this.spr_u2031_;
   }

   public sprvig(sprxlg sprxlg, Throwable throwable, CertPath certpath, int i) {
      super(sprxlg, throwable);
      if (certpath == null || i == -1) {
         throw new IllegalArgumentException();
      }

      if (i >= -1 && i < certpath.getCertificates().size()) {
         this.spr_u2031_ = certpath;
         this.spr_u201D_ = i;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u201D_;
   }

   public sprvig(sprxlg sprxlg, CertPath certpath, int i) {
      super(sprxlg);
      if (certpath == null || i == -1) {
         throw new IllegalArgumentException();
      }

      if (i >= -1 && i < certpath.getCertificates().size()) {
         this.spr_u2031_ = certpath;
         this.spr_u201D_ = i;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public sprvig(sprxlg sprxlg, Throwable throwable) {
      super(sprxlg, throwable);
   }
}
