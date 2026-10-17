package com.spire.presentation.packages;

import java.io.IOException;

public class sprfsm extends sprqqe implements sprlm {
   public static final int spr_u2020_ = 1;
   private final int spr_u2026_;
   public static final int spr_u203C_ = 2;
   private final sprco spr_u201D_;
   public static final int spr_u2031_ = 0;

   

   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u2026_;
   }

   public static sprfsm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprfsm) {
         return (sprfsm)object;
      }

      if (object != null) {
         if (object instanceof sprco) {
            sprnvm sprnvm;
            switch ((sprnvm = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_/* $VF was: spr┱“ */(((sprco)object).spr_u201C_/* $VF was: spr“ */())).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
               case 0:
                  return new sprfsm(spripm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false));
               case 1:
                  return new sprfsm(sprbvm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false));
               case 2:
                  return new sprfsm(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false));
               default:
                  throw new IllegalArgumentException(
                     new StringBuilder()
                        .insert(0, spraxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("j;t;p\"quk4xuv;?2z!V;l!~;|07|%u"))
                        .append(sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */())
                        .toString()
                  );
            }
         } else if (object instanceof byte[]) {
            try {
               return spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  sprnkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0003g\u0003c\u001abMi\u0003o\u0002h\u0004b\n,\u0004bMk\bx$b\u001ex\fb\u000eiE%")
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, spraxo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" q>q:h;?:}?z6kuv;?2z!V;l!~;|07|%u"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(false, this.spr_u2026_, this.spr_u201D_);
   }

   public sprco spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   


   public sprfsm(com.spire.presentation.packages.sprbvm arg0) {
      super();
      this.spr_u2026_ = 1;
      this.spr_u201D_ = arg0;
      return;
   }

   private sprfsm(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u2026_ = 2;
      this.spr_u201D_ = arg0;
      return;
   }

   public sprfsm(com.spire.presentation.packages.spripm arg0) {
      super();
      this.spr_u2026_ = 0;
      this.spr_u201D_ = arg0;
      return;
   }
}
