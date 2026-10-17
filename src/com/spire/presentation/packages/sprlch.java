package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprlch implements sprze {
   private final InputStream spr_u2018_;
   private final String spr_u2020_;
   private boolean spr_u2026_ = false;
   private final String spr_u203C_;
   private sprfhh spr_u201D_;
   private final sprsh spr_u2031_;

   public boolean spr_u25A8__u2339_/* $VF was: spr▨⌹ */() {
      return this.spr_u2026_;
   }

   public sprlch(sprsh sprsh, sprfhh sprfhh, InputStream inputstream) {
      sprlch sprlch;
      if (sprfhh.spr_u25A8__u2339_/* $VF was: spr▨⌹ */()) {
         sprlch = this;
         this.spr_u2026_ = true;
         this.spr_u203C_ = sprfhh.spr_u2586__u233A_/* $VF was: spr▆⌺ */();
      } else {
         sprlch = this;
         this.spr_u203C_ = null;
      }

      sprlch.spr_u201D_ = sprfhh;
      this.spr_u2031_ = sprsh;
      this.spr_u2018_ = inputstream;
      this.spr_u2020_ = sprsh != null ? sprsh.spr_u25A6__u2013_/* $VF was: spr▦– */() : "7bit";
   }

   public sprlch(sprfhh sprfhh, InputStream inputstream) {
      this(null, sprfhh, inputstream);
   }

   public sprlch(sprsh sprsh, InputStream inputstream) throws IOException {
      this(sprsh, new sprfhh(inputstream, sprsh.spr_u25A6__u2013_/* $VF was: spr▦– */()), inputstream);
   }

   public sprlch(InputStream inputstream) throws IOException {
      this(null, new sprfhh(inputstream, "7bit"), inputstream);
      Object object = null;
   }

   @Override
   public void spr_u2585__u2013_/* $VF was: spr▅– */(sprgj sprgj) throws IOException {
      spril sprilxx = sprgj.spr_u2122__u2013_/* $VF was: spr™– */(this.spr_u2031_, this.spr_u201D_);
      if (this.spr_u2026_) {
         sprkg sprkg = (sprkg)sprilxx;
         String s1 = new StringBuilder().insert(0, sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("k/")).append(this.spr_u203C_).toString();
         boolean flag = false;
         int i = 0;
         sprkfh sprkfh = new sprkfh(this.spr_u2018_);

         String s;
         while ((s = sprkfh.spr_u3004__u233A_/* $VF was: spr〄⌺ */()) != null && !sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */(",g").equals(s)) {
            if (flag) {
               sprpgh sprpghx = new sprpgh(this.spr_u2018_, this.spr_u203C_);
               sprfhh sprfhhx = new sprfhh(sprpghx, this.spr_u2020_);
               spril sprilx = sprkg.spr_u215E__uFEFF__u2014_/* $VF was: spr⅞﻿— */(i);
               i++;
               InputStream inputstream1;
               InputStream inputstream3 = inputstream1 = sprilx.spr_u2018__u00AC_/* $VF was: spr‘¬ */(sprfhhx, sprpghx);
               sprgj.spr_u2582__u2013_/* $VF was: spr▂– */(this.spr_u2031_, sprfhhx, this.spr_u00AE__u233A_/* $VF was: spr®⌺ */(sprfhhx, inputstream1));
               if (inputstream3.read() >= 0) {
                  throw new IOException(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u000fO\u0003\")`,g%vfl)vfd3n*{fr4m%g5q#f"));
               }
            } else if (s1.equals(s)) {
               flag = true;
               sprpgh sprpgh = new sprpgh(this.spr_u2018_, this.spr_u203C_);
               sprfhh sprfhh = new sprfhh(sprpgh, this.spr_u2020_);
               spril sprilx = sprkg.spr_u215E__uFEFF__u2014_/* $VF was: spr⅞﻿— */(i);
               i++;
               InputStream inputstream2;
               InputStream inputstream4 = inputstream2 = sprilx.spr_u2018__u00AC_/* $VF was: spr‘¬ */(sprfhh, sprpgh);
               sprgj.spr_u2582__u2013_/* $VF was: spr▂– */(this.spr_u2031_, sprfhh, this.spr_u00AE__u233A_/* $VF was: spr®⌺ */(sprfhh, inputstream2));
               if (inputstream4.read() >= 0) {
                  throw new IOException(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007H\u0007Djn(k/b>!$n>!,t&m3!:s%b/r9d."));
               }
            }
         }
      } else {
         InputStream inputstream = sprilxx.spr_u2018__u00AC_/* $VF was: spr‘¬ */(this.spr_u201D_, this.spr_u2018_);
         sprgj.spr_u2582__u2013_/* $VF was: spr▂– */(this.spr_u2031_, this.spr_u201D_, this.spr_u00AE__u233A_/* $VF was: spr®⌺ */(this.spr_u201D_, inputstream));
      }
   }

   private InputStream spr_u00AE__u233A_(sprfhh arg0, InputStream arg1) {
      if (arg0.spr_u251C__u233A_().equals("base64")) {
         return new sprdjh(arg1);
      } else {
         return (InputStream)(arg0.spr_u251C__u233A_().equals(sprnql.spr_u2156__u201C_("7w)v#fkr4k(v'`*g")) ? new sprgeh(arg1) : arg1);
      }
   }
}
