package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhbn;
import com.spire.presentation.packages.sprpsd;
import com.spire.presentation.packages.sprrzm;
import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

public class sprwcn implements Enumeration {
   private Object spr_u201D_;
   private sprrzm spr_u2031_;

   public sprwcn(byte[] abyte) {
      this.spr_u2031_ = new sprrzm(abyte, true);
      this.spr_u201D_ = this.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   @Override
   public Object nextElement() {
      if (this.spr_u201D_ != null) {
         Object object = this.spr_u201D_;
         this.spr_u201D_ = this.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
         return object;
      } else {
         throw new NoSuchElementException();
      }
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
            throw new sprhbn(new StringBuilder().insert(0, sprpsd.spr_u2156__u201C_((String)"_9^>]*_=Vxs\u000b|v\u0003b\u0012")).append(iOException).toString(), (Throwable)iOException);
        }
    }
}
