package com.spire.presentation.packages;


import com.spire.presentation.packages.spraqe;
import com.spire.presentation.packages.sprbho;
import com.spire.presentation.packages.sprgle;
import java.io.IOException;
import java.util.Enumeration;

public class sprlse implements Enumeration {
   private Object spr_u201D_;
   private sprgle spr_u2031_;

   public sprlse(byte[] abyte) {
      this.spr_u2031_ = new sprgle(abyte, true);
      this.spr_u201D_ = this.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   @Override
   public Object nextElement() {
      Object object = this.spr_u201D_;
      this.spr_u201D_ = this.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      return object;
   }

   @Override
   public boolean hasMoreElements() {
      return this.spr_u201D_ != null;
   }

   private /* synthetic */ Object spr_u2500__uFEFF__u2014_() {
        try {
            return this.spr_u2031_.spr_u2500__uFEFF__u2014_();
        }
        catch (IOException iOException) {
            throw new spraqe(new StringBuilder().insert(0, sprbho.spr_u2156__u201C_((String)".^/Y,M.Z'\u001f\u0007z\u0011\u001f P-L7M6\\7V,Qy\u001f")).append(iOException).toString(), (Throwable)iOException);
        }
    }
}
